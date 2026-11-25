configureApp('/ManutenirGetin', '/tosp/tosp/plugin/programacaonavio/generic/getin/view/ManutenirGetin.jsp', 'ManutenirGetinController', '');
tospApp.controller('ManutenirGetinController', ['$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope: $scope,
		initView: initView,
		$http: $http
	}));
	
	$scope.perfil = 'admin';
	$scope.tab = 'billing';
		
	$scope.inspetoria = {};
	$scope.copla = {};
	$scope.notacobranca = {
		tabela01: true,
		tabela02: true,
		tabela03: true,
		tabela7p: true,
		tabela7a: true,		
	};	
	$scope.mensagem = {};

	$scope.tipooperacao = [{key:-1, value:"DECRESCIMO"}, {key: 1, value:"ACRESCIMO"}];
	$scope.tiposcliente = [{key:"CLIENTEIDFIN", value:"FINANCEIRO"}, {key:"CLIENTEIDCON", value:"CONSOLIDADOR"}, {key:"CLIENTEIDDOC", value:"DOCUMENTACAO"}];

	$scope.carregaPerfil = function(){
		$scope.requisicao.get(KDLink.kdPerfisUsuarioLogado, function(data){
			var entities = getEntities(data, KDEntity.kdNameUsuarioEmap);
			if(entities.length == 0) return;
			
			var perfisUsuario = entities[0].perfisUsuario.split(",");																

			for(let i = 0 ; i < perfisUsuario.length ; i ++){
			    let per = perfisUsuario[i];
			    if(per == 'ADMINISTRADOR') break;
			
			    if(per == 'PLANEJADOR' || per.includes('CCO')){
			        $scope.perfil = $scope.tab = 'copla';
					break;
			    }
			
			    if(per.includes('INSPETORIA')){
			    	$scope.perfil = $scope.tab = 'inspetoria';
					break;
			    }			
			}
		});
	}
	
	/* INICIO TAB INSPETORIA*/
	$scope.reabrirComposicao = function() {		
		var coQueryDynamic = getCoQueryObjectDynamic({"composicaoId": $scope.inspetoria.composicaoId}, KDView.kdName);
		var link = "/tosp/ManutenirGetin/reabrirComposicao";
		$scope.requisicao.post(link, coQueryDynamic, function(data) {});
	}
	
	$scope.consultarMotorista = function() {		
		var link = "/tosp/ManutenirGetin/consultarMotorista";		
		var coQueryDynamic = getCoQueryObjectDynamic($scope.inspetoria, KDView.kdName);
		$scope.requisicao.post(link, coQueryDynamic, function(data){
			if (existMessageWithType(data, "kdInformation")) {
				mostrarMensagem(data, "kdInformation");
			}
			if (existMessageWithType(data, "kdWarning")) {
				mostrarMensagem(data, "kdWarning");
			}			
		});		
	}
	
	/* FIM TAB INSPETORIA*/
	
	/* INICIO TAB COPLA*/
	$scope.atualizarRetencao = function() {
		if (!$scope.copla.granelId || $scope.copla.granelId === undefined) {
			mostrarMensagem(KDMessage.kdPreenchaCampoIdGranel, 'kdError');
			return false;
		}

		if (!$scope.copla.qtd || $scope.copla.qtd === undefined) {
			mostrarMensagem(KDMessage.kdQtdNaoDefinido, 'kdError');
			return false;
		}

		KDFilterRetencaoParams.granelId = $scope.copla.granelId;
		KDFilterRetencaoParams.qtd = $scope.copla.qtd;

		var coQueryDynamic = getCoQueryObjectDynamic(KDFilterRetencaoParams, KDView.kdName);
		$scope.requisicao.post(KDLink.kdAtualizaQtdGranel, coQueryDynamic, function(data) { });
	}
	
	$scope.reabrirLiberacao = function() {		
		var coQueryDynamic = getCoQueryObjectDynamic({"liberacaoId": $scope.copla.liberacaoId}, KDView.kdName);
		var link = "/tosp/ManutenirGetin/reabrirLiberacao";
		$scope.requisicao.post(link, coQueryDynamic, function(data) {});
	}

	$scope.corrigirEntradaDuplicadaPan = function() {
		KDFilterEntradaDuplicadaParams.nomeTransporte = $scope.copla.nomeTransporte;
		var coQueryDynamic = getCoQueryObjectDynamic(KDFilterEntradaDuplicadaParams, KDView.kdName);
		$scope.requisicao.post(KDLink.kdEntradaDuplicada, coQueryDynamic, function(data) { });
	}

	$scope.atualizarEixo = function() {
		KDFilterEntradaDuplicadaParams.nroEixo = $scope.copla.nroEixo;
		KDFilterEntradaDuplicadaParams.placaEixo = $scope.copla.placa;
		var coQueryDynamic = getCoQueryObjectDynamic(KDFilterEntradaDuplicadaParams, KDView.kdName);
		$scope.requisicao.post(KDLink.kdAtualizarEixo, coQueryDynamic, function(data) { });
	}
	
	$scope.changeTipoMovimento = function() {		
		if (isNaN($scope.copla.granelId) || isNaN($scope.copla.tipoMovimentoId)) {		
			mostrarMensagem("Parametros nao fornecidos", "kdError");
			return ;
		}
		var link = "/tosp/ManutenirGetin/mudarTipoMovimento";			
		var coQueryDynamic = getCoQueryObjectDynamic($scope.copla, KDView.kdName);
		$scope.requisicao.post(link, coQueryDynamic, function(data) {});		
	}
	
	$scope.atualizarClienteDocumental = function() {
		var link = "/tosp/ManutenirGetin/alterarClienteDoc";		
		var coQueryDynamic = getCoQueryObjectDynamic($scope.copla, KDView.kdName);
		$scope.requisicao.post(link, coQueryDynamic, function(data) {});		
	}
	
	$scope.liberarDocumental = function() {
		var link = "/tosp/ManutenirGetin/liberarDocumental";		
		var coQueryDynamic = getCoQueryObjectDynamic($scope.copla, KDView.kdName);
		$scope.requisicao.post(link, coQueryDynamic, function(data) {});		
	}	
	
	/* FIM TAB COPLA*/

	$scope.validarNotaBilling = function() {		
		var array = [];		
		array.push({ "key": "Getin", "value": { "nomeMensagem": "EV_ERP_VALIDARNF", "tipoMensagemId": 82, "provedorId": 73, "entityId": $scope.notacobranca.notaEspelhoId } });

		var coQueryDynamic = getCoQueryObjectDynamicMultiple(array);		
		var link = "/tosp/ManutenirGetin/validarNotaBilling";
		$scope.requisicao.post(link, coQueryDynamic, function(data) {
			if (existMessageWithType(data, "kdInformation")) {
				mostrarMensagem(data, "kdInformation");
			}
			console.log(data);
		});
	}

	$scope.fecharOperacaoBilling = function() {
		var array = [];
		array.push({ "key": "OperacaoModal", "value": {
					"id"      : $scope.notacobranca.operacaoId,
					"tabela01": $scope.notacobranca.tabela01,
					"tabela02": $scope.notacobranca.tabela02,
					"tabela03": $scope.notacobranca.tabela03,
					"tabela7p": $scope.notacobranca.tabela7p,
					"tabela7a": $scope.notacobranca.tabela7a,
				} 
		});		
		
		var coQueryDynamic = getCoQueryObjectDynamicMultiple(array);
		var link = "/tosp/ManutenirGetin/fecharOperacaoBilling";
		$scope.requisicao.post(link, coQueryDynamic, function(data) {
			mostrarMensagem("Operacao finalizada sem erros", "kdInformation");			
		});
	}
	
	$scope.apagarNotas = function() {
		var link = "/tosp/ManutenirGetin/apagarNotasCobranca";		
		var coQueryDynamic = getCoQueryObjectDynamic($scope.notacobranca, KDView.kdName);
		$scope.requisicao.post(link, coQueryDynamic, function(data) {});		
	}

	function getCoQueryObjectDynamicMultiple(args) {
		let obj = {};
		for (i = 0; i < args.length; i++) {			
			obj[args[i].key] = ["java.util.HashMap", args[i].value];
		}
		var list = ["tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic", obj];
		return list;
	}
	
	$scope.apagarApontamento = function() {
		var link = "/tosp/ManutenirGetin/apagarApontamento";		
		var coQueryDynamic = getCoQueryObjectDynamic($scope.notacobranca, KDView.kdName);
		$scope.requisicao.post(link, coQueryDynamic, function(data) {});		
	}
	
	$scope.apagarNotaUnica = function() {		
		var link = "/tosp/ManutenirGetin/apagarNotaUnica";		
		var coQueryDynamic = getCoQueryObjectDynamic($scope.notacobranca, KDView.kdName);
		$scope.requisicao.post(link, coQueryDynamic, function(data) {
			console.log("Mostrando o popup de mensagens");
		});		
	}
	
	$scope.cancelarNotaCobranca = function() {		
		var link = "/tosp/ManutenirGetin/cancelarNotaCobranca";		
		var coQueryDynamic = getCoQueryObjectDynamic($scope.notacobranca, KDView.kdName);
		$scope.requisicao.post(link, coQueryDynamic, function(data) {
			console.log("Mostrando o popup de mensagens");
		});		
	}
	
	/* Carregando a combo de tipos de movimentos*/
	var ftr = getCoQueryObjectDynamic({combo:true, classecarga: 2}, 'TipoMovimento');
	var kdNameTipoMovimento = "tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimentoDTO";
	$scope.requisicao.post("/tosp/TipoMovimento/buscar", ftr, function(data){
		$scope.tipoMovimentos = getEntities(data, kdNameTipoMovimento);
	});

	$scope.executarAjusteCelulose = function() {
		var link = "/tosp/ManutenirGetin/ajusteCelulose";		
		var coQueryDynamic = getCoQueryObjectDynamic($scope.mensagem, KDView.kdName);
		$scope.requisicao.post(link, coQueryDynamic, function(data){});		
	}
	
	$scope.desfazerIntegracao = function() {
		var link = "/tosp/ManutenirGetin/desfazerIntegracao";		
		var coQueryDynamic = getCoQueryObjectDynamic($scope.notacobranca, KDView.kdName);
		$scope.requisicao.post(link, coQueryDynamic, function(data) {});		
	}
		
	$scope.excluirDocumental = function() {		
		var link = "/tosp/ManutenirGetin/excluirDocumental";		
		var coQueryDynamic = getCoQueryObjectDynamic($scope.mensagem, KDView.kdName);
		$scope.requisicao.post(link, coQueryDynamic, function(data){});		
	}	
	
	$scope.testarTabelaV = function() {	
		var resultDate = "";
		var date = new Date($scope.notacobranca.dataFaturamento);		
		//Se é uma data valida
		if(!isNaN(date.getTime())){
			resultDate = date.toLocaleDateString();
		}
		//var objFat = { "nomeMensagem": 'EV_FaturamentoContainer', "tipoMensagemId": 233, "provedorId": 73 };
		//var coQueryDynamic = getCoQueryObjectDynamic(objFat, KDView.kdNameJobConfig);
		var link = "/tosp/BillEmap/billingContainer";			
		var array = [{ "key": "Object", "value": { "dataFaturamento": resultDate }}];
		var coQueryDynamic = getCoQueryObjectDynamicMultiple(array);					
		$scope.requisicao.post(link, coQueryDynamic, (data) => {
			if (existMessageWithType(data, "kdInformation")) {
				mostrarMensagem(data, "kdInformation");
			}
			if (existMessageWithType(data, "kdWarning")) {
				mostrarMensagem(data, "kdWarning");
			}
			console.log(data);
		});		
	}
	
	$scope.executarJobEmap2 = function(){
		var link = "/tosp/EMAPASM/tratarASM";		
		var jobName = $scope.mensagem.jobName;
		
		if(!jobName){
			mostrarMensagem('JOB NAO INFORMADO', "kdError");
			return;
		}
		
		var objeto = { jobName };			
		var coQueryDynamic = getCoQueryObjectDynamic(objeto, KDView.kdNameJobConfig);
	
		$scope.requisicao.post(link, coQueryDynamic, function(data){
			console.log(data);
			//mostrarMensagem(data, 'kdInformation');	// 👈 aqui muda	 	
		}, function(data){
			console.log(data);
			//mostrarMensagem(data, 'kdError')
		});
	}
	
	$scope.executarJobEmap = function() {
		var link = "/tosp/EMAPASM/tratarASM";
		var jobName = $scope.mensagem.jobName;
		
		if(!jobName){
			mostrarMensagem('JOB NAO INFORMADO', "kdError");
			return;
		}
		
		var objeto = { jobName };			
		var coQueryDynamic = getCoQueryObjectDynamic(objeto, KDView.kdNameJobConfig);
		
		let comessage = $.fn.comessagebox({
			mensagem: " <img src=\"../tosp/foundation/core/web/img/blue_loader.gif\" class=\"apl-img-loading\"/> <span class=\"apl-c-loding\">Carregando...</span>"
		});
		
	    fetch(link, {method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(coQueryDynamic)
	    }).then(function (response) {
	        return response.text();
	    }).then(function (texto) {
			comessage.close();
	        mostrarMensagem(texto, "kdWarning");	       
	    }).catch(function (erro) {
			comessage.close();
        	mostrarMensagem(erro.message, 'kdError');
    	});;
		
	}

	$scope.testarQuery = function() {		
		var link = "/tosp/ManutenirGetin/testarQuery";		
		var coQueryDynamic = getCoQueryObjectDynamic($scope.mensagem, KDView.kdName);
		$scope.requisicao.post(link, coQueryDynamic, function(data){
			if (existMessageWithType(data, "kdInformation")) {
				mostrarMensagem(data, "kdInformation");
			}
			if (existMessageWithType(data, "kdWarning")) {
				mostrarMensagem(data, "kdWarning");
			}
			console.log(data);
		});		
	}
	
	$scope.carregaPerfil();
}]);