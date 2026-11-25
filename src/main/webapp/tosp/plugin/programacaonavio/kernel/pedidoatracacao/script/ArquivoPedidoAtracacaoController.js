tospApp.controller('ArquivoPedidoAtracacaoController', ['$scope','$http','$controller','initView',
function($scope, $http, $controller, initView) {
	
	//iniciando o objeto
	$scope.entidadeArquivoPedidoAtracacao = {};
	$scope.requisicao.get(KDLink.kdBuscarTiposArquivoPA, function(data){$scope.tiposArquivo = getEnums(data);});
  	$scope.sigilos = [
		  { text: 'PUBLICO', value: 0 },
		  { text: 'PRIVADO', value: 1 }
	];
	
	// Declaração da grid
	$scope.gridOptionsArquivoPedidoAtracacao = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsArquivoPedidoAtracacao, // definido no jsp manutenir, são os colunas que vão aparecer na segunda grid
		aGridApi : $scope.gridApi,
		aUnique : false, // com false, usa o id para diferenciar as linhas 
		aTitle : KDView.kdNameArquivoPedidoAtracacao // definido no jsp manutenir, é o nome que vai aparecer no relatório exportado pela grid
	});
	
	// Declaração do filtro
	$scope.lFiltroArquivoPedidoAtracacao = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsArquivoPedidoAtracacao // grid que esse filtro vai preecher ao fazer a consulta
	});
	
	// Limpa os dados da grid
	$scope.gridOptionsArquivoPedidoAtracacao.data = [];	

	// Declaração da interação dos botões com a grid
	$scope.lPainelArquivoPedidoAtracacao = new $.fn.painel({
		aScope : $scope,
		aHttp  : $http,
		aGrid  : $scope.gridOptionsArquivoPedidoAtracacao // grid que vai representar as ações
	});

	// Declaração do modal de cadastro
	$scope.lFormArquivoPedidoAtracacao = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp  : $http,
		 aId :      '#manutenirCadastroArquivoPedidoAtracacao', // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeArquivoPedidoAtracacao", // nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameArquivoPedidoAtracacao, // declarada no jsp manutenir
		 aPreCondicao : PreCondicaoJanelaArquivoPedidoAtracacao, // function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro
	 });		

	$scope.preparaArquivoPedidoAtracacao = function() {
		var pedidoAtracacao = $scope.gridOptions.getSelectedElement();
		if (!pedidoAtracacao) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdInformation');
			return false;
		}
				
		$scope.entidadeArquivoPedidoAtracacao = {pedidoAtracacaoId : pedidoAtracacao.id};
		return $scope.entidadeArquivoPedidoAtracacao;
	}

	var eaExcluirArquivoPedidoAtracacao = $.fn.elementoAcao({aCallback : function() {
		var arquivoPedidoAtracacao = $scope.gridOptionsArquivoPedidoAtracacao.getSelectedElement();		
		if (!arquivoPedidoAtracacao) {
			mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdInformation');
			return false;
		}		
		
		var coQueryObject =  getCoQueryObject(KDEntity.kdNameArquivoPedidoAtracacao, arquivoPedidoAtracacao)
		$scope.requisicao.post(KDLink.kdExcluirArquivoPedidoAtracacao, coQueryObject, function(data){
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {				
				$scope.gridOptionsArquivoPedidoAtracacao.removeSelectedElements();
			}
    	});		
	}});		

	$scope.upload = function() {
		const coQueryObject = getCoQueryObject(KDEntity.kdNameArquivoPedidoAtracacao, $scope.entidadeArquivoPedidoAtracacao);
		$scope.requisicao.upload(KDLink.kdUploadArquivoPedidoAtracacao, coQueryObject, function(data){
			mostrarMensagem(KDMessage.kdmsgOperacaoSucesso, "kdInformation");		
			$scope.gridOptionsArquivoPedidoAtracacao.incluir(getEntities(data, KDEntity.kdNameArquivoPedidoAtracacao));
			$scope.togglePopup("#manutenirCadastroArquivoPedidoAtracacao");			
			document.getElementById("inputfile").value = ""; // Zerando a entidade do formulario $scope.entidadeArquivoPedidoAtracacao = {};											
		}, $scope.inputfile);
	}
	
	$scope.download = function() {		
		var selected = $scope.gridOptionsArquivoPedidoAtracacao.getSelectedElement();		
		if(!selected) {
			mostrarMensagem(KDMessage.kdSelecionarRegistro, "kdWarning");
			return false;
		}
		var coQueryObject = getCoQueryObject(KDEntity.kdNameArquivoPedidoAtracacao, selected);		
		downloadFile(KDLink.kdDownloadArquivoPedidoAtracacao, coQueryObject, selected.nome);
	}	
		
	var eaCarregarArquivosPedidoAtracacao = $.fn.elementoAcao({aCallback : function() {
		var pedidoAtracacao = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
		if (!pedidoAtracacao) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdInformation');
			return false;
		}
		
		KDFilterParamsArquivoPedido.pedidoAtracacaoId = pedidoAtracacao.id;
		$scope.filtrarArquivoPedidoAtracacao();		
	}});

	$scope.filtrarArquivoPedidoAtracacao = function(next) {				
		if(KDFilterParamsArquivoPedido.pedidoAtracacaoId){
			$scope.lFiltroArquivoPedidoAtracacao.filtrarEntidade(KDLink.kdFiltrarArquivoPedidoAtracacao, KDFilterParamsArquivoPedido, KDView.kdFilterArquivoPedidoAtracacao, KDEntity.kdNameArquivoPedidoAtracacao, next)
			$scope.gridOptionsArquivoPedidoAtracacao.data = [];
		}
	}
	
	$scope.okArquivoPA = function(){		
		if($scope.entidadeArquivoPedidoAtracacao.id){
			$scope.lFormArquivoPedidoAtracacao.ok();			
		}else{
			$scope.upload();
		}				
	};
	
	$scope.lPainelArquivoPedidoAtracacao.adicionarAcao('upload', $scope.lFormArquivoPedidoAtracacao, KDLink.kdUploadArquivoPedidoAtracacao);
	$scope.lPainelArquivoPedidoAtracacao.adicionarAcao('alterar', $scope.lFormArquivoPedidoAtracacao, KDLink.kdAlterarArquivoPedidoAtracacao);
	$scope.lPainelArquivoPedidoAtracacao.adicionarAcao('excluir',  eaExcluirArquivoPedidoAtracacao, '');
	$scope.lPainelArquivoPedidoAtracacao.adicionarAcao('download', $scope.lFormArquivoPedidoAtracacao, KDLink.kdDownloadArquivoPedidoAtracacao);
	$scope.lPainelArquivoPedidoAtracacao.adicionarAcao('carregar', eaCarregarArquivosPedidoAtracacao, '');
	
}]);