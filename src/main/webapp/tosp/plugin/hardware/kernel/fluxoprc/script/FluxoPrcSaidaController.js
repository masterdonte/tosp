configureApp('/FluxoPrcSaida', '/tosp/tosp/plugin/hardware/kernel/fluxoprc/view/FluxoPrcSaida.jsp', 'FluxoPrcSaidaController', '');
tospApp.controller('FluxoPrcSaidaController', [ '$scope', '$interval', '$http', '$controller', 'initView', function($scope, $interval, $http, $controller, initView) {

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