configureApp('/FluxoSaidaPan1', '/tosp/tosp/plugin/hardware/kernel/fluxopan/view/FluxoSaidaPan1.jsp', 'FluxoSaidaPan1Controller.js', '');
tospApp.controller('FluxoSaidaPan1Controller.js', [ '$scope', '$interval', '$http', '$controller', 'initView', function($scope, $interval, $http, $controller, initView) {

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