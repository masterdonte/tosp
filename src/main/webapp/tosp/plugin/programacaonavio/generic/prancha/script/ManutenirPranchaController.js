configureApp('/ManutenirPrancha', '/tosp/tosp/plugin/programacaonavio/generic/prancha/view/ManutenirPrancha.jsp', 'ManutenirPranchaController', '');



tospApp.controller('ManutenirPranchaController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	// ======================================================================================
	// Inicialização
	// ======================================================================================

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.limparTodasAsGrids = function(){
		$scope.lFiltro.limparFiltro();
	}
	
//	$scope.limparGridsSecundarias = function(){
//		$scope.gridOptionsPranchaFluxoGrupo.data = [];
//	}
//	
//	$scope.limparTodasAsGrids = function(){
//		$scope.lFiltro.limparFiltro();
//		$scope.limparGridsSecundarias();
//	}


	$scope.setClearPranchaFluxoGrupo = function(directiveFn){$scope.clearentidadePranchaFluxoGrupo = directiveFn;};

	$scope.setTextPranchaFluxoGrupo = function(directiveFn){$scope.setentidadePranchaFluxoGrupo = directiveFn;};	
	
	$scope.autocompletePranchaFluxoGrupo = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterFluxoGrupo,
		aDynEntityParams : KDFilterParamsFluxoGrupo,
		aEntityDTOName : KDEntity.kdNameFluxoGrupo,
		aAction : KDLink.kdBuscarFluxoGrupo,
		aTitle:       "nome",
		aDescription: "id",
		aSearchfield: "nome"		
	});		
	

//=====================TIPO MOVIMENTO =================================
	
	//Pesquisa
	$scope.setClearTipoMovimentoPesq = function(directiveFn) {$scope.clearfiltertipoMovimentoId = directiveFn;};
	$scope.setTextTipoMovimentoPesq = function(directiveFn) {$scope.setfiltertipoMovimentoId = directiveFn;};
	
	$scope.autocompleteTipoMovimentoPesquisa = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterTipoMovimento,
		aDynEntityParams : KDFilterParamsTipoMovimento,
		aEntityDTOName   : KDEntity.kdNameTipoMovimento,
		aAction 		 : KDLink.kdListarTipoMovimento,
		aTitle           : "nome",
		aDescription     : "id",
		aSearchfield     : "nome"
	});	

	//Cadastro
	$scope.setClearTipoMovimento = function(directiveFn) {$scope.cleartipoMovimentoId  = directiveFn;};
	$scope.setTextTipoMovimento  = function(directiveFn) {$scope.settipoMovimentoId = directiveFn;};
		
	$scope.autocompleteTipoMovimentoCadastro = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterTipoMovimento,
		aDynEntityParams : KDFilterParamsTipoMovimento,
		aEntityDTOName   : KDEntity.kdNameTipoMovimento,
		aAction 		 : KDLink.kdListarTipoMovimento,
		aTitle           : "nome",
		aDescription     : "id",
		aSearchfield     : "nome"
	});


//=========OPERADOR MODAL================================

	//pesquisa
	$scope.setClearOperadorModalPesq = function(directiveFn) {$scope.clearfilteroperadorModalId = directiveFn;};
	$scope.setTextOperadorModalPesq = function(directiveFn) {$scope.setfilteroperadorModalId   = directiveFn;};

	
	$scope.autocompleteOperadorModalPesquisa = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterOperadorModal,
		aDynEntityParams : KDFilterParamsOperadorModal,
		aEntityDTOName   : KDEntity.kdNameOperadorModal,
		aAction 		 : KDLink.kdBuscarOperadorModal,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});
	
	
	//cadastro
	$scope.setClearOperadorModalCad = function(directiveFn) {$scope.clearoperadorModalId  = directiveFn;};
	$scope.setTextOperadorModalCad  = function(directiveFn) {$scope.setoperadorModalId    = directiveFn;};

	$scope.autocompleteOperadorModalCadastro = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterOperadorModal,
		aDynEntityParams : KDFilterParamsOperadorModal,
		aEntityDTOName   : KDEntity.kdNameOperadorModal,
		aAction 		 : KDLink.kdBuscarOperadorModal,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});

//========= NCM ================================	
	
	//pesquisa
	$scope.setClearNCMPesq = function(directiveFn) {$scope.clearfilterncmId = directiveFn;};
	$scope.setTextNCMPesq = function(directiveFn) {$scope.setfilterncmId = directiveFn;};
	
	$scope.autocompletencmPesquisa = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterNCM,
		aDynEntityParams : KDFilterParamsNCM,
		aEntityDTOName   : KDEntity.kdNameNCM,
		aAction 		 : KDLink.kdBuscarNCM,
		aTitle           : "codigoCompleto",
		aDescription     : "descricao",		
		aSearchfield     : "codigoCompleto"
	});
	
	//cadastro
	$scope.setClearNCMCad = function(directiveFn) {$scope.clearncmId  = directiveFn;};
	$scope.setTextNCMCad  = function(directiveFn) {$scope.setncmId = directiveFn;};
	
	$scope.autocompletencmCadastro = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterNCM,
		aDynEntityParams : KDFilterParamsNCM,
		aEntityDTOName   : KDEntity.kdNameNCM,
		aAction 		 : KDLink.kdBuscarNCM,
		aTitle           : "codigoCompleto",
		aDescription     : "descricao",		
		aSearchfield     : "codigoCompleto"
	});

	
