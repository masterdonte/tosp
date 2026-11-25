configureApp('/FluxoBalancaPan2', '/tosp/tosp/plugin/hardware/kernel/fluxobalanca/view/FluxoBalancaPan2.jsp', 'FluxoBalancaPan2Controller', '');
tospApp.controller('FluxoBalancaPan2Controller', [ '$scope', '$interval', '$http', '$controller', 'initView', function($scope, $interval, $http, $controller, initView) {
	
	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$.extend(this, $controller('BalancaPanComumController', {
		$scope    : $scope,
		initView  : initView,
		$http     : $http,
		$interval : $interval		
	}));
	
	$.extend(this, $controller('PesagemAvulsaController', {
		$scope    : $scope,
		initView  : initView,
		$http     : $http,
		$interval : $interval		
	}));
	
	$scope.iniciar(4000);	
}]);