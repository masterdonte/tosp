configureApp('/ManutenirMigracaoJanela', '/tosp/tosp/plugin/migracaojanela/kernel/view/ManutenirMigracaoJanela.jsp', 'ManutenirMigracaoJanelaController', '');
tospApp.controller('ManutenirMigracaoJanelaController', ['$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.usuario = null;
	
	$scope.carregaPerfil = function(){
		$scope.requisicao.get(KDLink.kdBuscarPerfisUsuarioLogado, function(data){
			var entities = getEntities(data, KDEntity.kdNameUsuarioEmap);
			if(entities.length == 0) return ;							
			$scope.usuario = entities[0];				
			$scope.usuario.interno = true;
			$scope.usuario.perfilOperador = false;
			const perfis = $scope.usuario.perfisCliente;			
			if(perfis && perfis.includes('OPERADORMODAL')){					
				$scope.usuario.interno = false;							
				KDFilterParamsOperacaoJanelaOrigem.operadorModalId  = $scope.usuario.clienteId;
				KDFilterParamsOperacaoJanelaDestino.operadorModalId = $scope.usuario.clienteId;
				console.log('IDOPER :' + KDFilterParamsOperacaoJanelaOrigem.operadorModalId);
			}							
		});
	}
	
	$scope.carregaPerfil();
	
	$scope.veiculos = [];
	$scope.operacaoJanelaOrigemList = [];
	$scope.operacaoJanelaDestinoList = [];
	
	$scope.limparTodasAsGrids = function(){
		$scope.lFiltro.limparFiltro();
		$scope.veiculos = [];
		$scope.gridOptionsMigracaoJanelaTransporte.data = [];
	}
	
	$scope.filtrarPrincipal = function(){
		$scope.gridOptionsMigracaoJanelaTransporte.data = [];
		$scope.veiculos = [];
		$scope.lFiltro.filtrar();		
	}

	$scope.gridOptions.cbRowSelectionChanged = function(row, event){
		var migracao = $scope.gridOptions.getSelectedElement();
		$scope.gridOptionsMigracaoJanelaTransporte.data = [];
				
		KDFilterParamsMigracaoJanelaTransporte.migracaoJanelaId = migracao.id;
		KDFilterParamsMigracaoJanelaTransporte.janelaDestinoId  = migracao.operacaoJanelaDestinoId;
		$scope.popularTransporte(migracao.operacaoJanelaOrigemId);				
	}
	
	$scope.popularTransporte = function(janelaId){
		KDFilterParams.operacaoJanelaId = janelaId;
		var coQuery = getCoQueryObjectDynamic(KDFilterParams, KDView.kdFilter);
		$scope.requisicao.post(KDLink.kdBuscarVeiculosOJO, coQuery, function(data){
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {
				$scope.veiculos = getEntities(data, KDEntity.kdNameTransporteBuffer);			
			}						
		});		
	}

	$scope.setClearViagemFunc = function(directiveFn) {$scope.clearfilterviagemId = directiveFn;};
	$scope.setTextViagemFunc  = function(directiveFn) {$scope.setfilterviagemId = directiveFn;};	
	$scope.setClearViagemFuncCad = function(directiveFn) {$scope.clearviagemId = directiveFn;};
	$scope.setTextViagemFuncCad  = function(directiveFn) {$scope.setviagemId = directiveFn;};	

	$scope.autocompleteViagem = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterViagem,
		aDynEntityParams : KDFilterParamsViagem,
		aEntityDTOName   : KDEntity.kdNameViagem,
		aAction 		 : KDLink.kdBuscarViagem,
		aTitle           : "nomeTransporte",
		aDescription     : "nroMovimento",
		aSearchfield     : "nomeTransporte"
	});
	
	$scope.autocompleteViagemCad = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterViagem,
		aDynEntityParams : KDFilterParams,
		aEntityDTOName   : KDEntity.kdNameViagem,
		aAction 		 : KDLink.kdBuscarViagem,
		aTitle           : "nomeTransporte",
		aDescription     : "nroMovimento",
		aSearchfield     : "nomeTransporte",
		aOnChange : function(dto) {			
			if(dto)	$scope.buscarOperacoesJanelas(dto.id);
		}
	});
	
	$scope.buscarOperacoesJanelas = function(transporteMovimentoId){
		KDFilterParamsOperacaoJanelaOrigem.transporteMovimentoId = transporteMovimentoId;
		var queryObjectDynamic = getCoQueryObjectDynamic(KDFilterParamsOperacaoJanelaOrigem, KDView.kdFilterOperacaoJanela);
		$scope.requisicao.post(KDLink.kdBuscarOperacaoJanela, queryObjectDynamic, function(data){
			$scope.operacaoJanelaOrigemList = getEntities(data, KDEntity.kdNameOperacaoJanela);
			
			$scope.operacaoJanelaOrigemList.forEach(item => {
				item['newView'] = "F: " + item.fila + " S: " + item.sequencia + " P: " + item.posicao + " - " + item.viewfluxoId; 				
			});
			
			if($scope.operacaoJanelaOrigemList == []){
				mostrarMensagem("Janela operacao origem nao encontrada", "kdWarning");
			}
		});
		
		KDFilterParamsOperacaoJanelaDestino.transporteMovimentoId = transporteMovimentoId;
		var queryObjectDynamic2 = getCoQueryObjectDynamic(KDFilterParamsOperacaoJanelaDestino, KDView.kdFilterOperacaoJanela);
		
		$scope.requisicao.post(KDLink.kdBuscarOperacaoJanela, queryObjectDynamic2, function(data){
			$scope.operacaoJanelaDestinoList = getEntities(data, KDEntity.kdNameOperacaoJanela);
			
			$scope.operacaoJanelaDestinoList.forEach(item => {
				item['newView'] = "F: " + item.fila + " S: " + item.sequencia + " P: " + item.posicao + " - " + item.viewfluxoId; 				
			});
			
			if($scope.operacaoJanelaDestinoList == []){
				mostrarMensagem("Janela operacao destino nao encontrada", "kdWarning");
			}
		});
	}

	$scope.carregarGM = function(selectedJanela, origem){
		var jsonJanela = JSON.parse(selectedJanela);					
		if(origem==1){//Caso for Operação Janela Origem	
			$scope.entidade.viewGrupoMercadoriaOrigemId = jsonJanela.viewgrupoMercadoriaId;
			$scope.entidade.operacaoJanelaOrigemId = jsonJanela.id;
		}else{//Caso seja Operação janela destino			
			$scope.entidade.viewGrupoMercadoriaDestinoId = jsonJanela.viewgrupoMercadoriaId;
			$scope.entidade.operacaoJanelaDestinoId = jsonJanela.id;
		}
		return;
	}
	
	//========================================================
	//INICIO DA SEGUNDA GRID
	//========================================================
	
	$scope.entidadeMigracaoJanelaTransporte = {};	
	
	$scope.gridOptionsMigracaoJanelaTransporte = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsMigracaoJanelaTransporte,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdNameMigracaoJanelaTransporte,
		aCbRowSelectionChanged:function(e){console.log(e);}
	});
	
	$scope.lFiltroMigracaoJanelaTransporte = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsMigracaoJanelaTransporte // grid que esse filtro vai preecher ao fazer a consulta
	});
	
	$scope.lPainelMigracaoJanelaTransporte = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsMigracaoJanelaTransporte // grid que vai representar as ações
	});
	
	$scope.gridOptionsMigracaoJanelaTransporte.data = [];

	var eaCarregarMigracaoJanelaTransporte = $.fn.elementoAcao({aCallback : function() {
		var migracaoJanela = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid

		if (!migracaoJanela) {
			mostrarMensagem(KDMessage.kdSelecioneMigracaoJanela, 'kdInformation');
			return false;
		}
		
		KDFilterParamsMigracaoJanelaTransporte.migracaoJanelaId = migracaoJanela.id;
		$scope.filtrarMigracaoJanelaTransporte();
	}});
	
	$scope.lPainelMigracaoJanelaTransporte.adicionarAcao('carregar', eaCarregarMigracaoJanelaTransporte, '');
	
	$scope.filtrarMigracaoJanelaTransporte = function(next) {		
		if(KDFilterParamsMigracaoJanelaTransporte.migracaoJanelaId){
			$scope.lFiltroMigracaoJanelaTransporte.filtrarEntidade(KDLink.kdListarVeiculosOJD, KDFilterParamsMigracaoJanelaTransporte, 
					KDView.kdFilterMigracaoJanelaTransporte, KDEntity.kdNameMigracaoJanelaTransporte, next);
			$scope.gridOptionsMigracaoJanelaTransporte.data = [];
		}
	}
		   
	$scope.incluirMigracaoJanelaTransporte = function(){
		var transporteBuffer = $scope.filtertransporteBuffer;
		if(!transporteBuffer){
			mostrarMensagem(KDMessage.kdMsgSelecioneRegistroTransporte, 'kdWarning');
			return false;
		}		
		var migracaoTransp = {
			transporteBufferId : 	transporteBuffer.id,
			transporteMovimentoId : transporteBuffer.transporteMovimentoId,
		    transporteId : 		    transporteBuffer.transporteId,
		    migracaoJanelaId : 	    KDFilterParamsMigracaoJanelaTransporte.migracaoJanelaId,		    
		    janelaDestinoId : 		KDFilterParamsMigracaoJanelaTransporte.janelaDestinoId
		};
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameMigracaoJanelaTransporte, migracaoTransp);
		$scope.requisicao.post(KDLink.kdIncluirVeiculoOJD, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {				
				mostrarMensagem(data, "kdError");
			}else{
				$scope.gridOptionsMigracaoJanelaTransporte.incluir(getEntities(data, KDEntity.kdNameMigracaoJanelaTransporte));
			}
		});
	}


}]);


