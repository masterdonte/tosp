configureApp('/ManutenirPedidoAtracacao', '/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/view/ManutenirPedidoAtracacao.jsp', 'ManutenirPedidoAtracacaoController', '');
tospApp.controller('ManutenirPedidoAtracacaoController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.usuario = {};
	$scope.navioSelected = {};
	$scope.pedidoatracacao = {};
	$scope.showSiscarga = () => $scope.entidade.viewsiscargaArmador = ($scope.armadorSelected) ? $scope.armadorSelected.siscarga : ''; 
	
	$scope.carregaPerfil = function(){
		$scope.requisicao.get(KDLink.kdBuscarPerfisUsuarioLogado, function(data){
			var entities = getEntities(data, KDEntity.kdNameUsuarioEmap);
			if(entities.length > 0){							
				$scope.usuario = entities[0];				
				$scope.usuario.interno = true;
				$scope.usuario.perfilOperador = false;
				$scope.usuario.perfilAgencia = false;
				$scope.usuario.perfilCliente = false;
				
				if($scope.usuario.perfisCliente){//Se é usuário externo					
					$scope.usuario.interno = false;					
					var perfisCliente = $scope.usuario.perfisCliente.split(",");
					//var perfisUsuario = $scope.usuario.perfisUsuario.split(",");
					perfisCliente.forEach(function(d){//function(d,i)
						if(d.trim() == 'OPERADORMODAL'){
							$scope.usuario.perfilOperador = true;
						}
						if(d.trim() == 'AGENCIA'){							
							$scope.usuario.perfilAgencia = true;
						}
						if(d.trim() == 'CLIENTE'){							
							$scope.usuario.perfilCliente = true;
						}						
					});

					KDFilterParams.clienteLogadoId              = $scope.usuario.clienteId;
					KDFilterParamsItemPedido.clienteLogadoId    = $scope.usuario.clienteId;
					KDFilterParamsTarifario.clienteId           = $scope.usuario.clienteId;
					KDFilterParamsArquivoPedido.clienteLogadoId = $scope.usuario.clienteId;
					
					/*if($scope.usuario.perfilAgencia == true){
						KDFilterParams.agenciaId = $scope.usuario.clienteId;
					}*/
				}
				//alert(JSON.stringify($scope.usuario));				
			}				
		});
	}
	
	$scope.carregaPerfil();
	
	$scope.tab = 'itempedido';
	
	$scope.prepareCadastrar = function(){		
		$scope.entidade = new Object();
		$scope.entidade.viewsiscargaArmador = '';
		if(!$scope.usuario.interno){
			$scope.entidade.agenciaId = $scope.usuario.clienteId;
			$scope.entidade.viewagenciaId = $scope.usuario.viewclienteId;
		}
		return $scope.entidade;					
	}

	$scope.requisicao.get(KDLink.kdEstado,     function(data){$scope.estadosPedidoAtracacao = getEnums(data);});
	$scope.requisicao.get(KDLink.kdObjAtracacao, function(data){$scope.listarObjetivosAtracacao = getEnums(data);});
	$scope.requisicao.get(KDLink.kdCategoria, function(data){$scope.categorias = getEnums(data);});
	$scope.requisicao.get(KDLink.kdModalidade, function(data){$scope.modalidades = getEnums(data);});	
	$scope.requisicao.get(KDLink.kdBuscarAreasFundeio, function(data){$scope.areasFundeio = getEnums(data);});
	$scope.requisicao.get(KDLink.kdBuscarNiveisSeguranca, function(data){$scope.niveisSeguranca = getEnums(data);});
	$scope.requisicao.get(KDLink.kdBuscarTiposEquipamento, function(data){$scope.tiposEquipamento = getEnums(data);});
	$scope.requisicao.get(KDLink.kdShipType, function(data){$scope.listShipType = getEnums(data);});
	
	$scope.requisicao.get(KDLink.kdBordo, function(data){
		const bordos1 = getEnums(data);
		const bordos2 = [...bordos1]; // Making a copy cus i need to change the array [kdBombordo, kdBoreste, kdCentrais, kdAmbos]
		bordos1.splice(3, 1); // [kdBombordo, kdBoreste, kdAmbos]; At position 3, remove 1 element
		bordos2.splice(2, 1); // [kdBombordo, kdBoreste, kdAmbos]; At position 2, remove 1 element
		$scope.bordosEquip = bordos1;
		$scope.bordosPref  = bordos2;
	});
	
	$scope.requisicao.post(KDLink.kdBuscarLinhaServico, getCoQueryObjectDynamic({}, KDView.kdFilterLinhaServico), (data)=>{
		$scope.linhaServico = getEntities(data, KDEntity.kdNameLinhaServico);		
	});
			
	$scope.filtrarPrincipal = function(){				
		$scope.limparGridsSecundarias();
		$scope.lFiltro.filtrar();
	}

	$scope.limparTodasAsGrids = function(){		
		$scope.lFiltro.limparFiltro(); 
		$scope.limparGridsSecundarias();
	}

	$scope.limparGridsSecundarias = function(){				
		$scope.gridOptionsItemPedido.data = [];
		$scope.gridOptionsTarifario.data = [];
		$scope.gridOptionsBloqueio.data = [];
		$scope.gridOptionsArquivoPedidoAtracacao.data = [];
		$scope.notOnlyOneItemSel = true;//bloquear botao de exclusão e edicao dos itens quando nao tiver apenas um item selecionado
	}
	
	$scope.gridOptions.cbRowSelectionChanged = function(){//function(row, event)		
		var pedido = $scope.gridOptions.getSelectedElement();
		$scope.nroAtracacoesPedido = [];
		
		KDFilterParams.pedidoAtracacaoId = pedido.id;				
		$scope.navioSelected = {id: pedido.navioId, nome: pedido.viewnavioId };
		
		for(let i = 1; pedido && i <= pedido.atracacoes; i ++){
			$scope.nroAtracacoesPedido.push({text: `${i}`, value: i});
		}
		
		$scope.limparGridsSecundarias();
	}
	
	// Pesquisa Pedido Atracacao Operador Modal
	$scope.setClearOperadorFunc = function(directiveFn) {$scope.clearfilteroperadorId = directiveFn;};
	$scope.setTextOperadorFunc  = function(directiveFn) {$scope.setfilteroperadorId = directiveFn;};
	// Cadastro Item Pedido Atracacao Operador Modal	
	$scope.setClearOperadorItemCadFunc = function(directiveFn) {$scope.clearoperadorModalId = directiveFn;};
	$scope.setTextOperadorItemCadFunc  = function(directiveFn) {$scope.setoperadorModalId = directiveFn;};

	$scope.autocompleteOperador = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterOperador,
		aDynEntityParams : KDFilterParamsOperador,
		aEntityDTOName   : KDEntity.kdNameOperador,
		aAction 		 : KDLink.kdBuscarOperador,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});

	// Autocomplete Armador Manutenir	
	$scope.setClearArmadorFunc = function(directiveFn){$scope.clearfilterarmadorId = directiveFn;};
	$scope.setTextArmadorFunc = function(directiveFn) {$scope.setfilterarmadorId = directiveFn;};	
	// Autocomplete Armador Cadastro	
	$scope.setClearArmadorFuncCad = function(directiveFn) {$scope.cleararmadorId = directiveFn;};
	$scope.setTextArmadorFuncCad  = function(directiveFn) {$scope.setarmadorId = directiveFn;};	
	// Autocomplete Afretador Cadastro	
	//excluido pelo pedido no chamado 5061
	$scope.setClearAfretadorFunc = function(directiveFn){$scope.clearafretadorId = directiveFn;};
	$scope.setTextAfretadorFunc  = function(directiveFn){$scope.setafretadorId   = directiveFn;};

	$scope.autocompleteCarrier = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCarrier,
		aDynEntityParams : KDFilterParamsCarrier,
		aEntityDTOName   : KDEntity.kdNameCarrier,
		aAction 		 : KDLink.kdBuscarCarrier,
		aTitle           : "nome",
		aDescription     : "idoo",
		aSearchfield     : "nome",
		aOnChange	     : (dto) => { $scope.entidade.viewsiscargaArmador = (dto) ? dto.siscarga : '';}
	});
	
	$scope.autocompleteAfretador = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCarrier,
		aDynEntityParams : KDFilterParamsCarrier,
		aEntityDTOName   : KDEntity.kdNameCarrier,
		aAction 		 : KDLink.kdBuscarCarrier,
		aTitle           : "nome",
		aDescription     : "idoo",
		aSearchfield     : "nome"
	});

	// Autocomplete PortoOrigem Cadastro	
	$scope.setClearPortoOriFunc = function(directiveFn){$scope.clearfilterportoIdOri = directiveFn;};
	$scope.setTextPortoOriFunc  = function(directiveFn){$scope.setfilterportoIdOri   = directiveFn;};	
	// Autocomplete PortoOrigem Cadastro	
	$scope.setClearPortoOriCad = function(directiveFn){$scope.clearportoIdOri = directiveFn;};
	$scope.setTextPortoOriCad  = function(directiveFn){$scope.setportoIdOri   = directiveFn;};
	
	// Autocomplete PortoProximo Consulta	
	$scope.setClearPortoProFunc = function(directiveFn){$scope.clearfilterportoIdPro = directiveFn;};
	$scope.setTextPortoProFunc  = function(directiveFn){$scope.setfilterportoIdPro   = directiveFn;};
	// Autocomplete PortoProximo Cadastro	
	$scope.setClearPortoProCad = function(directiveFn){$scope.clearportoIdPro = directiveFn;};
	$scope.setTextPortoProCad  = function(directiveFn){$scope.setportoIdPro   = directiveFn;};
	
	const validarPorto = (dto) => {
		if(dto && dto.sigla == 'BRIQI'){
			mostrarMensagem("Porto Origem e/ou Proximo nao podem ser ITAQUI", 'kdWarning');
		}//else console.log("SO CARREGAMENTO"); dto.hasOwnProperty("sigla")
	}

	$scope.autocompletePorto = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPorto,
		aDynEntityParams : KDFilterParamsPorto,
		aEntityDTOName   : KDEntity.kdNamePorto,
		aAction 		 : KDLink.kdBuscarPorto,
		aTitle           : "nome",
		aDescription     : "sigla",
		aSearchfield     : "nome",
		aOnChange		 : validarPorto
	});
	
	// Autocomplete PIClub Cadastro	
	$scope.setClearPIClubFunc = function(directiveFn){$scope.clearpiClubId = directiveFn;};
	$scope.setTextPIClubFunc  = function(directiveFn){$scope.setpiClubId   = directiveFn;};
	$scope.autocompletePIClub = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPIClub,
		aDynEntityParams : KDFilterParamsPIClub,
		aEntityDTOName   : KDEntity.kdNamePIClub,
		aAction 		 : KDLink.kdBuscarPIClub,
		aTitle           : "nome",
		aDescription     : "id",
		aSearchfield     : "nome"
	});

	// Autocomplete Navio Cadastro	
	$scope.setClearNavioFuncCad = function(directiveFn){$scope.clearnavioId = directiveFn;};
	$scope.setTextNavioFuncCad  = function(directiveFn){$scope.setnavioId   = directiveFn;};
	// Autocomplete Navio Manutenir	
	$scope.setClearNavioFunc = function(directiveFn){$scope.clearfilternavioId = directiveFn;};
	$scope.setTextNavioFunc  = function(directiveFn){$scope.setfilternavioId   = directiveFn;};

	$scope.autocompleteNavio = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterNavio,
		aDynEntityParams : KDFilterParamsNavio,
		aEntityDTOName   : KDEntity.kdNameNavio,
		aAction 		 : KDLink.kdBuscarNavios,
		aTitle           : "nome",
		aDescription     : "identificador",
		aSearchfield     : "nome"
	});

	// Autocomplete Agência Cadastro	
	$scope.setClearAgenciaCadFunc = function(directiveFn){$scope.clearagenciaId = directiveFn;};
	$scope.setTextAgenciaCadFunc  = function(directiveFn){$scope.setagenciaId   = directiveFn;};
	// Autocomplete Agência Protetora Cadastro	
	$scope.setClearAgenciaProtCadFunc = function(directiveFn){$scope.clearagenciaProtId = directiveFn;};
	$scope.setTextAgenciaProtCadFunc  = function(directiveFn){$scope.setagenciaProtId   = directiveFn;};
	//Autocomplete Agência Manutenir
	$scope.setClearAgenciaFunc = function(directiveFn){$scope.clearfilteragenciaId = directiveFn;};
	$scope.setTextAgenciaFunc  = function(directiveFn){$scope.setfilteragenciaId = directiveFn;};

	$scope.autocompleteAgencia = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterAgencia,
		aDynEntityParams : KDFilterParamsAgencia,
		aEntityDTOName   : KDEntity.kdNameAgencia,
		aAction 		 : KDLink.kdBuscarAgencia,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});
	
	$scope.togglePopup = function(popup){
		$(popup).modal('toggle');
	}
	
