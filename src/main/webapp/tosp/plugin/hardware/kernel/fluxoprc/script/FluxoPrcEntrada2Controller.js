configureApp('/FluxoPrcEntrada2', '/tosp/tosp/plugin/hardware/kernel/fluxoprc/view/FluxoPrcEntrada2.jsp', 'FluxoPrcEntrada2Controller', '');
tospApp.controller('FluxoPrcEntrada2Controller', [ '$scope', '$interval', '$http', '$controller', 'initView', function($scope, $interval, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$.extend(this, $controller('FluxoPrcComumController', {
		$scope    : $scope,
		initView  : initView,
		$http     : $http,
		$interval : $interval		
	}));
		
	$scope.iniciar(8000);
}]);