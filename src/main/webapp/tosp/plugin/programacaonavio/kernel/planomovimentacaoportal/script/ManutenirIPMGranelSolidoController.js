configureApp('/ManutenirIPMGranelSolidoPortal', '/tosp/tosp/plugin/programacaonavio/kernel/planomovimentacaoportal/view/ManutenirIPMGranelSolido.jsp', 'ManutenirIPMGranelSolidoController', '');

tospApp.controller('ManutenirIPMGranelSolidoController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {


	// ======================================================================================
	// Inicialização
	// ======================================================================================

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$scope.gridOptions.cbRowSelectionChanged = function(row, event){
		var ipmGranelSolido = $scope.gridOptions.getSelectedElement();
		
		KDFilterParamsOperadorModalPedidoAtracacao.pedidoAtracacaoId = ipmGranelSolido.pedidoAtracacaoId;		
		KDFilterParamsGrupoMercadoria.transporteMovimentoId = ipmGranelSolido.viewTransporteMovimentoId;
		$scope.limparGridsSecundarias();		
	}
	
	$scope.limparGridsSecundarias = function(){
		$scope.gridOptionsSequenciamento.data = [];
	}

	//Função para limpar todas as grids
	$scope.limparTodasAsGrids = function(){
		$scope.lFiltro.limparFiltro();
		$scope.gridOptionsSequenciamento.data = [];
	}

	
	$scope.pesquisarPlano = function(){
		$scope.lFiltro.filtrar();
	}

	$scope.ativarPainelEditarExcluir = function(acao){
		$scope.planoMovimentacao = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid		
		if ($scope.planoMovimentacao != null && $scope.planoMovimentacao != undefined) {			
			$scope.gerarCamposNCMeMarca($scope.planoMovimentacao.pedidoAtracacaoId, true);
			
		}
		$scope.lPainel.ativar(acao);
	}

	$scope.requisicao.get(KDLink.kdListarOperacoesModais, function(data){
		$scope.operacoesModais = getEnums(data);
	});

	/* ##################################################################################### */ 
	$scope.gerarCamposNCMeMarca = function(pedidoAtracacaoId, edicao){
			if(pedidoAtracacaoId){
				KDFilterParamsMarcasNCM.pedidoAtracacaoId = pedidoAtracacaoId;
				var coQueryObjectDynamic = getCoQueryObjectDynamic(KDFilterParamsMarcasNCM, KDView.kdFilterPedidoAtracacao);
				$scope.requisicao.post(KDLink.kdBuscarMarcasNCM, coQueryObjectDynamic, function(data){				
					var entidades = getEntities(data, KDEntity.kdNameExMarcasNcmsGranel);
					console.log(entidades.length);
					$scope.NCMs =_.uniq(entidades, function(item, key, ncmId) { 
						return item.ncmId;
					});
					if(edicao && pedidoAtracacaoId)
						$scope.changedNCM(KDFilterParamsMarcasNCM.pedidoAtracacaoId);
				});	
			}else{
				$('#selectMarca').html('');
				$('#selectNCM').html('');
			}	
	}
	
	$scope.changedNCM = function(pedidoAtracacaoId) {
		$('#selectMarca').html('');
		KDFilterParamsMarcasNCM.pedidoAtracacaoId = pedidoAtracacaoId;		
		var coQueryObjectDynamic = getCoQueryObjectDynamic(KDFilterParamsMarcasNCM, KDView.kdFilterPedidoAtracacao);
		$scope.requisicao.post(KDLink.kdBuscarMarcasNCM, coQueryObjectDynamic, function(data){
			var entidades = getEntities(data, KDEntity.kdNameExMarcasNcmsGranel);			
			$scope.Marcas =_.uniq(entidades, function(item, key, marca) { 
				return item.marca;
			});	
		});	
	}



	//Limpar valor no autocomplete


	//fim do filtro do ncm

	// Autocomplete Pedido Manutenir	
	$scope.setClearPedidoAtracacaoFunc = function(directiveFn){$scope.clearfilterpedidoAtracacaoId = directiveFn;};
	$scope.setTextPedidoAtracacaoFunc = function(directiveFn) {$scope.setfilterpedidoAtracacaoId = directiveFn;};	
	
	$scope.setClearPedidoAtracacaoFuncProc = function(directiveFn) {$scope.clearpedidoAtracacaoIdProcessamento = directiveFn;};
	$scope.setTextPedidoAtracacaoFuncProc  = function(directiveFn) {$scope.setpedidoAtracacaoIdProcessamento = directiveFn;};
	
	// Autocomplete Pedido Cadastro	
	$scope.setClearPedidoAtracacaoFuncCad = function(directiveFn) {$scope.clearpedidoAtracacaoId = directiveFn;};
	$scope.setTextPedidoAtracacaoFuncCad  = function(directiveFn) {$scope.setpedidoAtracacaoId = directiveFn;};

	// Autocomplete Pedido Validar
	$scope.setClearPedidoAtracacaoFuncVal = function(directiveFn) {$scope.clearpedidoAtracacaoIdValidacao = directiveFn;};
	$scope.setTextPedidoAtracacaoFuncVal  = function(directiveFn) {$scope.setpedidoAtracacaoIdValidacao = directiveFn;};

	// Autocomplete Pedido Aprovar
	$scope.setClearPedidoAtracacaoFuncApv = function(directiveFn) {$scope.clearpedidoAtracacaoIdAprovacao = directiveFn;};
	$scope.setTextPedidoAtracacaoFuncApv  = function(directiveFn) {$scope.setpedidoAtracacaoIdAprovacao = directiveFn;};

	// Autocomplete Pedido Reprovar
	$scope.setClearPedidoAtracacaoFuncRpv = function(directiveFn) {$scope.clearpedidoAtracacaoIdReprovacao = directiveFn;};
	$scope.setTextPedidoAtracacaoFuncRpv  = function(directiveFn) {$scope.setpedidoAtracacaoIdReprovacao = directiveFn;};
	

	$scope.autocompletePedidoAtracacao = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPedidoAtracacao,
		aDynEntityParams : KDFilterParamsPedidoAtracacao,
		aEntityDTOName   : KDEntity.kdSimpleNamePedidoAtracacao,
		aAction 		 : KDLink.kdBuscarPedidoAtracacao,
		aTitle           : "viewnavioId",
		aDescription     : "viewdescricao",
		aSearchfield     : "nomeNavio",		
	});

	$scope.autocompletePedidoAtracacaoCadastro = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPedidoAtracacao,
		aDynEntityParams : KDFilterParamsPedidoAtracacao,
		aEntityDTOName   : KDEntity.kdSimpleNamePedidoAtracacao,
		aAction 		 : KDLink.kdBuscarPedidoAtracacao,
		aTitle           : "viewnavioId",
		aDescription     : "viewdescricao",
		aSearchfield     : "nomeNavio",	
		aOnChange		 : function(pedidoAtracacao){
			if(pedidoAtracacao!=null){
				$scope.gerarCamposNCMeMarca(pedidoAtracacao.id, false);
			}			
		}
	});