/* **************** CANCELAMENTO DO PEDIDO ***************** */
	
	$scope.prepareCancelarPedido = function() {
		var pedido = $scope.gridOptions.getSelectedElement();
		if (!pedido) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdInformation');
			return false;
		}
		$scope.pedidoatracacao = pedido;
		$scope.pedidoatracacao.cancelamento = "";
		$scope.togglePopup('#cancelarPedidoPopup');
	}

	$scope.cancelarPedido = function(){		
		var cancelamento = $scope.pedidoatracacao.cancelamento;		
		if(cancelamento === undefined || cancelamento === "") {
			mostrarMensagem(KDMessage.kdMotivoCancelNaoPreenchido, 'kdWarning');
			return false;
		}		

		var coQueryObject = getCoQueryObject(KDEntity.kdName, $scope.pedidoatracacao);		
		$scope.requisicao.post(KDLink.kdCancelarPedido, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {
				mostrarMensagem(KDMessage.kdSucessoCancelarPedido, "kdInformation");				
				$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));
				$scope.limparGridsSecundarias();
			}
			$scope.togglePopup('#cancelarPedidoPopup');
		});	
	}	

/* **************** INFORMAR NOR PEDIDO ***************** */

	$scope.prepareInformarNOR = function() {
		var pedido = $scope.gridOptions.getSelectedElement();
		
		if (!pedido) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdWarning');
			return false;
		}
		
		if (pedido.nor != null ) {
			mostrarMensagem(KDMessage.kdNorJaInformado, 'kdWarning');
			return false;
		}
		
		$scope.pedidoatracacao = pedido;
		$scope.pedidoatracacao.nor = pedido.nor;
		$scope.togglePopup('#informarNORPedidoPopup');
	}
	
	$scope.atualizarNOR = function(){
		
		if(!$scope.pedidoatracacao.nor){
			mostrarMensagem(KDMessage.kdNorNaoPreenchido, 'kdWarning');
			return false;
		}		
		
		if(!$scope.pedidoatracacao.areaFundeio){
			mostrarMensagem(KDMessage.kdSelecioneAreaFundeio, 'kdWarning');
			return false;
		}		
		
		var coQueryObject = getCoQueryObject(KDEntity.kdName, $scope.pedidoatracacao);	
		
		$scope.requisicao.post(KDLink.kdAlterar, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {				
				mostrarMensagem(KDMessage.kdSucessoAtualizarNor, "kdInformation");				
				$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));
				$scope.limparGridsSecundarias();
			}
			$scope.togglePopup('#informarNORPedidoPopup');
		});
	}
	
