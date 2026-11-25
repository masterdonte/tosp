configureApp('/ManutenirMarcacaoManobra', '/tosp/tosp/plugin/programacaonavio/kernel/planomanobra/view/ManutenirMarcacaoManobra.jsp', 'ManutenirMarcacaoManobraController', '');
tospApp.controller('ManutenirMarcacaoManobraController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {
		
	$scope.acaoManobra = null;
	
	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$scope.carregaPerfil = function(){
		$scope.requisicao.get(KDLink.kdBuscarUsuarioLogado, function(data){
			let user = getEntities(data, KDEntity.kdNameUsuarioEmap)[0];			
			user.perfis = user.perfisUsuario.split(",");
					
			$scope.hasPerm = user.perfis.includes('COORDENADOR CCO');
			$scope.hasPerm ||= user.perfis.includes('ADMINISTRADOR');
			//console.log(user);
			$scope.userinterno = true;				
			if(user.perfisCliente){//Se é usuário externo					
				$scope.userinterno = false;					
				var perfisCliente = user.perfisCliente.split(",");
				if(perfisCliente.includes("AGENCIA"))
					KDFilterParamsPedidoAtracacao.agenciaId = user.clienteId;									
			}							
		});
	}
	
	$scope.carregaPerfil();
		
	$scope.requisicao.get(KDLink.kdListarEstadosManobra, function(data){ $scope.estados = getEnums(data); });
	$scope.requisicao.get(KDLink.kdListarTiposManobra, function(data)  { $scope.manobras = getEnums(data);});
	$scope.requisicao.get(KDLink.kdBordo, function(data){$scope.bordos = getEnums(data);});
	$scope.requisicao.get(KDLink.kdListarMotivosDesatracacao, function(data){$scope.motivosDesatracacao = getEnums(data);});
	$scope.requisicao.get(KDLink.kdBuscarCabecos,  function(data){$scope.cabecos = getEntities(data, KDEntity.kdNameCabecos);});
	
	$scope.requisicao.get(KDLink.kdListarMotivosCancelamento, function(data){
		$scope.motivosCancelamento = data;
	});
		
	$scope.requisicao.post(KDLink.kdBuscarEmpresaAmarracao, getCoQueryObjectDynamic({tipo: 2}, KDView.kdFilterEmpresa), function(data){
		$scope.empresasAmarracao = getEntities(data, KDEntity.kdNameEmpresa);
	});
	
	$scope.requisicao.get(KDLink.kdListarDirecoes, function(data){
		$scope.direcoes = getEnums(data);
		$scope.direcoes.pop();
		$scope.direcoes.pop();		
	});
	
	$scope.gridOptions.cbRowSelectionChanged = function(row, event){		
		$scope.limparGridsSecundarias();
		$scope.entidade = new Object();			
		$scope.isAbordo = $scope.isEfetivado = $scope.isCancelado = $scope.isDesatracacao = null; 	
	}
	
	$scope.limparGridsSecundarias = function(){
		$scope.gridOptionsRebocadorManobra.data = [];
	}
	
	$scope.pesquisarComFiltro = function(){		
		if (!$scope.userinterno && !$scope.filterpedidoAtracacaoId) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdWarning');
			return false;
		}
		$scope.limparGridsSecundarias();
		$scope.lFiltro.filtrar();
	}
	
	$scope.prepareEditar = function(){
		var marcacao = $scope.gridOptions.getSelectedElement();
		if (!marcacao) {
			mostrarMensagem(KDMessage.kdSelecionarMarcacaoManobra, 'kdWarning');
			return false;
		}
		//PROPOSTO(0), VALIDADO(1), REPROVADO(2), APROVADO(3), ABORDO(4), EFETIVADO(5), CANCELADO(6)
		$scope.entidade    = marcacao;
		$scope.isAbordo    = marcacao.estado == 4;    //4 = ABORDO
		$scope.isEfetivado = marcacao.estado == 5; //5 = EFETIVADO
		$scope.isCancelado = marcacao.estado == 6; //5 = EFETIVADO
		$scope.isDesatracacao = (marcacao.tipoManobra == kdDesatracacao || marcacao.tipoManobra == kdDesatracacaoFundeio);
	
		return $scope.entidade;					
	}
	
	$scope.limparTodasAsGrids = function(){
		$scope.lFiltro.limparFiltro();
		$scope.limparGridsSecundarias();
	}
	
	$scope.togglePopup = (popup) => {$(popup).modal('toggle');}	
	
	$scope.prepareIncluir = function(){
		let object = new Object();
		return object;	
	}
	
	$scope.setClearPedidoAtracacaoFunc = function(directiveFn){$scope.clearfilterpedidoAtracacaoId = directiveFn;};
	$scope.setTextPedidoAtracacaoFunc = function(directiveFn) {$scope.setfilterpedidoAtracacaoId = directiveFn;};		
	$scope.setClearPedidoAtracacaoFuncCad = function(directiveFn) {$scope.clearpedidoAtracacaoId = directiveFn;};
	$scope.setTextPedidoAtracacaoFuncCad  = function(directiveFn) {$scope.setpedidoAtracacaoId = directiveFn;};
	
	$scope.autocompletePedidoAtracacao = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPedidoAtracacao,
		aDynEntityParams : KDFilterParamsPedidoAtracacao,
		aEntityDTOName   : KDEntity.kdNamePedidoAtracacao,
		aAction 		 : KDLink.kdBuscarPedidoAtracacao,
		aTitle           : "viewnavioId",
		aDescription     : "viewdescricao",
		aSearchfield     : "nomeNavio"
	});
	
	$scope.autocompletePedidoAtracacaoCad = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPedidoAtracacao,
		aDynEntityParams : KDFilterParamsPedidoAtracacaoCad,
		aEntityDTOName   : KDEntity.kdNamePedidoAtracacao,
		aAction 		 : KDLink.kdBuscarPedidoAtracacao,
		aTitle           : "viewnavioId",
		aDescription     : "viewdescricao",
		aSearchfield     : "nomeNavio",
		aOnChange		 : (dto) => { $scope.entidade.viewfluxoGrupoId = (dto)? dto.viewfluxoGrupoId: '';}
	});
	
	$scope.setClearFluxoGrupoDestino = function(directiveFn){$scope.clearfluxoGrupoDestinoId = directiveFn;};			    
	$scope.setTextFluxoGrupoDestino = function(directiveFn){$scope.setfluxoGrupoDestinoId = directiveFn;};	
	$scope.autocompleteFluxoGrupo = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterFluxoGrupo,
		aDynEntityParams : KDFilterParamsFluxoGrupo,
		aEntityDTOName : KDEntity.kdNameFluxoGrupo,
		aAction : KDLink.kdBuscarFluxoGrupo,
		aTitle: "nome",
		aDescription: "view",
		aSearchfield: "nome"		
	});
	
	$scope.setClearPraticoFunc = function(directiveFn){$scope.clearpraticoId = directiveFn;};
	$scope.setTextPraticoFunc = function(directiveFn){$scope.setpraticoId = directiveFn;};
	$scope.autocompletePratico = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterEmpresaObjeto,
		aDynEntityParams : KDFilterParamsPratico,
		aEntityDTOName : KDEntity.kdNameEmpresaObjeto,
		aAction : KDLink.kdBuscarEmpresaObjeto,
		aTitle: "nome",
		aDescription: "id",
		aSearchfield: "nome"		
	});
	
	$scope.prepareCancelarReprovar = function(acao) {				
		$scope.entidade = $scope.gridOptions.getSelectedElement();
		if (!$scope.entidade) {
			mostrarMensagem(KDMessage.kdSelecionarMarcacaoManobra, 'kdWarning');
			return false;
		}
		$scope.acaoManobra = acao;
		$scope.tipoCancelamento = null;
		$scope.motivo = null;		
		$scope.togglePopup("#reprovarCancelarManobra");
	}
	
	$scope.efetivarCancelarReprovar = function() {	
		
		if(isNaN(parseInt($scope.tipoCancelamento))) {
			mostrarMensagem('Tipo de cancelamento não informado', 'kdWarning');
			return false;
		}
		
		if(!$scope.motivo) {
			mostrarMensagem(KDMessage.kdMotivoIndefinido, 'kdWarning');
			return false;
		}	
		
		$scope.tratarMarcacaoManobra($scope.acaoManobra);// por ir por aqui ou diretamente
		$scope.togglePopup("#reprovarCancelarManobra");
	}
	
	$scope.prepareInformarPOB = function() {
		$scope.dataPOB = null;
		var marcacao = $scope.gridOptions.getSelectedElement();
		
		if (!marcacao) {
			mostrarMensagem(KDMessage.kdSelecionarMarcacaoManobra, 'kdWarning');
			return false;
		}
		
		if(![3,4].includes(marcacao.estado)){// se nao for aprovado ou abordo, nao permitir informar o pratico a bordo. Agora deve ser possivel atualizar o pratico a bordo
			mostrarMensagem(KDMessage.kdOperacaoNaoPermitida, 'kdWarning');
			return false;
		}
	
		$scope.entidade = marcacao;
		$scope.togglePopup("#pobPopup");
	}

	$scope.informarPOB = function(){
		if($scope.dataPOB == undefined || $scope.dataPOB == ""){
			mostrarMensagem(KDMessage.kdABordoPOBNaoPreenchido, 'kdWarning');
			return false;
		}
		
		var marcacao = {...$scope.entidade}; // copiando o objeto
		marcacao.abordoPOB = $scope.dataPOB;
		var coQueryObject = getCoQueryObject(KDEntity.kdName, marcacao);
		
		$scope.requisicao.post(KDLink.kdPraticoABordo, coQueryObject, function(data) {
			$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));
			$scope.limparGridsSecundarias();	
			$scope.togglePopup("#pobPopup");
		});
	}
	
	$scope.prepareEfetivarManobra = function() {	
		$scope.marcacaoaux = {};
		
		$("#edxPratico_value").val('');
		
		var entidade = $scope.gridOptions.getSelectedElement();		
		if (!entidade) {
			mostrarMensagem(KDMessage.kdSelecionarMarcacaoManobra, 'kdWarning');
			return false;
		}				
		if(entidade.efetivacaoManobra != null){
			mostrarMensagem(KDMessage.kdDadosEfetivosInformados, 'kdWarning');
			return false;
		}
		
		$scope.isDesatracacao = (entidade.tipoManobra == kdDesatracacao || entidade.tipoManobra == kdDesatracacaoFundeio);
		$scope.isDisabled = (entidade.tipoManobra == kdDesatracacao) ? true : false;		
		$scope.marcacaoaux = {...entidade};
				
		if (entidade.tipoManobra == kdShift) {
			$scope.marcacaoaux.viewfluxoGrupoId = entidade.viewfluxoGrupoDestinoId;
		}
		
		if(entidade.tipoManobra != kdAtracacao){		
			var paramsTemp = {"pedidoAtracacaoId" : entidade.pedidoAtracacaoId, "estadoDiferenteDe" : kdMarcacaoEstadoCancelado};										
			var queryObjectDynamic = getCoQueryObjectDynamic(paramsTemp, KDView.kdFilter);
			$scope.requisicao.post(KDLink.kdFiltrar, queryObjectDynamic, function(data){
				var manobras = getEntities(data, KDEntity.kdName);
				if(manobras != null && manobras.length > 1 ){									
					$scope.marcacaoaux.cabecoProaIdLan      =  manobras[1].cabecoProaIdLan;
					$scope.marcacaoaux.cabecoProaQtdLan     =  manobras[1].cabecoProaQtdLan;    
					$scope.marcacaoaux.cabecoPopaIdLan      =  manobras[1].cabecoPopaIdLan;   
					$scope.marcacaoaux.cabecoPopaQtdLan     =  manobras[1].cabecoPopaQtdLan;    
					$scope.marcacaoaux.cabecoProaIdTra      =  manobras[1].cabecoProaIdTra;   
					$scope.marcacaoaux.cabecoProaQtdTra     =  manobras[1].cabecoProaQtdTra;    
					$scope.marcacaoaux.cabecoPopaIdTra      =  manobras[1].cabecoPopaIdTra;   
					$scope.marcacaoaux.cabecoPopaQtdTra     =  manobras[1].cabecoPopaQtdTra;    
					$scope.marcacaoaux.cabecoProaIdEsp      =  manobras[1].cabecoProaIdEsp;   
					$scope.marcacaoaux.cabecoProaQtdEsp     =  manobras[1].cabecoProaQtdEsp;    
					$scope.marcacaoaux.cabecoPopaIdEsp      =  manobras[1].cabecoPopaIdEsp;   
					$scope.marcacaoaux.cabecoPopaQtdEsp     =  manobras[1].cabecoPopaQtdEsp;
					$scope.marcacaoaux.posicaoCabecoIdProa  =  manobras[1].posicaoCabecoIdProa; 
					$scope.marcacaoaux.posicaoDirecaoProa   =  manobras[1].posicaoDirecaoProa;
					$scope.marcacaoaux.posicaoDistanciaProa =  manobras[1].posicaoDistanciaProa;
					$scope.marcacaoaux.posicaoCabecoIdPopa  =  manobras[1].posicaoCabecoIdPopa; 
					$scope.marcacaoaux.posicaoDirecaoPopa   =  manobras[1].posicaoDirecaoPopa;
					$scope.marcacaoaux.posicaoDistanciaPopa =  manobras[1].posicaoDistanciaPopa;
					
					$scope.marcacaoaux.caladoEntrada = manobras[1].caladoEntrada ;
					$scope.marcacaoaux.caladoSaida   = manobras[1].caladoSaida
					$scope.marcacaoaux.tipoAmarracao = manobras[1].tipoAmarracao ;
				}
			});				
		}	
		$scope.togglePopup("#efetivarManobraPopup");
	}
	
	$scope.efetivarManobra = function(){						
		var coQueryObject = getCoQueryObject(KDEntity.kdName, $scope.marcacaoaux);			
		$scope.requisicao.post(KDLink.kdEfetivarManobra, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {							
				$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));
				$scope.limparGridsSecundarias();
			}
			$scope.togglePopup("#efetivarManobraPopup");
		});
	}
	
	$scope.tratarMarcacaoManobra = function(operacao){	
		const selecionado = $scope.gridOptions.getSelectedElement();
		
		let marcacaoManobra = selecionado ? { ...selecionado } : null;
	
		if (!marcacaoManobra) {
			mostrarMensagem(KDMessage.kdSelecionarMarcacaoManobra, 'kdWarning');
			return false;
		}	
		
		var acao = null;
				
		if(operacao == 'validar' )
			acao = KDLink.kdValidarManobra;
		else if(operacao == 'aprovar' )
			acao = KDLink.kdAprovarManobra;
		else if(operacao == 'reprovar'){
			acao = KDLink.kdReprovarManobra;
			marcacaoManobra.motivo = $scope.motivo;
		}else if(operacao == 'cancelar'){
			acao = KDLink.kdCancelarManobra;
			marcacaoManobra.motivo = $scope.motivo;
			marcacaoManobra.tipoCancelamento = $scope.tipoCancelamento;
		}else{
			mostrarMensagem(KDMessage.kdOperacaoInvalida, 'kdInformation');
			return false;
		}

		var coQueryObject = getCoQueryObject(KDEntity.kdName, marcacaoManobra);
		$scope.requisicao.post(acao, coQueryObject, function(data) {									
			var objeto = getEntities(data, KDEntity.kdName);							
			$scope.gridOptions.alterar(objeto);
			$scope.limparGridsSecundarias();
			mostrarMensagem(KDMessage.kdOperacaoSucesso, 'kdInformation');						
		});				
	}
	
	$scope.mudarDesatracacao = function(){
		
	    var maneuver = $scope.gridOptions.getSelectedElement();
		if (!maneuver) {
			mostrarMensagem(KDMessage.kdSelecionarMarcacaoManobra, 'kdWarning');
			return false;
		}
		
		if (!maneuver.desatracacao) {
			mostrarMensagem(KDMessage.kdApenasOperacaoDesatracacao, 'kdWarning');
			return false;
		}
		
		let linkManobra, manobraOri, manobraDes;
		if(maneuver.tipoManobra == kdDesatracacao){
			manobraOri  = strDesatracacao;
			manobraDes  = strDesatracacao + '-FUNDEIO';
			linkManobra = KDLink.kdDesatracarDefinitivoFundeio;
		}else{			
			manobraOri = strDesatracacao + '-FUNDEIO';
			manobraDes = strDesatracacao;
			linkManobra = KDLink.kdDesatracarFundeioDefinitivo;
		} 
		const message =  `Deseja alterar a manobra de <b>${manobraOri}</b> para <b>${manobraDes}</b>?`;
		$scope.lConfirmBox.open(KDMessage.kdConfirmacao, message, function(){			
			var coQueryObject = getCoQueryObject(KDEntity.kdName, maneuver);			
			$scope.requisicao.post(linkManobra, coQueryObject, function(data) {					
				$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));
				mostrarMensagem(KDMessage.kdOperacaoSucesso, 'kdInformation');					
			});			
		 });				  		
	}
	//-----------------------------DADOS DA SEGUNDA GRID-----------------------------//	
	$scope.entidadeRebocadorManobra = {};		
	$scope.gridOptionsRebocadorManobra = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsRebocadorManobra,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdNameRebocadorManobra
	});
	
	$scope.lFiltroRebocadorManobra = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsRebocadorManobra
	});

	$scope.lPainelRebocadorManobra = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsRebocadorManobra
	});

	$scope.gridOptionsRebocadorManobra.data = [];
	
	$scope.setClearRebocador = function(directiveFn){$scope.clearentidadeRebocadorManobra = directiveFn;};
	$scope.setTextRebocador = function(directiveFn){$scope.setentidadeRebocadorManobra = directiveFn;};		
	$scope.autocompleteRebocador = new $.fn.autocomplete({ // autocomplete de rebocador
		aDynEntityName :   KDView.kdFilterEmpresaObjeto,
		aDynEntityParams : KDFilterParamsRebocador,
		aEntityDTOName :   KDEntity.kdNameEmpresaObjeto,
		aAction : 		   KDLink.kdBuscarEmpresaObjeto,
		aTitle:       "nome",
		aDescription: "id",
		aSearchfield: "nome"		
	});

	var eaIncluirRebocadorManobra = $.fn.elementoAcao({aCallback : function() {
		
		var marcacaoManobra = $scope.gridOptions.getSelectedElement();
		if (!marcacaoManobra) {
			mostrarMensagem(KDMessage.kdSelecionarMarcacaoManobra, 'kdInformation');
			return false;
		}	
		
		if(!$scope.entidadeRebocadorManobra.rebocadorId){
			mostrarMensagem(KDMessage.kdSelecionarRebocadorManobra, 'kdInformation');
			return false;	
		}
		
		$scope.entidadeRebocadorManobra.marcacaoManobraId = marcacaoManobra.id;
		
		var coQueryObject =  getCoQueryObject(KDEntity.kdNameRebocadorManobra, $scope.entidadeRebocadorManobra);
		$scope.requisicao.post(KDLink.kdIncluirRebocadorManobra, coQueryObject, function(data){										
			var rebocador = getEntities(data, KDEntity.kdNameRebocadorManobra);
			$scope.gridOptionsRebocadorManobra.incluir(rebocador);
			$scope.clearentidadeRebocadorManobra();				
    	});		
	}});
	
	var eaExcluirRebocadorManobra = $.fn.elementoAcao({aCallback : function() {
		var rebocadorManobra = $scope.gridOptionsRebocadorManobra.getSelectedElement();		
		if (!rebocadorManobra) {
			mostrarMensagem(KDMessage.kdSelecionarRebocadorManobra, 'kdInformation');
			return false;
		}
			
		var coQueryObject =  getCoQueryObject(KDEntity.kdNameRebocadorManobra, rebocadorManobra)
		$scope.requisicao.post(KDLink.kdExcluirRebocadorManobra, coQueryObject, function(data){
			$scope.gridOptionsRebocadorManobra.removeSelectedElements();
    	});		
	}});

	var eaCarregarRebocadorManobra = $.fn.elementoAcao({aCallback : function() {
		var marcacaoManobra = $scope.gridOptions.getSelectedElement();
		if (!marcacaoManobra) {
			mostrarMensagem(KDMessage.kdSelecionarMarcacaoManobra, 'kdInformation');
			return false;
		}		
		KDFilterParamsRebocador.marcacaoManobraId = marcacaoManobra.id;
		$scope.filtrarRebocadorManobra();		
	}});
	
	$scope.filtrarRebocadorManobra = function(next) {				
		if(KDFilterParamsRebocador.marcacaoManobraId){
			$scope.lFiltroRebocadorManobra.filtrarEntidade(KDLink.kdFiltrarRebocadorManobra, KDFilterParamsRebocador, KDView.kdFilterRebocadorManobra, KDEntity.kdNameRebocadorManobra, next)
			$scope.gridOptionsRebocadorManobra.data = [];
		}
	}
	
	$scope.lPainelRebocadorManobra.adicionarAcao('incluir_rebocador',  eaIncluirRebocadorManobra, '');
	$scope.lPainelRebocadorManobra.adicionarAcao('excluir_rebocador',  eaExcluirRebocadorManobra, '');
	$scope.lPainelRebocadorManobra.adicionarAcao('carregar_rebocador', eaCarregarRebocadorManobra, '');
}]);

