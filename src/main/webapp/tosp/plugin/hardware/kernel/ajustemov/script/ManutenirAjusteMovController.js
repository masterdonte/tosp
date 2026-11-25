configureApp('/ManutenirAjusteMovimentacao', '/tosp/tosp/plugin/hardware/kernel/ajustemov/view/ManutenirAjusteMovimentacao.jsp', 'ManutenirAjusteMovController', '');
tospApp.controller('ManutenirAjusteMovController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.carregaPerfil = function(){
		$scope.requisicao.get(KDLink.kdBuscarUsuarioLogado, function(data){
			$scope.usuario = getEntities(data, KDEntity.kdNameUsuarioEmap)[0];
		});
	}
	
	$scope.carregaPerfil();
	
	$scope.fluxoSelecionado = null;
	
	$scope.filtrarPrincipal = function(){				
		$scope.lFiltro.filtrar();
	}

	$scope.limparTodasAsGrids = function(){		
		$scope.lFiltro.limparFiltro();
		KDFilterParamsGrupoMercadoria = { nroGrupo : "", transporteMovimentoId : ""};
	}	
	
	$scope.requisicao.get(KDLink.kdTipoEstorno, function(data){
		$scope.tiposEstorno = getEnums(data);
	});
	
	$scope.requisicao.get(KDLink.kdEstadoAjusteMovimentacao, function(data){
		$scope.estadosAjusteMovimentacao = getEnums(data);
	});
	
	$scope.requisicao.get(KDLink.kdBuscarMotivos, function(data){
		$scope.motivos = data; //$scope.motivos.forEach((element) => console.log(element));
	});
	
	$scope.setClearViagemFilter = function(directiveFn) {$scope.clearfilternavioMovimentoId = directiveFn;};
	$scope.setTextViagemFilter  = function(directiveFn) {$scope.setfilternavioMovimentoId = directiveFn;};
		
	$scope.setClearViagemCad = function(directiveFn) {$scope.clearnavioMovimentoId = directiveFn;};
	$scope.setTextViagemCad  = function(directiveFn) {$scope.setnavioMovimentoId = directiveFn;};	

	$scope.setClearGMFunc = function(directiveFn){ $scope.clearfiltergrupoMercadoriaId = directiveFn;};			    
	$scope.setTextGMFunc  = function(directiveFn){$scope.setfiltergrupoMercadoriaId = directiveFn;};
	
	$scope.autocompleteGM = new $.fn.autocomplete({
		aDynEntityName : KDView.kdFilterGrupoMercadoria,
		aDynEntityParams : KDFilterParamsGrupoMercadoria,
		aEntityDTOName : KDEntity.kdNameGrupoMercadoria,
		aAction : KDLink.kdBuscarGrupoMercadoria,
		aTitle: "nroGrupo",
		aDescription : "viewtransporteMovimentoId",
		aSearchfield: "nroGrupo"
	});
	
	$scope.autocompleteViagemFilter = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterViagem,
		aDynEntityParams : KDFilterParamsViagem,
		aEntityDTOName   : KDEntity.kdSimpleNameViagem,
		aAction 		 : KDLink.kdBuscarViagem,
		aTitle           : "nomeTransporte",
		aDescription     : "nroMovimento",
		aSearchfield     : "nomeTransporte",
		aOnChange		 : function(dto){
			KDFilterParamsGrupoMercadoria.transporteMovimentoId = (dto) ? dto.id : null;
		}
	});
	
	$scope.autocompleteViagem = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterViagem,
		aDynEntityParams : KDFilterParamsViagem,
		aEntityDTOName   : KDEntity.kdSimpleNameViagem,
		aAction 		 : KDLink.kdBuscarViagem,
		aTitle           : "nomeTransporte",
		aDescription     : "nroMovimento",
		aSearchfield     : "nomeTransporte",
		aOnChange		 : function(viagem){
			$scope.mostrarFluxosCorrespondentes(viagem);
		}
	});
	
	$scope.mostrarFluxosCorrespondentes = function(viagem){
		if(!viagem){
			$scope.fluxoSelecionado = null;
			$scope.fluxos = [];
			return;
		}
		KDFilterParamsFluxo.transporteMovimentoId = viagem.id;						
		var coQueryObjectDynamic = getCoQueryObjectDynamic(KDFilterParamsFluxo, KDView.kdFilter);			
		$scope.requisicao.post(KDLink.kdBuscarFluxos, coQueryObjectDynamic, function(data){				
			var entidades = getEntities(data, KDEntity.kdNameFluxoMercadoriaAjusteMov);
			$scope.fluxos = [];
			entidades.forEach(function(item){	
				item.view = "GM: " + item.exviewgrupoMercadoriaId + " - " + item.viewFluxoGrupoIdPortuario + " - " + item.viewOperadorModalId + " - Qtd: " + item.qtd.toLocaleString('pt-BR') + " - " + item.realizado.substring(0,10);	
				$scope.fluxos.push(item);//console.log(item.id);
			});				
		});
	}
	
	$scope.setValorAjustado = function(){
		
		if($scope.entidade.fluxoMercadoriaEntradaId!=null){
			$scope.fluxoSelecionado = $scope.fluxos.find(o => o.id === $scope.entidade.fluxoMercadoriaEntradaId);
			$scope.entidade.mercadoriaId = $scope.fluxoSelecionado.mercadoriaId;
		}
		
		$scope.entidade.qtdEntradaAjustada = null;
		$scope.entidade.qtdEntradaAnterior = null;		
		var tipoEstorno = $scope.entidade.tipoEstorno;
		
		if($scope.entidade.qtdEstorno && $scope.fluxoSelecionado && tipoEstorno != undefined){
			var valorQtdFluxo   = parseInt($scope.fluxoSelecionado.qtd);
			var valorQtdEstorno = parseInt($scope.entidade.qtdEstorno);
			
			$scope.entidade.qtdEntradaAnterior = valorQtdFluxo;
			
			if(tipoEstorno === 0){
				$scope.entidade.qtdEntradaAjustada = valorQtdFluxo + valorQtdEstorno;
			}else{
				if(valorQtdEstorno >= valorQtdFluxo){									
					mostrarMensagem(KDMessage.kdMsgValorEstornoInvalido, 'kdWarning');					
				}else{
					$scope.entidade.qtdEntradaAjustada = valorQtdFluxo - valorQtdEstorno;
				}				
			}			
		}		
	}
	
	$scope.prepareIncluir = function(){		
		$scope.entidade = new Object();
		$scope.fluxos = [];
		return $scope.entidade;					
	}
	
	$scope.prepareAlterar = function(){		
		var selecionado = $scope.gridOptions.getSelectedElement();				
		
		if (!selecionado) {
			mostrarMensagem(["Selecione um registro."]);
			return false;
		}
		
		if (selecionado.estado == 1 ) {
			mostrarMensagem(["Ajuste já foi executado."]);
			return false;
		}
		
		return selecionado;		
	}
	
	$scope.prepareExcluir = function(){		
		var selecionado = $scope.gridOptions.getSelectedElement();				
		
		if (!selecionado) {
			mostrarMensagem(["Selecione um registro."]);
			return false;
		}
		
		if (selecionado.estado == 1 ) {
			selecionado.aprovadorId = $scope.usuario.id;
			selecionado.usuario = $scope.usuario.name;
			selecionado.senhaAprovador = null;
			selecionado.inactive = true;
		}
		
		return selecionado;				
	}
	
	$scope.prepareAprovar = function() {
		var selecionado = $scope.gridOptions.getSelectedElement();				
		
		if (!selecionado) {
			mostrarMensagem(["Selecione um registro."]);
			return false;
		}
		
		if (selecionado.estado == 1 ) {
			mostrarMensagem(["Ajuste já foi executado."]);
			return false;
		}
				
		selecionado.aprovadorId = $scope.usuario.id;
		selecionado.usuario = $scope.usuario.name;
		selecionado.senhaAprovador = null;
		selecionado.inactive = true;
		$scope.entidade = selecionado;
		$scope.togglePopup('#manutenirCadastro');
	}
	
	$scope.showMotivoDetalhe = () => {
		if(!$scope.entidade.motivoId) {
			console.log("MOTIVO NAO SELECIONADO");
			return;
		}
		$scope.motivoSelected = $scope.motivos.find(m => m.id === $scope.entidade.motivoId);
		$scope.togglePopup('#detalharMotivo');
	}		
	
	$scope.togglePopup = function(frameId){
		$(frameId).modal('toggle');
	}
	
	$scope.aprovar = () => {
		var coQueryObject = getCoQueryObject(KDEntity.kdName, $scope.entidade);

		$scope.requisicao.post(KDLink.kdAprovar, coQueryObject, function(data) {
			$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));
			$scope.togglePopup('#manutenirCadastro');
		});
	}
	
	$scope.lPainel.adicionarAcao('aprovar', $scope.lForm, KDLink.kdAprovar);
	
	/*
	$scope.$watch('entidade.fluxoMercadoriaEntradaId', function(novo) {
	    console.log('mudou:', novo);
	    //$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));
	    //$scope.testar = () => console.log(JSON.stringify(KDFilterParamsGrupoMercadoria));
	});*/
}]);