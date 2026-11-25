configureApp('/ManutenirProdutoDiversos', '/tosp/tosp/plugin/hardware/kernel/produtodiversos/view/ManutenirProdutoDiversos.jsp', 'ProdutoDiversosController', '');

tospApp.controller('ProdutoDiversosController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
}]);