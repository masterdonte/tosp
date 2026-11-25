configureApp('/AutorizacaoEmap', '/tosp/tosp/plugin/comun/generic/autorizacaoemap/view/ManutenirAutorizacaoEmap.jsp', 'AutorizacaoEmapController', '');
tospApp.controller('AutorizacaoEmapController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {
	
	$scope.usuario = null;
	$scope.clienteLogadoId = null;
		
	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.carregaUsuarioLogado = function(){
		$scope.requisicao.get(KDLink.kdBuscarUsuarioLogado, function(data){
			let entities = getEntities(data, KDEntity.kdNameUsuario);
			if(entities.length == 0) return;
			$scope.usuario = entities[0];
			$scope.clienteLogadoId = ($scope.usuario.perfisCliente) ? $scope.usuario.clienteId : null;
			KDFilterParams.clienteLogadoId = $scope.clienteLogadoId;
		});
	}
	
	$scope.abrirFecharPopup = function(popup){
		$(popup).modal('toggle');
	}
		
	$scope.requisicao.get(KDLink.kdListarEstadosAutorizacao, function(data){$scope.estadosAutorizacao = getEnums(data);});
	$scope.requisicao.get(KDLink.kdListarEntradaSaida, function(data){$scope.entradaSaida = getEnums(data);});
	
	$scope.limparTodasAsGrids = function(){
		$scope.lFiltro.limparFiltro();
		// Limpar todas as properties de um objeto
		Object.entries(KDFilterParams).forEach(item => KDFilterParams[item[0]] = '');
		//persiste esse campo para pesquisa de usuário externo
		KDFilterParams.clienteLogadoId = $scope.clienteLogadoId;
	}
	
	$scope.filtrarPrincipal = function(){		
		$scope.lFiltro.filtrar();
	}
		
	$scope.setCleartransporteId = function(directiveFunc){$scope.cleartransporteId = directiveFunc;};
	$scope.setTexttransporteId = function(directiveFunc){$scope.settransporteId = directiveFunc;};
	
	$scope.setClearTransporteFilter = function(directiveFunc){$scope.clearfiltertransporteId = directiveFunc;};
	$scope.setTextTransporteFilter = function(directiveFunc){$scope.setfiltertransporteId = directiveFunc;};

	$scope.autocompleteTransporte = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterTransporte,
		aDynEntityParams : KDFilterParamsTransporte,
		aEntityDTOName : KDEntity.kdNameTransporte,
		aAction : KDLink.kdBuscarTransporte,
		aTitle: "nome",
		aDescription: "identificador",
		aSearchfield: "nome",
		aOnChange: function(dto) {
			KDFilterParams.transporte = KDFilterParams.transporteId = "";			
			if(dto){				
				KDFilterParams.transporte = dto.nome;
				KDFilterParams.transporteId = dto.id;
			}	
		}
	});
	
	$scope.setClearCarrierId = function(directiveFunc){$scope.clearcarrierId = directiveFunc;};
	$scope.setTextCarrierId = function(directiveFunc){$scope.setcarrierId = directiveFunc;};
	
	$scope.setClearCarrierFilter = function(directiveFunc){$scope.clearfiltercarrierId = directiveFunc;};
	$scope.setTextCarrierFilter = function(directiveFunc){$scope.setfiltercarrierId = directiveFunc;};

	$scope.autocompleteCarrier = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterTransportadora,
		aDynEntityParams : KDFilterParamsTransportadora,
		aEntityDTOName : KDEntity.kdNameTransportadora,
		aAction : KDLink.kdBuscarTransportadora,
		aTitle: "nome",
		aDescription: "identificador",
		aSearchfield: "nome",
		aOnChange: function(dto) {
			KDFilterParams.carrier = KDFilterParams.carrierId = "";			
			if(dto){				
				KDFilterParams.carrier = dto.nome;
				KDFilterParams.carrierId = dto.id;
			}	
		}
	});
	
	$scope.setClearClienteIdFin = function(directiveFunc){$scope.clearclienteIdFin = directiveFunc;};
	$scope.setTextClienteIdFin = function(directiveFunc){$scope.setclienteIdFin = directiveFunc;};
		
	$scope.setClearClienteFilter = function(directiveFunc){$scope.clearfilterclienteId = directiveFunc;};
	$scope.setTextClienteFilter = function(directiveFunc){$scope.setfilterclienteId = directiveFunc;};
	
	$scope.autocompleteCliente = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome",
		aOnChange: function(dto) {
			KDFilterParams.cliente = KDFilterParams.clienteId = "";			
			if(dto){				
				KDFilterParams.cliente = dto.nome;
				KDFilterParams.clienteId = dto.id;
			}	
		}
	});

	$scope.setClearUsuarioAutFilter = function(directiveFunc){$scope.clearfilterusuarioId = directiveFunc;};
	$scope.setTextUsuarioAutFilter = function(directiveFunc){$scope.setfilterusuarioId = directiveFunc;};

	$scope.autocompleteUsuarioAut = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterUsuario,
		aDynEntityParams : KDFilterParamsUsuarioAut,
		aEntityDTOName   : KDEntity.kdNameUsuario,
		aAction 		 : KDLink.kdBuscarUsuarioAut,
		aTitle           : "name",
		aDescription     : "idOO",
		aSearchfield     : "name",
		aOnChange: function(dto) {			
			if(dto){				
				KDFilterParams.usuarioId = dto.id;
			}	
		}
	});

	$scope.setClearCondutor = function(directiveFunc){$scope.clearcondutorId = directiveFunc;};
	$scope.setTextCondutor = function(directiveFunc){$scope.setcondutorId = directiveFunc;};

	$scope.setClearCondutorFilter = function(directiveFunc){$scope.clearfiltercondutorId = directiveFunc;};
	$scope.setTextCondutorFilter = function(directiveFunc){$scope.setfiltercondutorId = directiveFunc;};

	$scope.autocompleteCondutor = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCondutor,
		aDynEntityParams : KDFilterParamsCondutor,
		aEntityDTOName   : KDEntity.kdNameCondutor,
		aAction 		 : KDLink.kdBuscarCondutor,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome",
		aOnChange: function(dto) {			
			if(dto){				
				KDFilterParams.condutorId = dto.id;
			}	
		}
	});
	
	$scope.setClearAutorizacaoTipo = function(directiveFunc){$scope.clearautorizacaoTipoId = directiveFunc;};
	$scope.setTextAutorizacaoTipo = function(directiveFunc){$scope.setautorizacaoTipoId = directiveFunc;};
		
	$scope.setClearAutorizacaoTipoFilter = function(directiveFunc){$scope.clearfilterautorizacaoTipoId = directiveFunc;};
	$scope.setTextAutorizacaoTipoIdFilter = function(directiveFunc){$scope.setfilterautorizacaoTipoId = directiveFunc;};

	$scope.autocompleteAutorizacaoTipo = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterTipoAutorizacao,
		aDynEntityParams : KDFilterParamsTipoAutorizacao,
		aEntityDTOName   : KDEntity.kdNameTipoAutorizacao,
		aAction 		 : KDLink.kdListartiposAutorizacao,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome",
		aOnChange: function(dto) {			
			if(dto){				
				KDFilterParams.autorizacaoTipoId = dto.id;
			}	
		}
	});
	
	$scope.criarAutorizacao = function(){		
		var erros = [];
		
		if (!$scope.entidade.transporteId ) {
			erros.push(KDMessage.msgTransporteIndefinido);
		}
		
	    if ($scope.entidade.clienteIdFin == null) {
			erros.push(KDMessage.msgClienteIndefinido);
		}
		
		if (!$scope.entidade.carrierId ) {
			erros.push(KDMessage.msgCarrierIndefinido);
		}
		
		if (!$scope.entidade.condutorId ) {
			erros.push(KDMessage.msgCondutorIndefinido);
		}
		
		if ($scope.entidade.tipoES == null ) {
			erros.push(KDMessage.msgTipoEsIndefinido);
		}

		if (!$scope.entidade.nroEixos ) {
			erros.push(KDMessage.msgNroEixoIndefinido);
		}
		
		if(erros.length>0){
			mostrarMensagem(erros, 'kdError');
			return false;
		}
		var coQueryObject = getCoQueryObject(KDEntity.kdName, $scope.entidade);
		
		$scope.requisicao.post(KDLink.kdIncluir, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			}	
			mostrarMensagem(KDMessage.msgAutorizacaoCriada, "kdSuccess");
			$scope.abrirFecharPopup("#manutenirCadastro");		
		});
	}
	
		
	$scope.cancelar = function(){	
		var autorizacao = $scope.gridOptions.getSelectedElement();
		if (!autorizacao) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdInformation');
			return false;
		}		
		var coQueryObject = getCoQueryObject(KDEntity.kdName, autorizacao);		
		$scope.requisicao.post(KDLink.kdCancelar, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {
				$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));
					
			}
		});
		
	}
	
	$scope.imprimirAutorizacao = function(){
		let autorizacao = $scope.gridOptions.getSelectedElement();
		if (!autorizacao) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdInformation');
			return false;
		}
		
		var parametros = {			
    		fileName: "AUTORIZACAO_TICKET",
			autorizacaoId: autorizacao.id
		}
		var coQueryObjectDyn = getCoQueryObjectDynamic(parametros, KDView.kdFilter);		
		$scope.requisicao.post(KDLink.kdImprimirTicket, coQueryObjectDyn, function(data){
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
				return false;
			}else if (data && data.file) {
				var contentType = 'application/pdf';						
				var file;											
				var byteCharacters = atob(data.file);
				var byteNumbers = new Array(byteCharacters.length);
				for (var i = 0; i < byteCharacters.length; i++) {
					byteNumbers[i] = byteCharacters.charCodeAt(i);
				}
				var byteArray = new Uint8Array(byteNumbers);
				file = new Blob([byteArray], { type: contentType });			
				var fileURL = URL.createObjectURL(file);
				var anchor = angular.element('<a/>');
				anchor.attr({
					href: fileURL,
					target: '_blank',
					download: data.fileName
				})[0].click();				
			}	
		});
	}	

	
	$scope.prepareCadastrar = function(){	
		$scope.entidade = new Object();
		$scope.entidade.clienteIdFin = KDFilterParams.clienteLogadoId;
		$scope.entidade.viewclienteIdFin = $scope.usuario.viewclienteId;
		return $scope.entidade;					
	}
		
	$scope.carregaUsuarioLogado();
} ]);