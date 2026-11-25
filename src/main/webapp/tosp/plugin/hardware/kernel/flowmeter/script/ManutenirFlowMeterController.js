configureApp('/ManutenirFlowMeter', '/tosp/tosp/plugin/hardware/kernel/flowmeter/view/ManutenirFlowMeter.jsp', 'ManutenirFlowMeterController', '');
tospApp.controller('ManutenirFlowMeterController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.devices = [];
	$scope.usuario = null;
	$scope.podeExcluir = false;
	
	$scope.lFiltroDevices = new $.fn.filtro({aScope : $scope, aHttp : $http, aEntidade : 'devices'});
	
	$scope.carregaPerfil = function(){
		$scope.requisicao.get(KDLink.kdBuscarUsuarioLogado, function(data){
			$scope.usuario = getEntities(data, KDEntity.kdNameUsuarioEmap)[0];												
			const perfis = $scope.usuario.perfisUsuario.split(",");			
			$scope.podeExcluir = perfis.includes('ADMINISTRADOR') || perfis.includes('CCO') || perfis.includes('COORDENADOR CCO') ||  perfis.includes('PLANEJADOR');
		});
	}
	
	$scope.carregaPerfil();

	$scope.filtrarPrincipal = function(){				
		$scope.lFiltro.filtrar();
	}

	$scope.limparTodasAsGrids = function(){		
		$scope.lFiltro.limparFiltro();
		zerarTotalizador();
	}	
	
	const carregarJanelasAtivas = (dto) => {
		$scope.janelas = [];
		if(!dto) {
			$scope.fluxos = $scope.janelas = null;
			return;
		}

		let flowmeter = $scope.gridOptions.getSelectedElement();
		console.log(flowmeter);
		
		KDFilterParamsOperacaoJanela.operacaoModalId = dto.id;
		KDFilterParamsOperacaoJanela.operadorModalId = $scope.usuario.clienteId;
		var coQuery = getCoQueryObjectDynamic(KDFilterParamsOperacaoJanela, KDView.kdFilterOperacaoJanela);
		$scope.requisicao.post(KDLink.kdBuscarOperacaoJanela, coQuery, function(data){
			$scope.janelas = getEntities(data, KDEntity.kdNameOperacaoJanela);
			$scope.janelas.forEach(dto => {
				  dto.view = `${dto.fila} ${dto.sequencia} ${dto.posicao} - ${dto.viewoperadorModalId.slice(0, 20)} - ${dto.viewgrupoMercadoriaId.slice(0, 30)} - ${dto.viewfluxoId}`;
			});					
		});
		//Não dá pra passar o ID ja que o fluxogrupo da operação modal é diferente do fluxogrupo ligados ao modal mecanoviário		
		carregarFluxos(dto.viewfluxoGrupoId);
	}
	
	const checkMercadoria = (id) => {
		var queryObjDynamic = getCoQueryObjectDynamic({id}, KDView.kdFilterMercadoria);
		$scope.requisicao.post(KDLink.kdBuscarMercadoria, queryObjDynamic, function(data){
			const mercadoria = getEntities(data, KDEntity.kdNameMercadoria)[0];
			//console.log(mercadoria);
			$scope.entidade.isGranelLiquido = mercadoria.carga == 2;
		});
	}
	
	const zerarTotalizador = (dto) => {
		$scope.lastUpdate =	$scope.totalViagem = null;
	}
	
	const carregarFluxos = (bercoNome) => {
		if(bercoNome)// BXXX => XXX
			KDFilterParamsFluxoCarga.nome = bercoNome.substr(1);
		$scope.requisicao.post(KDLink.kdBuscarFluxo, getCoQueryObjectDynamic(KDFilterParamsFluxoCarga, KDView.kdFilterFluxo), (data) => {
			$scope.fluxos = getEntities(data, KDEntity.kdNameFluxo);			
		});
	}
	
	$scope.setClearViagemFunc = function(directiveFn) {$scope.clearfilterviagemId = directiveFn;};
	$scope.setTextViagemFunc  = function(directiveFn) {$scope.setfilterviagemId = directiveFn;};
	
	$scope.autocompleteViagem = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterViagem,
		aDynEntityParams : KDFilterParamsViagem,
		aEntityDTOName   : KDEntity.kdNameViagem,
		aAction 		 : KDLink.kdBuscarViagem,
		aTitle           : "nomeTransporte",
		aDescription     : "nroMovimento",
		aSearchfield     : "nomeTransporte",
		aOnChange : zerarTotalizador
	});
	
	$scope.setClearOperacaoCad = function(directiveFn){ $scope.clearoperacaoModalId = directiveFn;};			    
	$scope.setTextOperacaoCad  = function(directiveFn){$scope.setoperacaoModalId = directiveFn;};
	
	$scope.autocompleteOperacaoModal = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterOperacaoModal,
		aDynEntityParams : KDFilterParamsOperacaoModal,
		aEntityDTOName : KDEntity.kdNameOperacaoModal,
		aAction : KDLink.kdBuscarOperacaoModal,
		aTitle: "nomeTransporte",
		aDescription: "view",
		aSearchfield: "nomeTransporte",
		aOnChange : carregarJanelasAtivas
	});
	
	$scope.setClearTerminalCad = function(directiveFn){ $scope.clearterminalId = directiveFn;};			    
	$scope.setTextTerminalCad  = function(directiveFn){$scope.setterminalId = directiveFn;};
	
	$scope.autocompleteTerminal = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterTerminal,
		aDynEntityParams : KDFilterParamsTerminal,
		aEntityDTOName : KDEntity.kdNameTerminal,
		aAction : KDLink.kdBuscarTerminal,
		aTitle: "nome",
		aDescription: "viewidOO",
		aSearchfield: "nome"
	});
	
	$scope.setClearGMFunc = function(directiveFn){ $scope.clearfiltergrupoMercadoriaId = directiveFn;};			    
	$scope.setTextGMFunc  = function(directiveFn){$scope.setfiltergrupoMercadoriaId = directiveFn;};
	
	$scope.autocompleteGM = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterGrupoMercadoria,
		aDynEntityParams : KDFilterParamsGrupoMercadoria,
		aEntityDTOName : KDEntity.kdNameGrupoMercadoria,
		aAction : KDLink.kdBuscarGrupoMercadoria,
		aTitle: "nroGrupo",
		aDescription : "viewtransporteMovimentoId",
		aSearchfield: "nroGrupo"
	});
	
	$scope.setClearLinhaCad = function(directiveFn){ $scope.clearlinhaId = directiveFn;};			    
	$scope.setTextLinhaCad  = function(directiveFn){$scope.setlinhaId = directiveFn;};
	
	$scope.autocompleteLinha = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterLinha,
		aDynEntityParams : KDFilterParamsLinha,
		aEntityDTOName : KDEntity.kdNameLinha,
		aAction : KDLink.kdBuscarLinha,
		aTitle: "nome",
		aDescription: "sigla",
		aSearchfield: "nome"
	});
	
	$scope.carregarDispositivos = function(fluxoid) {
		$('#cmbDispositivoFisico').html('');
		$scope.entidade.dispositivoFisicoId = null;
		if(!fluxoid) return;
		KDFilterParamsDevice.fluxoId = fluxoid;			
		$scope.lFiltroDevices.filtrarEntidade(KDLink.kdDevicesFiltrados, KDFilterParamsDevice, KDView.kdFilter, KDEntity.kdNameDevice, false);
	}
	
	$scope.$watch('devices', function(newVal) {
		$scope.entidade.dispositivoFisicoId = (newVal.length > 0) ?  newVal[0].id : null;
	});
	
	$scope.carregarDetalhesJanelas = () => {		
		$scope.entidade.viagemId              = null;
		$scope.entidade.operacaoJanelaId      = null;
		$scope.entidade.viewgrupoMercadoriaId = null;
		$scope.entidade.viewmercadoriaId      = null;
		$scope.entidade.viewtipoES            = null;
		$scope.entidade.isGranelLiquido       = null;
		let janela = $scope.entidade.janela;
		if(!janela) return;
		$scope.entidade.viagemId              = $scope.operacaoSelected.transporteMovimentoId;
		$scope.entidade.operacaoJanelaId      = janela.id;
		$scope.entidade.viewgrupoMercadoriaId = janela.viewgrupoMercadoriaId;
		$scope.entidade.viewmercadoriaId      = janela.viewmercadoriaId;
		$scope.entidade.viewtipoES            = janela.viewtipoES.replaceAll("ENTRADA", "DESEMBARQUE").replaceAll("SAÍDA", "EMBARQUE");
		checkMercadoria(janela.mercadoriaId);
	}
	
	$scope.prepareIncluir = function(){		
		$scope.fluxos = $scope.janelas = null;
		return {
			userId: $scope.usuario.id,
			empresaId: $scope.usuario.clienteId
		};		
	}

	$scope.prepareExcluir = function(){		
		let flow = $scope.gridOptions.getSelectedElement();
		if(flow){
			$scope.carregarDispositivos(flow.fluxoCargaId);
			flow.peso = parseInt(flow.peso).toLocaleString("pt-BR");
		}
		return flow;		
	}
	
	$scope.ok = function() {		
		if($scope.entidade.peso){
			$scope.entidade.peso = $scope.entidade.peso.replace(/\./g, '');			
		}
		let obs = $scope.entidade.observacao
		if ($scope.isDisabled && (!obs || obs.trim().length < 30)){
			mostrarMensagem("A justificativa deve ter pelo menos 30 caracteres.", 'kdError');
			return false;
		}	
		$scope.lForm.ok();
	}
	
	$scope.showTotalViagem = () => {
		zerarTotalizador();
		if (!$scope.filterviagemId){
			mostrarMensagem("O campo <b>viagem</b> deve estar preenchido", 'kdWarning');
			return false;
		}
		KDFilterParams.viagemId = $scope.filterviagemId;
		$scope.requisicao.post(KDLink.kdTotalViagem, getCoQueryObjectDynamic(KDFilterParams, KDView.kdFilter), (data) => {
			$scope.totalViagem = data;		
		});
		
		$scope.lastUpdate = new Date();	    
	}
	
	/*
	//else console.log("SO CARREGAMENTO"); dto.hasOwnProperty("sigla")
	$scope.gridOptions.cbRowSelectionChanged = function(row, event){		
		var flow = $scope.gridOptions.getSelectedElement();	
		$scope.carregarDispositivos(flow.fluxoCargaId);
		console.log(flow);			
	}*/
	
	/*$scope.prepareAlterarItem = () => {		
		var item = $scope.gridOptionsItemPlano.getSelectedElement();
		if(!item) return null;
		item.peso = item.peso.toString().replace(/\./g, '');
		item.peso = parseInt(item.peso).toLocaleString("pt-BR");	
		return item;					
	}
	
	$scope.okItemPlano = () => {		
		if($scope.isDisabled == false){
			let newPeso = $scope.entidadeItemPlano.peso;	
			$scope.entidadeItemPlano.peso = newPeso.replace(/\./g, '');		
		}
		$scope.lFormItemPlano.ok()
	}*/

}]);