//	cadastro do ncm

	$scope.setClearNCMFuncCad = function(directiveFn) {
		$scope.clearncmId= directiveFn;
	};

	$scope.setTextNCMFuncCad = function(directiveFn) {
		$scope.setncmId = directiveFn;
	};

	function currencyToDouble(prId) {
		var lVal = String($(prId).cleanVal());
		if (lVal.length == 1)
			return '0.0' + lVal;
		else if (lVal.length == 2)
			return '0.' + lVal;
		else
			return [lVal.slice(0, lVal.length - 2), '.', lVal.slice(lVal.length - 2)].join('');
	}		
	
	$('#manutenirCadastro').on('show', function() {
		var list = $(".money2");		
		for(i = 0 ; i < list.length ; i ++){
			var jQryObj = $(list[i]);// convertendo o objeto para ser manipulado como 	 			
			var lVal = jQryObj.val();			
			if (lVal != undefined && lVal != "") {// Oracle nao grava .00 nao significativos, por isso tratamos o caso aqui
				var lSplit = lVal.split(".");
				if (lSplit.length == 1)
					jQryObj.val(lVal + '00');
				else if (lSplit.length == 2) {
					var lDecimais = lSplit[1];
					if (lDecimais.length == 1)
						jQryObj.val(lSplit[0] + lSplit[1] + '0');
					else
						jQryObj.val(lSplit[0] + lSplit[1]);
				}
				jQryObj.keyup();
			}			 
		}		
	});

	$scope.envioFormularioCadastro= function(){
		
		if($scope.entidade.peso){
			$scope.entidade.peso = parseFloat(currencyToDouble('#edPesoPlano'));			
		}	
		
		$scope.lForm.ok();		
		$scope.lFiltro.filtrar();
		$scope.limparGridsSecundarias();
	}

	//	========================================================
	//INICIO DA SEGUNDA GRID
	//========================================================

	//Iniciando o objeto de Sequenciamento
	// Declaração da grid de Sequenciamento
	$scope.gridOptionsSequenciamento = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsSequenciamento, // definido no jsp manutenir, são os colunas que vão aparecer na segunda grid
		aGridApi : $scope.gridApi,
		aUnique : false, // selecionar somente  um campo
		aTitle : KDView.kdNameSequenciamento,
		aCbRowSelectionChanged:function(e){console.log(e);}// definido no jsp manutenir, é o nome que vai aparecer no relatório exportado pela grid
	});
	
	$scope.entidadeSequenciamento = {};
	$scope.entidadeSequenciamentoAlterar = {};


	// Declaração do filtro
	$scope.lFiltroSequenciamento = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsSequenciamento // grid que esse filtro vai preecher ao fazer a consulta
	});

	
	// Declaração da interação dos botões com a grid
	$scope.lPainelSequenciamento = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsSequenciamento // grid que vai representar as ações
	});

	// Limpa os dados da grid
	$scope.gridOptionsSequenciamento.data = [];


	// função chamada pelo botão de carregar da tela, faz a validação se a primeira grid tem item selecionado
	var eaCarregarSequenciamento = $.fn.elementoAcao({aCallback : function() {
		var ipmGranelSolido = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid

		if (!ipmGranelSolido) {
			mostrarMensagem(KDMessage.kdSelecionarPlanoMovimentacao, 'kdInformation');
			return false;
		}
		KDFilterParamsSequenciamento.ipmGranelSolidoId = ipmGranelSolido.id;
		$scope.filtrarSequenciamento();
	}});
		// faz o ligação do botão de carregar com a função cadastrada a cima
	$scope.lPainelSequenciamento.adicionarAcao('carregar', eaCarregarSequenciamento, '');
	
	// utilizada pelo botão de carregar, proximo e anterior para atualizar a grid
	$scope.filtrarSequenciamento = function(next) {		
		if(KDFilterParamsSequenciamento.ipmGranelSolidoId){
			$scope.lFiltroSequenciamento.filtrarEntidade(KDLink.kdFiltrarSequenciamento, KDFilterParamsSequenciamento, KDView.kdFilterSequenciamento, KDEntity.kdNameSequenciamento, next)
			$scope.gridOptionsSequenciamento.data = [];
		}
	}

	// passado como segundo parametro no botão de incluir para, será executado ao  clicar  no botão
	$scope.preparaSequenciamento = function() {

		var ipmGranelSolido = $scope.gridOptions.getSelectedElement();
		if (!ipmGranelSolido) {
			mostrarMensagem(KDMessage.kdSelecionarPlanoMovimentacao, 'kdInformation');
			return false;
		}
		$scope.entidadeSequenciamento.ipmGranelSolidoId = ipmGranelSolido.id;		
		$scope.entidadeSequenciamento.pedidoAtracacaoId =  ipmGranelSolido.pedidoAtracacaoId;
		$scope.entidadeSequenciamento.peso = parseFloat(currencyToDouble('#edInitialPesoSeq'));
		return $scope.entidadeSequenciamento;
	}
	
	$scope.incluirSequenciamento = function()
	{
		$scope.preparaSequenciamento();
		$scope.requisicao.post(KDLink.kdIncluirSequenciamento, getCoQueryObject(KDEntity.kdNameSequenciamento, $scope.entidadeSequenciamento), function(data)
				{
			if(existMessageWithType(data, "kdError")) {				
				mostrarMensagem(data, "kdError");
			}
			$scope.lPainelSequenciamento.ativar('carregar');
			$scope.entidadeSequenciamento = {};
		});
	}

	$scope.excluirSequenciamento = function(){
		var sequenciamento = $scope.gridOptionsSequenciamento.getSelectedElement();		
		if (!sequenciamento) {
			mostrarMensagem(KDMessage.kdSelecionarIPMGSSequenciamento, 'kdInformation');
			return false;
		}
		$scope.requisicao.post(KDLink.kdExcluirSequenciamento, getCoQueryObject(KDEntity.kdNameSequenciamento, sequenciamento), function(data)
				{			
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {				
				$scope.gridOptionsSequenciamento.removeSelectedElements();
			}			
		});
	}

	// =======================================================================================
	// VALIDAR PLANO MOVIMENTAÇÃO
	// ======================================================================================
	$scope.validacaoplano = {  };
	
	$scope.popupValidarPlano = function() {

		$("#edxPedidoAtracacaoValidar_value").val('');
		$("#validarPlanoMovimentacao").modal('toggle');
	}

	$scope.lForm.validarPlano = function(){				
		var validacao = $scope.validacaoplano;
		var coQueryObject = getCoQueryObject(KDEntity.kdNameItemPlanoMovimentacao, validacao);		
		$scope.requisicao.post(KDLink.kdValidarPlano, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {
				mostrarMensagem(KDMessage.kdSucessoValidarPlano, "kdInformation");	
				if($scope.gridOptions.data.length>0){
					$scope.pesquisarPlano();
				}				
				$scope.popupValidarPlano();
			}

		});	
	}	

	

	
	$scope.carregaPerfil = function(){
		$scope.requisicao.post(KDLink.kdBuscarClienteLogado, getCoQueryObjectDynamic({}, ""), function(data){
			var entities = getEntities(data, KDEntity.kdNameClienteLogado); // getName do entidade clienteDTO
			if(entities != undefined && entities != null && entities.length > 0){
				var clienteLogado = entities[0];
				if(clienteLogado.viewPerfil.indexOf("AGENCIA") != -1){
					KDFilterParamsPedidoAtracacao.agenciaId = clienteLogado.id; 
					KDFilterParams.agenciaId= clienteLogado.id;
					return;
				}
			}
			KDFilterParamsPedidoAtracacao.agenciaId = null;
			KDFilterParams.agenciaId= null;
		});
	}

	$scope.carregaPerfil();

} ]);


