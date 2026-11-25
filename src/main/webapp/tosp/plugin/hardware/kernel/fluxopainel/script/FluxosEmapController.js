configureApp('/FluxosEmap', '/tosp/tosp/plugin/hardware/kernel/fluxopainel/view/FluxosEmap.jsp', 'FluxosEmapController', '');
tospApp.controller('FluxosEmapController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.hasAuth = false;	
	$scope.devices = [];
	
	$scope.carregaPerfil = function(){
		$scope.requisicao.get(KDLink.kdPerfisUsuarioLogado, function(data){
			const usuario = getEntities(data, KDEntity.kdNameUsuarioEmap)[0];
			const perfis = usuario.perfisUsuario.split(",");
			//console.log(perfis);
			$scope.hasAuth = perfis.includes('ADMINISTRADOR') ||  perfis.includes('COORDENADOR CCO');			
		});
	}
	
	$scope.devices.push({"id":"182", tipo:"PRC", desc:"ENTRADA PRC [1]", "codigoVir":"VSV50181", "codigoOcr":"HOC0204", "codigoBio":"HBI0195", "codigoBal":"", "tipoES": 0,  "fluxoId": ""});
	$scope.devices.push({"id":"184", tipo:"PRC", desc:"ENTRADA PRC [2]", "codigoVir":"VSV50183", "codigoOcr":"HOC0206", "codigoBio":"HBI0197", "codigoBal":"", "tipoES": 0,  "fluxoId": ""});
	$scope.devices.push({"id":"186", tipo:"PRC", desc:"SAIDA PRC"      , "codigoVir":"VSV60185", "codigoOcr":"HOC0208", "codigoBio":"HBI0199", "codigoBal":"", "tipoES": 1,  "fluxoId": ""});
	$scope.devices.push({"id":"188", tipo:"PAN", desc:"ENTRADA PAN [1]", "codigoVir":"VSV50187", "codigoOcr":"HOC0210", "codigoBio":"HBI0202", "codigoBal":"", "tipoES": 0,  "fluxoId": 15});
	$scope.devices.push({"id":"906", tipo:"PAN", desc:"ENTRADA PAN [2]", "codigoVir":"VSV50905", "codigoOcr":"HOC0913", "codigoBio":"HBI0909", "codigoBal":"", "tipoES": 0,  "fluxoId": 15});
	$scope.devices.push({"id":"190", tipo:"PAN", desc:"SAIDA PAN [1]"  , "codigoVir":"VSV60189", "codigoOcr":"HOC0212", "codigoBio":"HBI0112", "codigoBal":"", "tipoES": 1,  "fluxoId": 17});
	$scope.devices.push({"id":"908", tipo:"PAN", desc:"SAIDA PAN [2]"  , "codigoVir":"VSV60907", "codigoOcr":"HOC0915", "codigoBio":"HBI0911", "codigoBal":"", "tipoES": 1,  "fluxoId": 17});
	$scope.devices.push({"id":"865", tipo:"PAN", desc:"ENTRADA SUZANO" , "codigoVir":"VSV50863", "codigoOcr":"HOC0868", "codigoBio":"HBI0866", "codigoBal":"", "tipoES": 0,  "fluxoId": 546});
	$scope.devices.push({"id":"844", tipo:"PAN", desc:"SAIDA SUZANO"   , "codigoVir":"VSV60843", "codigoOcr":"HOC0847", "codigoBio":"HBI0845", "codigoBal":"", "tipoES": 1,  "fluxoId": 525});	
	$scope.devices.push({"id":"60" , tipo:"BAL", desc:"BALANCA PRC"    , "codigoVir":"VSV70059", "codigoOcr":"HOC0087", "codigoBio":"", "codigoBal":"HBR0065", "tipoES": "", "fluxoId": ""});
	$scope.devices.push({"id":"62" , tipo:"BAL", desc:"BALANCA PAN [1]", "codigoVir":"VSV70061", "codigoOcr":"HOC0089", "codigoBio":"", "codigoBal":"HBR0075", "tipoES": "", "fluxoId": ""});
	$scope.devices.push({"id":"126", tipo:"BAL", desc:"BALANCA PAN [2]", "codigoVir":"VSV70125", "codigoOcr":"HOC0129", "codigoBio":"", "codigoBal":"HBR0133", "tipoES": "", "fluxoId": ""});
	$scope.devices.push({"id":"128", tipo:"BAL", desc:"BALANCA PAN [3]", "codigoVir":"VSV70127", "codigoOcr":"HOC0131", "codigoBio":"", "codigoBal":"HBR0135", "tipoES": "", "fluxoId": ""}); 
	$scope.devices.push({"id":"544", tipo:"BAL", desc:"BALANCA COSID"  , "codigoVir":"VSV70543", "codigoOcr":"HOC0547", "codigoBio":"", "codigoBal":"HBR0545", "tipoES": "", "fluxoId": ""});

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
	
	$scope.limparCampos = function(){$scope.placa = $scope.cpf = $scope.peso = $scope.container1 = $scope.container2 = $scope.observacao = null;}
	
	$scope.limparTela = function(){ 
		$scope.limparCampos();
		KDFilterParams.dispositivoId = $scope.filterdevice = null;
		$scope.gridOptions.data = [];
	}

	$scope.atualizarParametros = function () { 
		KDFilterParams.dispositivoId = $scope.filterdevice.id;
		$scope.gridOptions.data = [];
		KDFilterParams.linkFiltrar   = KDLink.kdFiltrarAtivacao;
		if($scope.filterdevice.tipo == 'BAL'){
			KDFilterParams.linkProcessar = KDLink.kdProcessarBal;
		}else{			
			KDFilterParams.linkProcessar = ($scope.filterdevice.tipo == 'PAN') ? KDLink.kdProcessarPan : KDLink.kdProcessarPrc;
		}
	}
	
	$scope.filtrar = function() {
		if(!$scope.filterdevice){
			mostrarMensagem("Nenhum dispositivo selecionado", 'kdWarning');
			return false;
		}
		var coQueryObjectDyn = getCoQueryObjectDynamic(KDFilterParams, KDView.kdFilterDTO);
	    $scope.requisicao.post(KDFilterParams.linkFiltrar, coQueryObjectDyn, function(data){
	    	$scope.gridOptions.data = getEntities(data, KDEntity.kdName);	    	
	    });
	}
	
	$scope.processar = function(){
		if(!$scope.filterdevice){
			mostrarMensagem("Nenhum dispositivo selecionado", 'kdWarning');
			return false;
		}
		
		if (!$scope.observacao || $scope.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 caracteres", "kdWarning");
			return false;
		}

		const entidade = {
			cpf : $scope.cpf,
			peso: $scope.peso,		
			placa :$scope.placa,
			container1 :$scope.container1,
			container2 :$scope.container2,
			tipoES : $scope.filterdevice.tipoES,
			fluxoId: $scope.filterdevice.fluxoId,
			codigoOcr: $scope.filterdevice.codigoOcr,
			codigoBal: $scope.filterdevice.codigoBal,
			codigoBio: $scope.filterdevice.codigoBio,
			dispositivoId : $scope.filterdevice.id,
		}
			
		$scope.requisicao.post(KDFilterParams.linkProcessar, entidade,
		    (data) => salvarLog(entidade, true), 
		    (data) => salvarLog(entidade, false)
		);
	}
	
	$scope.togglePopup = (frameId) => { $(frameId).modal("toggle");}
	
	$scope.prepareConsultaMotorista = function(){
		$scope.consulta = {};
		$scope.togglePopup('#motoristaPopup')
	}
	
	$scope.consultarMotoristaArea = function(){
		var coQueryDynamic = getCoQueryObjectDynamic($scope.consulta, 'TicketDTO');
		$scope.requisicao.post(KDLink.kdConsultarMotorista, coQueryDynamic, function(data){
			console.log(data);
			mostrarMensagem(data, "kdWarning");
			$scope.togglePopup('#motoristaPopup')
		});
	}
	
	function salvarLog(dados, success){
		const suporte = {
			descricao  : "FLUXO " + $scope.filterdevice.desc,
			conteudoAnt: JSON.stringify(dados),
			conteudoPos: "[success: " + success + "]",
			observacao: $scope.observacao
		};
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameSuporteLog, suporte);
		
		$scope.limparCampos();
		$scope.requisicao.post(KDLink.kdIncluirLog, coQueryObject, function(data){
			console.log(data);
		});
	}
	
	$scope.carregaPerfil();
}]);