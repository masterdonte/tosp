configureApp('/ManutenirPassagemNivel', '/tosp/tosp/plugin/celulose/kernel/passagemnivel/view/ManutenirTremAutorizacaoAcesso.jsp', 'ManutenirTremAutorizacaoAcessoController', '');
tospApp.controller('ManutenirTremAutorizacaoAcessoController', ['$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope: $scope,
		initView: initView,
		$http: $http
	}));
			
	$scope.carregaPerfil = function(){
		$scope.requisicao.get(KDLink.kdBuscarUsuarioLogado, function(data){
			var entities = getEntities(data, KDEntity.kdNameUsuarioEmap);							
			$scope.user = entities[0];
			$scope.user.interno = !Boolean($scope.user.perfisCliente);
			$scope.user.perfis = $scope.user.perfisUsuario.split(",");			
			$scope.podeEditar = $scope.user.perfis.includes('TREM_PASSAGEM_NIVEL');
			$scope.podeEditar ||= $scope.user.perfis.includes('ADMINISTRADOR');					
			//console.log($scope.user);							
		});
	}
	
	$scope.carregaPerfil();

	$scope.filtrarPrincipal = function() {
		$scope.lFiltro.filtrar();
		$scope.gridOptionsTremPN.data = [];
	};

	$scope.limparTodasAsGrids = function() {
		$scope.lFiltro.limparFiltro();
		$scope.gridOptionsTremPN.data = [];
	};
	
	$scope.requisicao.get(KDLink.kdListarTipos, (data) => {
		$scope.tiposESM = getEnums(data);
	});
	
	$scope.requisicao.get(KDLink.kdListarEstados, (data) => {
		$scope.estados = getEnums(data);
	});
	
	$scope.requisicao.get(KDLink.kdListarSituacoes, (data) => {
		$scope.situacoesVagao = getEnums(data);
	});

	// Autocomplete Trem Movimento Cadastro	
	$scope.setClearTremMovimentoFuncCad = function(directiveFn) { $scope.cleartremMovimentoId = directiveFn; };
	$scope.setTextTremMovimentoFuncCad = function(directiveFn) { $scope.settremMovimentoId = directiveFn; };
	// Autocomplete Trem Moviemnto Manutenir	
	$scope.setClearTremMovimentoFunc = function(directiveFn) { $scope.clearfiltertremMovimentoId = directiveFn; };
	$scope.setTextTremMovimentoFunc = function(directiveFn) { $scope.setfiltertremMovimentoId = directiveFn; };
	$scope.setClearfiltercarrierId = function(directiveFunc) { $scope.clearfiltercarrierId = directiveFunc;};
	$scope.setClearUsuarioFunc = function(directiveFunc) {$scope.clearfilterusuarioId = directiveFunc;};

	// autocomplete trem movimento
	$scope.autocompleteTremMovimento = new $.fn.autocomplete({
		aDynEntityName: KDView.kdNameTransporteMovimento,
		aDynEntityParams: KDFilterParamsTremMovimento,
		aEntityDTOName: KDEntity.kdNameTransporteMovimento,
		aAction: KDLink.kdBuscarTremMovimento,
		aTitle: "nomeTransporte",
		aDescription: "nroMovimento",
		aSearchfield: "nomeTransporte",
	});

	// CARRIER
	$scope.autocompleteFiltroCarrier = new $.fn.autocomplete({
		aDynEntityName: KDView.kdFilterCarrier,
		aDynEntityParams: KDFilterParamsCarrier,
		aEntityDTOName: KDEntity.kdNameCarrier,
		aAction: KDLink.kdBuscarCarriers,
		aTitle: "nome",
		aDescription: "sigla",
		aSearchfield: "nome"
	});
	
	$scope.autocompleteUsuario = $.fn.autocomplete({
		 aDynEntityName   : KDView.kdFilterUsuario,
		 aDynEntityParams : KDFilterParamsUsuario,
		 aEntityDTOName   : KDEntity.kdNameUsuario,
		 aAction          : KDLink.kdListarUsuarios,
		 aTitle: "name",
		 aDescription: "email",
		 aSearchfield: "name"
	 }); 	

	$scope.prepareCadastrar = function() {
		$scope.entidade = new Object();
		return $scope.entidade;
	};

	$scope.abrirFecharPopup = function(popup) {
		$(popup).modal('toggle');
	};
	
	$scope.updatePeso = function() {
		$scope.entidade.peso = 0;
	};
			
	$scope.operacao = {//Checar como é feito na operacao janela como uma outra opcao de fazer essas chamadas
		aprovar:  { title: KDMessage.kdTitleAprovarPN, link: KDLink.kdAprovarAcesso},
		iniciar:  { title: KDMessage.kdTitleIniciarPN, link: KDLink.kdIniciarAcesso},
		cancelar: { title: KDMessage.kdTitleCancelarPN, link: KDLink.kdCancelarAcesso},
		concluir: { title: KDMessage.kdTitleConcluirPN, link: KDLink.kdConcluirAcesso}
	};

	$scope.prepareOperacao = function(action) {
		var tupla = $scope.gridOptions.getSelectedElement();				
		if (!tupla) {
			mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdInformation');
			return false;
		}
		$scope.lConfirmBox.open(action.title, KDMessage.kdConfirmarOperacao, function() {
			var coQueryObject = getCoQueryObject(KDEntity.kdName, tupla);
			//console.log(JSON.stringify(coQueryObject));			
			$scope.requisicao.post(action.link, coQueryObject, function(data) {
				$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));
				$scope.gridOptionsTremPN.data = [];
			});
		 });			
	};
	
	$scope.prepareReprovarAcesso = function() {
		var tupla = $scope.gridOptions.getSelectedElement();
		if (!tupla) {
			mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdInformation');
			return false;
		}
		$scope.tempautorizacao = tupla;
		$scope.tempautorizacao.motivoEstado = "";
		$scope.abrirFecharPopup('#reprovarAcessoPopup');
	}
	
	$scope.reprovarAcesso = function(){
		var coQueryObject = getCoQueryObject(KDEntity.kdName, $scope.tempautorizacao);
		$scope.requisicao.post(KDLink.kdReprovarAcesso, coQueryObject, function(data) {
			var objeto = getEntities(data, KDEntity.kdName);
			$scope.gridOptions.alterar(objeto);			
			$scope.gridOptionsTremPN.data = [];
			$scope.tempautorizacao = null;
		});
		$scope.abrirFecharPopup('#reprovarAcessoPopup');
	}
	
	$scope.prepareItem = () => {		
		var item = $scope.gridOptions.getSelectedElement();
		if(!item) return null;
		item.peso = item.peso.toString().replace(/\./g, '');
		item.peso = parseInt(item.peso).toLocaleString("pt-BR");	
		return item;				
	}
	
	$scope.okICadastroPassagem = () => {
		if (!$scope.isDisabled && $scope.entidade.peso != null) {
		    $scope.entidade.peso = $scope.entidade.peso.toString().replace(/\./g, '');
		  }
		$scope.lForm.ok()
	}

	//---------------------TREM_PASSAGEM_NIVEL-------------------------//
	$scope.entidadeTremPN = {};
	$scope.gridOptionsTremPN = new $.fn.cogrid({
		aScope: $scope,
		aColumnDefs: KDColumnsDefsTremPN,
		aGridApi: $scope.gridApi,
		aUnique: false,
		aTitle: KDView.kdNameTremPN
	});

	$scope.lPainelTremPN = new $.fn.painel({
		aScope: $scope,
		aHttp: $http,
		aGrid: $scope.gridOptionsTremPN
	});

	$scope.lFiltroTremPN = new $.fn.filtro({
		aScope: $scope,
		aHttp: $http,
		aGrid: $scope.gridOptionsTremPN
	});

	$scope.lFormTremPN = new $.fn.FormAcao({
		aScope: $scope,
		aHttp: $http,
		aId: '#manutenirTremPN',
		aEntidade: "entidadeTremPN",
		aKdName: KDEntity.kdNameTremPN,
		aPreCondicao: PreCondicaoJanelaTremPN,
		aTipo: KDTipoAcao.kdFormCadastro
	});
	
	$scope.gridOptionsTremPN.data = [];
	
	
	$scope.optionsSimOuNao = [
		{ 'name': 'Sim', 'value': 1 },
		{ 'name': 'Nao', 'value': 0 }
	];
	
	$scope.requisicao.get(KDLink.kdListarCondicoes, (data) => {
				$scope.condicoesLocomotiva = getEnums(data);
			});

	$scope.filtrarTremPN = function(next) {
		if (KDFilterParamsTremPN.tremAutorizacaoAcessoId) {
			$scope.lFiltroTremPN.filtrarEntidade(KDLink.kdFiltrarTremPN, KDFilterParamsTremPN, KDView.kdNameTremPN, KDEntity.kdNameTremPN, next)
			$scope.gridOptionsTremPN.data = [];
		}
	};

	$scope.preparaTremPN = function() {
		var trem = $scope.gridOptions.getSelectedElement();
		if (!trem) {
			mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdInformation');
			return false;
		}

		$scope.entidadeTremPN.tremAutorizacaoAcessoId = trem.id;
		return $scope.entidadeTremPN;
	};

	$scope.preparaAlterarTremPN = function() {
		var tremPN = $scope.gridOptionsTremPN.getSelectedElement();
		if (!tremPN){
			mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdInformation');
			return false;
		}
		$scope.entidadeTremPN = tremPN;
		return tremPN;
	};
	
	$scope.updateQtdVeiculos = function() {
		$scope.entidadeTremPN.qtdVeiculos = 0;
	};
	
	var eaCarregarTremPN = $.fn.elementoAcao({
		aCallback: function() {
			var trem = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
			if (!trem) {
				mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdInformation');
				return false;
			}

			KDFilterParamsTremPN.tremAutorizacaoAcessoId = trem.id;
			$scope.filtrarTremPN();
		}
	});
	
	$scope.lPainelTremPN.adicionarAcao('carregar', eaCarregarTremPN, '');
	$scope.lPainelTremPN.adicionarAcao('incluir', $scope.lFormTremPN, KDLink.kdIncluirTremPN);
	$scope.lPainelTremPN.adicionarAcao('excluir', $scope.lFormTremPN, KDLink.kdExcluirTremPN);
	$scope.lPainelTremPN.adicionarAcao('alterar', $scope.lFormTremPN, KDLink.kdAlterarTremPN);
	$scope.lPainelTremPN.adicionarAcao('detalhar', $scope.lFormTremPN, "");
}]);

