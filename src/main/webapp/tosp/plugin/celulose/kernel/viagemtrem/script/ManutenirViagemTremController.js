configureApp('/ManutenirViagemTrem', '/tosp/tosp/plugin/celulose/kernel/viagemtrem/view/ManutenirViagemTrem.jsp', 'ManutenirViagemTremController', '');
tospApp.controller('ManutenirViagemTremController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {
	
	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$scope.carregaPerfil = function(){
		$scope.requisicao.get(KDLink.kdBuscarPerfisUsuario, function(data){
			var entities = getEntities(data, KDEntity.kdSimpleNameUsuarioEmap);
			if(entities.length == 0) return;
			const perfis = entities[0].perfisUsuario.split(",");
			$scope.temPermissao = perfis.includes('ADMINISTRADOR') || perfis.includes('INSPETORIA');		
		});
	}
	$scope.carregaPerfil();
	
	$scope.togglePopup = (frameId) => { $(frameId).modal("toggle");}

	$scope.setClearCarrierFilter = function(directiveFunc) { $scope.clearfiltercarrierId = directiveFunc; };
	$scope.setClearCarrierCad = function(directiveFunc) { $scope.clearcarrierId = directiveFunc;};
	$scope.setTextCarrierCad = function(directiveFunc) {$scope.setcarrierId= directiveFunc;};
	$scope.autocompleteCarrier = new $.fn.autocomplete({
		aDynEntityName 			: KDView.kdFilterCarrier,
		aDynEntityParams 		: KDFilterParamsCarrier,
		aEntityDTOName 			: KDEntity.kdNameCarrier,
    		aAction 			: KDLink.kdBuscarCarriers,
    		aTitle				: "nome",
		aDescription			: "sigla",
		aSearchfield			: "nome" 
	});
	
	$scope.setClearLocomotivaFilter = function(directiveFunc) { $scope.clearfilterlocomotivaId = directiveFunc;};
	$scope.setClearLocomotivaCad = function(directiveFunc) { $scope.cleartransporteId = directiveFunc;};
	$scope.setTextLocomotivaCad = function(directiveFunc) { $scope.settransporteId = directiveFunc;};
	
	$scope.autocompleteLocomotiva = new $.fn.autocomplete({
		aDynEntityName 	  : KDView.kdFilterLocomotiva,
		aEntityDTOName 	  : KDEntity.kdNameLocomotiva,
		aAction 		  : KDLink.kdBuscarLocomotiva,
		aDynEntityParams  : KDFilterParamsLocomotiva,
		aTitle			  : "nome",
		aDescription	  : "identificador",
		aSearchfield	  : "nome"
	});

	$scope.setClearVagaoCad = function(directiveFunc) { $scope.cleartremTransporteId = directiveFunc;};
	$scope.setTextVagaoCad = function(directiveFunc)  { $scope.settremTransporteId   = directiveFunc;};
	$scope.autocompleteVagao = new $.fn.autocomplete({
		aDynEntityName 	  : KDView.kdFilterLocomotiva,
		aEntityDTOName 	  : KDEntity.kdNameLocomotiva,
		aAction 		  : KDLink.kdBuscarLocomotiva,
		aDynEntityParams  : KDFilterParamsVagao,
		aTitle			  : "nome",
		aDescription	  : "identificador",
		aSearchfield	  : "nome",
		aOnChange         :(dto) => {
			//console.log(dto); bug tos devido a duas entidades terem o mesmo atributo(transporteId); workaround
			$scope.entidadeComposicaoTransporte.transporteId = (dto) ? dto.id : '';
		}
	});

	$scope.setTextCondutorId = function(directiveFunc) { $scope.setcondutorId = directiveFunc; };
	$scope.setClearCondutorId = function(directiveFunc) { $scope.clearcondutorId = directiveFunc; };
	$scope.autocompleteCondutorIDCad = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterCondutor,
		aDynEntityParams : KDFilterParamsCondutor,
		aEntityDTOName : KDEntity.kdNameCondutor,
		aAction : KDLink.kdBuscarCondutores,
		aTitle: "nome",
		aDescription: "viewmodal",
		aSearchfield: "nome" 
	});
	
	 $scope.limparTodasAsGrids = function() {
		$scope.lFiltro.limparFiltro();
		$scope.limparGridsSecundarias();
	 }
	 
	 $scope.requisicao.get(KDLink.kdListarEstados, function(data){
		$scope.status = getEnums(data);
	 });

	$scope.entidadeComposicaoTransporte = {};
	$scope.gridOptions.cbRowSelectionChanged = (row, event) => { $scope.limparGridsSecundarias(); }
	$scope.limparGridsSecundarias = () => { $scope.gridOptionsComposicaoTransporte.data = []; }	
	
	$scope.gridOptionsComposicaoTransporte = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsComposicaoTransporte,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdNameComposicaoTransporte
	});

	$scope.lFiltroComposicaoTransporte = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsComposicaoTransporte
	});

	$scope.lPainelComposicaoTransporte = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsComposicaoTransporte
	});

	$scope.lFormComposicaoTransporte = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp : $http,
		 aId :      "#manutenirComposicaoTransporte",
		 aEntidade : "entidadeComposicaoTransporte",
		 aKdName : KDEntity.kdNameComposicaoTransporte,
		 aPreCondicao : PreCondicaoComposicaoTransporte,
		 aTipo : KDTipoAcao.kdFormCadastro
	 });
		
	$scope.gridOptionsComposicaoTransporte.data = [];
	
	$scope.isPreparedCT = () => {
		var viagem = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
		if (!viagem) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdInformation');
			return false;
		}
				
		KDFilterParamsComposicaoTransporte.transporteMovimentoId = viagem.id;
		$scope.entidadeComposicaoTransporte.composicaoId = viagem.composicaoId;
		$scope.entidadeComposicaoTransporte.viewcomposicaoId = viagem.viewcomposicaoId;
		return $scope.entidadeComposicaoTransporte;
	}
	
	$scope.okUploadComposicaoCvs = function() {
		if (!$scope.inputfiles || $scope.inputfiles.length == 0){
			mostrarMensagem(KDMessage.kdErroArquivoNaoDefinido, "kdError");
			return false;	
		}
		var coQueryObject = getCoQueryObject(KDEntity.kdNameComposicaoTransporte, $scope.entidadeComposicaoTransporte);
		$scope.requisicao.upload(KDLink.kdUploadComposicaoTransporte, coQueryObject, function(data){
			mostrarMensagem(KDMessage.kdProcessamentoArquivoOK, "kdInformation");			
			$("#uploadComposicaoTransporte").modal('toggle');
			$("#inputfiles").val('');
		}, $scope.inputfiles);
	}

	const eaCarregarComposicaoTransporte = $.fn.elementoAcao({aCallback : function() {
		if($scope.isPreparedCT() == false) return;
		$scope.filtrarComposicaoTransporte();
	}});
	
	const eaUploadComposicaoTransporte = $.fn.elementoAcao({aCallback : function() {
		if($scope.isPreparedCT() == false) return;
		$("#uploadComposicaoTransporte").modal('toggle');
	}});
	
	const eaExcluirComposicaoTransporte = $.fn.elementoAcao({aCallback : function() {
		if($scope.isPreparedCT() == false) return;
		
		var selected = $scope.gridOptionsComposicaoTransporte.getSelectedElement();
		if (!selected) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdInformation');
			return false;
		}
		
		$scope.lConfirmBox.open('Excluir Transporte', KDMessage.kdConfirmarOperacao, function() {
			const coQueryObject = getCoQueryObject(KDEntity.kdNameComposicaoTransporte, selected);			
			$scope.requisicao.post(KDLink.kdExcluirComposicaoTransporte, coQueryObject, function(data){
				$scope.gridOptionsComposicaoTransporte.excluir(getEntities(data, KDEntity.kdNameComposicaoTransporte));
				mostrarMensagem('O registro foi excluido', "kdInformation");			
			});
		});	
		
	}});

	$scope.filtrarComposicaoTransporte = function(next) {				
		if(KDFilterParamsComposicaoTransporte.transporteMovimentoId){
			$scope.lFiltroComposicaoTransporte.filtrarEntidade(KDLink.kdFiltrarComposicaoTransporte, KDFilterParamsComposicaoTransporte, KDView.kdFilterComposicaoTransporte, KDEntity.kdNameComposicaoTransporte, next)
			$scope.gridOptionsComposicaoTransporte.data = [];
		}
	}
	
	$scope.lPainelComposicaoTransporte.adicionarAcao('incluir',  $scope.lFormComposicaoTransporte, KDLink.kdIncluirComposicaoTransporte);
	$scope.lPainelComposicaoTransporte.adicionarAcao('excluir',  eaExcluirComposicaoTransporte);
	$scope.lPainelComposicaoTransporte.adicionarAcao('carregar', eaCarregarComposicaoTransporte);
	$scope.lPainelComposicaoTransporte.adicionarAcao('upload',   eaUploadComposicaoTransporte);
	
	
	$scope.prepareReabrirComposicao = function() {
		$scope.composicao = {};
		$scope.togglePopup('#reabrirComposicaoPopup')
	}
	
	$scope.reabrirComposicao = function() {
		const objeto = $scope.composicao;
		
		if (!objeto.composicaoId) {
			mostrarMensagem("O composicao Id não informada!", 'kdInformation');
			return false;
		}
		
		if (!objeto.observacao || objeto.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 carausuariocteres!", 'kdError');
			return false;
		}
				
		var coQueryDynamic = getCoQueryObjectDynamic(objeto, KDView.kdFilterLocomotiva);
		$scope.requisicao.post(KDLink.kdReabrirComposicao, coQueryDynamic, function(data){
			if (existMessageWithType(data, "kdInformation"))
				mostrarMensagem(data, "kdInformation");
			if (existMessageWithType(data, "kdWarning"))
				mostrarMensagem(data, "kdWarning");
			$scope.togglePopup('#reabrirComposicaoPopup')
		});		
	}
		
}]);