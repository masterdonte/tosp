configureApp('/ManutenirEtiquetaViagem', '/tosp/tosp/plugin/celulose/kernel/etiquetaviagem/view/ManutenirEtiquetaViagem.jsp', 'ManutenirEtiquetaViagemController', '');
tospApp.controller('ManutenirEtiquetaViagemController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	
	$scope.operacoes = KDOperacoes;
	$scope.fluxoCarga = KDFluxoCarga;
	$scope.requisicao.get(KDLink.kdTurnos, function(data){$scope.turnos = getEnums(data);});
	
	$scope.filtrarPrincipal = function(){		

		$scope.lFiltro.filtrar();
	}
	
	$scope.prepareCadastrar = function(){		

		$scope.entidade = new Object();

		$scope.entidade.quantidadeAvaria = 0;                // Definido por Paulo
		$scope.entidade.avaria = 1;                          // Defindo por Paulo
		$scope.entidade.operacao = 0;            		     // { "key" : 0, "value" : "<co:localization key='labelEntrada' />"},
		$scope.entidade.fluxoCarga = 1;                      // { "key" : 1, "value" : "<co:localization key='labelTransporteMovimento' />"}
		
		return $scope.entidade;					
	}
	
	// Autocomplete Trem Movimento Cadastro	
	$scope.setClearTremMovimentoFuncCad = function(directiveFn){$scope.cleartremMovimentoId = directiveFn;};
	$scope.setTextTremMovimentoFuncCad  = function(directiveFn){$scope.settremMovimentoId   = directiveFn;};
	// Autocomplete Trem Moviemnto Manutenir	
	$scope.setClearTremMovimentoFunc = function(directiveFn){$scope.clearfiltertremMovimentoId   = directiveFn;};
	$scope.setTextTremMovimentoFunc  = function(directiveFn){$scope.setfiltertremMovimentoId   = directiveFn;};

	$scope.autocompleteTremMovimento = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdNameTransporteMovimento,
		aDynEntityParams : KDFilterParamsTremMovimento,
		aEntityDTOName   : KDEntity.kdNameTransporteMovimento,
		aAction 		 : KDLink.kdBuscarTremMovimento,
		aTitle	   		 : "nomeTransporte",
		aDescription	 : "nroMovimento",
		aSearchfield	 : "nomeTransporte",
	});
	
	// Autocomplete Fluxo Cadastro	
	$scope.setClearFluxoFuncCad = function(directiveFn){$scope.clearfluxoId = directiveFn;};
	$scope.setTextFluxoFuncCad  = function(directiveFn){$scope.setfluxoId   = directiveFn;};
//	// Autocomplete Fluxo Manutenir	
//	$scope.setClearFluxoFunc = function(directiveFn){$scope.clearfilterfluxoId   = directiveFn;};
//	$scope.setTextFluxoFunc  = function(directiveFn){$scope.setfilterfluxoId   = directiveFn;};

	$scope.autocompleteFluxo = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterFluxo,
		aDynEntityParams : KDFilterParamsFluxo,
		aEntityDTOName   : KDEntity.kdNameFluxo,
		aAction 		 : KDLink.kdBuscarFluxo,
		aTitle           : "nome",
		aDescription     : "identificador",
		aSearchfield     : "nome"
	});

	// Autocomplete Dispositivo Fisico Cadastro	
	$scope.setClearDispositivoFisicoFuncCad = function(directiveFn){$scope.cleardispositivoFisicoId = directiveFn;};
	$scope.setTextDispositivoFisicoFuncCad  = function(directiveFn){$scope.setdispositivoFisicoId   = directiveFn;};

