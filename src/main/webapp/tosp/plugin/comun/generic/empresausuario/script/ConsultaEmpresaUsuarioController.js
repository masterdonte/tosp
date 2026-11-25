configureApp('/ConsultaEmpresaUsuario', '/tosp/tosp/plugin/comun/generic/empresausuario/view/ConsultaEmpresaUsuario.jsp', 'ConsultaEmpresaUsuarioController', '');
tospApp.controller('ConsultaEmpresaUsuarioController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
		
	//Função para limpar todas as grids
	$scope.limparTodasAsGrids = function(){
		$scope.lFiltro.limparFiltro();
		$scope.gridOptionsPIClub.data = [];
	}

	$scope.setClearClienteFunc = function(directiveFn){$scope.clearfilterclienteid = directiveFn;};
	$scope.setTextClienteFunc  = function(directiveFn){$scope.setfilterclienteid   = directiveFn;};

	$scope.autocompleteCliente = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});
	
	$scope.alertBusca = function(){		
		console.log(JSON.stringify(KDFilterParams));
		alert($scope.filterclienteId);
	}
	
	
	$scope.trocarMaster = function() {
		var clienteUsuario = $scope.gridOptions.getSelectedElement();
		
		if (!clienteUsuario) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdInformation');
			return false;
		}				
		
		var coQueryDynamic = getCoQueryObjectDynamic(clienteUsuario, KDView.kdName);		
		$scope.requisicao.post(KDLink.kdTrocarMaster, coQueryDynamic, function(data) {
			$scope.lFiltro.filtrar();
		});		
	}
	
	$scope.entidadePerfil = {};
	
	$scope.limparGridsSecundarias = function(){				
		$scope.gridOptionsPerfil.data = [];
	}
	
	$scope.gridOptionsPerfil = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsPerfil, // definido no jsp manutenir, são os colunas que vão aparecer na segunda grid
		aGridApi : $scope.gridApi,
		aUnique : false, // campo usado para diferenciar uma linha da outra
		aTitle : KDView.kdPerfil // definido no jsp manutenir, é o nome que vai aparecer no relatório exportado pela grid
	});
	
	// Declaração do filtro
	$scope.lFiltroPerfil = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsPerfil // grid que esse filtro vai preecher ao fazer a consulta
	});
	
	$scope.lPainelPerfil = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsPerfil // grid que vai representar as ações
	});

	/*$scope.lFormPerfil = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp : $http,
		 aId :      '#manutenirEmpresaObjeto', // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeEmpresaObjeto", // nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameEmpresaObjeto, // declarada no jsp manutenir
		 aPreCondicao : PreCondicaoJanelaEmpresaObjeto, // function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro
	 });*/
	 
	 $scope.gridOptionsPerfil.data = [];
		
	var eaCarregarPerfil = $.fn.elementoAcao({aCallback : function() {
		var clienteUsuario = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
		if (!clienteUsuario) {
			mostrarMensagem(KDMessage.kdSelecioneUsuario, 'kdInformation');
			return false;
		}

		KDFilterParamsPerfil.login = clienteUsuario.login;
		$scope.filtrarPerfil();
		
	}});

	// faz o ligação do botão de carregar com a função cadastrada a cima
	$scope.lPainelPerfil.adicionarAcao('carregar', eaCarregarPerfil, '');
	
	$scope.filtrarPerfil = function(next) {				
		if(KDFilterParamsPerfil.login){
			$scope.lFiltroPerfil.filtrarEntidade(KDLink.kdFiltrarPerfil, KDFilterParamsPerfil, KDView.kdFilterPerfil, KDEntity.kdNamePerfil, next)
			$scope.gridOptionsPerfil.data = [];
		}
	}
	
	
} ]);