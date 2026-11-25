configureApp('/ManutenirEmpresa', '/tosp/tosp/plugin/comun/generic/empresa/view/ManutenirEmpresa.jsp', 'ManutenirEmpresaController', '');

tospApp.controller('ManutenirEmpresaController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	// ======================================================================================
	// Inicialização
	// ======================================================================================

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));	
	
	$scope.requisicao.get(KDLink.kdListarTipos, function(data){
		  $scope.tiposEmpresa = getEnums(data);
	});
	
	$scope.filtrarPrincipal = function(){				
		$scope.limparGridsSecundarias();
		$scope.lFiltro.filtrar();
	}

	$scope.limparTodasAsGrids = function(){
		$scope.lFiltro.limparFiltro();
		$scope.gridOptionsEmpresaObjeto.data = [];
	} 	

	$scope.limparGridsSecundarias = function(){				
		$scope.gridOptionsEmpresaObjeto.data = [];
	}
	
	$scope.gridOptions.cbRowSelectionChanged = function(row, event){		
		$scope.limparGridsSecundarias();		
	}
	
	$scope.entidadeEmpresaObjeto = {};
	
	$scope.gridOptionsEmpresaObjeto = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsEmpresaObjeto, // definido no jsp manutenir, são os colunas que vão aparecer na segunda grid
		aGridApi : $scope.gridApi,
		aUnique : false, // campo usado para diferenciar uma linha da outra
		aTitle : KDView.kdNameEmpresaObjeto // definido no jsp manutenir, é o nome que vai aparecer no relatório exportado pela grid
	});

	// Declaração do filtro
	$scope.lFiltroEmpresaObjeto = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsEmpresaObjeto // grid que esse filtro vai preecher ao fazer a consulta
	});

	// Declaração da interação dos botões com a grid
	$scope.lPainelEmpresaObjeto = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsEmpresaObjeto // grid que vai representar as ações
	});

	// Declaração do modal de cadastro
	$scope.lFormEmpresaObjeto = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp : $http,
		 aId :      '#manutenirEmpresaObjeto', // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeEmpresaObjeto", // nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameEmpresaObjeto, // declarada no jsp manutenir
		 aPreCondicao : PreCondicaoJanelaEmpresaObjeto, // function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro
	 });
	
	// Limpa os dados da grid
	$scope.gridOptionsEmpresaObjeto.data = [];

	// passado como segundo parametro no botão de incluir para, será executado ao  clicar  no botão
	$scope.preparaEmpresaObjeto = function() {
		var empresa = $scope.gridOptions.getSelectedElement();
		if (!empresa) {
			mostrarMensagem(KDMessage.kdSelecionarEmpresa, 'kdInformation');
			return false;
		}
		
		$scope.entidadeEmpresaObjeto.empresaId = empresa.id;
		return $scope.entidadeEmpresaObjeto;
	}

	// faz o ligação dos botões do jsp com o rest definido no jsp manutenir
	$scope.lPainelEmpresaObjeto.adicionarAcao('incluir', $scope.lFormEmpresaObjeto, KDLink.kdIncluirEmpresaObjeto);
	$scope.lPainelEmpresaObjeto.adicionarAcao('excluir', $scope.lFormEmpresaObjeto, KDLink.kdExcluirEmpresaObjeto);
	$scope.lPainelEmpresaObjeto.adicionarAcao('alterar', $scope.lFormEmpresaObjeto, KDLink.kdAlterarEmpresaObjeto);
	
	
	// função chamada pelo botão de carregar da tela, faz a validação se a primeira grid tem item selecionado
	var eaCarregarEmpresaObjeto = $.fn.elementoAcao({aCallback : function() {
		var empresa = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
		if (!empresa) {
			mostrarMensagem(KDMessage.kdSelecionarEmpresa, 'kdInformation');
			return false;
		}
		
		KDFilterParamsEmpresaObjeto.empresaId = empresa.id;
		$scope.filtrarEmpresaObjeto();
		
	}});

	// faz o ligação do botão de carregar com a função cadastrada a cima
	$scope.lPainelEmpresaObjeto.adicionarAcao('carregar', eaCarregarEmpresaObjeto, '');

	// utilizada pelo botão de carregar, proximo e anterior para atualizar a grid
	$scope.filtrarEmpresaObjeto = function(next) {				
		if(KDFilterParamsEmpresaObjeto.empresaId){
			$scope.lFiltroEmpresaObjeto.filtrarEntidade(KDLink.kdFiltrarEmpresaObjeto, KDFilterParamsEmpresaObjeto, KDView.kdFilterEmpresaObjeto, KDEntity.kdNameEmpresaObjeto, next)
			$scope.gridOptionsEmpresaObjeto.data = [];
		}
	}


} ]);