configureApp('/ConsultarEmapLineUp', '/tosp/tosp/plugin/programacaonavio/kernel/lineup/view/ConsultarEmapLineUp.jsp', 'ConsultarEmapLineUp', '');
tospApp.controller('ConsultarEmapLineUp', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {



	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));	

	$scope.requisicao.get(KDLink.kdEstado, function(data) {
		$scope.estados = getEnums(data);
	});

	$scope.requisicao.get(KDLink.kdTipo, function(data) {
		$scope.tipos = getEnums(data);
	});	

	$scope.entidade = {};

	

	////////// AUTOCOMPLETE //////////


	$scope.autocompleteFluxoGrupo = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterFluxoGrupo,
		aDynEntityParams : KDFilterParamsFluxoGrupo,
		aEntityDTOName : KDEntity.kdNameFluxoGrupo,
		aAction : KDLink.kdBuscarFluxoGrupo,
		aTitle: "nome",
		aSearchfield: "nome"
	});

	$scope.setClearFluxoGrupo = function(directive) {
		$scope.clearfilterfluxoGrupoId = directive;
	};

	$scope.setTextFluxoGrupo = function(directiveFn) {
		$scope.setfilterfluxoGrupoId = directiveFn;
	};

	$scope.setClearFluxoGrupoCad = function(directive) {
		$scope.clearfluxoGrupoId = directive;
	};

	$scope.setTextFluxoGrupoCad = function(directiveFn) {
		$scope.setfluxoGrupoId = directiveFn;
	};

	$scope.autocompleteAgencia = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterAgencia,
		aDynEntityParams : KDFilterParamsAgencia,
		aEntityDTOName : KDEntity.kdNameAgencia,
		aAction : KDLink.kdBuscarAgencia,
		aTitle : "nome",
		aDescription : "idOO",
		aSearchfield : "nome"
	});

	$scope.setClearAgenciaId = function(directive) {
		$scope.clearagenciaId = directive;
	}

	$scope.setTextAgenciaId = function(directive) {
		$scope.setagenciaId = directive;
	}

	$scope.autocompleteOperadorModal = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterOperadorModal,
		aDynEntityParams : KDFilterParamsOperadorModal,
		aEntityDTOName : KDEntity.kdNameOperadorModal,
		aAction : KDLink.kdBuscarOperadorModal,
		aTitle: "nome",
		aDescription : "IdOO",
		aSearchfield: "nome"
	});

	$scope.setClearOperadorModalId = function(directiveFunc) {
		$scope.clearfilteroperadorModalId = directiveFunc;
	}

	$scope.setClearOperadorModalIdCadastro = function(directiveFunc) {
		$scope.clearoperadorModalId = directiveFunc;
	}

	$scope.autocompleteCliente = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName : KDEntity.kdNameCliente,
		aAction : KDLink.kdBuscarCliente,
		aTitle : "nome",
		aDescription : "nome",
		aSearchfield : "nome"
	});

	$scope.setClearCliente = function(directive) {
		$scope.clearfilterclienteId = directive;
	}

	$scope.setTextCliente = function(directiveFn) {
		$scope.setfilterclienteId = directiveFn;
	};
	
	//Berço 099
	$scope.lineup099 = {};

	$scope.gridOptions099 = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsBerco099,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdName
	});

	$scope.lFiltro099 = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptions099
	});


	$scope.gridOptions099.data = [];

	//Berço 101
	$scope.lineup101 = {};

	$scope.gridOptions101 = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsBerco101,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdName
	});

	$scope.lFiltro101 = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptions101
	});


	$scope.gridOptions101.data = [];


	//Berço 102
	$scope.lineup102 = {};

	$scope.gridOptions102 = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsBerco102,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdName
	});

	$scope.lFiltro102 = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptions102
	});


	$scope.gridOptions102.data = [];


	//Berço 103
	$scope.lineup103 = {};

	$scope.gridOptions103 = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsBerco103,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdName
	});

	$scope.lFiltro103 = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptions103
	});


	$scope.gridOptions103.data = [];


	//Berço 104
	$scope.lineup104 = {};

	$scope.gridOptions104 = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsBerco104,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdName
	});

	$scope.lFiltro104 = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptions104
	});


	$scope.gridOptions104.data = [];



	//Berço 105
	$scope.lineup105 = {};

	$scope.gridOptions105 = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsBerco105,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdName
	});

	$scope.lFiltro105 = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptions105
	});


	$scope.gridOptions105.data = [];


	//Berço 106
	$scope.lineup106 = {};

	$scope.gridOptions106 = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsBerco106,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdName
	});

	$scope.lFiltro106 = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptions106
	});


	$scope.gridOptions106.data = [];


	//Berço 108
	$scope.lineup108 = {};

	$scope.gridOptions108 = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsBerco108,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdName
	});

	$scope.lFiltro108 = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptions108
	});


	$scope.gridOptions108.data = [];


	$scope.filtrarGrids = function() {
		//lFiltro.filtrar();
		//var queryObjectDynamic = getCoQueryObjectDynamic(KDFilterParamsPrinter, KDView.kdExtracaoDados);
		
		KDFilterParams.situacao = $scope.entidade.filtersituacao;
		KDFilterParams.tipo = $scope.entidade.filtertipo;
		KDFilterParams.clienteId = $scope.entidade.filterclienteId;
		
		var coQueryObjectDyn = getCoQueryObjectDynamic(KDFilterParams, KDView.kdFilter);
	    $scope.requisicao.post(KDLink.kdFiltrar, coQueryObjectDyn, function(data){
	    	var dados = getEntities(data, KDEntity.kdName);
	    	
			$scope.gridOptions099.data =  $.grep(dados, function( item ) {
	    		if(item.viewfluxoGrupoId=='B099'){
	    			return item;
	    		}
	    	});
	    	$scope.gridOptions.data =  $.grep(dados, function( item ) {
	    		if(item.viewfluxoGrupoId=='B100'){
	    			return item;
	    		}
	    	});
	    	$scope.gridOptions101.data = $.grep(dados, function( item ) {
	    		if(item.viewfluxoGrupoId=='B101'){
	    			return item;
	    		}
	    	});
	    	$scope.gridOptions102.data = $.grep(dados, function( item ) {
	    		if(item.viewfluxoGrupoId=='B102'){
	    			return item;
	    		}
	    	});
	    	$scope.gridOptions103.data = $.grep(dados, function( item ) {
	    		if(item.viewfluxoGrupoId=='B103'){
	    			return item;
	    		}
	    	});
	    	$scope.gridOptions104.data = $.grep(dados, function( item ) {
	    		if(item.viewfluxoGrupoId=='B104'){
	    			return item;
	    		}
	    	});
	    	$scope.gridOptions105.data = $.grep(dados, function( item ) {
	    		if(item.viewfluxoGrupoId=='B105'){
	    			return item;
	    		}
	    	});
	    	$scope.gridOptions106.data = $.grep(dados, function( item ) {
	    		if(item.viewfluxoGrupoId=='B106'){
	    			return item;
	    		}
	    	});
	    	$scope.gridOptions108.data = $.grep(dados, function( item ) {
	    		if(item.viewfluxoGrupoId=='B108'){
	    			return item;
	    		}
	    	});
	    });

	}

}]);