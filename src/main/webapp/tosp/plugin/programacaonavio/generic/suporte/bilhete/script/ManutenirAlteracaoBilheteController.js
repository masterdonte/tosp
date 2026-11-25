configureApp('/ManutenirAlteracaoBilhete', '/tosp/tosp/plugin/programacaonavio/generic/suporte/bilhete/view/ManutenirAlteracaoBilhete.jsp', 'ManutenirAlteracaoBilheteController', '');
tospApp.controller('ManutenirAlteracaoBilheteController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));

	$scope.bilhete = null;
	$scope.entity  = null;
	$scope.togglePopup = function(frameId){ $(frameId).modal('toggle');}
	
	$scope.buscarBilhete = async function() {
		var coQueryDynamic = getCoQueryObjectDynamic($scope.bilhete, KDView.kdNameTicket);
		$scope.requisicao.post(KDLink.kdBuscarBilhete, coQueryDynamic, function(data) {
			$scope.bilhete = getEntities(data, KDEntity.kdNameTicket)[0];
		})
	}
	
	//ALTERAR PESAGEM BILHETE
	$scope.prepareAlteracaoBilhete = function(){
		$scope.bilhete = {};
		$scope.togglePopup('#popupAlterarTicket');
	}
	
	$scope.calcPesoLiquido = function(){
		$scope.bilhete.novoPesoLiquido = "";
		if($scope.bilhete.novoPesoTara && $scope.bilhete.novoPesoBruto)
			$scope.bilhete.novoPesoLiquido = Math.abs($scope.bilhete.novoPesoTara - $scope.bilhete.novoPesoBruto);
	}
	
	$scope.alterarPesagemBilhete = function(){
		
		if (isNaN($scope.bilhete.novoPesoTara) || isNaN($scope.bilhete.pesoBruto)) {
			mostrarMensagem("A tara e o peso devem ser preenchidos", 'kdError');
			return false;
		}
		
		if (!$scope.bilhete.observacao || $scope.bilhete.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 caracteres", 'kdError');
			return false;
		}
		
		const oldTicket = {ticket: $scope.bilhete.ticket , pesoTara: $scope.bilhete.pesoTara, pesoBruto: $scope.bilhete.pesoBruto, observacao: $scope.bilhete.observacao};
		const newTicket = {ticket: $scope.bilhete.ticket , pesoTara: $scope.bilhete.novoPesoTara , pesoBruto: $scope.bilhete.novoPesoBruto};
		var coQueryObject = getCoQueryObject(KDEntity.kdNameTicket, [oldTicket, newTicket]);
		$scope.requisicao.post(KDLink.kdAlterarBilhete, coQueryObject, function(data){ //var coQueryObject = [$scope.bilhete, novoTicket];
			$scope.gridOptions.incluir(getEntities(data, KDEntity.kdName));
			$scope.togglePopup('#popupAlterarTicket');
		});
	}
	
	//EXCLUIR PRODUTO BILHETE
	$scope.prepareExclusaoBilhete = function(){
		$scope.bilhete = {};
		$scope.togglePopup('#popupExluirTicket');
	}
	
	$scope.excluirPesagemBilhete = function(){
		if (!$scope.bilhete.observacao || $scope.bilhete.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 caracteres", 'kdError');
			return false;
		}
		const ticket = {ticket: $scope.bilhete.ticket, observacao: $scope.bilhete.observacao};
		var coQueryObject = getCoQueryObject(KDEntity.kdNameTicket, ticket);
		$scope.requisicao.post(KDLink.kdExcluirBilhete, coQueryObject, function(data){ //var coQueryObject = [$scope.bilhete, novoTicket];
			$scope.gridOptions.incluir(getEntities(data, KDEntity.kdName));
			$scope.togglePopup('#popupExluirTicket');
		});
	}
	
	//ALTERAR PRODUTO BILHETE
	
	$scope.setClearOperacaoCad = function(directiveFn){ $scope.clearoperacaoId = directiveFn;};			    
	$scope.setTextOperacaoCad  = function(directiveFn){$scope.setoperacaoId = directiveFn;};
	
	const carregarJanelas = (dto) => {
		$scope.entity.janelaOri = {};
		$scope.entity.janelaDes = {};
		if(!dto){
			$scope.janelas = {};//else console.log("SO CARREGAMENTO"); dto.hasOwnProperty("sigla")
		}else{
			mostrarJanelasDisponiveis(dto.id);
		}
	}
	
	$scope.autocompleteOperacaoModal = $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterOperacaoModal,
		aDynEntityParams : KDFilterParamsOperacaoModal,
		aEntityDTOName : KDEntity.kdNameOperacaoModal,
		aAction : KDLink.kdBuscarOperacaoModal,
		aTitle: "nomeTransporte",
		aDescription: "view",
		aSearchfield: "nomeTransporte",
		aOnChange : carregarJanelas
	});	
	
	const mostrarJanelasDisponiveis = function(operacaoId){//const filterParams = { "operacaoModalId": operacaoId};
		KDFilterParamsOperacaoJanela.operacaoModalId = operacaoId;
		var coQuery = getCoQueryObjectDynamic(KDFilterParamsOperacaoJanela, KDView.kdFilterOperacaoJanela);
		$scope.requisicao.post(KDLink.kdBuscarOperacaoJanela, coQuery, function(data){
			$scope.janelas = getEntities(data, KDEntity.kdNameOperacaoJanela);							
		});		
	}
	
	$scope.gridOptionsBilhete = new $.fn.cogrid({
		 aScope : $scope,
		 aColumnDefs : KDColumnsDefsBilhete,
		 aGridApi : $scope.gridApi,
		 //aMultiSelect : true,           //NAO HA ESSE FIELD NAS GRIDS SECUNDARIAS
		 aUnique : true,                //ESSE FIELD EH FALSE NAS GRIDS SECUNDARIAS
		 aUniqueColumnField : "ticket"  //NAO HA ESSE FIELD NAS GRIDS SECUNDARIAS
	 });
	
	$scope.prepareAlterarProduto = function(){
		$scope.entity = {janelaOri: {}, janelaDes: {}};
		$scope.janelas = {};
		$("#edxOperacaoModal_value").val("");
		$scope.gridOptionsBilhete.data = [];
		$scope.togglePopup('#popupAlterarProduto');
	}
	
	$scope.incluirBilheteGrid = async function() {
		const objeto = $scope.entity;
	
	 	if (!objeto.operacaoModalId) {
			mostrarMensagem("Operacao modal nao informada", "kdWarning");
		 	return;
	 	}
	 	
	 	if (Object.getOwnPropertyNames(objeto.janelaOri).length == 0 || Object.getOwnPropertyNames(objeto.janelaDes) == 0) {
			mostrarMensagem("Janela(s) de origem e/ou destino não informada(s)", "kdWarning");
		 	return;
	 	}
	 	
	 	if (!objeto.observacao || objeto.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 caracteres", "kdWarning");
			return false;
		}
	 	
		if (!objeto.ticket) return;
		
		const bilhete = await fetchBilhete({ticket: objeto.ticket});
		
		if (!bilhete) return;

		const ticket = {
			 	ticket:      bilhete.ticket,
			 	placa:       bilhete.placa,
			 	produto:     bilhete.produto,
			 	janelaIdOri: objeto.janelaOri.id,
			 	janelaIdDes: objeto.janelaDes.id,
			 	observacao:  objeto.observacao
		};
		
		if(!$scope.gridOptionsBilhete.incluir(ticket)){
			mostrarMensagem([ "Ticket ja foi incluido" ]);
		}
		
		$scope.entity.ticket = '';
	 }
	
	 $scope.excluirBilheteGrid = function(){ 
		 $scope.gridOptionsBilhete.removeSelectedElement();
	 }
	
	 $scope.alterarProdutoBilhete = function(){
		const tickets = $scope.gridOptionsBilhete.data;
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameTicket, tickets);
		$scope.requisicao.post(KDLink.kdAlterarProduto, coQueryObject, function(data){ //var coQueryObject = [$scope.bilhete, novoTicket];
			$scope.gridOptions.incluir(getEntities(data, KDEntity.kdName));
			$scope.togglePopup('#popupAlterarProduto');
		});
	 }
	 
	 async function fetchBilhete(ticket) {
		let result = null;
	 	try {
			 var coQueryDynamic = getCoQueryObjectDynamic(ticket, KDView.kdNameTicket);
		    const options = {
				method: 'POST',
				headers: { 'Content-Type': 'application/json' },
				body: JSON.stringify(coQueryDynamic),
			};
		    const response = await fetch(KDLink.kdBuscarBilhete, options);
		    let data = await response.json();
		    
		    if(existMessageWithType(data, "kdError"))
				throw new Error(JSON.stringify(data));
			
		    result = getEntities(data, KDEntity.kdNameTicket)[0];
		} catch (erro) {
			let arrayErrors = JSON.parse(erro.message);
			mostrarMensagem(arrayErrors, 'kdError');
		}
		return result;
	 }
}]);