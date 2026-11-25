configureApp('/ManutenirFluxoCargaGeral', '/tosp/tosp/plugin/hardware/kernel/fluxocargageral/view/ManutenirFluxoCargaGeral.jsp', 'ManutenirFluxoCargaGeralController', '');
tospApp.controller('ManutenirFluxoCargaGeralController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$scope.entidade = {};	
	$scope.tipoComposicaoList = {};	
		
	$scope.requisicao.get(KDLink.kdBuscarEstados, function(data) {$scope.estados = getEnums(data);});
	$scope.requisicao.get(KDLink.kdTurnos, function(data){$scope.turnos = getEnums(data);});
	
	$scope.limparFiltro = function() {		
		$scope.lFiltro.limparFiltro();	
		$scope.gridOptionsNotaFluxoCarga.data = [];
	}
	
	$scope.getTipoComposicao = function() {
		var list = getCoQueryObjectDynamic(KDFilterParamsTipoComposicao, KDView.kdFilterTipoComposicao);
		$scope.requisicao.post(KDLink.kdFiltrarTipo, list, function(data) {
			$scope.tipoComposicaoList = getEntities(data, KDEntity.kdNameTipoComposicao);
		});
	}	
	$scope.getTipoComposicao();
	
	$scope.acCleardispositivoId = function(directiveFunc) {$scope.cleardispositivoId = directiveFunc;}	 
	$scope.acSetdispositivoId   = function(directiveFunc) {$scope.setdispositivoId= directiveFunc;}
		
	$scope.autocompleteDispositivo = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterDispositivo,   
		aDynEntityParams : KDFilterParamsDispositivo,  
		aEntityDTOName : KDEntity.kdNameDispositivo, 
		aAction : KDLink.kdFiltrarDispositivo,
		aTitle: "descricao",
        aDescription : "codigo",
        aSearchfield: "descricao"
	});
	
	$scope.setClearTransporteMovimentoId = function(theClearFunc) {$scope.cleartransporteMovimentoId = theClearFunc;}	
	$scope.setTextTransporteMovimentoId = function(directiveFn) {$scope.settransporteMovimentoId = directiveFn;}	
	$scope.setClearFilterTransporteMovimentoId = function(theClearFunc) {$scope.clearfiltertransporteMovimentoId = theClearFunc;}	
	$scope.setTextFilterTransporteMovimentoId = function(directiveFn) {$scope.setfiltertransporteMovimentoId = directiveFn;}
	
	$scope.autocompleteTransporteMovimento = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterTransporteMovimento,
		aDynEntityParams : KDFilterParamsTransporteMovimento,
		aEntityDTOName : KDEntity.kdNameTransporteMovimento,
		aAction : KDLink.kdFiltrarTransporteMovimento,
		aTitle: "nomeTransporte",
		aDescription: "nroMovimento",
		aSearchfield: "nomeTransporte",
		aOnChange : function(dto) {			
			if(dto)
				$scope.entidade.viewtransporteMovimentoId = dto.nomeTransporte; 
			else
				$scope.entidade.viewtransporteMovimentoId = "";
		}
	});	
	
	$scope.setClearCarrierId = function(theClearFunc) {$scope.clearcarrierId = theClearFunc;}	
	$scope.setTextCarrierId = function(directiveFn) {$scope.setcarrierId = directiveFn;}	
	
	$scope.autocompleteCarrier = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterCarrier,
		aDynEntityParams : KDFilterParamsCarrier,
		aEntityDTOName : KDEntity.kdNameCarrier,
		aAction : KDLink.kdFiltrarCarrier,
		aTitle: "nome",
		aDescription: "viewidOO",
		aSearchfield: "nome",
		aOnChange : function(dto) { }
	});
	
	var eaTerminar = new $.fn.elementoAcao({ aCallback : function() {
			
		var linha = $scope.gridOptions.getSelectedElement();
		if (linha == undefined || linha == null) {
	        mostrarMensagem(KDMessage.kdSelecioneComposicao);
	        return false;
	    }
	    
		var coQueryObject = getCoQueryObject(KDEntity.kdNameComposicao, {id:linha.composicaoId});
		$scope.requisicao.post(KDLink.kdTerminar, coQueryObject, function(data) {						
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError"); 						
				return false;
			}else{				
				$scope.gridOptions.removeSelectedElements();				
				var temp = getEntities(data, KDEntity.kdNameComposicao)[0];				
				linha.termino = temp.termino;
				$scope.gridOptions.incluir(linha);				
				mostrarMensagem(KDMessage.kdComposicaoEncerrada);				
			}
		});
	
	}});
	
	$scope.lPainel.adicionarAcao('terminar', eaTerminar, null);
	
	$scope.getEntidadeIncluir = function() {
		$scope.entidade = {	modal : KDPortuario	};
	    return $scope.entidade;
	}
	
	$scope.entidadeNotaFluxoCarga = {};
	
	$scope.gridOptionsNotaFluxoCarga = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsNotaFluxoCarga,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdNameNotaFluxoCarga
	});
				
	$scope.lFiltroNotaFluxoCarga = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsNotaFluxoCarga
	});

	$scope.lPainelNotaFluxoCarga = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsNotaFluxoCarga
	});

	$scope.lFormNotaFluxoCarga = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp : $http,
		 aId :      '#manutenirNotaFluxoCarga',
		 aEntidade : "entidadeNotaFluxoCarga", 
		 aKdName : KDEntity.kdNameNotaFluxoCarga,
		 aPreCondicao : PreCondicaoJanelaNotaFluxoCarga,
		 aTipo : KDTipoAcao.kdFormCadastro
	});
	
	$scope.gridOptionsNotaFluxoCarga.data = [];
	
	$scope.atualizarDadosOperacaoJanela = function(operacaoJanelaDto) {						
		$scope.entidadeNotaFluxoCarga.operacaoJanelaId = operacaoJanelaDto.id;
		$scope.entidadeNotaFluxoCarga.fluxoId = operacaoJanelaDto.fluxoId;
		$scope.entidadeNotaFluxoCarga.fila = operacaoJanelaDto.fila;
	}
	
	$scope.atualizarDadosTransporte = function(composicaoTransporteDto) {						
		$scope.entidadeNotaFluxoCarga.transporteId = composicaoTransporteDto.transporteId;
		$scope.entidadeNotaFluxoCarga.viewtransporteId = composicaoTransporteDto.viewtransporteId;	
	}

	$scope.preparaNotaFluxoCarga = function() {
		var fluxoCarga = $scope.gridOptions.getSelectedElement();
		if (!fluxoCarga) {
			mostrarMensagem(KDMessage.kdSelecioneUmRegistro, 'kdInformation');
			return false;
		}
		
		KDFilterParamsNotaFiscal.transporteMovimentoId = fluxoCarga.transporteMovimentoId;
		KDFilterParamsNotaFiscal.fluxoCargaGeralId = fluxoCarga.id;
		
		$scope.totalNotas = 0;
		$scope.vetorTotais = [];			
		$scope.composicaoTransporteDto = {};
		$scope.operacaoJanelaDto = {};				
		
		$scope.entidadeNotaFluxoCarga = {
			fluxoCargaGeralId : fluxoCarga.id,	
			composicaoId : fluxoCarga.composicaoId,
			viewtransporteMovimentoId:fluxoCarga.viewtransporteMovimentoId,			
			listaNotasIds:[]
		};

		$scope.buscarOperacoesJanela(fluxoCarga.transporteMovimentoId);
		$scope.buscarTransportesComposicao(fluxoCarga.composicaoId);
		$scope.filtrarNotasNaoProcessadas(false);
		return $scope.entidadeNotaFluxoCarga;
	}
	
	var eaCarregarNotaFluxoCarga = $.fn.elementoAcao({aCallback : function() {
		var fluxo = $scope.gridOptions.getSelectedElement();
		if (!fluxo) {
			mostrarMensagem(KDMessage.kdSelecioneUmRegistro, 'kdInformation');
			return false;
		}
		
		KDFilterParamsNotaFluxoCarga.fluxoCargaGeralId = fluxo.id;
		$scope.filtrarNotaFluxoCarga();		
	}});

	$scope.lPainelNotaFluxoCarga.adicionarAcao('incluir', $scope.lFormNotaFluxoCarga, KDLink.kdIncluirNotaFluxoCarga);
	$scope.lPainelNotaFluxoCarga.adicionarAcao('carregar', eaCarregarNotaFluxoCarga, '');

	$scope.filtrarNotaFluxoCarga = function(next) {				
		if(KDFilterParamsNotaFluxoCarga.fluxoCargaGeralId){
			$scope.lFiltroNotaFluxoCarga.filtrarEntidade(KDLink.kdFiltrarNotaFluxoCarga, KDFilterParamsNotaFluxoCarga, KDView.kdFilterNotaFluxoCarga, KDEntity.kdNameNotaFluxoCarga, next)
			$scope.gridOptionsNotaFluxoCarga.data = [];
		}
	}
	
	$scope.buscarOperacoesJanela = function(transporteMovimentoId){
		KDFilterParamsOperacaoJanela.transporteMovimentoId = transporteMovimentoId;
		var queryObjectDynamic = getCoQueryObjectDynamic(KDFilterParamsOperacaoJanela, KDView.kdFilterOperacaoJanela);
		$scope.requisicao.post(KDLink.kdFiltrarOperacaoJanela, queryObjectDynamic, function(data){
			$scope.operacaoJanelaList = getEntities(data, KDEntity.kdNameOperacaoJanela);			
		});	
	}
	
	$scope.buscarTransportesComposicao = function(composicaoId){
		KDFilterParamsComposicaoTransporte.composicaoId = composicaoId;
		var queryObjectDynamic = getCoQueryObjectDynamic(KDFilterParamsComposicaoTransporte, KDView.kdFilterComposicaoTransporte);
		$scope.requisicao.post(KDLink.kdFiltrarComposicaoTransporte, queryObjectDynamic, function(data){
			$scope.veiculos = getEntities(data, KDEntity.kdNameComposicaoTransporte);			
		});	
	}
	
	$scope.processarNotas = function(){	
		var coQueryObject = getCoQueryObject(KDEntity.kdNameNotaFluxoCarga, $scope.entidadeNotaFluxoCarga);		
		$scope.requisicao.post(KDLink.kdProcessarNotasCargaFluxo, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {
				$scope.lFormNotaFluxoCarga.cancelar();
				$scope.lPainelNotaFluxoCarga.ativar('carregar');				
			}			
		});
	}
	
	$scope.gridOptionsNotaFiscal = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsNotaFiscal,
		aGridApi : $scope.gridApi,
		aUnique : false, 
		aTitle : KDView.kdNameNotaFiscal
	});
			
	$scope.lFiltroNotaFiscal = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsNotaFiscal
	});	

	$scope.filtrarNotasNaoProcessadas = function(next) {				
		if(KDFilterParamsNotaFiscal.transporteMovimentoId){
			$scope.lFiltroNotaFiscal.filtrarEntidade(KDLink.kdFiltrarNotasNaoProcessadas, KDFilterParamsNotaFiscal, KDView.kdFilterNotaFiscal, KDEntity.kdNameNotaFiscal, next);
			$scope.gridOptionsNotaFiscal.data = [];
		}
	}
	
	$scope.gridOptionsNotaFiscal.marcarcheck = function(entity) {
		var buttonid = "#" + entity.id;		
		$(buttonid).removeClass();
		$(buttonid).find("i").removeClass();
		
		var index = $scope.entidadeNotaFluxoCarga.listaNotasIds.indexOf(entity.id);		
		if ( index > -1) { 
			$scope.entidadeNotaFluxoCarga.listaNotasIds.splice(index, 1);
			$scope.vetorTotais.splice(index, 1);
			$(buttonid).addClass("btn btn-danger show-true" );				
			$(buttonid).find("i").addClass("fa fa-toggle-off fa-lg");
		}else{
			$scope.entidadeNotaFluxoCarga.listaNotasIds.push(entity.id);
			$scope.vetorTotais.push(entity.pbm);
			$(buttonid).addClass("btn btn-success show-true" );				
			$(buttonid).find("i").addClass("fa fa-toggle-on fa-lg");
		}

		var sum = 0;
		$scope.vetorTotais.forEach(function(item){
			sum += item;
		});
		
		$scope.totalNotas = sum.toLocaleString("pt-BR", {minimumFractionDigits: 2, maximumFractionDigits: 2});		
	}
	
	$scope.gridOptionsNotaFiscal.loadclass = function(entity, isButton){
		if(!$scope.entidadeNotaFluxoCarga.listaNotasIds || !entity) return;
		var index = $scope.entidadeNotaFluxoCarga.listaNotasIds.indexOf(entity.id);		
		if(isButton){
			if(index > -1) {// se ta na lista mostra verde
				return "btn btn-success show-true"							
			}else{
				return "btn btn-danger show-true";	
			}
		}else{
			if( index > -1) {		
				return "fa fa-toggle-on fa-lg";
			}else{
				return "fa fa-toggle-off fa-lg";
			}
		}
	}
}]);