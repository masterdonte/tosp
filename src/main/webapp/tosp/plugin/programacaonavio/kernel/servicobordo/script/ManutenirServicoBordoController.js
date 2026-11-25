configureApp('/ManutenirServicoBordo', '/tosp/tosp/plugin/programacaonavio/kernel/servicobordo/view/ManutenirServicoBordo.jsp', 'ManutenirServicoBordoController', '');
tospApp.controller('ManutenirServicoBordoController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.tab = 'tabDocumentoServicoBordo';
	$scope.perfis   = [];
	$scope.usuario = {};
	
	$scope.filtrarPrincipal = function(){				
		$scope.limparGridsSecundarias();
		$scope.lFiltro.filtrar();
	}

	$scope.limparTodasAsGrids = function(){		
		$scope.lFiltro.limparFiltro(); 
		$scope.limparGridsSecundarias();
	}

	$scope.gridOptions.cbRowSelectionChanged = function(row, event){		
		$scope.limparGridsSecundarias();			
	}
	
	$scope.limparGridsSecundarias = function(){		
		$scope.gridOptionsDocumentoServicoBordo.data = [];
		$scope.gridOptionsAcessoServicoBordo.data = [];			
	}
	
	$scope.optionsSimOuNao = [
	    { 'name': 'Sim', 'value': 1 }, 
	    { 'name': 'Nao', 'value': 0 }
	];

	$scope.requisicao.get(KDLink.kdBuscarTiposFornecimento, function(data){$scope.tiposFornecimento = getEnums(data);});
	
	$scope.carregaPerfil = function(){
		$scope.requisicao.get(KDLink.kdBuscarPerfisUsuarioLogado, function(data){
			var entities = getEntities(data, KDEntity.kdNameUsuarioEmap);
				
			if(entities.length > 0){							
				$scope.usuario = entities[0];				
				
				var perfisUsuario = $scope.usuario.perfisUsuario.split(",");
				console.log(perfisUsuario);
				perfisUsuario.forEach(function(d,i){
					if(d.trim() == 'CCO')
						$scope.perfis.push("cco");
						
					if(d.trim() == 'INSPETORIA')		
						$scope.perfis.push("inspetoria");
					
					if(d.trim() == 'GUARDA PORTUARIO')		
						$scope.perfis.push("vigilante");						
						
					if(d.trim() == 'SERVICO_BORDO')	{
						$scope.perfis.push("servico_bordo");
						KDFilterParams.empresaExecutanteLogadoId  = $scope.usuario.clienteId;
					}
											
					if(d.trim() == 'AGENCIA') {
						$scope.perfis.push("agencia");
						//KDFilterParamsPedidoAtracacao.agenciaId = $scope.usuario.clienteId;
						KDFilterParams.clienteId  = $scope.usuario.clienteId;
					}						
						
					if(d.trim() == 'ADMINISTRADOR')
						$scope.perfis.push("admin");				
				});	
							
			}			
		});
	}
	
	$scope.togglePopup = function(frameId){
		$(frameId).modal("toggle");
	}
	

	$scope.mudaEstado = (property, idx) => {		
		KDFilterParams[property] = Number.isInteger(idx) ? $scope.estadosServicoBordo[idx].value : '' ;
	}
	
	
    $scope.setClearPedidoAtracacaoIdFilter = function(directiveFn) { $scope.clearfilterpedidoAtracacaoId = directiveFn;};
	$scope.setTextPedidoAtracacaoIdFilter  = function(directiveFn) {$scope.setfilterpedidoAtracacaoId = directiveFn;};
	
	$scope.autocompletePedidoAtracacaoCadastroFilter = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPedidoAtracacao,
		aDynEntityParams : KDFilterParamsPedidoAtracacao,
		aEntityDTOName   : KDEntity.kdNamePedidoAtracacao,
		aAction 		 : KDLink.kdBuscarPedidoAtracacao,
		aTitle           : "viewnavioId",
		aDescription     : "viewdescricao",
		aSearchfield     : "nomeNavio",
		aOnChange		 : function(dto) {
			KDFilterParams.pedidoAtracacaoId = "";
			KDFilterParams.labelPedidoAtracacao = "";
			if(dto){				
				KDFilterParams.pedidoAtracacaoId = dto.id;
				KDFilterParams.labelPedidoAtracacao = dto.viewnavioId;
			}	
		}
	});
	
	$scope.setClearPedidoAtracacaoIdFuncCad = function(directiveFn) { $scope.clearpedidoAtracacaoId = directiveFn;};
	$scope.setTextPedidoAtracacaoIdFuncCad  = function(directiveFn) {$scope.setpedidoAtracacaoId = directiveFn;};
	
	$scope.autocompletePedidoAtracacaoCadastro = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPedidoAtracacao,
		aDynEntityParams : KDFilterParamsPedidoAtracacao,
		aEntityDTOName   : KDEntity.kdNamePedidoAtracacao,
		aAction 		 : KDLink.kdBuscarPedidoAtracacao,
		aTitle           : "viewnavioId",
		aDescription     : "viewdescricao",
		aSearchfield     : "nomeNavio",
	});
	
	$scope.setClearClienteFin = function(directiveFn){$scope.clearclienteFinId = directiveFn;};
	$scope.setTextClienteFin  = function(directiveFn){$scope.setclienteFinId   = directiveFn;};

	$scope.autocompleteClienteFin = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});
	
	
    $scope.setClearClienteExecutante = function(directiveFn){$scope.clearempresaExecutanteId = directiveFn;};
	$scope.setTextClienteExecutante  = function(directiveFn){$scope.setempresaExecutanteId   = directiveFn;};

	$scope.autocompleteClienteExecutante = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsClienteExecutante,
		aEntityDTOName   : KDEntity.kdNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});
	

    $scope.setClearNavioFuncFilter = function(directiveFn){$scope.clearfilternavioId = directiveFn;};
	$scope.setTextNavioFuncFilter  = function(directiveFn){$scope.setfilternavioId   = directiveFn;};

	$scope.autocompleteNavioFilter = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterNavio,
		aDynEntityParams : KDFilterParamsNavio,
		aEntityDTOName   : KDEntity.kdNameNavio,
		aAction 		 : KDLink.kdBuscarNavios,
		aTitle           : "nome",
		aDescription     : "identificador",
		aSearchfield     : "nome",
		aOnChange		 : function(dto) {
			KDFilterParams.navioId = "";
			KDFilterParams.labelNavio = "";
			if(dto){				
				KDFilterParams.navioId = dto.id;
				KDFilterParams.labelNavio = dto.nome;
			}	
		}
	});
	
    $scope.setClearNavioFunc = function(directiveFn){$scope.clearnavioId = directiveFn;};
	$scope.setTextNavioFunc  = function(directiveFn){$scope.setnavioId   = directiveFn;};

	$scope.autocompleteNavio = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterNavio,
		aDynEntityParams : KDFilterParamsNavio,
		aEntityDTOName   : KDEntity.kdNameNavio,
		aAction 		 : KDLink.kdBuscarNavios,
		aTitle           : "nome",
		aDescription     : "identificador",
		aSearchfield     : "nome"
	});
	
		
	$scope.prepareEntidade = function(){
		$scope.entidade = new Object();
		$scope.entidade.estado = 0;
		$scope.entidade.atracadoPorto = 0;
		$scope.entidade.clienteId = $scope.usuario.clienteId
		
		return $scope.entidade;
	}
	
	$scope.prepareEntidadeAlterar = function(){
		var servicoBordo = $scope.gridOptions.getSelectedElement();
		
		console.log(servicoBordo.estado)
		if (servicoBordo.estado != 0 && !($scope.perfis.includes('admin') || $scope.perfis.includes('cco'))) {
			mostrarMensagem(KDMessage.kdNaoPermitidoAlterar, 'kdError');
			return false;
		}
		console.log(servicoBordo);
		return servicoBordo;
	}
	
	$scope.mudarEstado = function(estado){		
		var servicoBordo = $scope.gridOptions.getSelectedElement();
		
		if (!servicoBordo) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdInformation');
			return false;
		}
		
		if (estado == 3 && $scope.observacao) {
			
		}
		
		servicoBordo.estado = estado

		$scope.lConfirmBox.open(KDMessage.kdConfirmacao, KDMessage.kdMsgConfirmacao, function() {
			var coQueryObject = getCoQueryObject(KDEntity.kdName, servicoBordo);		
			$scope.requisicao.post(KDLink.kdMudarEstadoServicoBordo, coQueryObject, function(data) {
				if(existMessageWithType(data, "kdError")) {
					mostrarMensagem(data, "kdError");
				} else {
					$scope.lFiltro.filtrar()		
				}
			});
		 });
	}
	
	$scope.requisicao.get(KDLink.kdListarEstadoServicoBordo, function(data){$scope.estadosServicoBordo = getEnums(data);});
	
	$scope.prepareAprovadoRestricao = function() {
		var servicoBordo = $scope.gridOptions.getSelectedElement();
		if (!servicoBordo) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdWarning');
			return false;
		}
		
		if (servicoBordo.estado == 3) {
			mostrarMensagem(KDMessage.kdServicoBordoJaAprovado, 'kdError');
			return false;
		}
		
		$scope.entidade = servicoBordo;
		$scope.entidade.estado = 3;
		$scope.togglePopup("#aprovarRestricaoModal");
	}
	
	$scope.aprovarRestricao = function(){
		var coQueryObject = getCoQueryObject(KDEntity.kdName, $scope.entidade);
		
		$scope.requisicao.post(KDLink.kdMudarEstadoServicoBordo, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {
				$scope.lFiltro.filtrar()		
			}
			
			$scope.togglePopup("#aprovarRestricaoModal");
			$scope.entidade = null
		});
	}
	
	$scope.setClearTransporteFunc = function(directiveFn){$scope.clearveiculoId = directiveFn;};
	$scope.setTextTransporteFunc = function(directiveFn) {$scope.setveiculoId = directiveFn;};	
	
	$scope.autocompleteTransporte = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterTransporte,
		aDynEntityParams : KDFilterParamsTransporte,
		aEntityDTOName   : KDEntity.kdNameTransporte,
		aAction 		 : KDLink.kdBuscarTransporte,
		aTitle           : "identificador",
		aDescription     : "identificador",
		aSearchfield     : "identificador",
	});
	
	$scope.setClearMotoristaFunc = function(directiveFn) {$scope.clearmotoristaId = directiveFn;};
	$scope.setTextMotoristaFunc  = function(directiveFn){$scope.setmotoristaId    = directiveFn;};

	$scope.autocompleteMotorista = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterOrganizacaoOperacional,
		aDynEntityParams : KDFilterParamsOO,
		aEntityDTOName   : KDEntity.kdNameOrganizacaoOperacional,
		aAction          : KDLink.kdFiltrarOrganizacaoOperacional,
		aTitle: "nome",
		aSearchfield: "nome",
		aDescription: "idOO",
	});	
	
	// ############################## ATIVIDADE SERVIÇO BORDO ##########################################
	
	$scope.requisicao.get(KDLink.kdListarAtividadesServicoBordo, function(data){$scope.atividades = data;});
	$scope.requisicao.get(KDLink.kdListarEstadoServicoBordo, function(data){$scope.listaEstados = getEnums(data);});
	$scope.requisicao.get(KDLink.kdListarModalidade, function(data){$scope.modalidades = getEnums(data);});
	
	/*$scope.entidadeAtividadeServicoBordo = {};
	
	$scope.lFormAtividadeServicoBordo = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp : $http,
		 aId :      '#manutenirCadastroAtividadeServicoBordo', // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeAtividadeServicoBordo", // nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameAtividadeServicoBordo, // declarada no jsp manutenir
		 aPreCondicao : PreCondicaoJanelaAtividadeServicoBordo, // function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro
	});
	
	$scope.gridOptionsAtividadeServicoBordo = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsAtividadeServicoBordo,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdNameAtividadeServicoBordo
	});
	
	$scope.gridOptionsAtividadeServicoBordo.data = []
	
	$scope.lFiltroAtividadeServicoBordo = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsAtividadeServicoBordo
	});
	
	$scope.lPainelAtividadeServicoBordo = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsAtividadeServicoBordo
	});
	
		// função chamada pelo botão de carregar da tela, faz a validação se a primeira grid tem item selecionado
	var eaCarregarAtividadeServicoBordo = $.fn.elementoAcao({aCallback : function() {
		var servico = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
		if (!servico) {
			mostrarMensagem(KDMessage.kdSelecionarServicoBordo, 'kdInformation');
			return false;
		}		
		KDFilterParamsAtividadeServicoBordo.servicoBordoId = servico.id;
		$scope.filtrarAtividadeServicoBordo();
		
	}});
	
	
		// faz o ligação do botão de carregar com a função cadastrada a cima

	// utilizada pelo botão de carregar, proximo e anterior para atualizar a grid
	$scope.filtrarAtividadeServicoBordo = function(next) {				
		if(KDFilterParamsAtividadeServicoBordo.servicoBordoId){
			$scope.lFiltroAtividadeServicoBordo.filtrarEntidade(KDLink.kdFiltrarAtividadeServicoBordo, KDFilterParamsAtividadeServicoBordo, KDView.kdNameAtividadeServicoBordo, KDEntity.kdNameAtividadeServicoBordo, next)
			$scope.gridOptionsAtividadeServicoBordo.data = [];
		}
	}
	
	$scope.lPainelAtividadeServicoBordo.adicionarAcao('incluir', $scope.lFormAtividadeServicoBordo, KDLink.kdIncluirAtividadeServicoBordo);
	$scope.lPainelAtividadeServicoBordo.adicionarAcao('excluir', $scope.lFormAtividadeServicoBordo, KDLink.kdExcluirAtividadeServicoBordo);
	$scope.lPainelAtividadeServicoBordo.adicionarAcao('carregar', eaCarregarAtividadeServicoBordo, '');
	
	
	$scope.prepararAtividadeServicoBordo = function(){
		var servicoBordo =  $scope.gridOptions.getSelectedElement();
			
		if (!servicoBordo) {
			mostrarMensagem(KDMessage.kdSelecionarServicoBordo, 'kdWarning');
			return false;
		}
		
		$scope.entidadeAtividadeServicoBordo.servicoBordoId = servicoBordo.id
		return $scope.entidadeAtividadeServicoBordo;
	}
	
	$scope.prepararExclusaoAtividadeServicoBordo = function(){
		var atividade =  $scope.gridOptionsAtividadeServicoBordo.getSelectedElement();
			
		if (!atividade) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdWarning');
			return false;
		}
		
		$scope.entidadeAtividadeServicoBordo = atividade;
		return $scope.entidadeAtividadeServicoBordo;
	}
	
	
	$scope.mudarEstadoAtividade = function(){		
		var atividade = $scope.gridOptionsAtividadeServicoBordo.getSelectedElement();
		
		if (!atividade) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdInformation');
			return false;
		}
		
		$scope.lConfirmBox.open(KDMessage.kdConfirmacao, KDMessage.kdMsgConfirmacao, function() {
			var coQueryObject = getCoQueryObject(KDEntity.kdNameAtividadeServicoBordo, atividade);		
			$scope.requisicao.post(KDLink.kdMudarEstadoAtividadeBordo, coQueryObject, function(data) {
				if(existMessageWithType(data, "kdError")) {
					mostrarMensagem(data, "kdError");
				} else {
					$scope.filtrarAtividadeServicoBordo();		
				}
			});
		 });
	}
	
	*/
	
	// ############################## DOCUMENTO SERVIÇO BORDO ######################################
	
	$scope.entidadeDocumentoServicoBordo = {};
	
	$scope.lFormDocumentoServicoBordo = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp : $http,
		 aId :      '#manutenirCadastroDocumentoServicoBordo', // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeDocumentoServicoBordo", // nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameDocumentoServicoBordo, // declarada no jsp manutenir
		 aPreCondicao : PreCondicaoJanelaDocumentoServicoBordo, // function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro
	});
	
	$scope.gridOptionsDocumentoServicoBordo = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsDocumentoServicoBordo,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdNameDocumentoServicoBordo
	});
	
	$scope.gridOptionsDocumentoServicoBordo.data = []
	
	$scope.lFiltroDocumentoServicoBordo = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsDocumentoServicoBordo
	});
	
	$scope.lPainelDocumentoServicoBordo = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsDocumentoServicoBordo
	});
	
			// utilizada pelo botão de carregar, proximo e anterior para atualizar a grid
	$scope.filtrarDocumentoServicoBordo = function(next) {				
		if(KDFilterParamsDocumentoServicoBordo.servicoBordoId){
			$scope.lFiltroDocumentoServicoBordo.filtrarEntidade(KDLink.kdFiltrarDocumentoServicoBordo, KDFilterParamsDocumentoServicoBordo, KDView.kdNameDocumentoServicoBordo, KDEntity.kdNameDocumentoServicoBordo, next)
			$scope.gridOptionsDocumentoServicoBordo.data = [];
		}
	}
	
	$scope.prepararDocumentoServicoBordo = function(){
		var servicoBordo =  $scope.gridOptions.getSelectedElement();
			
		if (!servicoBordo) {
			mostrarMensagem(KDMessage.kdSelecionarServicoBordo, 'kdWarning');
			return false;
		}
		
		$scope.entidadeDocumentoServicoBordo.servicoBordoId = servicoBordo.id
		return $scope.entidadeDocumentoServicoBordo;
	}
	
			// função chamada pelo botão de carregar da tela, faz a validação se a primeira grid tem item selecionado
	var eaCarregarDocumentoServicoBordo = $.fn.elementoAcao({aCallback : function() {
		var servico = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
		if (!servico) {
			mostrarMensagem(KDMessage.kdSelecionarServicoBordo, 'kdInformation');
			return false;
		}		
		KDFilterParamsDocumentoServicoBordo.servicoBordoId = servico.id;
		$scope.filtrarDocumentoServicoBordo();
		
	}});
	
	var eaExcluirDocumentoServicoBordo = $.fn.elementoAcao({aCallback : function() {
		var documentoServicoBordo = $scope.gridOptionsDocumentoServicoBordo.getSelectedElement();		
		if (!documentoServicoBordo) {
			mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdInformation');
			return false;
		}		
		
		var coQueryObject =  getCoQueryObject(KDEntity.kdNameDocumentoServicoBordo, documentoServicoBordo)
		$scope.requisicao.post(KDLink.kdExcluirDocumetoServicoBordo, coQueryObject, function(data){
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {				
				$scope.gridOptionsDocumentoServicoBordo.removeSelectedElements();
			}
    	});		
	}});
	
	$scope.lPainelDocumentoServicoBordo.adicionarAcao('incluir', $scope.lFormDocumentoServicoBordo, KDLink.kdIncluirDocumetoServicoBordo);
	$scope.lPainelDocumentoServicoBordo.adicionarAcao('excluir', eaExcluirDocumentoServicoBordo, '');
	$scope.lPainelDocumentoServicoBordo.adicionarAcao('carregar', eaCarregarDocumentoServicoBordo, '');
	
	$scope.preparaDocumentoPedidoAtracacao = function() {
		var servicoBordo = $scope.gridOptions.getSelectedElement();
		if (!servicoBordo) {
			mostrarMensagem(KDMessage.kdSelecionarServicoBordo, 'kdInformation');
			return false;
		}
		
		$scope.entidadeDocumentoServicoBordo.servicoBordoId = servicoBordo.id;
		return $scope.entidadeDocumentoServicoBordo;
	}
	
	
	$scope.okUpload = function() {

		var documentoServicoBordo = $scope.preparaDocumentoPedidoAtracacao(); //$scope.gridOptionsPedidoAtracacao.getSelectedElement();
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameDocumentoServicoBordo, documentoServicoBordo);
		
		$scope.requisicao.upload(KDLink.kdUploadDocumentoServicoBordo, coQueryObject, function(data){
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} else {
				
				mostrarMensagem(KDMessage.kdOperacaoSucesso, "kdInformation");		
				$scope.gridOptionsDocumentoServicoBordo.incluir(getEntities(data, KDEntity.kdNameDocumentoServicoBordo));
				$scope.togglePopup("#manutenirCadastroDocumentoServicoBordo");
				// Zerando a entidade do formulario
				$scope.entidadeDocumentoServicoBordo = {};
				document.getElementById("inputfile").value = "";
				$scope.filtrarDocumentoServicoBordo();
				
			}
		}, $scope.inputfile);
	}
	
	$scope.download = function() {
		
		var selected = $scope.gridOptionsDocumentoServicoBordo.getSelectedElement();
		
		if(!selected) {
			mostrarMensagem(KDMessage.kdMsgSelecioneRegistro, "kdWarning");
			return false;
		}
		
		if(!selected.arquivoId) {
			mostrarMensagem(KDMessage.kdMsgArquivoIndisponivel, "kdError");
			return false;
		}
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameDocumentoServicoBordo, selected);		
		downloadFile(KDLink.kdDownloadDocumentoServicoBordo, coQueryObject, selected.nome);
	}
	
	$scope.carregaPerfil();
	
	// ############################################## ACESSO SERVICO BORDO ###########################################
	
	$scope.entidadeAcessoServicoBordo = {};

	$scope.lFormAcessoServicoBordo = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp : $http,
		 aId :      '#registrarEntradaModal', // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeAcessoServicoBordo", // nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameAcessoServicoBordo, // declarada no jsp manutenir
		 aPreCondicao : PreCondicaoJanelaAcessoServicoBordo, // function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro
	});
	
	$scope.gridOptionsAcessoServicoBordo = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsAcessoServicoBordo,
		aGridApi : $scope.gridApi,
		aUnique : false,
		aTitle : KDView.kdNameAcessoServicoBordo
	});
	
	$scope.gridOptionsAcessoServicoBordo.data = []
	
	$scope.lFiltroAcessoServicoBordo = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsAcessoServicoBordo
	});
	
	$scope.lPainelAcessoServicoBordo = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsAcessoServicoBordo
	});
	
	
	$scope.prepararRegistrarEntrada = function(tipoAtivacao) {
		$scope.entidadeAcessoServicoBordo.motoristaId = null;
		$("#edxoo_value").val("");
		$scope.entidadeAcessoServicoBordo.veiculoId = null;
		$("#edxNavio_value").val("")
				
		var servicoBordo = $scope.gridOptions.getSelectedElement();
		if (!servicoBordo) {
			mostrarMensagem(KDMessage.kdSelecionarServicoBordo, 'kdWarning');
			return false;
		}

		$scope.entidadeAcessoServicoBordo.servicoBordoId = servicoBordo.id;
		$scope.entidadeAcessoServicoBordo.tipoAcao = 0;
		$scope.togglePopup("#registrarEntradaModal");
	}
	
	$scope.registrarEntrada = function(){
		var coQueryObject = getCoQueryObject(KDEntity.kdNameAcessoServicoBordo, $scope.entidadeAcessoServicoBordo);

		$scope.requisicao.post(KDLink.kdIncluirAcessoServicoBordo, coQueryObject, function(data) {
			if(existMessageWithType(data, "kdError")) {
				mostrarMensagem(data, "kdError");
			} 
			$scope.togglePopup("#registrarEntradaModal");
			KDFilterParamsAcessoServicoBordo.servicoBordoId = $scope.entidadeAcessoServicoBordo.servicoBordoId;
			$scope.filtrarAcessoServicoBordo()
		});
	}
	
	var eaCarregarAcessoServicoBordo = $.fn.elementoAcao({aCallback : function() {
		var servico = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
		if (!servico) {
			mostrarMensagem(KDMessage.kdSelecionarServicoBordo, 'kdInformation');
			return false;
		}		
		KDFilterParamsAcessoServicoBordo.servicoBordoId = servico.id;
		$scope.filtrarAcessoServicoBordo();
		
	}});
	
	$scope.registrarSaida = function(){		
		var acesso = $scope.gridOptionsAcessoServicoBordo.getSelectedElement();
		
		if (!acesso) {
			mostrarMensagem(KDMessage.kdSelecioneRegistro, 'kdInformation');
			return false;
		}
		
		var acesso = $scope.gridOptionsAcessoServicoBordo.getSelectedElement();
		
		if (acesso.saida) {
			mostrarMensagem(KDMessage.kdSaidaJaRegistrada, 'kdError');
			return false;
		}
		
		acesso.tipoAcao = 1;
		
		$scope.lConfirmBox.open(KDMessage.kdConfirmacao, KDMessage.kdMsgConfirmacao, function() {
			var coQueryObject = getCoQueryObject(KDEntity.kdNameAcessoServicoBordo, acesso);		
			$scope.requisicao.post(KDLink.kdRegistrarSaidaAcessoServicoBordo, coQueryObject, function(data) {
				if(existMessageWithType(data, "kdError")) {
					mostrarMensagem(data, "kdError");
				} else {
					$scope.filtrarAcessoServicoBordo()		
				}
			});
		 });
	}
	
	$scope.lPainelAcessoServicoBordo.adicionarAcao('carregar', eaCarregarAcessoServicoBordo, '');
	
	$scope.filtrarAcessoServicoBordo = function(next) {				
		if(KDFilterParamsAcessoServicoBordo.servicoBordoId){
			$scope.lFiltroAcessoServicoBordo.filtrarEntidade(KDLink.kdFiltrarAcessoServicoBordo, KDFilterParamsAcessoServicoBordo, KDView.kdNameAcessoServicoBordo, KDEntity.kdNameAcessoServicoBordo, next)
			$scope.gridOptionsAcessoServicoBordo.data = [];
		}
	}
}]);