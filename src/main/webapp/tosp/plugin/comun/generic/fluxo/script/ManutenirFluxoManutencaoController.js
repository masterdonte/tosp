configureApp('/ManutenirFluxoManutencao', '/tosp/tosp/plugin/comun/generic/fluxo/view/ManutenirFluxoManutencao.jsp', 'ManutenirFluxoManutencaoController', '');


tospApp.controller('ManutenirFluxoManutencaoController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	// ======================================================================================
	// Inicialização
	// ======================================================================================

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	//Função para limpar todas as grids
	$scope.limparTodasAsGrids = function(){
		$scope.lFiltro.limparFiltro();
		$scope.gridOptionsFluxo.data = [];
	}
	
	
	$scope.setClearFluxoGrupo = function(directiveFn){
		$scope.clearfluxoGrupoId = directiveFn;
	};
			    
	$scope.setTextFluxoGrupo = function(directiveFn){
			$scope.setfluxoGrupoId = directiveFn;
	};
		 
	$scope.autocompleteFluxoGrupo = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterFluxoGrupo,
		aDynEntityParams : KDFilterParamsFluxoGrupo,
		aEntityDTOName : KDEntity.kdNameFluxoGrupo,
		aAction : KDLink.kdBuscarFluxoGrupo,
		aTitle: "nome",
		aDescription: "view",
		aSearchfield: "nome"
		
	});
	
	$scope.autocompleteFluxoGrupoFilter = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterFluxoGrupo,
		aDynEntityParams : KDFilterParamsFluxoGrupo,
		aEntityDTOName : KDEntity.kdNameFluxoGrupo,
		aAction : KDLink.kdBuscarFluxoGrupo,
		aTitle: "nome",
		aDescription: "view",
		aSearchfield: "nome"
		
	});	
	
	
	
} ]);