tospApp.controller('ItemPedidoController', ['$scope','$http','$controller','initView',
function($scope, $http, $controller, initView) {
	//iniciando o objeto
	$scope.entidadeItemPedido = {};
	$scope.notOnlyOneItemSel = true;
	
	$scope.requisicao.get(KDLink.kdCarga, function(data){$scope.cargas = getEnums(data);});	
	$scope.requisicao.get(KDLink.kdBuscarTiposItemPA, function(data){ $scope.tiposItemPA = getEnums(data); });
	
	$scope.setClearNavioOriFuncCad = function(directiveFn){$scope.clearnavioIdOri = directiveFn;};
	$scope.setTextNavioOriFuncCad  = function(directiveFn){$scope.setnavioIdOri = directiveFn;};
	$scope.setClearNavioDesFuncCad = function(directiveFn){$scope.clearnavioIdDes = directiveFn;};
	$scope.setTextNavioDesFuncCad  = function(directiveFn){$scope.setnavioIdDes = directiveFn;};
	
	// Cadastro Item Pedido Autocomplete Cliente	
	$scope.setClearObjetoClientesCadFunc = function(directiveFn){$scope.clearobjetoClienteId = directiveFn;};
	$scope.setTextObjetoClientesCadFunc  = function(directiveFn){$scope.setobjetoClienteId   = directiveFn;};

	$scope.autocompleteObjetoCliente = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdNameCliente,
		aAction 		 : KDLink.kdBuscarClienteMatriz,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});
	
	// Cadastro Item Pedido Autocomplete NCM	
	$scope.setClearNCMItemCadFunc = function(directiveFn){$scope.clearncmId = directiveFn;};
	$scope.setTextNCMItemCadFunc  = function(directiveFn){$scope.setncmId   = directiveFn;};

	$scope.autocompleteNCM = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterNCM,
		aDynEntityParams : KDFilterParamsNCM,
		aEntityDTOName   : KDEntity.kdNameNCM,
		aAction          : KDLink.kdBuscarNCM,
		aTitle           : "codigoCompleto",
		aDescription     : "descricao",		
		aSearchfield     : "codigoCompleto",
		aOnChange		 : function(dto) {$scope.carregarItemMarca(dto);}
	});
	
	// Autocomplete PortoOrigem Cadastro Item Pedido Atracacao	
	$scope.setClearPortoItemOriCad = function(directiveFn){$scope.clearportoItemIdOri = directiveFn;};
	$scope.setTextPortoItemOriCad  = function(directiveFn){$scope.setportoItemIdOri   = directiveFn;};
	// Autocomplete PortoDestino Cadastro Item Pedido Atracacao		
	$scope.setClearPortoItemDesCad = function(directiveFn){$scope.clearportoItemIdDes = directiveFn;};
	$scope.setTextPortoItemDesCad  = function(directiveFn){$scope.setportoItemIdDes   = directiveFn;};
	
	$scope.autocompleteCargaPorto = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterPorto,
		aDynEntityParams : KDFilterParamsPorto,
		aEntityDTOName   : KDEntity.kdNamePorto,
		aAction 		 : KDLink.kdBuscarPorto,
		aTitle           : "nome",
		aDescription     : "sigla",
		aSearchfield     : "nome",
	});
	
	const coQueryDynamic = getCoQueryObjectDynamic({"sigla" : "BRIQI"}, KDView.kdFilterPorto);
	$scope.requisicao.post(KDLink.kdBuscarPorto, coQueryDynamic, (data)=>{
		$scope.portoItaqui = getEntities(data, KDEntity.kdNamePorto)[0];		
	});
	
	$scope.updateFields = () => {
		$("#edxItemOriCarga_value").val("");
		$("#edxItemDesCarga_value").val("");
		$("#edxItemNavioOri_value").val("");
		$("#edxItemNavioDes_value").val("");
		$scope.entidadeItemPedido.portoItemIdOri = null;
		$scope.entidadeItemPedido.portoItemIdDes = null;
		$scope.entidadeItemPedido.navioIdOri = null;
		$scope.entidadeItemPedido.navioIdDes = null;
	
		if($scope.entidadeItemPedido.tipo < 4) {// DESCARGA
			$scope.entidadeItemPedido.portoItemIdDes = $scope.portoItaqui.id;
			$("#edxItemDesCarga_value").val($scope.portoItaqui.nome);
		}else{// EMBARQUE
			$scope.entidadeItemPedido.portoItemIdOri = $scope.portoItaqui.id;
			$("#edxItemOriCarga_value").val($scope.portoItaqui.nome);
		}
		
		if($scope.entidadeItemPedido.tipo == 3){
			$scope.entidadeItemPedido.navioIdOri = $scope.navioSelected.id;
			$("#edxItemNavioOri_value").val($scope.navioSelected.nome);
		}
		
		if($scope.entidadeItemPedido.tipo == 7){
			$scope.entidadeItemPedido.navioIdDes = $scope.navioSelected.id;
			$("#edxItemNavioDes_value").val($scope.navioSelected.nome);
		}
	}
	
	$scope.preparaInclusaoItem = function() {
		var pedidoAtracacao = $scope.gridOptions.getSelectedElement();
		if (!pedidoAtracacao) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdInformation');
			return false;
		}
		$scope.entidadeItemPedido = new Object();
		$scope.entidadeItemPedido.pedidoAtracacaoId = pedidoAtracacao.id;
		return $scope.entidadeItemPedido;
	}
	
	// Declaração da grid
	$scope.gridOptionsItemPedido = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsItemPedido, // definido no jsp manutenir, são os colunas que vão aparecer na segunda grid
		aGridApi : $scope.gridApi,
		aUnique : false, // com false, usa o id para diferenciar as linhas
		aMultiSelect: true,
		aNoUnselect: false,
		aTitle : KDView.kdNameItemPedido // definido no jsp manutenir, é o nome que vai aparecer no relatório exportado pela grid
	});
	
	// Declaração do filtro
	$scope.lFiltroItemPedido = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsItemPedido // grid que esse filtro vai preecher ao fazer a consulta
	});
	
	// Limpa os dados da grid
	$scope.gridOptionsItemPedido.data = [];	

	// Declaração da interação dos botões com a grid
	$scope.lPainelItemPedido = new $.fn.painel({
		aScope : $scope,
		aHttp  : $http,
		aGrid  : $scope.gridOptionsItemPedido // grid que vai representar as ações
	});

	// Declaração do modal de cadastro
	$scope.lFormItemPedido = new $.fn.FormAcao({
		 aScope : $scope,
		 aHttp  : $http,
		 aId :      '#manutenirCadastroItemPedido', // id da div cadastrada no jsp, é utilizado para abrir o modal
		 aEntidade : "entidadeItemPedido", // nome da váriavel de $scope que vai ser responsável  pelos dados cadastrados
		 aKdName : KDEntity.kdNameItemPedido, // declarada no jsp manutenir
		 aPreCondicao : PreCondicaoJanelaItemPedido, // function cadastrada na tag script do jsp de cadastro, para validação dos dados do formulário
		 aTipo : KDTipoAcao.kdFormCadastro
	});		

	var eaCarregarItensPedido = $.fn.elementoAcao({aCallback : function() {
		var pedidoAtracacao = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
		if (!pedidoAtracacao) {
			mostrarMensagem(KDMessage.kdSelecionarPedidoAtracacao, 'kdInformation');
			return false;
		}
		
		KDFilterParamsItemPedido.pedidoAtracacaoId = pedidoAtracacao.id;
		$scope.filtrarItemPedido();
	}});

	$scope.lPainelItemPedido.adicionarAcao('incluir', $scope.lFormItemPedido, KDLink.kdIncluirItemPedido);
	$scope.lPainelItemPedido.adicionarAcao('excluir', $scope.lFormItemPedido, KDLink.kdExcluirItemPedido);
	$scope.lPainelItemPedido.adicionarAcao('alterar', $scope.lFormItemPedido, KDLink.kdAlterarItemPedido);
	$scope.lPainelItemPedido.adicionarAcao('carregar', eaCarregarItensPedido, '');

	$scope.filtrarItemPedido = function(next) {				
		if(KDFilterParamsItemPedido.pedidoAtracacaoId){
			$scope.lFiltroItemPedido.filtrarEntidade(KDLink.kdFiltrarItemPedido, KDFilterParamsItemPedido, KDView.kdFilterItemPedido, KDEntity.kdNameItemPedido, next)
			$scope.gridOptionsItemPedido.data = [];
			$scope.notOnlyOneItemSel = true;
		}
	}
	
	$scope.carregarItemMarca = function(dto){
		
		if(dto!=undefined){
			//alert(JSON.stringify(dto));
			var strg;
			if(dto.descricao!=undefined){
				strg = dto.descricao;
			}else{
				strg = dto.view;
			}			
			var first_word = strg.split(' ')[0];
			$scope.entidadeItemPedido.marca = first_word;	
		}		
	};
		
	$('#manutenirCadastroItemPedido').on('show', function() {
		var list = $(".money2");		
		for(i = 0 ; i < list.length ; i ++){
			var jQryObj = $(list[i]);// convertendo o objeto para ser manipulado como 	 			
			var lVal = jQryObj.val();			
			if (lVal != undefined && lVal != "") {// Oracle nao grava .00 nao significativos, por isso tratamos o caso aqui
				var lSplit = lVal.split(".");
				if (lSplit.length == 1)
					jQryObj.val(lVal + '00');
				else if (lSplit.length == 2) {
					var lDecimais = lSplit[1];
					if (lDecimais.length == 1)
						jQryObj.val(lSplit[0] + lSplit[1] + '0');
					else
						jQryObj.val(lSplit[0] + lSplit[1]);
				}
				jQryObj.keyup();
			}			 
		}
		
		const pedido = $scope.gridOptions.getSelectedElement();		
		const filterParam = {id: pedido.navioId};
		$scope.carregaDetalhesNavio(filterParam, (data) => {
			$scope.navioSelected = data;
		});
	});
	
	function currencyToDouble(prId) {
		var lVal = String($(prId).cleanVal());
		if (lVal.length == 1)
			return '0.0' + lVal;
		else if (lVal.length == 2)
			return '0.' + lVal;
		else
			return [lVal.slice(0, lVal.length - 2), '.', lVal.slice(lVal.length - 2)].join('');
	}
	
	$scope.okItemPedido = function(){		
		if($scope.entidadeItemPedido.peso){
			$scope.entidadeItemPedido.peso = parseFloat(currencyToDouble('#edPesoItem'));			
		}
		$scope.lFormItemPedido.ok();		
	};
	
	$scope.kdProntidao = {//Checar como é feito na operacao janela como uma outra opcao de fazer essas chamadas
		doc  :  { title: KDMessage.kdTitleProntidaoDoc,  link: KDLink.kdProntidaoDoc},
		oper :  { title: KDMessage.kdTitleProntidaoOper, link: KDLink.kdProntidaoOper},
	};

	$scope.prepareProntidao = function(action) {
		const itens = $scope.gridOptionsItemPedido.getSelectedElements();//console.log(itens);
	
		if (itens.length == 0) {
			mostrarMensagem('Selecione pelo menos um registro.', 'kdWarning');//KDMessage.kdSelecionarRegistro
			return false;
		}
		
		const ids = itens.map(item => item.id).join(',');
		
		$scope.prontidao = {title : action.title, link: action.link, ids};
		$scope.togglePopup('#prontidaoPopup');
	}
	
	$scope.confirmarProntidao = function(){
		if(!$scope.prontidao.data){
			mostrarMensagem(KDMessage.kdTitleProntidaoVazia, 'kdWarning');
			return false;
		}/*alert(JSON.stringify($scope.prontidao));$scope.togglePopup('#prontidaoPopup');*/
		
		const objectDynamic = getCoQueryObjectDynamic($scope.prontidao, KDView.kdNameItemPedido);
		
		$scope.requisicao.post($scope.prontidao.link, objectDynamic, function(data) {
			KDFilterParamsItemPedido.pedidoAtracacaoId = KDFilterParams.pedidoAtracacaoId;//essa variavel é preenchida na hora q a primeira tabela é selecionada
			$scope.filtrarItemPedido();
			//$scope.gridOptionsItemPedido.alterar(getEntities(data, KDEntity.kdNameItemPedido));
			$scope.togglePopup('#prontidaoPopup');
		});
	}
	
	$scope.gridOptionsItemPedido.cbRowSelectionChanged = function(){//function(row, event)
		const itens = $scope.gridOptionsItemPedido.getSelectedElements();
		$scope.notOnlyOneItemSel = itens.length != 1;
	}
	
}]);