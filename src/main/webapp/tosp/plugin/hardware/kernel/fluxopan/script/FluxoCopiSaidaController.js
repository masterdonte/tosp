configureApp('/FluxoCopiSaida', '/tosp/tosp/plugin/hardware/kernel/fluxopan/view/FluxoCopiSaida.jsp', 'FluxoCopiSaidaController', '');
tospApp.controller('FluxoCopiSaidaController', [ '$scope', '$interval', '$http', '$controller', 'initView', function($scope, $interval, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$.extend(this, $controller('PanComumController', {
		$scope    : $scope,
		initView  : initView,
		$http     : $http,
		$interval : $interval		
	}));
		
	$scope.iniciar(8000);
}]);