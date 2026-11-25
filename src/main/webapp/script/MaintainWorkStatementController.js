tospApp.controller('MaintainWorkStatementController', ['$scope','$http','$controller', function($scope, $http, $controller) {

	// ======================================================================================
	// Inicialização
	// ======================================================================================		


	$scope.KDLink = KDLink;
	$scope.KDEntity = KDEntity;
	$scope.KDMessage = KDMessage;
	$scope.KDView = KDView;	
	$scope.KDFilterParams = KDFilterParams;
	$scope.KDFilterParamsPlanning = KDFilterParamsPlanning;
	$scope.KDFilterParamsWorkStatement = KDFilterParamsWorkStatement;
	$scope.KDFilterParamsStatementReason = KDFilterParamsStatementReason;

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,		
		$http : $http
	}));

	$.extend(this, $controller('RegisterWorkStatementController', {
		$scope : $scope,		
		$http : $http
	}));

	$.extend(this, $controller('RegisterStatementReasonController', {
		$scope : $scope,		
		$http : $http
	}));

	$scope.requisicao.get($scope.KDLink.kdBuscarEstado, function(data) {
		$scope.states = getEnums(data);
	});

	$scope.entidadeMovingPlan = {};

	$scope.limpar = function() {
		$scope.gridOptions.data = [];
		$scope.gridOptionsWorkStatement.data = [];
		$scope.gridOptionsStatementReason.data = [];
	}

	$scope.gridOptions.cbRowSelectionChanged = function() {
		$scope.gridOptionsWorkStatement.data = [];
	}

	// ======================================================================================
	// AutoComplete
	// ======================================================================================

	// TipoMovimento filtro
	$scope.autocompletePlanning = $.fn.autocomplete({
		aDynEntityName : $scope.KDView.kdFilterPlanning,
		aDynEntityParams : $scope.KDFilterParamsPlanning,
		aEntityDTOName : $scope.KDEntity.kdNamePlanning,
		aAction : $scope.KDLink.kdFiltrarPlanning,
		aTitle: "code",
		aDescription: "state",
		aSearchfield: "code",
		aOnChange : function(dto) {
			if (dto) {
				var coQueryObjectDyn = getCoQueryObjectDynamic({"planningId" : dto.id, combo:1}, $scope.KDView.kdFilterMovingPlan);
				$scope.requisicao.post($scope.KDLink.kdFiltrarMovingPlan, coQueryObjectDyn, function(data){
					$scope.movingPlans = getEntities(data, $scope.KDEntity.kdNameMovingPlan);
				});
			} else {
				$scope.movingPlans = [];
			}
		}});

	$scope.setClearFilterPlanning = function(directiveFunc) {
		$scope.clearfilterplanningId = directiveFunc;
	};	

	// Register WorkQueueu  
	$scope.autocompleteUsuario = new $.fn.autocomplete({
		aDynEntityName : $scope.KDView.kdFilterUsuario,
		aDynEntityParams : $scope.KDFilterParamsUsuario,
		aEntityDTOName : $scope.KDEntity.kdNameUsuario,
		aAction : $scope.KDLink.kdFiltrarUsuario,
		aTitle: "name",
		aDescription : "name",
		aSearchfield: "name"
	});

	$scope.setClearUsuario = function(directiveFn) {
		$scope.clearusuarioId = directiveFn;
	};

	$scope.setTextUsuario = function(directiveFn) {
		$scope.setusuarioId = directiveFn;
	};

	// ======================================================================================
	// Processos / Ações / Botões do Grid
	// ======================================================================================

	var startFinishWorkQueue = function(action) {
		var selected = $scope.gridOptions.getSelectedElement();
		if(!selected) {
			mostrarMensagem($scope.KDMessage.kdSelecionarRegistro, KDTypeCoMessage["kdWarning"]);			
			return false;
		}

		var coQueryObject = getCoQueryObject($scope.KDEntity.kdName, selected);

		$scope.requisicao.post(action, coQueryObject, function(data) {
			$scope.gridOptions.alterar(getEntities(data, $scope.KDEntity.kdName));
		});
	}

	var eaStartWorkQueue = $.fn.elementoAcao({aCallback : function() {
		startFinishWorkQueue($scope.KDLink.kdStartWorkQueue);
	}});
	$scope.lPainel.adicionarAcao("iniciar", eaStartWorkQueue, "");

	var eaFinishWorkQueue = $.fn.elementoAcao({aCallback : function() {
		startFinishWorkQueue($scope.KDLink.kdFinishWorkQueue);
	}});
	$scope.lPainel.adicionarAcao("terminar", eaFinishWorkQueue, "");

	var eaAssociateMovingPlan = $.fn.elementoAcao({aCallback : function() {
		var selected = $scope.gridOptions.getSelectedElement();
		if(!selected) {
			mostrarMensagem($scope.KDMessage.kdSelecionarRegistro, KDTypeCoMessage["kdWarning"]);			
			return false;
		}
		var coQueryDynamic = getCoQueryObjectDynamic({workQueueId : selected.id}, $scope.KDView.kdFilterMovingPlanQueue);
		$scope.requisicao.post($scope.KDLink.kdFiltrarMovingPlanQueue, coQueryDynamic, function(data) {
			$scope.gridOptionsMovingPlanQueue.data = getEntities(data, $scope.KDEntity.kdNameMovingPlanQueue);
			$scope.clearplanningId();
			$scope.entidadeMovingPlanQueue = {};
			$scope.entidadeMovingPlanQueue.workQueueId = selected.id;

			$("." + $scope.windowId + " #manutenirCadastroAssociacao").modal('show');
		});

	}});
	$scope.lPainel.adicionarAcao("associar", eaAssociateMovingPlan, "");


	// ====================================================
	// WORK STATEMENT
	// ====================================================

	$scope.entidadeWorkStatement = {}

	$scope.gridOptionsWorkStatement =  new $.fn.cogrid( { 
		aScope : $scope, 
		aColumnDefs : KDColumnsDefsWorkStatement,
		aGridApi : $scope.gridApi, 
		aTitle : $scope.KDView.kdNameWorkStatement
	});

	$scope.gridOptionsWorkStatement.data = []; // limpa lixo entre telas

	$scope.lPainelWorkStatement = new $.fn.painel({
		aScope : $scope,
		aHttp: $http,
		aGrid : $scope.gridOptionsWorkStatement
	});

	// Sessão filtro
	$scope.lFiltroWorkStatement = new $.fn.filtro( { 
		aScope : $scope, 
		aHttp : $http,
		aGrid : $scope.gridOptionsWorkStatement,
		aDynEntityName : $scope.KDView.kdFilterWorkStatement,
		aDynEntityParams : $scope.KDFilterParamsWorkStatement,
		aEntityDTOName : $scope.KDEntity.kdNameWorkStatement,
		aAction : $scope.KDLink.kdFiltrarWorkStatement
	});

	$scope.entidadeWorkStatement = {};

	$scope.lFormWorkStatement = new $.fn.FormAcao( { 
		aScope : $scope, 
		aHttp : $http,
		aId : "." + $scope.windowId + " #manutenirCadastroWorkStatement",
		aEntidade : "entidadeWorkStatement",
		aKdName : $scope.KDEntity.kdNameWorkStatement,
		aPreCondicao : PreCondicaoJanelaWorkStatement,
		aTipo : KDTipoAcao.kdFormCadastro
	});

	$scope.lPainelWorkStatement.adicionarAcao("incluir", $scope.lFormWorkStatement, $scope.KDLink.kdIncluirWorkStatement);
	$scope.lPainelWorkStatement.adicionarAcao("alterar", $scope.lFormWorkStatement, $scope.KDLink.kdAlterarWorkStatement);
	$scope.lPainelWorkStatement.adicionarAcao("excluir", $scope.lFormWorkStatement, $scope.KDLink.kdExcluirWorkStatement);

	$scope.preparaEntidadeWorkStatement = function() {
		var selected = $scope.gridOptions.getSelectedElement();
		if(!selected) {
			mostrarMensagem($scope.KDMessage.kdSelecionarWorkQueue, KDTypeCoMessage["kdWarning"]);			
			return false;
		} 
		$scope.entidadeWorkStatement.workQueueId = selected.id;

		return $scope.entidadeWorkStatement;
	}

	var eaCarregarWorkStatement = $.fn.elementoAcao({aCallback : function(){

		var selected = $scope.gridOptions.getSelectedElement();
		if(!selected) {
			mostrarMensagem($scope.KDMessage.kdSelecionarWorkQueue, KDTypeCoMessage["kdWarning"]);			
			return false;
		} 
		$scope.KDFilterParamsWorkStatement.workQueueId = selected.id;
		$scope.lFiltroWorkStatement.filtrar();

	}});
	$scope.lPainelWorkStatement.adicionarAcao("carregarWorkStatement", eaCarregarWorkStatement, "");

	// ====================================================
	// STATEMENT REASON
	// ====================================================

	$scope.entidadeStatementReason = {}

	$scope.gridOptionsStatementReason =  new $.fn.cogrid( { 
		aScope : $scope, 
		aColumnDefs : KDColumnsDefsStatementReason,
		aGridApi : $scope.gridApi, 
		aTitle : $scope.KDView.kdNameStatementReason
	});
	$scope.gridOptionsStatementReason.data = []; // limpa lixo entre telas

	$scope.lPainelStatementReason = new $.fn.painel({
		aScope : $scope,
		aHttp: $http,
		aGrid : $scope.gridOptionsStatementReason
	});

	// Sessão filtro
	$scope.lFiltroStatementReason = new $.fn.filtro( { 
		aScope : $scope, 
		aHttp : $http,
		aGrid : $scope.gridOptionsStatementReason,
		aDynEntityName : $scope.KDView.kdFilterStatementReason,
		aDynEntityParams : $scope.KDFilterParamsStatementReason,
		aEntityDTOName : $scope.KDEntity.kdNameStatementReason,
		aAction : $scope.KDLink.kdFiltrarStatementReason
	});


	$scope.lFormStatementReason = new $.fn.FormAcao( { 
		aScope : $scope, 
		aHttp : $http,
		aId : "." + $scope.windowId + " #manutenirCadastroStatementReason",
		aEntidade : "entidadeStatementReason",
		aKdName : $scope.KDEntity.kdNameStatementReason,
		aPreCondicao : PreCondicaoJanelaStatementReason,
		aTipo : KDTipoAcao.kdFormCadastro
	});

	$scope.lPainelStatementReason.adicionarAcao("incluir", $scope.lFormStatementReason, $scope.KDLink.kdIncluirStatementReason);
	$scope.lPainelStatementReason.adicionarAcao("excluir", $scope.lFormStatementReason, $scope.KDLink.kdExcluirStatementReason);

	var eaCarregarStatementReason = $.fn.elementoAcao({aCallback : function(){
		$scope.lFiltroStatementReason.filtrar();

	}});
	$scope.lPainelStatementReason.adicionarAcao("carregarStatementReason", eaCarregarStatementReason, "");

	$scope.$watch('windowId', function(newVal) {
		if (newVal) {
			$scope.lForm.aId = '.' + newVal + ' #manutenirCadastro';
			$scope.lFormWorkStatement.aId = '.' + newVal + ' #manutenirCadastroWorkStatement';
			$scope.lFormStatementReason.aId = '.' + newVal + ' #manutenirCadastroStatementReason';
		}
	});

}]);