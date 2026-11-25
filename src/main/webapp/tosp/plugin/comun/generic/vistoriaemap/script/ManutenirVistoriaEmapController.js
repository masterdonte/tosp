configureApp('/VistoriaEmap', '/tosp/tosp/plugin/comun/generic/vistoriaemap/view/ManutenirVistoriaEmap.jsp', 'ManutenirVistoriaEmapController', '');
tospApp.controller('ManutenirVistoriaEmapController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {
	
	$scope.hasperm = false;
	$scope.login   = null;
	
	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
		
	$scope.requisicao.get(KDLink.kdListarEstadosVistoria, function(data){$scope.estadosVistoria = getEnums(data);});
	$scope.requisicao.get(KDLink.kdListarChecklists, function(data){
		$scope.checklists = getEntities(data, "ChecklistVistoriaDTO" );
	});
	
	$scope.carregaUsuarioLogado = function(){
		$scope.requisicao.get(KDLink.kdBuscarUsuarioLogado, function(data){
			let entities = getEntities(data, KDEntity.kdNameUsuario);
			if(entities.length == 0) return;			
			let usuario = entities[0];				
			$scope.login = usuario.login;			
			if(Boolean(usuario.perfisCliente) == false){// se for vazio
				$scope.hasperm = true; // se for interno	
				return;
			}
				
			/* let perfisUsuario = usuario.perfisUsuario.split(",");							
			perfisUsuario.forEach(function(d,i){
				if(d.trim() == 'PATIO TRIAGEM'){					
					$scope.hasperm = true;
				}									
			});*/	
		});
	}
	
	$scope.limparTodasAsGrids = function(){
		$scope.lFiltro.limparFiltro();
		$scope.gridOptionsVistoriaItem.data = [];
		// Limpar todas as properties de um objeto
		Object.entries(KDFilterParams).forEach(item => KDFilterParams[item[0]] = '');
		//for (const item in KDFilterParams) {KDFilterParams[item] = '';}
	}
	
	$scope.filtrarPrincipal = function(){		
		if ($scope.hasperm == false && !$scope.filtertransporteId) {
			mostrarMensagem(KDMessage.msgTransporteIndefinido, "kdWarning");
			return false;
		}
		
		$scope.lFiltro.filtrar();
		$scope.gridOptionsVistoriaItem.data = [];
	}
	
	$scope.gridOptions.cbRowSelectionChanged = function(row, event){		
		$scope.gridOptionsVistoriaItem.data = [];	
		var vistoria = $scope.gridOptions.getSelectedElement();
		KDFilterParamsVistoriaItem.vistoriaId = vistoria.id;
	}
	
	$scope.setCleartransporteId = function(directiveFunc){$scope.cleartransporteId = directiveFunc;};
	$scope.setTexttransporteId = function(directiveFunc){$scope.settransporteId = directiveFunc;};
	
	$scope.setClearTransporteFilter = function(directiveFunc){$scope.clearfiltertransporteId = directiveFunc;};
	$scope.setTextTransporteFilter = function(directiveFunc){$scope.setfiltertransporteId = directiveFunc;};

	$scope.autocompleteTransporte = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterTransporte,
		aDynEntityParams : KDFilterParamsTransporte,
		aEntityDTOName : KDEntity.kdNameTransporte,
		aAction : KDLink.kdBuscarTransporte,
		aTitle: "nome",
		aDescription: "identificador",
		aSearchfield: "nome",
		aOnChange: function(dto) {
			KDFilterParams.transporte = KDFilterParams.transporteId = "";			
			if(dto){				
				KDFilterParams.transporte = dto.nome;
				KDFilterParams.transporteId = dto.id;
			}	
		}
	});

	$scope.entidadeVistoriaItem = {};
	
	$scope.gridOptionsVistoriaItem = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsVistoriaItem,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdNameVistoriaItem,
		enableSorting: false,
	});
	
	$scope.lFiltroVistoriaItem = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsVistoriaItem
	});

	$scope.lPainelVistoriaItem = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsVistoriaItem
	});

	$scope.gridOptionsVistoriaItem.data = [];
	
	$scope.prepareCadastrar = function(){	
		var data = new Date();
		$scope.entidade = new Object();
		$scope.entidade.estado = KDEnumEstadoVistoria.kdEmAnalise;
		$scope.entidade.view = $scope.login;	
		$scope.entidade.vistoria = data.toLocaleDateString();			
		return $scope.entidade;					
	}
	
	$scope.filtrarVistoriaItem = function(next) {				
		if(KDFilterParamsVistoriaItem.vistoriaId){
			$scope.lFiltroVistoriaItem.filtrarEntidade(KDLink.kdFiltrarVistoriaItem, KDFilterParamsVistoriaItem, KDView.kdFilterVistoriaItem, KDEntity.kdNameVistoriaItem, next)
			$scope.gridOptionsVistoriaItem.data = [];
		}
	}
	
	var eaCarregarItensVistoria = $.fn.elementoAcao({aCallback : function() {
		var vistoria = $scope.gridOptions.getSelectedElement();
		if (!vistoria) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdInformation');
			return false;
		}		
		$scope.filtrarVistoriaItem();		
	}});
	
	$scope.validarVistoria = function(){		
		var vistoria = $scope.gridOptions.getSelectedElement();
		if (!vistoria) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdInformation');
			return false;
		}		
		var coQueryObject = getCoQueryObject(KDEntity.kdName, vistoria);		
		$scope.requisicao.post(KDLink.kdAlterar, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {
				$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));					
			}
		});
	}
	
	$scope.gridOptionsVistoriaItem.desativarativar = function(entity, estado) {
		entity.estado = estado;
		var objeto = getCoQueryObject(KDEntity.kdNameVistoriaItem, entity);
		$scope.requisicao.post(KDLink.kdDesativarAtivarItem, objeto, function(data) {			
			$scope.filtrarVistoriaItem();//$scope.gridOptionsVistoriaItem.alterar(getEntities(data, KDEntity.kdNameVistoriaItem));
		});		
	}
	
	$scope.ativarInativarTodosItens = function(status){
		var vistoria = $scope.gridOptions.getSelectedElement();
		
		if (!vistoria) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdInformation');
			return false;
		}
		
		var vistoriaItem = {vistoriaId : vistoria.id, estado : status};

		var message = status == 1 ? "Deseja marcar todos os itens do checklist como Aprovado?" : "Deseja marcar todos os itens do checklist como Reprovado?";

		$scope.lConfirmBox.open(KDMessage.kdConfirmacao, message, function() {
			var coQueryObject = getCoQueryObject(KDEntity.kdNameVistoriaItem, vistoriaItem);		
			$scope.requisicao.post(KDLink.kdAtivarInativarTodosItens, coQueryObject, function(data) {				
				$scope.filtrarVistoriaItem();
			});
		 });
	}

	$scope.lPainelVistoriaItem.adicionarAcao('carregar_itens', eaCarregarItensVistoria, '');
	$scope.carregaUsuarioLogado();
	
	$scope.updateField = (property, value) => { 
		KDFilterParams[property] = value;
	}
	
	$scope.updateCombo = (property, idx) => {		
		KDFilterParams[property] = Number.isInteger(idx) ? $scope.estadosVistoria[idx].value : '' ;
	}

} ]);