 configureApp('/ManutenirPlanoAtracacao', '/tosp/tosp/plugin/programacaonavio/kernel/planoatracacao/view/ManutenirPlanoAtracacao.jsp', 'ManutenirPlanoAtracacaoController', '');
tospApp.controller('ManutenirPlanoAtracacaoController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {
		
	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.requisicao.get(KDLink.kdBuscarFilas, function(data){ $scope.filas = data; });
	$scope.requisicao.get(KDLink.kdBuscarTiposItemPA, function(data){ $scope.tiposItem = getEnums(data); });	
	$scope.requisicao.get(KDLink.kdBuscarOpcoes, function(data){ $scope.optsSimNao = getEnums(data); });
	
	var maskHorasPlan = $.fn.maskOptions({aModel: 'horasPlan', aMask: mascaraHoras, aTranslation : maskOptions.translation, aScope : $scope});
	var maskHorasExcl = $.fn.maskOptions({aModel: 'horasExcl', aMask: mascaraHoras, aTranslation : maskOptions.translation, aScope : $scope});
	
	$("#horasPlan").attr("placeholder", mascaraHoras);	    
    $("#horasPlan").mask(mascaraHoras, maskHorasPlan);
	$("#horasExcl").attr("placeholder", mascaraHoras);	    
    $("#horasExcl").mask(mascaraHoras, maskHorasExcl);

	$scope.togglePopup = (popup) => { $(popup).modal('toggle'); }

	$scope.requisicao.get(KDLink.kdBuscarCarga, function(data){$scope.cargas = getEnums(data);});		

	$scope.prepareValidarAcordo = function(){
		$scope.plano = $scope.gridOptions.getSelectedElement();		
		if (!$scope.plano) {
			mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdWarning');
			return false;
		}

		if ($scope.plano.operacaoEncerrada) {
			mostrarMensagem("Operacao ja encerrada", 'kdWarning');
			return false;
		}

		$scope.togglePopup('#acordoPopup');	
	}
	
	$scope.okAcordo = function(){
		const plano = $scope.plano;
		
		console.log(JSON.stringify(plano));
		
		if(!(plano.acordo == '0' || plano.acordo == '1')) {
			mostrarMensagem(["Dados inválidos no item 'Acordo'"], 'kdWarning');
			return;
		}

		if(!(plano.mareAdicional == '0' || plano.mareAdicional == '1')) {
			mostrarMensagem(["Dados inválidos no item 'Maré Adicional'"], 'kdWarning');
			return;
		} else {
			if(plano.mareAdicional == '1' && !plano.mareDesatracacao) {
				mostrarMensagem(["Informe o horário da maré de desatracação"], 'kdWarning');
				return;
			}
			if(plano.mareAdicional == '0') {
				plano.mareDesatracacao = null;
			}
		}
	
		if(!(plano.desatracouCarga == '0' || plano.desatracouCarga == '1')){
			mostrarMensagem(["Dados inválidos no item 'Desatracou com carga'"], 'kdWarning');
			return;
		}

		const coQueryObject = getCoQueryObject(KDEntity.kdName, plano);
		$scope.requisicao.post(KDLink.kdAlterar, coQueryObject, function(data) {			
			mostrarMensagem(KDMessage.kdOperacaoSucesso, "kdInformation");
			$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));						
		});	
				
		$scope.togglePopup('#acordoPopup');	
	}
	
	$scope.okPlano = function(){		
		$scope.entidade.minPlanejados = converterEmMinutos($scope.entidade.viewHorasPlan);		
		$scope.entidade.minExcludentes = converterEmMinutos($scope.entidade.viewHorasExcl);	
		$scope.lForm.ok();
	}
	
	function converterEmMinutos(val){
		if(!val) return null;		
		const array = val.split(":");
		var horas = parseInt(array[0]);
		var minut = array.length > 1 ?  parseInt(array[1]) : 0;
		
		return horas * 60 + minut;		
	}
		
	$scope.showPopupCsvAtualizacao = function(){
		$scope.lForm.cancelar();
		$scope.togglePopup("#popupCsvAtualizacao");
	}
	
	$scope.okCsvAtualizacao = function() {
		if (!$scope.inputfiles || $scope.inputfiles.length == 0){
			mostrarMensagem(KDMessage.kdErroArquivoIndefinido, "kdError");
			return false;	
		}
		
		var coQueryObjectDynamic = getCoQueryObjectDynamic({}, KDView.kdFilter);		
		$scope.requisicao.upload(KDLink.kdProcessarCsvAtualizacao, coQueryObjectDynamic, function(data){
			mostrarMensagem(KDMessage.kdProcessadoComSucesso, "kdInformation");
			$scope.togglePopup("#popupCsvAtualizacao");
			$scope.lForm.cancelar();
		}, $scope.inputfiles);
	}
	
	$scope.calcularCobrancasNavio = () => {
		const plano = $scope.gridOptions.getSelectedElement();		
		if (!plano) {
			mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdWarning');
			return false;
		}		
		const coQueryObject = getCoQueryObject(KDEntity.kdName, plano);		
		$scope.requisicao.post(KDLink.kdCalcularCobrancasNavio, coQueryObject, (data) => {});					
	}
	
	const loadAtracacoes = (qtdAtracacoes) => {
		$scope.totalAtracacoes = [];
		for(let i = 1; qtdAtracacoes && i <= qtdAtracacoes; i ++)
			$scope.totalAtracacoes.push({text: `${i}`, value: i});		
	}
	
	const updateFieldsPABased = function(dto){
		if(!dto) return;
		KDFilterParamsOperacaoModal.transporteMovimentoId = (dto.navioMovimentoId) ? dto.navioMovimentoId : '';
		if(dto.atracacoes) loadAtracacoes(dto.atracacoes);			
	}
	
	$scope.gridOptions.cbRowSelectionChanged = function(row, event){		
		var plano = $scope.gridOptions.getSelectedElement();		
		loadAtracacoes(plano.viewatracacoes);				
	}
		
	$scope.setClearPedidoAtracacaoId = function(directiveFn){$scope.clearfilterpedidoAtracacaoId = directiveFn;};
	$scope.setTextPedidoAtracacaoId  = function(directiveFn){$scope.setfilterpedidoAtracacaoId = directiveFn;};		
	$scope.setClearPedidoAtracacaoCad = function(directiveFn) {$scope.clearpedidoAtracacaoId = directiveFn;};
	$scope.setTextPedidoAtracacaoCad  = function(directiveFn) {$scope.setpedidoAtracacaoId = directiveFn;};		
	$scope.setClearFluxoGrupoPrev = function(directiveFn){ $scope.clearfluxoGrupoPrevId = directiveFn;};			    
	$scope.setTextFluxoGrupoPrev = function(directiveFn){$scope.setfluxoGrupoPrevId = directiveFn;};		
	$scope.setClearOperacaoModalCad = function(directiveFn){ $scope.clearoperacaoModalId = directiveFn;};			    
	$scope.setTextOperacaoModalCad  = function(directiveFn){$scope.setoperacaoModalId = directiveFn;};
	$scope.setClearClienteCad = function(directiveFn){$scope.clearclienteId = directiveFn;};
	$scope.setTextClienteCad  = function(directiveFn){$scope.setclienteId   = directiveFn;};
	$scope.setClearNcmCad = function(directiveFn){$scope.clearncmId = directiveFn;};
	$scope.setTextNcmCad  = function(directiveFn){$scope.setncmId   = directiveFn;};
	$scope.setClearOperadorCad = function(directiveFn) {$scope.clearoperadorModalId = directiveFn;};
	$scope.setTextOperadorCad  = function(directiveFn) {$scope.setoperadorModalId = directiveFn;};
	$scope.setClearPortoItemOriCad = function(directiveFn){$scope.clearportoItemIdOri = directiveFn;};
	$scope.setTextPortoItemOriCad  = function(directiveFn){$scope.setportoItemIdOri   = directiveFn;};
	$scope.setClearPortoItemDesCad = function(directiveFn){$scope.clearportoItemIdDes = directiveFn;};
	$scope.setTextPortoItemDesCad  = function(directiveFn){$scope.setportoItemIdDes   = directiveFn;};
	$scope.setClearNavioOriFuncCad = function(directiveFn){$scope.clearnavioIdOri = directiveFn;};
	$scope.setTextNavioOriFuncCad  = function(directiveFn){$scope.setnavioIdOri = directiveFn;};
	$scope.setClearNavioDesFuncCad = function(directiveFn){$scope.clearnavioIdDes = directiveFn;};
	$scope.setTextNavioDesFuncCad  = function(directiveFn){$scope.setnavioIdDes = directiveFn;};
	
	$scope.acPedidoAtracacaoFilter = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPedidoAtracacao,
		aDynEntityParams : KDFilterParamsPedidoFilter,
		aEntityDTOName   : KDEntity.kdNamePedidoAtracacao,
		aAction 		 : KDLink.kdBuscarPedidoAtracacao,
		aTitle           : "viewnavioId",
		aDescription     : "viewdescricao",
		aSearchfield     : "nomeNavio"
	});
	
	$scope.autocompletePedidoAtracacao = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPedidoAtracacao,
		aDynEntityParams : KDFilterParamsPedidoAtracacao,
		aEntityDTOName   : KDEntity.kdNamePedidoAtracacao,
		aAction 		 : KDLink.kdBuscarPedidoAtracacao,
		aTitle           : "viewnavioId",
		aDescription     : "viewdescricao",
		aSearchfield     : "nomeNavio",
		aOnChange		 : updateFieldsPABased
	});
	
	$scope.autocompleteOperacaoModal = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterOperacaoModal,
		aDynEntityParams : KDFilterParamsOperacaoModal,
		aEntityDTOName : KDEntity.kdNameOperacaoModal,
		aAction : KDLink.kdBuscarOperacaoModal,
		aTitle: "nomeTransporte",
		aDescription: "view",
		aSearchfield: "nomeTransporte",
	});

	$scope.autocompleteFluxoGrupo = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterFluxoGrupo,
		aDynEntityParams : KDFilterParamsFluxoGrupo,
		aEntityDTOName : KDEntity.kdNameFluxoGrupo,
		aAction : KDLink.kdBuscarFluxoGrupo,
		aTitle: "nome",
		aDescription: "view",
		aSearchfield: "nome"
		
	});

	$scope.autocompleteCliente = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});

	$scope.autocompleteNCM = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterNCM,
		aDynEntityParams : KDFilterParamsNCM,
		aEntityDTOName   : KDEntity.kdNameNCM,
		aAction          : KDLink.kdBuscarNCM,
		aTitle           : "codigoCompleto",
		aDescription     : "descricao",		
		aSearchfield     : "codigoCompleto"/*,
		aOnChange		 : function(dto) {$scope.carregarItemMarca(dto);}*/
	});
	
	$scope.autocompleteOperador = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterOperador,
		aDynEntityParams : KDFilterParamsOperador,
		aEntityDTOName   : KDEntity.kdNameOperador,
		aAction 		 : KDLink.kdBuscarOperador,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});
	
	$scope.autocompleteCargaPorto = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPorto,
		aDynEntityParams : KDFilterParamsPorto,
		aEntityDTOName   : KDEntity.kdNamePorto,
		aAction 		 : KDLink.kdBuscarPorto,
		aTitle           : "nome",
		aDescription     : "sigla",
		aSearchfield     : "nome",
	});
	
	$scope.autocompleteNavio = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterNavio,
		aDynEntityParams : KDFilterParamsNavio,
		aEntityDTOName   : KDEntity.kdNameNavio,
		aAction 		 : KDLink.kdBuscarNavio,
		aTitle           : "nome",
		aDescription     : "identificador",
		aSearchfield     : "nome"
	});	
	
	$scope.entidadeItemPlano = {};
	
	$scope.gridOptionsItemPlano = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsItemPlano, // definido no jsp manutenir, são os colunas que vão aparecer na segunda grid
		aGridApi : $scope.gridApi,
		aUnique : false, // campo usado para diferenciar uma linha da outra
		aTitle : KDView.kdNameItemPlano // definido no jsp manutenir, é o nome que vai aparecer no relatório exportado pela grid
	});

	$scope.lFiltroItemPlano = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsItemPlano // grid que esse filtro vai preecher ao fazer a consulta
	});
	
	$scope.lPainelItemPlano = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsItemPlano // grid que vai representar as ações
	});
	
	$scope.lFormItemPlano = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp : $http,
		 aId :      '#manutenirItemPlano', // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeItemPlano", // nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameItemPlano, // declarada no jsp manutenir
		 aPreCondicao : PreCondicaoJanelaItemPlano, // function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro
	});

	$scope.gridOptionsItemPlano.data = [];

	// faz o ligação dos botões do jsp com o rest definido no jsp manutenir
	$scope.lPainelItemPlano.adicionarAcao('incluir', $scope.lFormItemPlano, KDLink.kdIncluirItemPlano);
	$scope.lPainelItemPlano.adicionarAcao('excluir', $scope.lFormItemPlano, KDLink.kdExcluirItemPlano);
	$scope.lPainelItemPlano.adicionarAcao('alterar', $scope.lFormItemPlano, KDLink.kdAlterarItemPlano);
	
	// função chamada pelo botão de carregar da tela, faz a validação se a primeira grid tem item selecionado
	var eaCarregarItemPlano = $.fn.elementoAcao({aCallback : function() {
		var plano = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
		if (!plano) {
			mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdInformation');
			return false;
		}
		
		KDFilterParamsItemPlano.planoAtracacaoId = plano.id;
		$scope.filtrarItemPlano();
		
	}});

	// faz o ligação do botão de carregar com a função cadastrada a cima
	$scope.lPainelItemPlano.adicionarAcao('carregar', eaCarregarItemPlano, '');

	// utilizada pelo botão de carregar, proximo e anterior para atualizar a grid
	$scope.filtrarItemPlano = function(next) {				
		if(KDFilterParamsItemPlano.planoAtracacaoId){
			$scope.lFiltroItemPlano.filtrarEntidade(KDLink.kdFiltrarItemPlano, KDFilterParamsItemPlano, KDView.kdFilterItemPlano, KDEntity.kdNameItemPlano, next)
			$scope.gridOptionsItemPlano.data = [];
		}
	}
	
	const remPoints = (valor) => valor.replace(/\./g, '');
	const setPoints = (valor) => parseInt(valor).toLocaleString("pt-BR");
	
	$scope.preparaItem = function(acao) { // console.log($scope.lPainelItemPlano);			
		let plano = $scope.gridOptions.getSelectedElement();
		if(acao == "incluir"){			
			if (!plano) {
				mostrarMensagem(KDMessage.kdSelecionarRegistro, 'kdInformation');
				return false;
			}
			return {planoAtracacaoId:plano.id};
		}		
		var item = $scope.gridOptionsItemPlano.getSelectedElement();
		if(!item) return null; // Se for alteração ou exclusão		
		return {...item, peso: setPoints(item.peso), qtd: setPoints(item.qtd)};	
	}
	
	$scope.okItemPlano = () => {		
		$scope.entidadeItemPlano.peso = remPoints($scope.entidadeItemPlano.peso);
		$scope.entidadeItemPlano.qtd = remPoints($scope.entidadeItemPlano.qtd);
		$scope.lFormItemPlano.ok()
	}
}]);

tospApp.filter('formatMilhar', ['$filter', function($filter) {
    return function(input) {        
        if (input === undefined || input === null || input === "") return "";
        // Converte para número caso venha como string
        var val = Number(input);       
        // Se não for um número válido, retorna o original
        if (isNaN(val)) return input;         
        // O filtro 'number: 0' formata sem decimais. Se o seu locale for PT-BR, ele já coloca o ponto.
        var formatted = $filter('number')(val, 0);
        // Caso o seu sistema esteja em EN (que usa vírgula), forçamos a troca da vírgula pelo ponto:
        return formatted.replace(/,/g, '.');        
    };
}]);