tospApp.controller('BloqueioPedidoController', ['$scope','$http','$controller','initView',
function($scope, $http, $controller, initView) {

	$scope.entidadeBloqueio = {}; 	
	
	$scope.gridOptionsBloqueio = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsBloqueio,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdNameBloqueio
	});
	
	$scope.lFiltroBloqueio = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsBloqueio
	});
	
	$scope.gridOptionsBloqueio.data = [];	
	
	$scope.lPainelBloqueio = new $.fn.painel({
		aScope : $scope,
		aHttp  : $http,
		aGrid  : $scope.gridOptionsBloqueio
	});
	
	$scope.lFormBloqueio = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp  : $http,
		 aId :      '#manutenirCadastroBloqueioPedido', // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeBloqueio", 				// nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameBloqueio, 			// declarada no jsp manutenir
		 aPreCondicao : PreCondicaoJanelaBloqueio, 		// function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro		
	 });

	$scope.lFormDesbloqueio = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp  : $http,
		 aId :      '#manutenirDesbloqueioPedido', // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeBloqueio", 				// nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameBloqueio, 			// declarada no jsp manutenir
		 aPreCondicao : PreCondicaoJanelaDesbloqueio, 		// function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro		
	 });
	
	$scope.autocompleteClienteItens = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilter, // esse parameter tem que ser do mesmo tipo do aFilter do spcification e os campos la tem que ser os mesmos que tem no KDParams
		aDynEntityParams : KDFilterParamsBloqueio,
		aEntityDTOName   : KDEntity.kdNameCliente,
		aAction 	 : KDLink.kdFiltrarClienteItem,		
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nomeCliente"
	});
	
	
	$scope.prepareBloqueio = function() {
		var pedidoAtracacao = $scope.gridOptions.getSelectedElement();
		if (!pedidoAtracacao) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdInformation');
			return false;
		}			
		$scope.entidadeBloqueio.observacao = null;
		$scope.entidadeBloqueio.pedidoAtracacaoId = pedidoAtracacao.id;
		$scope.entidadeBloqueio.tipoBloqueio = 0;
		KDFilterParamsBloqueio.pedidoAtracacaoId = pedidoAtracacao.id;
		return $scope.entidadeBloqueio;
	}
	
	var eaCarregarBloqueiosPedido = $.fn.elementoAcao({aCallback : function() {
		var pedidoAtracacao = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid fa fa-check
		if (!pedidoAtracacao) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdInformation');
			return false;
		}		
		KDFilterParamsBloqueio.pedidoAtracacaoId = pedidoAtracacao.id;
		$scope.filtrarBloqueio();		
	}});
	
	$scope.filtrarBloqueio = function(next) {				
		if(KDFilterParamsBloqueio.pedidoAtracacaoId){
			$scope.lFiltroBloqueio.filtrarEntidade(KDLink.kdFiltrarBloqueioPedido, KDFilterParamsBloqueio, KDView.kdFilterBloqueio, KDEntity.kdNameBloqueio, next)
			$scope.gridOptionsBloqueio.data = [];
		}
	}
	
	$scope.lPainelBloqueio.adicionarAcao('incluir', $scope.lFormBloqueio, KDLink.kdIncluirBloqueioPedido);
	$scope.lPainelBloqueio.adicionarAcao('alterar', $scope.lFormDesbloqueio, KDLink.kdDesbloquearPedido);
	$scope.lPainelBloqueio.adicionarAcao('carregarBloqueiosPedido', eaCarregarBloqueiosPedido, '');
	
//	$scope.bloquearPedido = function(){		
//		var coQueryObject = getCoQueryObject(KDEntity.kdNameBloqueio, $scope.entidadeBloqueio);		
//		$scope.requisicao.post(KDLink.kdIncluirBloqueioPedido, coQueryObject, function(data) {			
//			if(existMessageWithType(data, "kdError")) {
//				mostrarMensagem(data, "kdError");
//			} else {
//				$("#manutenirCadastroBloqueioPedido").modal('toggle');					
//				$scope.gridOptionsBloqueio.incluir(getEntities(data, KDEntity.kdNameBloqueio));				
//				//$scope.lFiltro.filtrar();
//				$scope.gridOptions.selectRow($scope.pedidoBloqueio, true);
//			}
//		});
//	}
//	
	//$scope.indexMainSelected = $scope.gridOptions.getIndexOfSelectedElement();
	//$scope.gridOptions.selectRow(index, false); esse index eh o id do objeto da linha?
	//alert($scope.indexMainSelected);
//	$scope.gridOptions.selectRow($scope.indexMainSelected);			
	// $scope.lPainelBloqueio.adicionarAcao('bloquearPedido', actBloquearPedido, null);
	// var actGerarAgendamento = $.fn.elementoAcao({ aCallback : $scope.gerarBloqueio }); 
	// $scope.lPainel.adicionarAcao('gerarAgendamento', actGerarAgendamento, null);
	
//	
//	$scope.bloquearPedido = function(){
//		//var index    = $scope.gridOptionsBloqueio.getIndexOfSelectedElement();
//		
//		var pedidoAtracacao = $scope.gridOptions.getSelectedElement();
//		if (!pedidoAtracacao) {
//			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdInformation');
//			return false;
//		}
//		
//		$scope.entidadeBloqueio.pedidoAtracacaoId = pedidoAtracacao.id;
//		
//		
//		$scope.requisicao.post(KDLink.kdIncluirBloqueioPedido, $scope.lFormBloqueio, function(data) {			
//			if(existMessageWithType(data, "kdError")) {
//				mostrarMensagem(data, "kdError");
//			} else {				
//				var novoBloqueio = getEntities(data, KDEntity.kdNameBloqueio);
//				$scope.gridOptionsBloqueio.incluir(novoBloqueio);				
//				$scope.lFiltro.filtrar();
//			}
//		});
//		
//		$scope.lPainelBloqueio.adicionarAcao('incluir', $scope.lFormBloqueio, KDLink.kdIncluirBloqueioPedido);
//		$scope.lPainelBloqueio.ativar('incluir', $scope.preparaBloqueio());
//		$scope.lFiltro.filtrar(function(){
//			console.log("teste");
//		}); 	
//
//	}

	 
}]);


    
