configureApp('/RelatorioPesagem', '/tosp/tosp/plugin/hardware/kernel/relatorios/view/RelatorioPesagem.jsp', 'RelatorioPesagemController', '');

tospApp.controller('RelatorioPesagemController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {
	
	$scope.isRestrito = false;
    
	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.balancas = [
		 {key: "BX", value: "TODAS"},
  	     {key: "B1", value: "B1"},
  	     {key: "B2", value: "B2"},
  	     {key: "B3", value: "B3"},	
  	];
	
	$scope.prepareFilter = function(){		
		if ( !($scope.filterticket || $scope.filteroperacaoModalId) && (!$scope.filterpesagemIni || !$scope.filterpesagemFim)) {
			mostrarMensagem("Data inicio ou fim nao definida", "kdWarning");
			return false;
		}
		$scope.lFiltro.filtrar();
	}
	
	$scope.carregaPerfil = function(callback){
		$scope.requisicao.get(KDLink.kdBuscarPerfisUsuarioLogado, function(data){
			var entities = getEntities(data, KDEntity.kdNameUsuarioEmap);			
			if(entities.length > 0){							
				var usuario = entities[0];
				var remote = usuario.remoteAdress;
				usuario.acessoInterno = remote.startsWith("10.10") || remote.startsWith("127.0.0.1") || remote.startsWith("localhost") ;
				if(usuario.perfisCliente){//Se é usuário externo
					$scope.isRestrito = true;					
					var perfisUsuario = usuario.perfisUsuario.split(",");
					KDFilterParams.clienteUsuarioId = usuario.clienteId;
					perfisUsuario.forEach(function(d, i){						
						if(d.trim() == 'AGENCIA'){
							KDFilterParams.agenciaId = usuario.clienteId;//$scope.isRestrito = true;
						}						
						if(d.trim() == 'DESPACHANTE'){
							KDFilterParams.despachanteId = usuario.clienteId;//$scope.isRestrito = true;
						}
						if(d.trim() == 'OPERADOR'){
							KDFilterParams.operadorId = usuario.clienteId;//$scope.isRestrito = false;
						}						
						if(d.trim() == 'TRANSPORTADORA'){
							KDFilterParams.carrierId = usuario.clienteId;//$scope.isRestrito = false;
						}																
					});
				}	
				return callback(usuario);												
			}				
		});
	}
		
	$scope.setClearTransporteMovimentoFunc = function(directiveFn) {$scope.clearfilternavioMovimentoId = directiveFn;};
	$scope.setTextTransporteMovimentoFunc  = function(directiveFn) {$scope.setfilternavioMovimentoId = directiveFn;};
	
	$scope.autocompleteTransporteMovimento = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterTransporteMovimento,
		aDynEntityParams : KDFilterParamsTransporteMovimento,
		aEntityDTOName   : KDEntity.kdNameTransporteMovimento,
		aAction 		 : KDLink.kdBuscarTransporteMovimento,
		aTitle : "nomeTransporte",
		aDescription : "nroMovimento",
		aSearchfield : "nomeTransporte",
		aOnChange		 : function(dto) {
			KDFilterParams.navioMovimentoId = 0;
			KDFilterParams.labelNavioMovimento = "";
			if(dto){				
				KDFilterParams.navioMovimentoId = dto.id;
				KDFilterParams.labelNavioMovimento = dto.nomeTransporte;
			}		
		}
	});

	$scope.setClearOperacaoModalFunc = function(directiveFn){ $scope.clearfilteroperacaoModalId = directiveFn;};			    
	$scope.setTextOperacaoModalFunc  = function(directiveFn){$scope.setfilteroperacaoModalId = directiveFn;};
	
	$scope.autocompleteOperacaoModal = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterOperacaoModal,
		aDynEntityParams : KDFilterParamsOperacaoModal,
		aEntityDTOName : KDEntity.kdNameOperacaoModal,
		aAction : KDLink.kdBuscarOperacaoModal,
		aTitle: "nomeTransporte",
		aDescription: "view",
		aSearchfield: "nomeTransporte",
		aOnChange		 : function(dto) {
			KDFilterParams.operacaoModalId = 0;
			KDFilterParams.labelOperacaoModal = "";
			if(dto){				
				KDFilterParams.operacaoModalId = dto.id;
				KDFilterParams.labelOperacaoModal = dto.nomeTransporte;
			}		
		}
	});
	
	$scope.setClearTransporteFunc = function(directiveFn){$scope.clearfilterveiculoId = directiveFn;};
	$scope.setTextTransporteFunc = function(directiveFn) {$scope.setfilterveiculoId = directiveFn;};	
	
	$scope.autocompleteTransporte = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterTransporte,
		aDynEntityParams : KDFilterParamsTransporte,
		aEntityDTOName   : KDEntity.kdNameTransporte,
		aAction 		 : KDLink.kdBuscarTransporte,
		aTitle           : "identificador",
		aDescription     : "identificador",
		aSearchfield     : "identificador",
		aOnChange		 : function(dto) {
			KDFilterParams.veiculoId = 0;
			KDFilterParams.labelVeiculo = "";
			if(dto){				
				KDFilterParams.veiculoId = dto.id;
				KDFilterParams.labelVeiculo = dto.nome;
			}	
		}
	});			
	
	$scope.setClearMotoristaFunc = function(directiveFn) {$scope.clearfiltermotoristaId = directiveFn;};
	$scope.setTextMotoristaFunc  = function(directiveFn){$scope.setfiltermotoristaId    = directiveFn;};

	$scope.autocompleteMotorista = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterOO,
		aDynEntityParams : KDFilterParamsMotorista,
		aEntityDTOName : KDEntity.kdNameMotorista,
		aAction : KDLink.kdFiltrarOO,
		aTitle: "nome",
		aSearchfield: "nome",
		aDescription: "idOO",
		aOnChange		 : function(dto) {
			KDFilterParams.motoristaId = 0;
			KDFilterParams.labelMotorista = "";
			if(dto){				
				KDFilterParams.motoristaId = dto.id;
				KDFilterParams.labelMotorista = dto.nome;
			}	
		}
	});

	$scope.setClearClienteFunc = function(directiveFn){$scope.clearfilterclienteId = directiveFn;};
	$scope.setTextClienteFunc  = function(directiveFn){$scope.setfilterclienteId   = directiveFn;};	
	
	$scope.acCliente = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdSimpleNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome",
		aOnChange		 : function(dto) {
			KDFilterParams.clienteId = 0;
			KDFilterParams.labelCliente = "";
			if(dto){				
				KDFilterParams.clienteId = dto.id;
				KDFilterParams.labelCliente = dto.nome;
			}
		}
	});
	
	$scope.setClearDispositivoFisicoFunc = function(directiveFn){$scope.clearfilterdispositivoFisicoId = directiveFn;};
	$scope.setTextDispositivoFisicoFunc  = function(directiveFn){$scope.setfilterdispositivoFisicoId   = directiveFn;};	
	
	$scope.autocompleteDispositivoFisico = $.fn.autocomplete({
		 aDynEntityName : KDView.kdFilterDispositivoFisico,
		 aDynEntityParams : KDFilterParamsDispositivoFisico,
		 aEntityDTOName : KDEntity.kdNameDispositivoFisico,
		 aAction : KDLink.kdBuscarDispositivoFisico,
		 aTitle: "descricao",
		 aDescription : "codigo",
		 aSearchfield: "descricao",
		 aOnChange		 : function(dto) {
			KDFilterParams.dispositivoFisicoId = KDFilterParams.labelDispositivoFisico = "";
			if(dto){				
				KDFilterParams.dispositivoFisicoId = dto.id;
				KDFilterParams.labelDispositivoFisico = dto.descricao;
			}
		}
	});
	
	 // Autocomplete Grupo Mercadoria
	$scope.setClearGrupoMercadoriaFunc = function(directiveFn) {$scope.clearfilterprodutoId = directiveFn;};
	$scope.setTextGrupoMercadoriaFunc  = function(directiveFn) {$scope.setfilterprodutoId = directiveFn;};
	
	$scope.autocompleteGrupoMercadoria = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterGrupoMercadoria,
		aDynEntityParams : KDFilterParamsGrupoMercadoria,
		aEntityDTOName   : KDEntity.kdNameGrupoMercadoria,
		aAction 		 : KDLink.kdBuscarGrupoMercadoria,
		aTitle           : "nroGrupo",
		aDescription     : "id",
		aSearchfield     : "nroGrupo",
		aOnChange		 : function(dto) {
			KDFilterParams.produtoId = 0;
			KDFilterParams.labelProduto = "";
			if(dto){				
				KDFilterParams.produtoId = dto.id;
				KDFilterParams.labelProduto = dto.nroGrupo;
			}
		}
	});

	$scope.updateField = function(property, value){
		KDFilterParams[property] = value;
	}
	
	function parseAllValuesToString (obj) {
    	let str = '';
	    for (var p in obj) {
			if(str !== '') str += ', '        
	        str += '"' + p + '":' + '"' + obj[p] + '"';        
	    }
    	return JSON.parse("{" + str + "}");
	}
	
	$scope.imprimirBilhete = function(){	
		var bilhete = $scope.gridOptions.getSelectedElement();
		if (!bilhete) {
			mostrarMensagem(KDMessage.kdSelectRegister, 'kdWarning');
			return false;
		}
		var parametros = { fileName: "TICKET_EMAP", ticketId: bilhete.pesagemConjuntoId }
		console.log(parametros);
		$scope.imprimirPDF(parametros);
	}
	
	$scope.imprimirTodos = function(){	
		if (!$scope.filterticket && (!$scope.filterpesagemIni || !$scope.filterpesagemFim)) {
			mostrarMensagem("Data inicio ou fim nao definida", "kdWarning");
			return false;
		}

		let parametros = parseAllValuesToString(KDFilterParams);
		parametros["fileName"] = "BILHETES";
		$scope.imprimirPDF(parametros);		
	}

	$scope.imprimirPDF = function(parametros){
		var coQueryObjectDyn = getCoQueryObjectDynamic(parametros, KDView.kdFilter);		
		$scope.requisicao.post(KDLink.kdImprimir, coQueryObjectDyn, function(data){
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

	$scope.carregaPerfil(function(usuario){
		console.log(`usuario_id: ${usuario.id} | acesso_interno : ${usuario.acessoInterno}`);	
		/*
		if((usuario.id == 1032 || usuario.id == 569) && usuario.acessoInterno == false){
			$scope.isRestrito = true;
			let msg = "<p>Voc&ecirc; sabia que a <b>barata</b>, al&eacute;m de conseguir ficar at&eacute; um m&ecirc;s sem comer nada e semanas sem ingerir &aacute;gua, o inseto ainda &eacute; capaz de sobreviver por v&aacute;rios dias <b>sem a cabe&ccedil;a</b>!</p>"
			msg += "<br/>Este recurso n&atilde;o deve ser acessado externamente. Os dados de acesso est&atilde;o sendo monitorados.";
			mostrarMensagem(msg, "kdWarning");
		}*/		
	});
	
}]);