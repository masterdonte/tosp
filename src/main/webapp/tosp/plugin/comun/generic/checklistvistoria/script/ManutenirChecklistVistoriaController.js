configureApp('/ManutenirChecklistVistoria', '/tosp/tosp/plugin/comun/generic/checklistvistoria/view/ManutenirChecklistVistoria.jsp', 'ManutenirChecklistVistoriaController', '');
tospApp.controller('ManutenirChecklistVistoriaController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));	

	$scope.filtrarPrincipal = function(){				
		$scope.limparGridsSecundarias();
		$scope.lFiltro.filtrar();
	}
	
	$scope.limparTodasAsGrids = function(){		
		$scope.lFiltro.limparFiltro(); 
		$scope.limparGridsSecundarias();
	}

	$scope.limparGridsSecundarias = function(){				
		$scope.gridOptionsItemChecklistVistoria.data = [];
	}
	
	$scope.gridOptions.cbRowSelectionChanged = function(row, event){		
		$scope.limparGridsSecundarias();		
	}
	
	$scope.setClearBloqueioMotivoFilter = function(directiveFn) {$scope.clearfilterbloqueioMotivoId = directiveFn;};
	$scope.setTextBloqueioMotivoFilter  = function(directiveFn) {$scope.setfilterbloqueioMotivoId = directiveFn;};	
	
	$scope.setClearBloqueioMotivo = function(directiveFn) {$scope.clearbloqueioMotivoId = directiveFn;};
	$scope.setTextBloqueioMotivo  = function(directiveFn) {$scope.setbloqueioMotivoId = directiveFn;};	
	
	$scope.autocompleteBloqueioMotivo = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterBloqueioMotivo,
		aDynEntityParams : KDFilterParamsBloqueioMotivo,
		aEntityDTOName : KDEntity.kdSimpleNameBloqueioMotivo,
		aAction : KDLink.kdListarBloqueioMotivo,
		aTitle: "nome",
		aDescription: "vieworigem",
		aSearchfield: "nome"
	});
	
	$scope.requisicao.get(KDLink.kdTipoVeiculo, function(data){$scope.listTipoVeiculo = getEnums(data);});
		
	$scope.entidadeItemChecklistVistoria = {};

	$scope.gridOptionsItemChecklistVistoria = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsItemChecklistVistoria,
		aGridApi : $scope.gridApi,
		aUnique : false, // com false, usa o id para diferenciar as linhas 
		aTitle : KDView.kdNameItemChecklistVistoria
	});

	$scope.lFiltroItemChecklistVistoria = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsItemChecklistVistoria
	});

	$scope.lPainelItemChecklistVistoria = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsItemChecklistVistoria
	});

	$scope.lFormItemChecklistVistoria = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp : $http,
		 aId : '#manutenirItemChecklistVistoria',
		 aEntidade : "entidadeItemChecklistVistoria",
		 aKdName : KDEntity.kdNameItemChecklistVistoria,
		 aPreCondicao : PreCondicaoItemChecklistVistoria,
		 aTipo : KDTipoAcao.kdFormCadastro
	});
	
	$scope.limparGridsSecundarias(); 
	

	$scope.preparaItemTarifaPortuaria = function() {
		var checklist = $scope.gridOptions.getSelectedElement();
		if (!checklist) {
			mostrarMensagem("Selecione o checklist", 'kdInformation');
			return false;
		}
		
		$scope.entidadeItemChecklistVistoria.checklistVistoriaId = checklist.id;
		return $scope.entidadeItemChecklistVistoria;
	}
	
	// faz o ligação dos botões do jsp com o rest definido no jsp manutenir
	$scope.lPainelItemChecklistVistoria.adicionarAcao('incluir', $scope.lFormItemChecklistVistoria, KDLink.kdIncluirItemChecklistVistoria);
	$scope.lPainelItemChecklistVistoria.adicionarAcao('excluir', $scope.lFormItemChecklistVistoria, KDLink.kdExcluirItemChecklistVistoria);
	$scope.lPainelItemChecklistVistoria.adicionarAcao('alterar', $scope.lFormItemChecklistVistoria, KDLink.kdAlterarItemChecklistVistoria);
		
	var eaCarregarItemChecklistVistoria = $.fn.elementoAcao({aCallback : function() {
		var checklist = $scope.gridOptions.getSelectedElement();
		
		if (!checklist) {
			mostrarMensagem("Selecione o checklist", 'kdInformation');
			return false;
		}
		
		KDFilterParamsItemChecklistVistoria.checklistVistoriaId = checklist.id;
		$scope.filtrarItemChecklistVistoria();
		
	}});

	$scope.lPainelItemChecklistVistoria.adicionarAcao('carregar', eaCarregarItemChecklistVistoria, '');

	$scope.filtrarItemChecklistVistoria = function(next) {				
		if(KDFilterParamsItemChecklistVistoria.checklistVistoriaId){
			$scope.lFiltroItemChecklistVistoria.filtrarEntidade(KDLink.kdFiltrarItemChecklistVistoria, KDFilterParamsItemChecklistVistoria, KDView.kdFilterItemChecklistVistoria, KDEntity.kdNameItemChecklistVistoria, next)
			$scope.gridOptionsItemChecklistVistoria.data = [];
		}
	}

} ]);