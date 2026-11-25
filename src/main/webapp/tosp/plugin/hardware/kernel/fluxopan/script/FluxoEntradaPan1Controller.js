configureApp('/FluxoEntradaPan1', '/tosp/tosp/plugin/hardware/kernel/fluxopan/view/FluxoEntradaPan1.jsp', 'FluxoEntradaPan1Controller', '');
tospApp.controller('FluxoEntradaPan1Controller', [ '$scope', '$interval', '$http', '$controller', 'initView', function($scope, $interval, $http, $controller, initView) {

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