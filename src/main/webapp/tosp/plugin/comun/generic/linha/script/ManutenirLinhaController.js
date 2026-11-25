configureApp('/ManutenirLinha', '/tosp/tosp/plugin/comun/generic/linha/view/ManutenirLinha.jsp', 'ManutenirLinhaController', '');
tospApp.controller('ManutenirLinhaController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$scope.gridOptions.cbRowSelectionChanged = function(row, event){		
		/*console.log(row);
		console.log(event);	
		console.log($scope);*/
	}
	
	$scope.setClearFluxoGrupoFunc = function(directiveFn){ $scope.clearfilterfluxoGrupoId = directiveFn;};			    
	$scope.setTextFluxoGrupoFunc  = function(directiveFn){$scope.setfilterfluxoGrupoId = directiveFn;};
	$scope.setClearFluxoGrupoCad = function(directiveFn){ $scope.clearfluxoGrupoId = directiveFn;};			    
	$scope.setTextFluxoGrupoCad  = function(directiveFn){$scope.setfluxoGrupoId = directiveFn;};

	$scope.autocompleteFluxoGrupo = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterFluxoGrupo,
		aDynEntityParams : KDFilterParamsFluxoGrupo,
		aEntityDTOName : KDEntity.kdNameFluxoGrupo,
		aAction : KDLink.kdBuscarFluxoGrupo,
		aTitle: "nome",
		aDescription: "codigo",
		aSearchfield: "nome"
	});

} ]);