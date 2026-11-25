configureApp('/ManutenirTarifaPortuaria', '/tosp/tosp/plugin/comun/generic/tarifaportuaria/view/ManutenirTarifaPortuaria.jsp', 'ManutenirTarifaPortuariaController', '');
tospApp.controller('ManutenirTarifaPortuariaController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));	
	
	$scope.requisicao.get(KDLink.kdListarParametrosTarifa, function(data)  { $scope.parametrosTarifa = getEnums(data);});
	
	$scope.requisicao.get(KDLink.kdListarEmbarcacao, function(data){
		//data[1].unshift({ "key" : "-1", "value" : "SELECIONE..."});
		$scope.embarcacoes = getEnums(data);	
	});
	
	$scope.requisicao.get(KDLink.kdListarObjetivoAtracacao, function(data){
		//data[1].unshift({ "key" : "-1", "value" : "SELECIONE..."});
		 $scope.objetivosatracacao = getEnums(data);
	});
	
	$scope.requisicao.get(KDLink.kdListarCargas, function(data){
		//data[1].unshift({ "key" : "-1", "value" : "SELECIONE..."});
		$scope.cargas = getEnums(data);
	});
	
	$scope.requisicao.get(KDLink.kdListarResponsaveis, function(data){
		//data[1].unshift({ "key" : "-1", "value" : "SELECIONE..."});
		$scope.responsaveis = getEnums(data);
	});
	
	$scope.filtrarPrincipal = function(){				
		$scope.limparGridsSecundarias();
		$scope.lFiltro.filtrar();
	}
	
	$scope.limparTodasAsGrids = function(){		
		$scope.lFiltro.limparFiltro(); 
		$scope.limparGridsSecundarias();
	}

	$scope.limparGridsSecundarias = function(){				
		$scope.gridOptionsItemTarifaPortuaria.data = [];
	}
	
	$scope.gridOptions.cbRowSelectionChanged = function(row, event){		
		$scope.limparGridsSecundarias();		
	}
	
	$scope.entidadeItemTarifaPortuaria = {};

	// Declaração da grid
	$scope.gridOptionsItemTarifaPortuaria = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsItemTarifaPortuaria, // definido no jsp manutenir, são os colunas que vão aparecer na segunda grid
		aGridApi : $scope.gridApi,
		aUnique : false, // com false, usa o id para diferenciar as linhas 
		aTitle : KDView.kdNameItemTarifaPortuaria // definido no jsp manutenir, é o nome que vai aparecer no relatório exportado pela grid
	});

	// Declaração do filtro
	$scope.lFiltroItemTarifaPortuaria = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsItemTarifaPortuaria // grid que esse filtro vai preecher ao fazer a consulta
	});

	// Declaração da interação dos botões com a grid
	$scope.lPainelItemTarifaPortuaria = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsItemTarifaPortuaria // grid que vai representar as ações
	});

	// Declaração do modal de cadastro
	$scope.lFormItemTarifaPortuaria = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp : $http,
		 aId : '#manutenirItemTarifaPortuaria', // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeItemTarifaPortuaria", // nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameItemTarifaPortuaria, // declarada no jsp manutenir
		 aPreCondicao : PreCondicaoItemTarifaPortuaria, // function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro
	 })
	
	// Limpa os dados da grid
	$scope.gridOptionsItemTarifaPortuaria.data = [];

	// passado como segundo parametro no botão de incluir para, será executado ao  clicar  no botão
	$scope.preparaItemTarifaPortuaria = function() {
		var tarifaPortuaria = $scope.gridOptions.getSelectedElement();
		if (!tarifaPortuaria) {
			mostrarMensagem(KDMessage.kdSelecionarTarifaPortuaria, 'kdInformation');
			return false;
		}
		
		$scope.entidadeItemTarifaPortuaria.tarifaPortuariaId = tarifaPortuaria.id;
		return $scope.entidadeItemTarifaPortuaria;
	}
	
	// faz o ligação dos botões do jsp com o rest definido no jsp manutenir
	$scope.lPainelItemTarifaPortuaria.adicionarAcao('incluir', $scope.lFormItemTarifaPortuaria, KDLink.kdIncluirItemTarifaPortuaria);
	$scope.lPainelItemTarifaPortuaria.adicionarAcao('excluir', $scope.lFormItemTarifaPortuaria, KDLink.kdExcluirItemTarifaPortuaria);
	$scope.lPainelItemTarifaPortuaria.adicionarAcao('alterar', $scope.lFormItemTarifaPortuaria, KDLink.kdAlterarItemTarifaPortuaria);
	
	// função chamada pelo botão de carregar da tela, faz a validação se a primeira grid tem item selecionado
	var eaCarregarItemTarifaPortuaria = $.fn.elementoAcao({aCallback : function() {
		var tarifaPortuaria = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
		if (!tarifaPortuaria) {
			mostrarMensagem(KDMessage.kdSelecionarTarifaPortuaria, 'kdInformation');
			return false;
		}
		
		KDFilterParamsItemTarifaPortuaria.tarifaPortuariaId = tarifaPortuaria.id;
		$scope.filtrarItemTarifaPortuaria();
		
	}});

	// faz o ligação do botão de carregar com a função cadastrada a cima
	$scope.lPainelItemTarifaPortuaria.adicionarAcao('carregar', eaCarregarItemTarifaPortuaria, '');

	// utilizada pelo botão de carregar, proximo e anterior para atualizar a grid
	$scope.filtrarItemTarifaPortuaria = function(next) {				
		if(KDFilterParamsItemTarifaPortuaria.tarifaPortuariaId){
			$scope.lFiltroItemTarifaPortuaria.filtrarEntidade(KDLink.kdFiltrarItemTarifaPortuaria, KDFilterParamsItemTarifaPortuaria, KDView.kdFilterItemTarifaPortuaria, KDEntity.kdNameItemTarifaPortuaria, next)
			$scope.gridOptionsItemTarifaPortuaria.data = [];
		}
	}

} ]);