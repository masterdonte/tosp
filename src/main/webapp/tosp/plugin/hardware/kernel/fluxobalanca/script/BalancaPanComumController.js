tospApp.controller('BalancaPanComumController', ['$scope','$interval','$http','$controller','initView',
function($scope, $interval, $http, $controller, initView) {
	
	$scope.peso   	= null;
	$scope.placa 	= null;
	$scope.timer 	= null;
	$scope.painel   = {};
	$scope.ticketFluxo = {};
	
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
	
	var maskOptionsPlaca = $.fn.maskOptions({
	    aModel: 'placa',
	    aMask: mascaraPlaca,
	    aTranslation : maskOptions.translation,
	    aScope : $scope
	});	

	$("#placa").attr("placeholder", mascaraPlaca);
    $("#placa").mask(mascaraPlaca, maskOptionsPlaca);
  
	$scope.copyPlaca = function(){
		$scope.placa = $scope.painel.placa;
		$scope.copyToClipBoard($scope.placa);
	}
	
	$scope.copyPeso = function(){
		$scope.peso = $scope.painel.peso;
		$scope.copyToClipBoard($scope.peso);	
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
		const entidade = {
			placa    : $scope.placa,
			urlPlaca : $scope.painel.urlPlaca,
			codigoOcr: KDFilterParams.codigoOcr,
			codigoBal: KDFilterParams.codigoBal,
			dispositivoId :KDFilterParams.dispositivoId,
		}
		$scope.limparCampos();
		$scope.requisicao.post(KDLink.kdProcessar, entidade, (data)=>{});
	}
	
	$scope.limparCampos = function(){		
		$scope.placa = $scope.peso = null;
	}
	
	$scope.togglePopup = function(frameId){
		if($(frameId).is(':visible') ){
			$scope.startTimer();
		}else{
			$scope.stopTimer();
		}
		$(frameId).modal('toggle');
	}
		
	$scope.prepararImpressao = function(){
		var placa = localTrim($scope.painel.msgPlaca);		
		if(!placa) placa = $scope.placa;		
		if(!placa){
			mostrarMensagem("Nenhuma registro disponivel para impressao", "kdWarning");
			return;
		}					
			
		$scope.requisicao.post(KDLink.kdImprimir, placa, function(data){
			var bilhetes = getEntities(data, KDEntity.kdNameBilhete);
			if(bilhetes.length > 0){					
				$scope.ticketFluxo = bilhetes[0];				
				$scope.togglePopup('#ticketFluxo');					
			}else{
				mostrarMensagem("Nenhum bilhete foi encontrado", "kdWarning");
			}
		});	
	}
	
	$scope.imprimirTicket = function(relatorio){    	
		var html = null;
		var url = "/tosp/tosp/plugin/hardware/kernel/fluxobalanca/relatorio/" + relatorio + ".html";
		var dados = (relatorio == 'ticketFluxo') ? $scope.ticketFluxo : $scope.ticketAvulso;
		$.get(url, function(data) {
			const documento = ( dados.documento && dados.documento.length <= 37 ) ? dados.documento : '--';			
			html = data.replace("%P01", dados.ticket);
			html = html.replace("%P02", dados.balanca);
			html = html.replace("%P03", dados.placa);
			html = html.replace("%P04", dados.nroEixos);
			html = html.replace("%P05", dados.pesoTara.toLocaleString('pt-BR'));
			html = html.replace("%P06", dados.dataTara);
			html = html.replace("%P07", dados.pesoBruto.toLocaleString('pt-BR'));
			html = html.replace("%P08", dados.dataPeso);
			html = html.replace("%P09", dados.pesoLiquido.toLocaleString('pt-BR'));
			html = html.replace("%P10", dados.operador.toUpperCase());
			html = html.replace("%P11", dados.fluxo);
			html = html.replace("%P12", dados.navio);
			html = html.replace("%P13", dados.cliente);
			html = html.replace("%P14", dados.produto);			
			html = html.replace("%P15", (dados.observacao == null) ? "" : dados.observacao.toUpperCase());
			html = html.replace("%P16", new Date().toLocaleDateString());
			html = html.replace("%P17", documento);	
		},'html').done(function() {
			directPrint('#'+relatorio, html, 1);
		});		
	}
	
	function directPrint(frameId, html, qtd) {	
		var w = window.open();
	    w.document.write(html); 	    
	    setTimeout(function(){// para dar tempo de carregar a imagem
	    	w.window.print();
		    w.window.close();
			if(qtd > 1){
				directPrint(frameId, html, qtd - 1);
			}else{
				$scope.togglePopup(frameId);			
			}
        }, 200);	    	    
	}	
	
	function localTrim(x) {
		if(x == null) return null;
		return x.replace(/^\s+|\s+$/gm,'');
	}
	
	function verificaUltimaPesagem(objeto){		
		return new Promise(function(resolve, reject) {
			$scope.requisicao.post(KDLink.kdCheckUltimaPesagem, objeto, function(data){
				const result = getEntities(data, KDEntity.kdName)[0];	
				resolve(result);				
			}, function(){
				reject("Não foi possivel verificar a pesagem");
			});				
		});		
	}
	
	function verificaVeiculoComPeso(placa){
		return new Promise(function(resolve, reject) {
			$scope.requisicao.post(KDLink.kdCheckVeiculoComPeso, placa, function(data){
				var entities = getEntities(data, KDEntity.kdMovimentacao);				
				let valor = (entities.length > 0) ? entities[0]: null;				
				resolve(valor);
			}, function(){
				reject("Não foi verificar pesagem");
			});				
		});		
	}
		
	$scope.verificaPesoValido = async function() {
		const entidade = {
			peso     : $scope.peso,
			placa    : $scope.placa,
			codigoBal: KDFilterParams.codigoBal,
		}			
		
		if(!entidade.placa){
			mostrarMensagem("Nenhuma placa foi informada!", "kdWarning");
			return;
		}
		
		try{
			let lFluxo = await verificaUltimaPesagem(entidade);
			if(lFluxo.peso == entidade.peso){
				$scope.lConfirmBox.open(KDMessage.kdConfirmacao, confirmPesoIdentico, () => { continuarValidacao(entidade); });
			}else{
				continuarValidacao(entidade);
			}
		}catch(erro){
			mostrarMensagem(`Error: ${erro}`, "kdError");
		}		
	}
	
	async function continuarValidacao(entidade){
		let obj = await verificaVeiculoComPeso(entidade.placa);
		if(!obj){ 	
			$scope.processar(); 
			return;
		}
		let message = confirmPesoValido.format(entidade.placa, obj.qtd);		
		$scope.lConfirmBox.open(KDMessage.kdConfirmacao, message, () => { $scope.processar(); });	
	}	
}]);
