configureApp('/ManutenirInadimplencia', '/tosp/tosp/plugin/comun/generic/inadimplencia/view/ManutenirInadimplencia.jsp', 'ManutenirInadimplenciaController', '');



tospApp.controller('ManutenirInadimplenciaController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	// ======================================================================================
	// Inicialização
	// ======================================================================================

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	
	//Função para limpar todas as grids
	$scope.limparTodasAsGrids = function(){
		$scope.lFiltro.limparFiltro();
	}

	$scope.abrirFecharPopup = function(popup){
		$(popup).modal('toggle');
	}	
	
	//Autocomplete filtro cliente
	$scope.setClearClienteFunc = function(directiveFn){$scope.clearfilterclienteId = directiveFn;};
	$scope.setTextClienteFunc  = function(directiveFn){$scope.setfilterclienteId   = directiveFn;};
	
	
	//Autocomplete cadastro cliente
	$scope.setClearClienteCad = function(directiveFn){$scope.clearclienteId = directiveFn;};
	$scope.setTextClienteCad  = function(directiveFn){$scope.setclienteId   = directiveFn;};
	
	$scope.autocompleteCliente = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdNameCliente,
		aAction		 	 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});
	
	$scope.prepareColocarEmNegociacaoNF = function(acao) {
	    	
		$scope.entidade = $scope.gridOptions.getSelectedElement();

		if (!$scope.entidade) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdWarning');
			return false;
		}	
		$scope.abrirFecharPopup("#ColocarEmNegociacaoNF");
	}
	
	
	$scope.colocarEmNegociacao = function(){
	    	$scope.entidade.status = 1;
	    	
		var coQueryObject = getCoQueryObject(KDEntity.kdName, $scope.entidade);	
		
		$scope.requisicao.post(KDLink.kdAlterar, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {				
				mostrarMensagem(KDMessage.KdSucessoNFStatusEmNegociacao, "kdInformation");				
				$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));
			}
			$scope.abrirFecharPopup('#ColocarEmNegociacaoNF');
		});
	}

	$scope.quitarNF = function(acao) {
	    	var inadimplencia = $scope.gridOptions.getSelectedElement();
	    	
	    	if (!inadimplencia) {
	    	    mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdInformation');
	    	    return false;
    		}

	    	
	    	if (inadimplencia.status == 2) {
	    	    mostrarMensagem(KDMessage.kdNFInadimplenciaQuitada, 'kdWarning');
	    	    return false;
	    	} 
    	
        	
    	
		$scope.lConfirmBox.open(KDMessage.kdConfirmacao, KDMessage.KdConfirmacaoQuitacaoNF, function() {
		    	inadimplencia.status = 2;
		    	var coQueryObject = getCoQueryObject(KDEntity.kdName, inadimplencia);
		    	
		    	$scope.requisicao.post(KDLink.kdAlterar, coQueryObject, function(data) {
				if(existMessageWithType(data, "kdError")) {
					mostrarMensagem(data, "kdError");
				} else {				
					mostrarMensagem(KDMessage.KdSucessoQuitacaoNF, "kdInformation");				
					$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));
				}
			});
		 });
	}	
} ]);