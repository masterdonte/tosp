configureApp('/ManutenirPedidoFundeio', '/tosp/tosp/plugin/programacaonavio/kernel/pedidofundeio/view/ManutenirPedidoFundeio.jsp', 'ManutenirPedidoFundeioController', '');

tospApp.controller('ManutenirPedidoFundeioController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {
	
	$scope.acaoManobra = null;
	$scope.userinterno = true;
	$scope.clienteLogado = {};

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$scope.carregaPerfil = function(){
		$scope.requisicao.post(KDLink.kdBuscarClienteLogado, getCoQueryObjectDynamic({}, ""), function(data){
			var entities = getEntities(data, KDEntity.kdNameClienteLogado);
			if(entities && entities.length > 0){
				$scope.userinterno = false;
				$scope.clienteLogado = entities[0];
				if($scope.clienteLogado.viewPerfil.indexOf("AGENCIA") != -1)
					KDFilterParamsPedidoFundeio.agenciaId = $scope.clienteLogado.id;
					KDFilterParams.agenciaId =    $scope.clienteLogado.id;
					$scope.entidade.agenciaId = $scope.clienteLogado.id;
					$scope.entidade.viewagenciaId = $scope.clienteLogado.nome;
					
			}
			
		});
	}
	
	$scope.carregaPerfil();
	
	$scope.requisicao.get(KDLink.kdBuscarAreasFundeio, function(data){$scope.areasPedidoFundeio = getEnums(data);});


	
	$scope.filtrarPrincipal = function(){		

		//$scope.limparGridsSecundarias();
		$scope.lFiltro.filtrar();
	}
	
	$scope.limparTodasAsGrids = function(){
		$scope.lFiltro.limparFiltro();
		//$scope.limparGridsSecundarias();
	}
	
	$scope.abrirFecharPopup = function(popup){
		$(popup).modal('toggle');
	}
	
	$scope.prepareCadastrar = function(){		
		$scope.entidade = new Object();

		$scope.entidade.agenciaId = $scope.clienteLogado.id;
		$scope.entidade.viewagenciaId = $scope.clienteLogado.nome;
		
		//Esse campo esta sendo setado não sei porque...
		$scope.entidade.viewnavioId = null;
		$scope.entidade.navioId = null;
		
		return $scope.entidade;					
	}
	
	// Autocomplete Navio Cadastro	
	$scope.setClearNavioFuncCad = function(directiveFn){$scope.clearnavioId = directiveFn;};
	$scope.setTextNavioFuncCad  = function(directiveFn){$scope.setnavioId   = directiveFn;};
	// Autocomplete Navio Manutenir	
	$scope.setClearNavioFunc = function(directiveFn){$scope.clearfilternavioId = directiveFn;};
	$scope.setTextNavioFunc  = function(directiveFn){$scope.setfilternavioId   = directiveFn;};

	$scope.autocompleteNavio = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterNavio,
		aDynEntityParams : KDFilterParamsNavio,
		aEntityDTOName   : KDEntity.kdNameNavio,
		aAction 		 : KDLink.kdBuscarNavios,
		aTitle           : "nome",
		aDescription     : "identificador",
		aSearchfield     : "nome"
	});

	// Autocomplete PortoDestino Cadastro	
	$scope.setClearPortoDesFunc = function(directiveFn){$scope.clearportoIdDes = directiveFn;};
	$scope.setTextPortoDesFunc  = function(directiveFn){$scope.setportoIdDes   = directiveFn;};
	
	$scope.autocompletePorto = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPorto,
		aDynEntityParams : KDFilterParamsPorto,
		aEntityDTOName   : KDEntity.kdNamePorto,
		aAction 		 : KDLink.kdBuscarPorto,
		aTitle           : "nome",
		aDescription     : "sigla",
		aSearchfield     : "nome"
	});
	
	// Autocomplete Agência Cadastro	
	$scope.setClearAgenciaCadFunc = function(directiveFn){$scope.clearagenciaId = directiveFn;};
	$scope.setTextAgenciaCadFunc  = function(directiveFn){$scope.setagenciaId   = directiveFn;};
	//Autocomplete Agência Manutenir
	$scope.setClearAgenciaFunc = function(directiveFn){$scope.clearfilteragenciaId = directiveFn;};
	$scope.setTextAgenciaFunc  = function(directiveFn){$scope.setfilteragenciaId = directiveFn;};

	$scope.autocompleteAgencia = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterAgencia,
		aDynEntityParams : KDFilterParamsAgencia,
		aEntityDTOName   : KDEntity.kdNameAgencia,
		aAction 		 : KDLink.kdBuscarAgencia,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});	
	
	//-----------------------------DADOS DA SEGUNDA GRID-----------------------------//

	//iniciando o objeto
	$scope.entidadeServicoFundeio = {}; 
	
	$scope.requisicao.get(KDLink.kdBuscarTiposServicosFundeio, function(data){$scope.tipos = getEnums(data);});
	
	// Declaração da grid
	$scope.gridOptionsServicoFundeio = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsServicoFundeio, // definido no jsp manutenir, são os colunas que vão aparecer na segunda grid
		aGridApi : $scope.gridApi,
		aUnique : false, // com false, usa o id para diferenciar as linhas 
		aTitle : KDView.kdNameServicoFundeio // definido no jsp manutenir, é o nome que vai aparecer no relatório exportado pela grid
	});
	

	// Declaração do filtro
	$scope.lFiltroServicoFundeio = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsServicoFundeio // grid que esse filtro vai preecher ao fazer a consulta
	});
	
	// Limpa os dados da grid
	$scope.gridOptionsServicoFundeio.data = [];	

	// Declaração da interação dos botões com a grid
	$scope.lPainelServicoFundeio = new $.fn.painel({
		aScope : $scope,
		aHttp  : $http,
		aGrid  : $scope.gridOptionsServicoFundeio // grid que vai representar as ações
	});

	// Declaração do modal de cadastro
	$scope.lFormServicoFundeio = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp  : $http,
		 aId :      '#manutenirCadastroServicoFundeio', // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeServicoFundeio", // nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameServicoFundeio, // declarada no jsp manutenir
		 aPreCondicao : PreCondicaoJanelaServicoFundeio, // function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro
	 });		

	$scope.prepareCadastrarServico = function() {
		
	
		var pedidoFundeio = $scope.gridOptions.getSelectedElement();
		if (!pedidoFundeio) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoFundeio, 'kdInformation');
			return false;
		}
		
		$scope.entidadeServicoFundeio.pedidoFundeioId = pedidoFundeio.id;
		return $scope.entidadeServicoFundeio;
	}

	$scope.lPainelServicoFundeio.adicionarAcao('incluir', $scope.lFormServicoFundeio, KDLink.kdIncluirServicoFundeio);
	$scope.lPainelServicoFundeio.adicionarAcao('excluir', $scope.lFormServicoFundeio, KDLink.kdExcluirServicoFundeio);
	$scope.lPainelServicoFundeio.adicionarAcao('alterar', $scope.lFormServicoFundeio, KDLink.kdAlterarServicoFundeio);
	
	var eaCarregarServicoFundeio = $.fn.elementoAcao({aCallback : function() {
		var pedidoFundeio = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
			
	
		if (!pedidoFundeio) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoFundeio, 'kdInformation');
			return false;
		}
		
		KDFilterParamsServicoFundeio.pedidoFundeioId = pedidoFundeio.id;
		$scope.filtrarServicoFundeio();
		
	}});

	$scope.lPainelServicoFundeio.adicionarAcao('filtrar', eaCarregarServicoFundeio, '');

	$scope.filtrarServicoFundeio = function(next) {				
		if(KDFilterParamsServicoFundeio.pedidoFundeioId){
			$scope.lFiltroServicoFundeio.filtrarEntidade(KDLink.kdFiltrarServicoFundeio, KDFilterParamsServicoFundeio, KDView.kdFilterServicoFundeio, KDEntity.kdNameServicoFundeio, next)
			$scope.gridOptionsServicoFundeio.data = [];
		}
	}
	
	
}]);