//=======================SEGUNDA GRID ==============================
	
	
$scope.entidadePranchaFluxoGrupo = {};
	
	$scope.gridOptionsPranchaFluxoGrupo = new $.fn.cogrid({
		aScope : $scope,
		aColumnDefs : KDColumnsDefsPranchaFluxoGrupo, // definido no jsp manutenir, são os colunas que vão aparecer na segunda grid
		aGridApi : $scope.gridApi,
		aUnique : true, // selecionar somente  um campo
		aTitle : KDView.kdFilterPranchaFluxoGrupo // definido no jsp manutenir, é o nome que vai aparecer no relatório exportado pela grid
	});
	
	$scope.lFiltroPranchaFluxoGrupo = new $.fn.filtro({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsPranchaFluxoGrupo // grid que esse filtro vai preecher ao fazer a consulta
	});

	// Declaração da interação dos botões com a grid
	$scope.lPainelPranchaFluxoGrupo = new $.fn.painel({
		aScope : $scope,
		aHttp : $http,
		aGrid : $scope.gridOptionsPranchaFluxoGrupo // grid que vai representar as ações
	});

	// Limpa os dados da grid
	$scope.gridOptionsPranchaFluxoGrupo.data = [];

	// passado como segundo parametro no botão de incluir para, será executado ao  clicar  no botão
	$scope.preparaPranchaFluxoGrupo = function() {
		var prancha = $scope.gridOptions.getSelectedElement();
		if (!prancha) {
			mostrarMensagem(KDMessage.kdSelecionarPrancha, 'kdInformation');
			return false;
		}
		
		$scope.entidadePranchaFluxoGrupo.pranchaId = prancha.id;
		return $scope.entidadePranchaFluxoGrupo;
	}
		
	var eaCarregarPranchaFluxoGrupo = $.fn.elementoAcao({aCallback : function() {
		var prancha = $scope.gridOptions.getSelectedElement(); // recupera item selecionado da grid
		if (!prancha) {
			mostrarMensagem(KDMessage.kdSelecionarPrancha, 'kdInformation');
			return false;
		}		
		KDFilterParamsPranchaFluxoGrupo.pranchaId = prancha.id;
		$scope.filtrarPranchaFluxoGrupo();		
	}});
	
	$scope.lPainelPranchaFluxoGrupo.adicionarAcao('carregar', eaCarregarPranchaFluxoGrupo, '');

	$scope.filtrarPranchaFluxoGrupo = function(next) {				
		if(KDFilterParamsPranchaFluxoGrupo.pranchaId){
			$scope.lFiltroPranchaFluxoGrupo.filtrarEntidade(KDLink.kdFiltrarPranchaFluxoGrupo, KDFilterParamsPranchaFluxoGrupo, KDView.kdPranchaFluxoGrupo, KDEntity.kdNamePranchaFluxoGrupo, next)
			$scope.gridOptionsPranchaFluxoGrupo.data = [];
		}
	}
		
	$scope.lPainelPranchaFluxoGrupo.incluir = function(){		
		$scope.entidadePranchaFluxoGrupo = $scope.preparaPranchaFluxoGrupo();
		
		console.log($scope.entidadePranchaFluxoGrupo);
		
		$scope.requisicao.post(KDLink.kdIncluirPranchaFluxoGrupo, getCoQueryObject(KDEntity.kdNamePranchaFluxoGrupo, $scope.entidadePranchaFluxoGrupo), function(data){
			  $scope.lPainelPranchaFluxoGrupo.ativar('carregar');
    	});		
	}
	
	$scope.lPainelPranchaFluxoGrupo.excluir = function(){		
		var pranchaFluxoGrupo = $scope.gridOptionsPranchaFluxoGrupo.getSelectedElement();		
		if (!pranchaFluxoGrupo) {
			mostrarMensagem(KDMessage.kdSelecionarPranchaFluxoGrupo, 'kdInformation');
			return false;
		}		
		$scope.requisicao.post(KDLink.kdExcluirPranchaFluxoGrupo, getCoQueryObject(KDEntity.kdNamePranchaFluxoGrupo, pranchaFluxoGrupo), function(data){
			var pranchaFluxogrupoAtualizada = getEntities(data, KDEntity.kdNamePranchaFluxoGrupo);			 
			if(pranchaFluxogrupoAtualizada.length == 0){
				mostrarMensagem(KDMessage.kdmsgExclusaoRealizadaComSucesso, 'kdSuccess');
				$scope.lPainelPranchaFluxoGrupo.ativar('carregar');				  
			}else{
			    mostrarMensagem(KDMessage.kdmsgOperacaoRealizadaComErro, 'kDError');				 
			}			
        });			
	}			
	
} ]);