configureApp('/ManutenirPiclub', '/tosp/tosp/plugin/comun/generic/piclub/view/ManutenirPiclub.jsp', 'ManutenirPiclubController', '');



tospApp.controller('ManutenirPiclubController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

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
		$scope.gridOptionsPIClub.data = [];
	}
	
	
	
	
	
} ]);