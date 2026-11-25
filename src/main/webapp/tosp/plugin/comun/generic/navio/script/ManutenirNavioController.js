configureApp('/ManutenirNavioEmap', '/tosp/tosp/plugin/comun/generic/navio/view/ManutenirNavio.jsp', 'ManutenirNavioController', '');

tospApp.controller('ManutenirNavioController', ['$scope','$http','$controller','initView',
function($scope, $http, $controller, initView) {

	 // ======================================================================================
	 // Inicialização
	 // ======================================================================================
	 
	 $.extend(this, $controller('JanelaController', {
		 $scope : $scope,
		 initView : initView,
		 $http : $http
	 }));
	
	 $scope.autocompleteNome = new $.fn.autocomplete({
			aDynEntityName : KDView.kdFilter,
			aDynEntityParams : KDFilterParams,
			aEntityDTOName : KDEntity.kdName,
			aAction: KDLink.kdFiltrar,
			aTitle: "nome",
			aSearch: "nome",
			aAttribute: "nome" // valor que será atribuído a filternome
		});
	 
	 $scope.setClearFilterNome = function(directiveFn) {
		 $scope.clearfilternome = directiveFn;
	 };
	
	 $scope.autocompleteIdentificador = new $.fn.autocomplete({
			aDynEntityName : KDView.kdFilter,
			aDynEntityParams : KDFilterParams,
			aEntityDTOName : KDEntity.kdName,
			aAction : KDLink.kdFiltrar,
			aTitle: "identificador",
			aSearchfield: "identificador",
			aAttribute: "identificador" // valor que será atribuído a filternome
		});
	 
	 $scope.setClearFilterIdentificador = function(directiveFn) {
		 $scope.clearfilteridentificador = directiveFn;
	 };
	 
	 // ======================================================================================
	// CoProperty: Inicialização
	// ======================================================================================
	
	$scope.gridOptionsCoProperty =  new $.fn.cogrid( { 
		aScope : $scope, 
		aColumnDefs : KDColumnsDefsCoProperty,
		aGridApi : $scope.gridApi, 
		aTitle : KDView.kdNameCoProperty
	});
	
	$scope.gridOptions.data = []; // limpa lixo entre telas
	
	$scope.lFiltroCoProperty = new $.fn.filtro( { 
		aScope : $scope, 
		aHttp : $http,
		aGrid : $scope.gridOptionsCoProperty,
		aDynEntityName : KDView.kdFilterCoProperty,
		aDynEntityParams : KDFilterParamsCoProperty,
		aEntityDTOName : KDEntity.kdNameCoProperty,
		aAction : KDLink.kdFiltrarCoProperty
	});
	
	$scope.lPainelCoProperty = new $.fn.painel({
		aScope : $scope,
		aHttp: $http,
		aGrid : $scope.gridOptionsCoProperty
    });
	
	$scope.entidadeCoProperty = {};
	
	$scope.getEntidadeCoProperty = function() {
		var linha = $scope.gridOptions.getSelectedElement();
		if (linha == undefined || linha == null) {
	        mostrarMensagem("MENSAGEM A SER GERADA!");
	        return false;
	    }
		$scope.entidadeCoProperty.entityId = linha.id;

	    return $scope.entidadeCoProperty;
	}
	
	// carregar CoProperty
	var eaCarregarCoProperty = new $.fn.elementoAcao({
		aCallback : function(next) {
			var entidadeNavio =  $scope.gridOptions.getSelectedElement();
			
			if (!entidadeNavio) {
				mostrarMensagem(KDMessage.kdNavioObrigatorio);
				return false;
			}
			
			KDFilterParamsCoProperty.entity = entidadeNavio.coEntityName;
			KDFilterParamsCoProperty.entityId = entidadeNavio.id;
			
			// CONSERTAR ISSO
			$scope.lFiltroCoProperty.filtrarEntidade(KDLink.kdFiltrarCoProperty, 
													 KDFilterParamsCoProperty, 
													 KDView.kdFilterCoProperty, 
													 KDEntity.kdNameCoProperty, next);
		}
	});
	$scope.lPainelCoProperty.adicionarAcao('carregarCoProperty', eaCarregarCoProperty, null);
	
	// incluir CoProperty
	var eaIncluirCoProperty = $.fn.elementoAcao({
		aCallback : function() {
			var entidadeNavio =  $scope.gridOptions.getSelectedElement();
			if(!entidadeNavio) {
				mostrarMensagem(KDMessage.kdNavioObrigatorio, "kdInformation");
				return;
			}
			
			if($scope.entidadeCoProperty.key==undefined || $scope.entidadeCoProperty.key==null || $scope.entidadeCoProperty.key.trim()=='') {
				mostrarMensagem(KDMessage.kdUndefinedCoPropertyKey, "kdInformation");
				return false;
			}
			
			if($scope.entidadeCoProperty.value==undefined || $scope.entidadeCoProperty.value==null || $scope.entidadeCoProperty.value.trim()=='') {
				mostrarMensagem(KDMessage.kdUndefinedCoPropertyValue, "kdInformation");
				return false;
			}
			
			$scope.entidadeCoProperty.viewHaveCoProperty = entidadeNavio.viewHaveCoProperty;
			
			var list = getCoQueryObject(KDEntity.kdNameCoProperty, $scope.entidadeCoProperty);

			$scope.requisicao.post(KDLink.kdIncluirCoProperty, list, function(data){
				$scope.gridOptionsCoProperty.incluir(getEntities(data, KDEntity.kdNameCoProperty));				
				$scope.entidadeCoProperty = {};
			});
		}
	});
	$scope.lPainelCoProperty.adicionarAcao("incluir", eaIncluirCoProperty);
	
	// excluir CoProperty
	var eaExcluirCoProperty = $.fn.elementoAcao({
		aCallback : function() {
			var coProperty = $scope.gridOptionsCoProperty.getSelectedElements();
			if (!coProperty || coProperty.length == 0){
				mostrarMensagem(KDMessage.kdSelecioneCoProperty, "kdInformation");
				return false;
			} 				
			
			var list = getCoQueryObject(KDEntity.kdNameCoProperty, coProperty);

			$scope.requisicao.post(KDLink.kdExcluirCoProperty, list, function(data){
				$scope.gridOptionsCoProperty.excluir(data);				
			});
		}
	});
	$scope.lPainelCoProperty.adicionarAcao("excluir", eaExcluirCoProperty);
	
	$scope.limparFiltrosGrids = function() {
		$scope.lFiltro.limparFiltro();
		$scope.entidadeCoProperty.key = "";
		$scope.entidadeCoProperty.value = "";
		$scope.gridOptionsCoProperty.data = [];
	}

	 // ======================================================================================
	 // Processos / Ações / Botões do Grid
	 // ======================================================================================
	 
	 // ======================================================================================
	 // Autocomplete Pais
	 // ======================================================================================
	 
	 $scope.autocompletePais = new $.fn.autocomplete({
			aDynEntityName : KDView.kdFilterPais,   //aDynEntityName
			aDynEntityParams : KDFilterParamsPais,  //aDynEntityParams
			aEntityDTOName : KDEntity.kdNamePais,       //aEntityDTOName
			aAction : KDLink.kdListarPaises,        //aAction
			aTitle: "nome",                 //aTitle
			aDescription: "sigla",           //aDescription
			aSearchfield: "nome"                 //aSearchfield
		});
		
	$scope.acClearpaisId = function(directiveFunc) {
		$scope.clearpaisId = directiveFunc;
	};	 

	$scope.acSetpaisId = function(directiveFunc) {
		$scope.setpaisId= directiveFunc;
	};	
	
	// ======================================================================================
	// Preenchimento das comboboxes (Cadastro de Navio)
	// ======================================================================================
	
	$scope.requisicao.get(KDLink.kdBuscarClasses, function(data){
		$scope.classes = getEnums(data);
	});
	
	$scope.requisicao.get(KDLink.kdBuscarClasseCargas, function(data){
		$scope.classeCargas = getEnums(data);
	});
	
	
}]);