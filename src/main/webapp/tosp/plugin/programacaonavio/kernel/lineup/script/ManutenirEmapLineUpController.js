configureApp('/ManutenirEmapLineUp', '/tosp/tosp/plugin/programacaonavio/kernel/lineup/view/ManutenirEmapLineUp.jsp', 'ManutenirEmapLineUp', '');
tospApp.controller('ManutenirEmapLineUp', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {
	
	$scope.filterparamLineUp = 1;
	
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

	$scope.atualizar = function(){
		var lLineUp = $scope.gridOptions.getSelectedElement();
		if(lLineUp == null || lLineUp == undefined){
			mostrarMensagem(KDMessage.kdSelectRegister, "kdInformation" );
			return;
		}
		KDFilterParams.page = 0;
		KDFilterParams.id =lLineUp.id;
		var coQueryObjectDynamic = getCoQueryObjectDynamic(KDFilterParams, KDView.kdFilter);
		
		$scope.requisicao.post(KDLink.kdFiltrar, coQueryObjectDynamic, function(data){
			KDFilterParams.id=null;
			KDFilterParams.page = null;
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {       
				var resultado = getEntities(data, KDEntity.kdName);
				
				if(resultado.length > 0){
					$scope.entidade = resultado[0];					
					$('#edxfluxogrupocad_value').val($scope.entidade.viewfluxoGrupoIdMan);				
					$('#manutenirCadastrar').modal('toggle');
				}
			}
		});
	};

	$scope.atualizarOK = function(){
		var lLineUp = $scope.gridOptions.getSelectedElement();

		var kdAtualizarParams = {
				"lineUpId" : lLineUp.id,
				"previsaoAtracacao" : $scope.entidade.previsaoAtracacao,
				"previsaoSaida" : $scope.entidade.previsaoSaida,
				"fluxoGrupoId" : $scope.entidade.fluxoGrupoIdMan, 
				"observacao" : $scope.entidade.observacao
		};

		var queryObjectDynamic = getCoQueryObjectDynamic(kdAtualizarParams, KDView.kdFilter );
		$scope.requisicao.post(KDLink.kdAtualizar, queryObjectDynamic, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else { 
				$('#manutenirCadastrar').modal('toggle');
				if($scope.entidade.calculoLineUp){
					$scope.calcular();
				}
				
			}
		});

	};

	$scope.retirarAncora = function(){
		var lLineUp = $scope.gridOptions.getSelectedElement();
		if(lLineUp == null || lLineUp == undefined){
			mostrarMensagem(KDMessage.kdSelectRegister, "kdInformation" );
			return;
		}
		
		var kdAtualizarParams = {
				"lineUpId" : lLineUp.id,
				"previsaoAtracacao" : null,
				"previsaoSaida" : null,
				"fluxoGrupoId" : null, 
				"observacao" : null
		};

		var queryObjectDynamic = getCoQueryObjectDynamic(kdAtualizarParams, KDView.kdFilter );
		$scope.requisicao.post(KDLink.kdAtualizar, queryObjectDynamic, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else { 				
				$scope.calcular();
			}
		});

	}
	$scope.calcular = function(){

		$scope.requisicao.post(KDLink.kdCalcular, {}, function(data) {
			if(existMessageWithType(data, "kdError")){
				mostrarMensagem(data, "kdError");
			}else{
				$scope.gridOptions.data = [];
				$scope.lFiltro.filtrar();
			}
				
		});
	};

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

	$scope.autocompleteNavio = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterNavio,
		aDynEntityParams : KDFilterParamsNavio,
		aEntityDTOName   : KDEntity.kdNameNavio,
		aAction 		 : KDLink.kdBuscarNavios,
		aTitle           : "nome",
		aDescription     : "identificador",
		aSearchfield     : "nome"
	});

	$scope.setClearNavioFunc = function(directiveFn){$scope.clearfilternavioId = directiveFn;};
	$scope.setTextNavioFunc  = function(directiveFn){$scope.setfilternavioId   = directiveFn;};




}]);