/*

		//reprovar: { action: "reprovar", link: KDLink.kdReprovarAcesso },
		// realiza a operacao selecionada no grid
		$scope.realizeOperacaoGrid = function() {
			let actionLink = null;
			if (validarOperacao()) {
				// Pega a autorizacao selecionada.
				var tremAutorizacao = $scope.gridOptions.getSelectedElement();
				if (!tremAutorizacao) {
					mostrarMensagem("Autorização não selecionada!", 'kdWarning');
					return false;
				}

				switch ($scope.acaoSelecionada) {
					case $scope.operacaoAcesso.reprovar.action:
						actionLink = $scope.operacaoAcesso.reprovar.link;
						tremAutorizacao.motivo = $scope.motivo;
						$scope.abrirFecharPopup("#confirmarTremAutorizacaoAcesso");
						break;
					case $scope.operacaoAcesso.entrada.action:
						actionLink = $scope.operacaoAcesso.entrada.link;
						tremAutorizacao.movimentacao = $scope.dataMovimentacao;
						$scope.abrirFecharPopup("#confirmarTremAutorizacaoAcesso");
						break;
					case $scope.operacaoAcesso.aprovar.action:
						actionLink = $scope.operacaoAcesso.aprovar.link;
						break;
					default:
						mostrarMensagem(KDMessage.kdOperacaoInvalida, 'kdInformation');
				}

				var coQueryObject = getCoQueryObject(KDEntity.kdName, tremAutorizacao);


				$scope.requisicao.post(actionLink, coQueryObject, function(data) {
					if (existMessageWithType(data, "kdError")) {
						mostrarMensagem(data, "kdError");
					} else {
						var objeto = getEntities(data, KDEntity.kdName);
						$scope.gridOptions.alterar(objeto);
						mostrarMensagem(KDMessage.kdOperacaoSucesso, 'kdInformation');
						$scope.acaoSelecionada = null;
					}
				});
			}

		};

		function validarOperacao() {
			if ($scope.acaoSelecionada === $scope.operacaoAcesso.reprovar.action && ($scope.motivo === undefined || $scope.motivo === "" || $scope.motivo == null)) {
				mostrarMensagem(KDMessage.kdMotivoIndefinido, 'kdWarning');
				return false;
			}

			if ($scope.acaoSelecionada === $scope.operacaoAcesso.entrada.action && ($scope.dataMovimentacao === undefined || $scope.dataMovimentacao === "" || $scope.dataMovimentacao == null)) {
				mostrarMensagem("Data Movimentação não preenchida", 'kdWarning');
				return false;
			}

			return true;
		};

	console.log($scope.entidade.situacaoVagao);
	$('#manutenirCadastro').on('show', function() {
		var list = $(".money2");
		for (i = 0; i < list.length; i++) {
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
	
	$scope.$watch('entidade.situacaoVagao', function(newVal, oldVal) {
		// Lógica para determinar se o campo pesoEstimado deve ser desabilitado
		$scope.isPesoEstimadoDisabled = function() {
			// Substitua 'opcaoDesejada' pelo valor da opção que deve desabilitar o campo
			if (newVal === 0) {
				$scope.entidade.pesoEstimado = 0;
				return true
			}
			return false;
		};
	});

	function currencyToDouble(prId) {
		var lVal = String($(prId).cleanVal());
		if (lVal.length == 1)
			return '0.0' + lVal;
		else if (lVal.length == 2)
			return '0.' + lVal;
		else
			return [lVal.slice(0, lVal.length - 2), '.', lVal.slice(lVal.length - 2)].join('');
	};

	$scope.ok = function() {
		if ($scope.entidade.pesoEstimado) {
			$scope.entidade.pesoEstimado = currencyToDouble('#edPesoEstimado');
		}
		$scope.lForm.ok();
	};
*/
