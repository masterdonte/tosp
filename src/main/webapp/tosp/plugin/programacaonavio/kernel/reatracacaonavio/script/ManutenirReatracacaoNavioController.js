configureApp('/ManutenirReatracacaoNavio', '/tosp/tosp/plugin/programacaonavio/kernel/reatracacaonavio/view/ManutenirReatracacaoNavio.jsp', 'ManutenirReatracacaoNavioController', '');
tospApp.controller('ManutenirReatracacaoNavioController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.filtrarPrincipal = function(){				
		$scope.lFiltro.filtrar();
		$scope.gridOptionsReaberturaJanela.data = [];
	}

	$scope.limparTodasAsGrids = function(){		
		$scope.lFiltro.limparFiltro(); 
		$scope.gridOptionsReaberturaJanela.data = [];
	}
	
	$scope.gridOptions.cbRowSelectionChanged = function(row, event){		
		const selected = $scope.gridOptions.getSelectedElement();
		KDFilterParamsReaberturaJanela.reatracacaoNavioId = selected.id;
		$scope.gridOptionsReaberturaJanela.data = [];
		mostrarJanelasDisponiveis(selected.operacaoId);	
	}
	
	const mostrarJanelasDisponiveis = function(operacaoId){//const filterParams = { "operacaoModalId": operacaoId};
		KDFilterParamsOperacaoJanela.operacaoModalId = operacaoId;
		var coQuery = getCoQueryObjectDynamic(KDFilterParamsOperacaoJanela, KDView.kdFilterOperacaoJanela);
		$scope.requisicao.post(KDLink.kdBuscarOperacaoJanela, coQuery, function(data){
			$scope.janelas = getEntities(data, KDEntity.kdNameOperacaoJanela);							
		});		
	}
	
	$scope.requisicao.get(KDLink.kdBuscarSituacoes, function(data){$scope.situacoes = getEnums(data);});
	
	$scope.setClearOperacaoCad = function(directiveFn){ $scope.clearoperacaoId = directiveFn;};			    
	$scope.setTextOperacaoCad  = function(directiveFn){$scope.setoperacaoId = directiveFn;};
	
	$scope.autocompleteOperacaoModal = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterOperacaoModal,
		aDynEntityParams : KDFilterParamsOperacaoModal,
		aEntityDTOName : KDEntity.kdNameOperacaoModal,
		aAction : KDLink.kdBuscarOperacaoModal,
		aTitle: "nomeTransporte",
		aDescription: "view",
		aSearchfield: "nomeTransporte",
	});	
	
	$scope.setClearViagemFunc = function(directiveFn) {$scope.clearfilterviagemId = directiveFn;};
	$scope.setTextViagemFunc  = function(directiveFn) {$scope.setfilterviagemId = directiveFn;};	

	$scope.autocompleteNavioMovimento = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterNavioMovimento,
		aDynEntityParams : KDFilterParamsNavioMovimento,
		aEntityDTOName   : KDEntity.kdNameNavioMovimento,
		aAction 		 : KDLink.kdBuscarNavioMovimento,
		aTitle           : "nomeTransporte",
		aDescription     : "nroMovimento",
		aSearchfield     : "nomeTransporte"
	});
	
	$scope.fecharReatracacao = function() {
		var selected = $scope.gridOptions.getSelectedElement();
		if (!selected) {
			mostrarMensagem(KDMessage.kdSelecionarRegistro, "kdInformation");
			return;
		}

		if (selected.situacao == $scope.situacoes[1].key) {//CONCLUIDO
			mostrarMensagem(KDMessage.kdInstrucaoJaRealizada, "kdWarning");
			return;
		}

		var question = KDMessage.kdQuestionConcluirReatracacao + " <b>" +selected.viewnavio + "</b>?" 
		$scope.lConfirmBox.open(KDMessage.kdConfirmacao.toUpperCase(), question, function() {		
			var list = getCoQueryObject(KDEntity.kdName, selected);		
			$scope.requisicao.post(KDLink.kdAlterar, list, function(data) {
				$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));
				mostrarMensagem(KDMessage.kdOperacaoProcessadaComSucesso, "kdInformation");
				$scope.filtrarReaberturaJanela();
			});
		});		
	}
	
	//========================================================
	//INICIO DA SEGUNDA GRID -- unnecessary $scope.entidadeReaberturaJanela = {};
	//========================================================
		
	$scope.gridOptionsReaberturaJanela = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsReaberturaJanela,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdNameReaberturaJanela
	});
	
	$scope.lFiltroReaberturaJanela = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsReaberturaJanela // grid que esse filtro vai preecher ao fazer a consulta
	});
	
	$scope.lPainelReaberturaJanela = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsReaberturaJanela // grid que vai representar as ações
	});
	
	$scope.gridOptionsReaberturaJanela.data = [];
	
	$scope.filtrarReaberturaJanela = function(next) {
		if(KDFilterParamsReaberturaJanela.reatracacaoNavioId){
			$scope.lFiltroReaberturaJanela.filtrarEntidade(KDLink.kdFiltrarReabertura, KDFilterParamsReaberturaJanela, KDView.kdFilterReaberturaJanela, KDEntity.kdNameReaberturaJanela, next);
			$scope.gridOptionsReaberturaJanela.data = [];
		}
	}

	var eaCarregarReaberturaJanela = $.fn.elementoAcao({aCallback : function() {
		const selected = $scope.gridOptions.getSelectedElement();
		
		if (!selected) {
			mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdInformation');
			return false;
		}
		KDFilterParamsReaberturaJanela.reatracacaoNavioId = selected.id;				
		$scope.filtrarReaberturaJanela();
	}});		   
	
	var eaIncluirReaberturaJanela = $.fn.elementoAcao({ aCallback: function() {
		const selected = $scope.gridOptions.getSelectedElement();
		
		if (!selected) {
			mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdInformation');
			return false;
		}
		
		if (selected.situacao == $scope.situacoes[1].key) {
			mostrarMensagem(KDMessage.kdRegistroConcluido, "kdWarning");
			return;
		}
		
		const selectedJanela = $scope.selectedJanela;
		if(!selectedJanela){
			mostrarMensagem(KDMessage.kdSelecionarJanela, 'kdWarning');
			return false;
		}
	
		const reabertura = { reatracacaoNavioId : selected.id, operacaoJanelaId : selectedJanela.id };
		const coQueryObject = getCoQueryObject(KDEntity.kdNameReaberturaJanela, reabertura);
		
		$scope.requisicao.post(KDLink.kdIncluirReabertura, coQueryObject, function(data) {
			$scope.gridOptionsReaberturaJanela.incluir(getEntities(data, KDEntity.kdNameReaberturaJanela));
			mostrarJanelasDisponiveis(selected.operacaoId);
		});
	}});
	
	$scope.lPainelReaberturaJanela.adicionarAcao('incluir', eaIncluirReaberturaJanela, '');
	$scope.lPainelReaberturaJanela.adicionarAcao('carregar', eaCarregarReaberturaJanela, '');
	
}]);