tospApp.controller('TarifaPedidoController', ['$scope','$http','$controller','initView',
function($scope, $http, $controller, initView) {
	
	$scope.setClearClienteFaturamento = function(directiveFn){$scope.clearclienteFaturamentoId = directiveFn;};
	$scope.setTextClienteFaturamento  = function(directiveFn){$scope.setclienteFaturamentoId   = directiveFn;};

	$scope.autocompleteClienteFaturamento = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilter,
		aDynEntityParams : KDFilterParamsTarifario,
		aEntityDTOName   : KDEntity.kdNameCliente,
		aAction 		 : KDLink.kdBuscarOOPedidoTarifa,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});

	$scope.entidadeTarifario = {}; 	
	$scope.gridOptionsTarifario = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsTarifario,
		aGridApi : $scope.gridApi,
		aUnique : false, // com false, usa o id para diferenciar as linhas 
		aTitle : KDView.kdNameTarifario
	});
	$scope.lFiltroTarifario = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsTarifario
	});
	$scope.gridOptionsTarifario.data = [];	
	$scope.lPainelTarifario = new $.fn.painel({
		aScope : $scope,
		aHttp  : $http,
		aGrid  : $scope.gridOptionsTarifario
	});
	$scope.lFormTarifario = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp  : $http,
		 aId :      '#manutenirCadastroTarifario',  // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeTarifario", 			// nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameTarifario, 		// declarada no jsp manutenir
		 aPreCondicao : PreCondicaoJanelaTarifario, // function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro
	 });
	 
	$scope.prepareAlterarTarifario = function(){		
		var tarifario = $scope.gridOptionsTarifario.getSelectedElement();
		if(!tarifario) return null;
		tarifario.usuarioInterno = $scope.usuario.interno;		
		return tarifario;					
	}
	
	$scope.gridOptionsTarifario.cbRowSelectionChanged = function(row, event){
		var tarifario = $scope.gridOptionsTarifario.getSelectedElement();
		KDFilterParamsTarifario.responsaveisTarifa = tarifario.responsaveisTarifa;
		KDFilterParamsTarifario.responsavelId = tarifario.clienteTarifaId;
	}
	
	var eaCarregarTarifarioPedido = $.fn.elementoAcao({aCallback : function() {
		var pedidoAtracacao = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid fa fa-check
		if (!pedidoAtracacao) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdInformation');
			return false;
		}		
		KDFilterParamsTarifario.pedidoAtracacaoId = pedidoAtracacao.id;
		$scope.filtrarTarifario();
	}});
	
	var eaGerarTarifario = $.fn.elementoAcao({ aCallback : function(nomeAcao, data, executarAcao) {		
		var pedidoAtracacao = $scope.gridOptions.getSelectedElement();		
		if(!pedidoAtracacao) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdWarning');
			return false;
		}
		
		KDFilterParamsTarifario.pedidoAtracacaoId = pedidoAtracacao.id;
		var coQueryDynamic = getCoQueryObjectDynamic(KDFilterParamsTarifario, KDView.kdFilter);
		
		$scope.requisicao.post(KDLink.kdGerarTarifario, coQueryDynamic, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {				
				mostrarMensagem(KDMessage.kdSucessoGeracaoTarifas, "kdInformation");
				$scope.filtrarTarifario();
			}
		});
	}});
	
	$scope.filtrarTarifario = function(next) {				
		if(KDFilterParamsTarifario.pedidoAtracacaoId){
			$scope.lFiltroTarifario.filtrarEntidade(KDLink.kdFiltrarTarifario, KDFilterParamsTarifario, KDView.kdFilterTarifario, KDEntity.kdNameTarifario, next)
			$scope.gridOptionsTarifario.data = [];
		}
	}

	$scope.lPainelTarifario.adicionarAcao('alterar', $scope.lFormTarifario, KDLink.kdAlterarTarifario);	
	$scope.lPainelTarifario.adicionarAcao('carregarTarifarioPedido', eaCarregarTarifarioPedido, '');
	$scope.lPainelTarifario.adicionarAcao('gerarTarifario', eaGerarTarifario, '');
	
}]);


    
