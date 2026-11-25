configureApp('/FluxoBalancaPrc', '/tosp/tosp/plugin/hardware/kernel/fluxobalanca/view/FluxoBalancaPrc.jsp', 'FluxoBalancaPrcController', '');
tospApp.controller('FluxoBalancaPrcController', [ '$scope', '$interval', '$http', '$controller', 'initView', function($scope, $interval, $http, $controller, initView) {
	
	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$scope.painel   = {};
	$scope.timer 	= null;
	$scope.placa 	= null;
	$scope.peso   	= null;
	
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
		
	function processar(){
		const entidade = {
			placa    : $scope.placa,
			urlPlaca : $scope.painel.urlPlaca,
			codigoOcr: KDFilterParams.codigoOcr,
			codigoBal: KDFilterParams.codigoBal,
			dispositivoId :KDFilterParams.dispositivoId,
		}
		$scope.limparCampos();
		$scope.requisicao.post(KDLink.kdProcessar, entidade, (data)=>{});//console.log(`Processando... ${entidade.dispositivoId} ${entidade.placa} ${entidade.peso}`);
	}
	
	$scope.beforeProcess = async function() {
		processar();
		/*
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
				$scope.lConfirmBox.open(KDMessage.kdConfirmacao, confirmPesoIdentico, processar);
			}else{
				processar();
			}
		}catch(erro){
			mostrarMensagem(`Error: ${erro}`, "kdError");
		}*/
	}
	
	$scope.limparCampos = function(){		
		$scope.placa     = null;
		$scope.peso      = null;		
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
	

	$scope.imprimirTicket = function(relatorio){    	
		var html = null;
		var url = "/tosp/tosp/plugin/hardware/kernel/fluxobalanca/relatorio/" + relatorio + ".html";
		var dados = (relatorio == 'ticketFluxo') ? $scope.ticketFluxo : $scope.ticketAvulso;
		$.get(url, function(data) {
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
		},'html').done(function() {
			directPrint('#'+relatorio, html, 3);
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
	
	/* *******************PESAGEM AVULSA PRC****************************** */
	
	$scope.avulso = {};
	$scope.ticketAvulso = {};
	$scope.tipotara = [{key: 0, value:"NAO"}, {key: 1, value:"SIM"}];
		
	$scope.setClearTransporteFunc = function(directiveFn){$scope.clearveiculoAvulsoId = directiveFn;};
	$scope.setTextTransporteFunc = function(directiveFn) {$scope.setveiculoAvulsoId = directiveFn;};
	$scope.setClearProdutoFunc = function(directiveFn){$scope.clearprodutoId = directiveFn;};
	$scope.setTextProdutoFunc  = function(directiveFn){$scope.setprodutoId   = directiveFn;};
	$scope.setClearClienteFunc = function(directiveFn){$scope.clearclienteId = directiveFn;};
	$scope.setTextClienteFunc  = function(directiveFn){$scope.setclienteId   = directiveFn;};
	$scope.setClearPagadorFunc = function(directiveFn){$scope.clearpagadorId = directiveFn;};
	$scope.setTextPagadorFunc  = function(directiveFn){$scope.setpagadorId   = directiveFn;};
	
	$scope.autocompleteTransporte = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterTransporte,
		aDynEntityParams : KDFilterParamsTransporte,
		aEntityDTOName   : KDEntity.kdSimpleNameTransporte,
		aAction 		 : KDLink.kdBuscarTransporte,
		aTitle           : "identificador",
		aDescription     : "id",
		aSearchfield     : "identificador",
		aOnChange		 : function(dto) {
			$scope.limparDadosAvulso(dto);
		}
	});
	$scope.autocompleteProduto = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterProduto,
		aDynEntityParams : KDFilterParamsProduto,
		aEntityDTOName   : KDEntity.kdSimpleNameProduto,
		aAction 		 : KDLink.kdBuscarProduto,
		aTitle           : "descricao",
		aDescription     : "id",
		aSearchfield     : "descricao"
	});	
	$scope.autocompleteCliente = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdSimpleNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});
	
	$scope.limparDadosAvulso = (veiculo) => {
		$scope.avulso = new Object();
		
		if(veiculo && veiculo.id != null){
			$scope.avulso.veiculoId = veiculo.id;
			$scope.avulso.placa     = veiculo.identificador;			
		}
		
		$scope.pesoBalanca = null;
		$("#edxPagador_value").val('');
		$("#edxVeiculoAvulso_value").val('');
		$("#edxClienteAvulso_value").val('');
		$("#edxProdutoAvulso_value").val('');
	}

	$scope.prepararAvulso = function(){
		$scope.taraManual = 0;	
		$scope.limparDadosAvulso(null);		
		$scope.togglePopup('#ticketAvulso');
	}
	
	$scope.capturarDadosAvulso = function(){		
		var promise = new Promise(function(resolve, reject) {		 
			var coQueryObjectDyn = getCoQueryObjectDynamic(KDFilterParams, KDView.kdFilter);
			$scope.requisicao.post(KDLink.kdBuscarUltimaPesagem, coQueryObjectDyn, function(data){					
				var entities = getEntities(data, KDEntity.kdName);			
				if(entities.length > 0){					
					resolve(entities[0].peso);
				}else{	
					reject(Error("Falha ao tentar recuperar a ultima pesagem do dispositivo"));
				}			
			});		  
		});
		promise.then(function(valor){
			$scope.processarDadosAvulso(valor);
		}, function(message){
			mostrarMensagem(message, "kdError");
		});
	}
	
	$scope.processarDadosAvulso = function(valor){		
		if(!$scope.avulso.veiculoId){
			mostrarMensagem("Nenhum veiculo foi selecionado", "kdError");
			return false;
		}
		
		$scope.pesoBalanca = valor;
		
		$scope.carregarDadosPesagem(function(data){
 		   popularDadosAvulso(data);		
 		}, $scope.avulso.veiculoId);
			    		
	}
	
	$scope.carregarDadosPesagem = function(callBack, veiculoId){
		KDFilterParamsPesagemDiversos.veiculoId = veiculoId;
		var coQueryObjectDyn = getCoQueryObjectDynamic(KDFilterParamsPesagemDiversos, KDView.kdFilterPesagemDiversos);
		$scope.requisicao.post(KDLink.kdBuscarPesagemDiversos, coQueryObjectDyn, function(data){
			var entities = getEntities(data, KDEntity.kdNamePesagemDiversos);			
			if(entities.length > 0){
				return callBack(entities[0]);					
			}else{		
				return callBack(null);					
			}
		});
	}
	
	function popularDadosAvulso(registro){		
		var d = new Date();
		
		if($scope.taraManual == 1){
			if(registro){
				mostrarMensagem("Este veiculo tem uma pesagem em andamento e portanto nao deve ter 'Tara Manual'", "kdError");
				return;
			}
			
			$scope.avulso.dataTara     = $scope.avulso.dataPeso   = d.toLocaleDateString() + " " + d.toLocaleTimeString();
			$scope.avulso.pesoBruto    = $scope.pesoBalanca;
			$scope.calcPesoLiquido();
			$scope.avulso.balanca 	   = KDFilterParams.balanca;
			return;
		}
			
		$scope.avulso.pesoTara = $scope.pesoBalanca;			
		$scope.avulso.dataTara = d.toLocaleDateString() + " " + d.toLocaleTimeString();
				
		if(registro){
			$scope.avulso = registro;			
			$scope.avulso.dataPeso     = d.toLocaleDateString() + " " + d.toLocaleTimeString();
			$scope.avulso.pesoBruto    = $scope.pesoBalanca;
			$scope.calcPesoLiquido();
			$scope.avulso.balanca 	   = KDFilterParams.balanca;
			$("#edxClienteAvulso_value").val('');
			$("#edxPagador_value").val('');
			$("#edxProdutoAvulso_value").val('');
		}		
	}
	
	$scope.calcPesoLiquido = function(){
		$scope.avulso.pesoLiquido = '';
		if(!$scope.avulso.pesoBruto || isNaN($scope.avulso.pesoTara)) return;
		$scope.avulso.pesoLiquido  = Math.abs($scope.avulso.pesoBruto - $scope.avulso.pesoTara);
	}
	
	$scope.salvarPesagemAvulsa = function(){
		//if(!validarDados()) return false;
		
		var link = KDLink.kdIncluirPesagemDiversos;
		$scope.avulso.taraManual = 1;
		
		if($scope.taraManual == 0){
			link = ($scope.avulso.id)? KDLink.kdAlterarPesagemDiversos : KDLink.kdIncluirPesagemDiversos;
			$scope.avulso.taraManual = 0;
		}
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNamePesagemDiversos, $scope.avulso);
		$scope.requisicao.post(link, coQueryObject, function(data){
			popularTicketAvulso(data);
			if($scope.ticketAvulso.pesoBruto){
				$scope.imprimirTicket('ticketAvulso');
			}else{
				mostrarMensagem("Tara do veiculo gravada com sucesso", "kdInformation");
				$scope.togglePopup('#ticketAvulso');
			}												
    	});	
	}
	
	/*function validarDados(){
		if($scope.avulso.taraManual == 0 && $scope.taraManual == 1){
			mostrarMensagem("Este registro tem uma pendencia de pesagem cheia. Para este caso, a Tara Manual deve ser 'NAO'", "kdError");
			return false;
		}
			
		return true;
	}*/
	
	function popularTicketAvulso(data){
		var avulso = getEntities(data, KDEntity.kdNamePesagemDiversos)[0];
		$scope.ticketAvulso.ticket      = avulso.id;
		$scope.ticketAvulso.balanca     = KDFilterParams.codigoBal;
		$scope.ticketAvulso.placa       = avulso.viewveiculoId;
		$scope.ticketAvulso.pesoTara    = avulso.pesoTara;
		$scope.ticketAvulso.dataTara    = avulso.dataTara;
		$scope.ticketAvulso.pesoBruto   = avulso.pesoBruto;
		$scope.ticketAvulso.dataPeso    = avulso.dataPeso;
		$scope.ticketAvulso.pesoLiquido = avulso.pesoLiquido;
		$scope.ticketAvulso.operador    = avulso.viewoperador;
		$scope.ticketAvulso.cliente     = avulso.viewclienteId;
		$scope.ticketAvulso.produto     = avulso.viewprodutoId;
		$scope.ticketAvulso.nroEixos    = avulso.vieweixosId;
		$scope.ticketAvulso.observacao  = avulso.observacao;	
	}
	
	$scope.carregarEixos = function(){
		var coQueryObjectDyn = getCoQueryObjectDynamic({}, KDView.kdFilterEixoTolerancia);
		$scope.requisicao.post(KDLink.kdBuscarEixoTolerancia, coQueryObjectDyn, function(data){
			var entidades = getEntities(data, KDEntity.kdNameEixoTolerancia);
			entidades.forEach(function(item,i){				
				item.descricao = pad(item.conjunto, 2) + " EIXOS - PESO MAX => " + parseInt(item.viewpesoMaximo); //O parse int eh para tirar o .0 (200.0 Ex)
			});
			$scope.eixosTolerancia = _.sortBy(entidades.filter( (x) => x.classeCarga == 2), 'conjunto');
		});
	}
	
	function pad(n, width, z) {
		  z = z || '0';
		  n = n + '';
		  return n.length >= width ? n : new Array(width - n.length + 1).join(z) + n;
	}

	$scope.carregarEixos();	
	$scope.$on("$destroy",function(event){$scope.stopTimer();});
	$scope.iniciar(4000);	
}]);