configureApp('/FluxoFerrovia', '/tosp/tosp/plugin/celulose/kernel/fluxoferrovia/view/ProcessarFluxoFerrovia.jsp', 'FluxoFerroviaController', '');
tospApp.controller('FluxoFerroviaController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {
	
	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.listaProcessamento = [];
	$scope.records = [];
	$scope.fluxos = [];
	
	$scope.requisicao.get(KDLink.kdListarClasses, function(data){$scope.classes = getEnums(data);});
	$scope.tipos = [{ name: 'ENTRADA', value: true },{ name: 'SAIDA', value: false }];
	
	$scope.carregarFluxos = function(){	
		var queryObjectDynamic = getCoQueryObjectDynamic(KDFilterParamsFluxo, KDView.kdFilterFluxo);
		$scope.requisicao.post(KDLink.kdBuscarFluxo, queryObjectDynamic, function(data){
			$scope.fluxos = getEntities(data, KDEntity.kdNameFluxo);			
		});
	}	
	$scope.carregarFluxos();
	
	$scope.setClearViagemTremFunc = function(directiveFn) {$scope.clearfiltertremMovimentoId = directiveFn;};
	$scope.setTextViagemTremFunc  = function(directiveFn) {$scope.setfiltertremMovimentoId = directiveFn;};	
	$scope.autocompleteViagemTrem = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterTransporteMovimento,
		aDynEntityParams : KDFilterParamsViagemTrem,
		aEntityDTOName   : KDEntity.kdNameTransporteMovimento,
		aAction 	     : KDLink.kdFiltrarTransporteMovimento,
		aTitle	    : "nomeTransporte",
		aDescription: "nroMovimento",
		aSearchfield: "nomeTransporte",
		aOnChange	: function(dto) {
			$scope.resetListaTransporte();
		}		
	});
	
	$scope.$watch("filterdocumento", function(newVal, oldVal) {		
		if ($scope.filterdocumento != undefined && $scope.filterdocumento.length == 11) {
			KDFilterParamsCondutor.idOO  = $scope.filterdocumento;			
			var filter = getCoQueryObjectDynamic(KDFilterParamsCondutor, KDView.kdFilterCondutor);			
			$scope.requisicao.post(KDLink.kdBuscarCondutor, filter, function(data) {
				oocondutor = getEntities(data, KDEntity.kdNameCondutor)[0];			
				if(oocondutor){ 
					$scope.filternome = oocondutor.nome;
				}else{
					mostrarMensagem([KDMessage.kdErroCondutorNotFound], "kdWarning");
				}				
			});			
		}else{
			$scope.filternome = "";
		}		
	});	
	
	$scope.validacao = function(){
		var errors = [];
		
		if (!$scope.filterclasseCarga) {
			errors.push(KDMessage.kdSemClasseCarga);
		}
		
		if (!$scope.filterfluxoId) {
			errors.push(KDMessage.kdErroGateNaoDefinido);
		}
		
		if ($scope.filtertipoes == undefined || $scope.filtertipoes == null) {
			errors.push(KDMessage.kdErroTipoESNaoDefinido);
		}
				
		if (!$scope.filternome){
			errors.push(KDMessage.kdCondutorObrigatorio);
		}
		
		if (!$scope.viagemLocomotiva) {
			errors.push(KDMessage.kdErroTremMovNaoDefinido);
		}
		
		if (!$scope.listaProcessamento.length) {
			errors.push(KDMessage.kdSemTransporteSelecionado);
		}

		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");			
			return false;
		}
		
		return true;
	}
	
	$scope.processar = function() {			
		if (!$scope.validacao())  return;
		
		const objeto = {
			documento       : $scope.filterdocumento,
			fluxoId         : $scope.filterfluxoId,
	        tremMovimentoId : $scope.viagemLocomotiva.id,
			transporteId    : $scope.viagemLocomotiva.transporteId,
	        classeCarga     : $scope.filterclasseCarga,
	        entrada         : $scope.filtertipoes,
	        listaTransporte : $scope.listaProcessamento
		};
		
		var lCoQueryObject = getCoQueryObject(KDEntity.kdNameFluxoFerrovia, objeto);
		$scope.requisicao.post(KDLink.kdProcessar, lCoQueryObject, function(data){
			mostrarMensagem(KDMessage.kdFluxoProcessadoComSucesso, "kdInformation");			
		});
		
		$scope.resetListaTransporte();	
	}
	
	const isAllChecked = () => {
		let flag = $("[type='checkbox']:checked").length == $scope.records.length && $scope.records.length != 0;
		return flag;
	}
		
	$scope.marcarcheck = function(transporteId) {
		var index = $scope.listaProcessamento.indexOf(transporteId);		
		if ( index > -1) {
			$scope.listaProcessamento.splice(index, 1);
		}else{
			$scope.listaProcessamento.push(transporteId);
		}				
		$("#checkAll").prop("checked", isAllChecked());
		//console.log($scope.listaProcessamento);
	}
	
	$scope.marcartodos = function() {		
		$scope.listaProcessamento = [];		
		$scope.records.forEach((row) => {
			$scope.listaProcessamento.push(row.transporteId);
			$("#" + row.transporteId).prop("checked", true);
		});
		$("#checkAll").prop("checked", isAllChecked());
	}
	
	$scope.filtrarVagoes = function(){
		var errors = [];
		if ($scope.filtertipoes == undefined || $scope.filtertipoes == null) {
			errors.push(KDMessage.kdErroTipoESNaoDefinido);
		}

		if (!$scope.viagemLocomotiva) {
			errors.push(KDMessage.kdErroTremMovNaoDefinido);
		}
		
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");			
			return false;
		}
		
		KDFilterParams.tipoes = $scope.filtertipoes;
		KDFilterParams.tremMovimentoId = $scope.viagemLocomotiva.id;
		
		$scope.resetListaTransporte();
		var queryObjectDynamic = getCoQueryObjectDynamic(KDFilterParams, KDView.kdFilter);
		$scope.requisicao.post(KDLink.kdFiltrar, queryObjectDynamic, function(data){
			$scope.records = getEntities(data, KDEntity.kdName);
			if ($scope.records.length == 0)
				mostrarMensagem("Nenhum registro encontrado.");		
		});
	}
	
	$scope.limparFiltros = () => {
		$scope.lFiltro.limparFiltro();
		$scope.resetListaTransporte();		
	}
	
	$scope.resetListaTransporte = () => {
		$scope.records = [];
		$scope.listaProcessamento = [];
		$("#checkAll").prop("checked", isAllChecked());
	}
	
}]);