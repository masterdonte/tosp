configureApp('/FluxoSaidaPan2', '/tosp/tosp/plugin/hardware/kernel/fluxopan/view/FluxoSaidaPan2.jsp', 'FluxoSaidaPan2Controller', '');
tospApp.controller('FluxoSaidaPan2Controller', [ '$scope', '$interval', '$http', '$controller', 'initView', function($scope, $interval, $http, $controller, initView) {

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