/* **************** DETALHAMENTO DO NAVIO ***************** */
	$scope.detalharNavio = function(){			
		if (!$scope.entidade.navioId) {
			mostrarMensagem(KDMessage.kdSelecionarNavio, 'kdWarning');
			return false;
		}				
		$scope.carregaDetalhesNavio({id: $scope.entidade.navioId}, (data) => $scope.navioSelected = data);		
		$scope.togglePopup('#detalharNavioModal');			    		
	}
	
	$scope.carregaDetalhesNavio = function(filterParam, callBack){		
		var coQueryDynamic = getCoQueryObjectDynamic(filterParam, KDView.kdFilterNavio);
		$scope.requisicao.post(KDLink.kdBuscarNavios, coQueryDynamic, function(data) {							
			var entities = getEntities(data, KDEntity.kdNameNavio);
			return callBack(entities ? entities[0]: null);					
		});					
	}
	
	$scope.gridOptionsHistorico = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsHistorico,
		aGridApi : $scope.gridApi,
		aUnique : false, 
		aTitle : KDView.kdNameHistoricoPedido
	});
	
	$scope.listarHistoricoPedido = function() {
		var pedido = $scope.gridOptions.getSelectedElement();		
		if (!pedido) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdWarning');
			return false;
		}
		KDFilterParams.pedidoAtracacaoId = pedido.id;				
		var coQueryDynamic = getCoQueryObjectDynamic(KDFilterParams, KDView.kdFilterHistoricoPedido);
		$scope.requisicao.post(KDLink.kdBuscarHistoricoPedido, coQueryDynamic, function(data) {							
			var entities = getEntities(data, KDEntity.kdNameHistoricoPedido);			
			if(entities.length > 0){
				$scope.gridOptionsHistorico.data = entities;
				$scope.togglePopup('#historicoMarcacaoManobra');	
			}else{
				mostrarMensagem(KDMessage.kdPedidoAtracacaoSemHistorico, 'kdWarning');
			}
		});		
	}
	
	$scope.imprimirPedido = function(){
		let pedido = $scope.gridOptions.getSelectedElement();
		if (!pedido) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdWarning');
			return false;
		}
		
		var parametros = {			
    		fileName: "PEDIDO_ATRACACAO_REPORT",
			pedidoAtracacaoId: pedido.id
		}
		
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
	
	$scope.openModalEquips = function() {
		$scope.entidadeEquip = {};
		var inputs = document.getElementsByTagName("input");
		for (let i = 0 ; i < inputs.length ; i++) {
			if(inputs[i].type == "checkbox" && inputs[i].name.startsWith("kdEquipamento")){
				$scope.entidadeEquip[inputs[i].name] = $scope.entidade[inputs[i].name] == true ? true: false;
			}
		}
		$scope.togglePopup('#modalEquipamentos');
	}
	
	$scope.closeModalEquips = function() {
		var inputs = document.getElementsByTagName("input");
		for (let i = 0 ; i < inputs.length ; i++) {
			if(inputs[i].type == "checkbox" && inputs[i].name.startsWith("kdEquipamento")){
				$scope.entidade[inputs[i].name] = $scope.entidadeEquip[inputs[i].name] == true ? true: false;
			}
		}
		$scope.togglePopup('#modalEquipamentos');
		$("#manutenirCadastro").css({ overflowY: 'scroll' });
	}
	
	$scope.openModalBercos = function() {
		$scope.entidadeBerco = {};
		var inputs = document.getElementsByTagName("input");
		for (let i = 0 ; i < inputs.length ; i++) {
			if(inputs[i].type == "checkbox" && inputs[i].name.startsWith("kdB")){
				$scope.entidadeBerco[inputs[i].name] = $scope.entidade[inputs[i].name] ? true: false;
			}
		}
		$scope.togglePopup('#modalBercos');
		$('#modalBercos').focus();
	}
	
	$scope.closeModalBercos = function() {
		var inputs = document.getElementsByTagName("input");
		for (let i = 0 ; i < inputs.length ; i++) {
			if(inputs[i].type == "checkbox" && inputs[i].name.startsWith("kdB")){
				$scope.entidade[inputs[i].name] = $scope.entidadeBerco[inputs[i].name] ? true: false;
			}
		}
		$scope.togglePopup('#modalBercos');
		$("#manutenirCadastro").css({ overflowY: 'scroll' });
	}
	
	$scope.gerarPlanoAtracacao = function() {
		let pedido = $scope.gridOptions.getSelectedElement();
		if (!pedido) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdWarning');
			return false;
		}
		
		if (!pedido.atracacoes) {
			mostrarMensagem('Quantidade de atracacoes nao definida para o pedido', 'kdWarning');
			return false;
		}
		
		$scope.planoatracacao = {pedidoAtracacaoId : pedido.id, atracacao: ''};						
		$scope.togglePopup('#gerarPlanoAtracacao');
	}
	
	$scope.okGerarPlano = function() {
		if(!$scope.planoatracacao.atracacao){
			mostrarMensagem('Valor de atracacao invalido', 'kdWarning');
			return false;
		}
		
		const objectDynamic = getCoQueryObjectDynamic($scope.planoatracacao, KDView.kdName);
		
		$scope.requisicao.post(KDLink.kdGerarPlanoAtracacao, objectDynamic, function(data){
			if(existMessageWithType(data, "kdInformation"))
				mostrarMensagem(data, "kdInformation");	
			$scope.togglePopup('#gerarPlanoAtracacao');
		});
	}
	
	// Dessa forma o objejto NAO eh carregado na edicao com o valor que está salvo $scope.yesNoOptions2 = [{key: "0", value: "NAO"}, {key: "1", value: "SIM"},];
	$scope.listAtracacoes = [];
  	for(let i = 1 ; i <= 5 ; i ++) $scope.listAtracacoes.push({text: `${i}`, value: i});
  	$scope.yesNoOptions   = [{ text: 'Nao', value: 0 },{ text: 'Sim', value: 1 }];
	
	/* **************** CHAMANDO ARQUIVOS DEPENDENTES DO PEDIDO ***************** */
	$.extend(this, $controller('ItemPedidoController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$.extend(this, $controller('TarifaPedidoController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$.extend(this, $controller('BloqueioPedidoController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$.extend(this, $controller('ArquivoPedidoAtracacaoController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
}]);