/*
//console.log('DESATRACA&Ccedil;&Atilde;O');
	$scope.carregarDetalhes = function(){
		$scope.manobradetail = $scope.gridOptions.getSelectedElement();		
		if (!$scope.manobradetail) {
			mostrarMensagem(KDMessage.kdSelecionarMarcacaoManobra, 'kdWarning');
			return false;
		}
		$scope.togglePopup('#detalhesMarcacaoManobra');	
	}

	$scope.carregaPerfil = function(){
		$scope.requisicao.post(KDLink.kdBuscarClienteLogado, getCoQueryObjectDynamic({}, ""), function(data){
			var entities = getEntities(data, KDEntity.kdNameClienteLogado);
			if(entities && entities.length > 0){
				$scope.userinterno = false;
				var clienteLogado = entities[0];
				if(clienteLogado.viewPerfil.indexOf("AGENCIA") != -1)
					KDFilterParamsPedidoAtracacao.agenciaId = clienteLogado.id;
			}
		});
	}

	function atualizarMarcacaoProposto(marcacao){
		marcacao.viewestado = 'PROPOSTO';
		marcacao.estado = 0; //kdProposto
		var array = [marcacao];
		// var coQOTemp =  getCoQueryObject(KDEntity.kdName, marcacao); var array = getEntities(coQOTemp, KDEntity.kdName); 
		$scope.gridOptions.alterar(array);		
		$scope.gridOptions.selectRow(marcacao);
		$scope.filtrarRebocadorManobra(false);
	}
	$scope.gridOptionsRebocadorManobra.removeSelectedElements();
	$scope.gridOptionsRebocadorManobra.removeSelectedElements();
 	let estado1 = 3;
		 let estado2 = 4;
		 $scope.estados.forEach((a, b)=>{
			console.log(JSON.stringify(a) + " " + b);
		 });
		 console.log([3,4].includes(4));
		 //[3,4].includes(5)
*/