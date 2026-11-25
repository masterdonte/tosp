configureApp('/RelatorioPesagemContainer', '/tosp/tosp/plugin/hardware/kernel/relatorios/view/RelatorioPesagemContainer.jsp', 'RelatorioPesagemContainerController', '');

tospApp.controller('RelatorioPesagemContainerController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {
	
	$scope.isRestrito = false;
    
	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	var link = "/tosp/RelatorioContainer/tipoGrupoIso";
	$scope.requisicao.get(link, function(data){
		$scope.tipoGrupoIso = getEnums(data);
		$scope.calculaBitMap();		
	});
	
	$scope.prepareFilter = function(){
		if (!$scope.filterticket && (!$scope.filterdataPesagemIni || !$scope.filterdataPesagemFim)) {
			mostrarMensagem("Data inicio ou fim nao definida", "kdWarning");
			return false;
		}
		$scope.lFiltro.filtrar();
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
			if(dto){				
				KDFilterParams.navioMovimentoId = dto.id;
				$scope.filternavioMovimentoId = dto.id;
				$scope.filterlabelNavioMovimento = dto.nomeTransporte;
			}else{
				KDFilterParams.navioMovimentoId = "";
				$scope.filternavioMovimentoId = "";
				$scope.filterlabelNavioMovimento = " ";
			}			
		}
	});	
				

	$scope.setClearClienteFinFunc = function(directiveFn){$scope.clearfilterclienteFinId = directiveFn;};
	$scope.setTextClienteFinFunc  = function(directiveFn){$scope.setfilterclienteFinId   = directiveFn;};	
	
	$scope.acClienteFin = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdSimpleNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome",
		aOnChange		 : function(dto) {
			if(dto){				
				KDFilterParams.clienteFinId = dto.id;
				$scope.filterclienteFinId = dto.id;
				$scope.filterlabelClienteFin = dto.nome;
			}else{
				KDFilterParams.clienteFinId = "";
				$scope.filterclienteFinId = "";
				$scope.filterlabelClienteFin = " ";
			}	
		}
	});

	
	$scope.setClearClienteCargaFunc = function(directiveFn){$scope.clearfilterclienteCargaId = directiveFn;};
	$scope.setTextClienteCargaFunc  = function(directiveFn){$scope.setfilterclienteCargaId   = directiveFn;};	
	
	$scope.acClienteCarga = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdSimpleNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome",
		aOnChange		 : function(dto) {
			if(dto){				
				KDFilterParams.clienteCargaId = dto.id;
				$scope.filterclienteCargaId = dto.id;
				$scope.filterlabelClienteCarga= dto.nome;
			}else{
				KDFilterParams.clienteCargaId = "";
				$scope.filterclienteCargaId = "";
				$scope.filterlabelClienteCarga = " ";
			}	
		}
	});
	
	 // Autocomplete Grupo Mercadoria

	$scope.setClearfiltergrupoMercadoriaId = function(directiveFn) {
		$scope.clearfiltergrupoMercadoriaId = directiveFn;
	};
	    
	$scope.setTextfiltergrupoMercadoriaId = function(setTextDirectiveFn) {
		$scope.setfiltergrupoMercadoriaId = setTextDirectiveFn;
	};
	
	$scope.autocompleteCampoGrupoMercadoria = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterGrupoMercadoria,
		aDynEntityParams : KDFilterParamsGrupoMercadoria,
		aEntityDTOName : KDEntity.kdNameGrupoMercadoria,
		aAction : KDLink.kdBuscarGrupoMercadoria,
		aTitle: "nroGrupo",
		aDescription : "viewtransporteMovimentoId",
		aSearchfield: "nroGrupo",
		aSearchMinlen : 2,
		aOnChange: function(dto) {
			if(dto){				
				KDFilterParams.grupoMercadoriaId = dto.id;
				$scope.filtergrupoMercadoriaId = dto.id;
				$scope.filterlabelGrupoMercadoria = dto.nroGrupo;
			}else{
				KDFilterParams.grupoMercadoriaId = "";
				$scope.filtergrupoMercadoriaId = "";
				$scope.filterlabelGrupoMercadoria = " ";
			}	
		}
	});

	
	$scope.setClearCodigoISOFuncFtr = function(directiveFn) {
	    $scope.clearfiltercodigoIsoId = directiveFn;
	};
	
	// 	CodigoISO
	
	$scope.autocompleteCodigoISOFtr = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterCodigoISO,
		aDynEntityParams : KDFilterParamsCodigoISO,
		aEntityDTOName : KDEntity.kdNameCodigoISO,
		aAction : KDLink.kdBuscarCodigoISO,
		aTitle: "codigo",
		aDescription: "view",
		aSearchfield: "codigoLike",
		aOnChange: function(dto) {
			if(dto){				
				KDFilterParams.codigoIsoId = dto.id;
				$scope.filtercodigoIsoId = dto.id;
				$scope.filterlabelCodigoIso = dto.codigo;
			}else{
				KDFilterParams.codigoIsoId = "";
				$scope.filtercodigoIsoId = "";
				$scope.filterlabelCodigoIso = " ";
			}			
		}
	});
	

	// Combo Modalidade
	$scope.requisicao.get(KDLink.kdBuscarModalidade, function(data){
		$scope.kdModalidades = getEnums(data);
	});
	
	$scope.changeModalidadeGm = function(value) {
	    if (value == null) {
		$scope.filtermodalidadeGm = "";
		KDFilterParams.labelModalidade = " "
	    } else {
		KDFilterParams.labelModalidade = $("#filtermodalidadeGm option:selected").text();
		$scope.filtermodalidadeGm = value;
	    }
	}
    	
	// Combo Estado
	$scope.requisicao.get(KDLink.kdBuscarEstado, function(data){
		$scope.kdEstado = getEnums(data);
	});
	
	$scope.changeEstado = function(value) {
	    if (value == null) {
		$scope.filterestado = "";
		KDFilterParams.labelEstado= " "
	    } else {
		KDFilterParams.labelEstado = $("#filterestado option:selected").text();
		$scope.filterestado = value;
	    }
	}
    	
	// Combo Categoria
	$scope.requisicao.get(KDLink.kdBuscarCategoria, function(data){
		$scope.kdCategorias = getEnums(data);
	});
	
	$scope.changeCategoria = function(value) {
	    if (value == null) {
		$scope.filtercategoria = "";
		KDFilterParams.labelCategoria = " "
	    } else {
		KDFilterParams.labelCategoria = $("#filtercategoria option:selected").text();
		$scope.filtercategoria = value;
	    }
	}
	
	// Combo Cheio Vazio
	$scope.requisicao.get(KDLink.kdBuscarCheioVazio, function(data){
		$scope.kdCheioVazio = getEnums(data);
	});
	

	$scope.changeCheioVazio = function(value) {
	    if (value == null) {
		$scope.filtercheioVazio = "";
		KDFilterParams.labelCheioVazio = " ";
	    } else {
		KDFilterParams.labelCheioVazio = $("#filtercheioVazio option:selected").text();
		$scope.filtercheioVazio = value;
	    }
	}
	
	
	$scope.changeEntradaInicio = function(value) {
	    if (!value) {
		KDFilterParams.dataEntradaInicio = "";
		$scope.filterdataEntradaInicio = "";
	    } else {
		KDFilterParams.dataEntradaInicio = value;
		$scope.filterdataEntradaInicio = value;
	    }  
	}
	
	$scope.calculaBitMap = function(){		
		var valorCalc = 0;
		var tempCalc = 0;
		$scope.tipoGrupoIso.forEach(function(item, i){	
			let nome = 'filterkd' + item.value;
			var checado = $("input[name="+nome+"]:checked").length > 0;	
			if(checado)
				valorCalc += Math.pow(2, item.key)
			tempCalc += Math.pow(2, item.key)
		});
		if(valorCalc == 0) valorCalc = tempCalc;
		KDFilterParams.grupoIso = valorCalc
	}
	
	$scope.imprimirBilhete = function(){	
		var ticket = $scope.gridOptions.getSelectedElement();
		if (!ticket) {
			mostrarMensagem(KDMessage.kdSelectRegister, 'kdWarning');
			return false;
		}
		var parametros = { fileName: "TICKET_EMAP", ticketId: ticket.pesagemConjuntoId };
		
		var coQueryObjectDyn = getCoQueryObjectDynamic(parametros, KDView.kdFilter);		
		$scope.requisicao.post(KDLink.kdImprimirRelatorio, coQueryObjectDyn, function(data){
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
	
}]);