configureApp('/ManutenirVincularNotaNavio', '/tosp/tosp/plugin/celulose/kernel/vinculonotanavio/view/ManutenirVinculoNotaNavio.jsp', 'VinculoNotaNavioController', '');
tospApp.controller('VinculoNotaNavioController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
		
	$scope.togglePopup = function(frameId){$(frameId).modal('toggle');}
	
	$scope.setClearNavioMovimentoFunc = function(directiveFn) {$scope.clearfilternavioMovimentoId = directiveFn;};
	$scope.setTextNavioMovimentoFunc  = function(directiveFn) {$scope.setfilternavioMovimentoId = directiveFn;};		
	$scope.setClearNavioMovimentoCad  = function(directiveFn) {$scope.clearnavioMovimentoId = directiveFn;};
	$scope.setTextNavioMovimentoCad   = function(directiveFn) {$scope.setnavioMovimentoId = directiveFn;};

	$scope.autocompleteNavioMovimento = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterTransporteMovimento,
		aDynEntityParams : KDFilterParamsTransporteMovimento,
		aEntityDTOName   : KDEntity.kdNameTransporteMovimento,
		aAction 	     : KDLink.kdFiltrarTransporteMovimento,
		aTitle	    : "nomeTransporte",
		aDescription: "nroMovimento",
		aSearchfield: "nomeTransporte"		
	});

	$scope.okUpload = function() {		
		if (!$scope.validacao())  return false;		
		var coQueryObject = getCoQueryObject(KDEntity.kdName, $scope.entidade);		
		$scope.requisicao.upload(KDLink.kdProcessar, coQueryObject, function(data){	
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {
				mostrarMensagem(KDMessage.kdProcessadoComSucesso, "kdInformation");
				$scope.lForm.cancelar()
			}
			
		}, $scope.entidade.inputfiles);
	}
	
	$scope.validacao = function(){
		var errors = [];		
		if (!$scope.entidade.navioMovimentoId)
			errors.push(KDMessage.kdErroViagemIndefinida);		
		if (!$scope.entidade.inputfiles)
			errors.push(KDMessage.kdErroArquivoIndefinido);				
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");			
			return false;
		}		
		return true;
	}	
}]);