tospApp.controller('RegisterStatementReasonController', ['$scope','$http','$controller',  function($scope, $http, $controller) {


	// =============================================
	// Inicialização
	// =============================================
	
	$scope.requisicao.get($scope.KDLink.kdBuscarBooleans, function(data){
		$scope.booleans = getEnums(data);
	});
	
	$scope.requisicao.get($scope.KDLink.kdBuscarFroms, function(data){
		$scope.froms = getEnums(data);
	});

}]);