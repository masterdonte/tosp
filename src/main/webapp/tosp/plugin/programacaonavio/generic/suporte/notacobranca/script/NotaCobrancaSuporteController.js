configureApp('/NotaCobrancaSuporte', '/tosp/tosp/plugin/programacaonavio/generic/suporte/notacobranca/view/NotaCobrancaSuporte.jsp', 'NotaCobrancaSuporteController', '');
tospApp.controller('NotaCobrancaSuporteController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$scope.notacobranca = null;
	$scope.togglePopup = function(frameId){ $(frameId).modal('toggle');}
	
	$scope.preparePopup = (popupName) =>{
		$scope.notacobranca = {};
		$("#edxOperacaoModal_value").val("");
		$scope.togglePopup('#' + popupName);
	}
	
	$scope.setClearOperacaoCad = function(directiveFn){ $scope.clearoperacaoId = directiveFn;};			    
	$scope.setTextOperacaoCad  = function(directiveFn){$scope.setoperacaoId = directiveFn;};
	$scope.autocompleteOperacaoModal = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterOperacaoModal,
		aDynEntityParams : KDFilterParamsOperacaoModal,
		aEntityDTOName : KDEntity.kdNameOperacaoModal,
		aAction : KDLink.kdBuscarOperacaoModal,
		aTitle: "nomeTransporte",
		aDescription: "view",
		aSearchfield: "nomeTransporte"
	});	
	
	$scope.gerarApontamentos = function(){
		const objeto = $scope.notacobranca;

		if (!objeto.operacaoId) {
			mostrarMensagem("A operação não foi informada!", 'kdError');
			return false;
		}

		if (!objeto.observacao || objeto.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 caracteres!", 'kdError');
			return false;
		}
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameNota, [objeto]);
		$scope.requisicao.post(KDLink.kdGerarApontamento, coQueryObject, function(data){
			$scope.gridOptions.incluir(getEntities(data, KDEntity.kdName));
			$scope.togglePopup('#gerarApontamentosPop');
		});
	}
	
	$scope.desfazerIntegracao = function(){
		const objeto = $scope.notacobranca;

		if (!objeto.id) {
			mostrarMensagem("Nota cobrança não informada!", 'kdError');
			return false;
		}

		if (!objeto.observacao || objeto.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 caracteres!", 'kdError');
			return false;
		}
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameNota, [objeto]);
		$scope.requisicao.post(KDLink.kdDesfazerIntegracao, coQueryObject, function(data){
			$scope.gridOptions.incluir(getEntities(data, KDEntity.kdName));
			$scope.togglePopup('#desfazerIntegracaoPop');
		});
	}
	
	$scope.cancelarNota = function(){
		const objeto = $scope.notacobranca;

		if (!objeto.id) {
			mostrarMensagem("Nota cobrança não informada!", 'kdError');
			return false;
		}

		if (!objeto.observacao || objeto.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 caracteres!", 'kdError');
			return false;
		}
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameNota, [objeto]);
		$scope.requisicao.post(KDLink.kdCancelarNota, coQueryObject, function(data){
			$scope.gridOptions.incluir(getEntities(data, KDEntity.kdName));
			$scope.togglePopup('#cancelarNotaPop');
		});
	}
	
	$scope.integrarNota = function(){
		const objeto = $scope.notacobranca;

		if (!objeto.id) {
			mostrarMensagem("Nota cobrança não informada!", 'kdError');
			return false;
		}

		if (!objeto.observacao || objeto.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 caracteres!", 'kdError');
			return false;
		}
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameNota, [objeto]);
		$scope.requisicao.post(KDLink.kdIntegrarNota, coQueryObject, function(data){
			$scope.gridOptions.incluir(getEntities(data, KDEntity.kdName));
			$scope.togglePopup('#integrarNotaPop');
		});
	}
	
	$scope.faturarContainer = function(){
		const objeto = $scope.notacobranca;
		
		if(!objeto.referencia || objeto.referencia.split('/').length != 3){
			mostrarMensagem(KDMessage.kdMsgDataInvalida, 'kdError');
			return false;
		}
		
		/*let dateParts = objeto.referencia.split("/");
		let dateObject = new Date(+dateParts[2], dateParts[1] - 1, +dateParts[0]);// month is 0-based, that's why we need dataParts[1] - 1
		if(isNaN(dateObject.getTime())){
			mostrarMensagem(KDMessage.kdMsgDataInvalida, 'kdError');
			return false;
		}*/

		if (!objeto.observacao || objeto.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 caracteres!", 'kdError');
			return false;
		}
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameNota, [objeto]);
		$scope.requisicao.post(KDLink.kdFaturarContainer, coQueryObject, function(data){
			$scope.gridOptions.incluir(getEntities(data, KDEntity.kdName));
			$scope.togglePopup('#faturarContainerPop');
		});
	}
	
}]);