//	// Autocomplete Dispositivo Fisico Manutenir	
//	$scope.setClearDispositivoFisicoFunc = function(directiveFn){$scope.clearfilterdispositivoFisicoId   = directiveFn;};
//	$scope.setTextDispositivoFisicoFunc  = function(directiveFn){$scope.setfilterdispositivoFisicoId   = directiveFn;};

	$scope.autocompleteDispositivoFisico = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterDispositivoFisico,
		aDynEntityParams : KDFilterParamsDispositivoFisico,
		aEntityDTOName   : KDEntity.kdNameDispositivoFisico,
		aAction 		 : KDLink.kdBuscarDispositivoFisico,
		aTitle           : "descricao",
		aDescription     : "identificador",
		aSearchfield     : "descricao"
	});
	
	
	$scope.processarEtiquetas = function() {			
		
		var selecionado = $scope.gridOptions.getSelectedElement();				
		
		if (!selecionado) {
			mostrarMensagem(KDMessage.kdResgistroNaoSelecionado, 'kdWarning');
			return false;
		}
		
		var lCoQueryObject = getCoQueryObject(KDEntity.kdName, selecionado);
		$scope.requisicao.post(KDLink.kdProcessarEtiquetas, lCoQueryObject, function(data){
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError"); 						
				return false;
			}else{
				mostrarMensagem(KDMessage.kdEtiquetasGeradasSucesso, "kdInformation"); 
				$scope.limpar(); 
			}				
		});
	}
	
	
	
	//***Segunda Grid ***///
	
	$scope.gridOptionsEtiquetaViagemEntrada = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsEtiquetaViagemEntrada,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdNameEtiquetaViagemEntrada
	});
	
	/*$scope.gridOptionsNotasFiscais = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsNotaFiscal,
		aGridApi : $scope.gridApi,
		aUnique : false, 
		aTitle : KDView.kdNameNotaFiscal
	});*/
		
	$scope.lFiltroEtiquetaViagemEntrada = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsEtiquetaViagemEntrada
	});

	$scope.lPainelEtiquetaViagemEntrada = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsEtiquetaViagemEntrada
	});
	
	$scope.lFormEtiquetaViagemEntrada= new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp : $http,
		 aId :      '#manutenirEtiquetaViagemEntrada',
		 aEntidade : "entidadeEtiquetaViagemEntrada", 
		 aKdName : KDEntity.kdNameEtiquetaViagemEntrada,
		 aPreCondicao : PreCondicaoJanelaEtiquetaViagemEntrada,
		 aTipo : KDTipoAcao.kdFormCadastro
	});
	
	
	/*$scope.gridOptionsNotasFiscais.marcarcheck = function(entity) {										
		var index = $scope.entidadeEtiquetaViagemEntrada.listaNotasIds.indexOf(entity.id);		
		if ( index > -1) {
			$scope.entidadeEtiquetaViagemEntrada.listaNotasIds.splice(index, 1);
		}else{
			$scope.entidadeEtiquetaViagemEntrada.listaNotasIds.push(entity.id);
		}
	}*/
	
	$scope.preparaEtiquetaViagemEntrada = function() {
		var viagemEtiqueta = $scope.gridOptions.getSelectedElement();
		if (!viagemEtiqueta) {
			mostrarMensagem(KDMessage.kdSelecioneUmRegistro, 'kdInformation');
			return false;
		}
		//$scope.gridOptionsNotasFiscais = [];
		$scope.listaNotasFiscais = [];
		KDFilterParamsNotaFiscal.transporteMovimentoId = viagemEtiqueta.tremMovimentoId;
		var coQueryDynamic = getCoQueryObjectDynamic(KDFilterParamsNotaFiscal, KDView.kdFilterNotaFiscal);
		//$scope.gridOptionsNotasFiscais.data=$scope.gridOptionsNotasFiscais;
		
		$scope.requisicao.post(KDLink.kdFiltrarNotaFiscal, coQueryDynamic, function(data) {							
			var entities = getEntities(data, KDEntity.kdNameNotaFiscal);	
			//$scope.gridOptionsNotasFiscais.data=entities;
			$scope.listaNotasFiscais = entities;
		});	
		
		$scope.entidadeEtiquetaViagemEntrada = {
				etiquetaViagemId : viagemEtiqueta.id, 
				viewtremMovimentoId : viagemEtiqueta.viewtremMovimentoId,
				listaNotasIds : []
		};
		
		return $scope.entidadeEtiquetaViagemEntrada;
	}
	
	
	$scope.processarEtiquetaViagemEntrada = function(){	
		
		$scope.entidadeEtiquetaViagemEntrada.listaNotasIds = [];
		var notaFiscalSelecionada = $scope.filterNotaFiscal;
		if(!notaFiscalSelecionada){
			mostrarMensagem(KDMessage.kdMsgSelecioneNotaFiscal, 'kdWarning');
			return false;
		}	
		$scope.entidadeEtiquetaViagemEntrada.listaNotasIds.push(notaFiscalSelecionada.id);
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameEtiquetaViagemEntrada, $scope.entidadeEtiquetaViagemEntrada);		
		$scope.requisicao.post(KDLink.kdProcessarEtiquetaViagemEntrada, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {
				$scope.lFormEtiquetaViagemEntrada.cancelar();
				$scope.lPainelEtiquetaViagemEntrada.ativar('carregarEtiquetaViagemEntrada');				
			}			
		});
	}
	
	var eaCarregarEtiquetasViagemEntrada = $.fn.elementoAcao({aCallback : function() {
		var viagemEtiqueta = $scope.gridOptions.getSelectedElement();
		if (!viagemEtiqueta) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdInformation');
			return false;
		}
		
		KDFilterParamsEtiquetaViagemEntrada.etiquetaViagemId = viagemEtiqueta.id;
		
		$scope.filtrarEtiquetaViagemEntrada();
		
	}});
	$scope.filtrarEtiquetaViagemEntrada = function(next) {				
		if(KDFilterParamsEtiquetaViagemEntrada.etiquetaViagemId){
			$scope.lFiltroEtiquetaViagemEntrada.filtrarEntidade(KDLink.kdBuscarEtiquetaViagemEntrada, KDFilterParamsEtiquetaViagemEntrada, KDView.kdFilterEtiquetaViagemEntrada, KDEntity.kdNameEtiquetaViagemEntrada, next)
			$scope.gridOptionsEtiquetaViagemEntrada.data = [];
		}
	}
	
	$scope.lPainelEtiquetaViagemEntrada.adicionarAcao('carregarEtiquetaViagemEntrada', eaCarregarEtiquetasViagemEntrada, '');
	
	
	
	
	
}]);