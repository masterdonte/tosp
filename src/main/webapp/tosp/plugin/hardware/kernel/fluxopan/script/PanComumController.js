tospApp.controller('PanComumController', ['$scope','$interval','$http','$controller','initView',
function($scope, $interval, $http, $controller, initView) {

	$scope.painel   = {};
	$scope.timer 	= null;	
	$scope.placa 	= null;
	$scope.cpf   	= null;
		
	$scope.startTimer = function () {
        $scope.timer = $interval(function () { 
        	$scope.mostrarMensagemPainel();
        }, $scope.tempo);
    }

    $scope.stopTimer = function () {    	
        if (angular.isDefined($scope.timer)) {        
            $interval.cancel($scope.timer);
			$scope.timer = undefined;
        }
    }
	
    var maskOptionsCpf = $.fn.maskOptions({aModel: 'cpf', aMask: mascaraCpf, aTranslation : maskOptions.translation, aScope : $scope});
	var maskOptionsPlaca = $.fn.maskOptions({aModel: 'placa', aMask: mascaraPlaca, aTranslation : maskOptions.translation, aScope : $scope});
	var maskOptionsContainer1 = $.fn.maskOptions({aModel: 'container1', aMask: mascaraContainer, aTranslation : maskOptions.translation, aScope : $scope});	
    var maskOptionsContainer2 = $.fn.maskOptions({aModel: 'container2', aMask: mascaraContainer, aTranslation : maskOptions.translation, aScope : $scope});	
    
    $("#cpf").attr("placeholder", mascaraCpf);	    
    $("#cpf").mask(mascaraCpf, maskOptionsCpf);
	$("#placa").attr("placeholder", mascaraPlaca);
    $("#placa").mask(mascaraPlaca, maskOptionsPlaca);

	$("#container1").attr("placeholder", mascaraContainer);	    
    $("#container1").mask(mascaraContainer, maskOptionsContainer1);
	$("#container2").attr("placeholder", mascaraContainer);	    
    $("#container2").mask(mascaraContainer, maskOptionsContainer2);
	
	$scope.copyPlaca = function(){
		$scope.placa = $scope.painel.placa;
		$scope.copyToClipBoard($scope.placa);	
	}	
	
	$scope.copyCPF   = function(){
		$scope.cpf   = $scope.painel.cpf;
		$scope.copyToClipBoard($scope.cpf);	
	}
	
	$scope.copyContainer1 = function(){
		$scope.container1 = $scope.painel.container1 ;
		$scope.copyToClipBoard($scope.container1);	
	}
	
	$scope.copyContainer2 = function(){
		$scope.container2 = $scope.painel.container2 ;
		$scope.copyToClipBoard($scope.container2);	
	}
		
	$scope.copyToClipBoard  = function(value){		
		var aux = document.createElement("input");
		aux.setAttribute("value", value);
		document.body.appendChild(aux);
		aux.select();
		document.execCommand("copy");
		document.body.removeChild(aux);
	}	
	
	$scope.mostrarMensagemPainel = function(){
		var queryObjectDynamic = getCoQueryObjectDynamic(KDFilterParams, KDView.kdFilterDTO);		
		$scope.requisicao.post(KDLink.kdPainel, queryObjectDynamic, function(data){
			var paineis = getEntities(data, KDEntity.kdName);
			if(paineis.length > 0){				
				$scope.painel = paineis[0];				
			}								
		});				
	}
	
	$scope.filtrar = function () {
		var coQueryObjectDyn = getCoQueryObjectDynamic(KDFilterParams, KDView.kdFilterDTO);
	    $scope.requisicao.post(KDLink.kdFiltrar, coQueryObjectDyn, function(data){
	    	$scope.gridOptions.data = getEntities(data, KDEntity.kdName);	    	
	    });
	}
		
	$scope.processar = function(){
		if(!($scope.cpf && $scope.placa)){
			mostrarMensagem("Placa e CPF s&atilde;o campos obrigat&oacute;rios.", 'kdWarning');
			return false;
		}
		
		const entidade = {
			cpf : $scope.cpf,			
			placa :$scope.placa,
			container1 :$scope.container1,
			container2 :$scope.container2,
			tipoES : KDFilterParams.tipoES,
			fluxoId: KDFilterParams.fluxoId,
			urlPlaca : $scope.painel.urlPlaca,
			dispositivoId :KDFilterParams.dispositivoId,
			codigoOcr: KDFilterParams.codigoOcr,// Nem é necessário para o processamento
			codigoBio: KDFilterParams.codigoBio,// Nem é necessário para o processamento
			codigoPmv: KDFilterParams.codigoPmv,// Serve somente para mandar mensagem pro PMV
			codigoCan: KDFilterParams.codigoCan // Serve somente para mandar mensagem pra CAN
		}
		$scope.resposta = new Object();
		$scope.limparCampos();
		
		$scope.togglePopup('#painelResposta');
		$scope.requisicao.post(KDLink.kdProcessar, entidade, function(data){			
			$scope.resposta = getEntities(data, KDEntity.kdName)[0];
		});
	
	}
	
	$scope.limparCampos = function(){		
		$scope.cpf = $scope.placa = $scope.container1 = $scope.container2 = null;
	}
	
	$scope.togglePopup = function(frameId){
		if($(frameId).is(':visible') ){
			$scope.startTimer();
		}else{
			$scope.stopTimer();
		}
		$(frameId).modal('toggle');
	}
	
	$scope.iniciar = function (millis){
		$scope.tempo = millis || 60000;
	    $scope.requisicao.post(KDLink.kdFindDevice, getCoQueryObjectDynamic(KDFilterParamsDevice, KDView.kdFilterDevice), function(data){
			var entities = getEntities(data, KDEntity.kdNameDevice);
			if (entities.length > 0){
				KDFilterParams.dispositivoId = entities[0].id;
				$scope.startTimer();				
			}
	    });
	}
	
	$scope.$on("$destroy",function(event){$scope.stopTimer();});
}]);
