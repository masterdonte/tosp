tospApp.controller('RegisterWorkStatementController', ['$scope','$http','$controller',  function($scope, $http, $controller) {


	// =============================================
	// INICIALIZACAO
	// =============================================
	
	$scope.KDFilterParamsStatementReasonCad = KDFilterParamsStatementReasonCad;
	
	// =============================================
	// AUTOCOMPLETE
	// =============================================
	
	// Statement Reason
	$scope.autocompleteStatementReasonCad = $.fn.autocomplete({
		aDynEntityName : $scope.KDView.kdFilterStatementReason,
		aDynEntityParams : $scope.KDFilterParamsStatementReasonCad,
		aEntityDTOName : $scope.KDEntity.kdNameStatementReason,
		aAction : $scope.KDLink.kdFiltrarStatementReason,
		aTitle: "name",
		aDescription: "constant",
		aSearchfield: "name"
	});

	$scope.setClearStatementReasonCad = function(directiveFunc) {
		$scope.clearstatementReasonId = directiveFunc;
	};	
	$scope.setTextStatementReasonCad = function(theSetFunc) {
		$scope.setstatementReasonId= theSetFunc;
	};

}]);