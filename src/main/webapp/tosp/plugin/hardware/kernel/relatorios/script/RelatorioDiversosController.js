configureApp('/RelatorioDiversos', '/tosp/tosp/plugin/hardware/kernel/relatorios/view/RelatorioDiversos.jsp', 'RelatorioDiversosController', '');
tospApp.controller('RelatorioDiversosController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {$scope : $scope, initView : initView, $http : $http	}));
	
	$scope.isAdmin = null;
	
	$scope.carregaPerfil = function(){
		$scope.requisicao.get(KDLink.kdBuscarPerfisUsuarioLogado, function(data){
			var entities = getEntities(data, KDEntity.kdNameUsuarioEmap);
			if(entities.length > 0){							
				var usuario = entities[0];
				var perfisUsuario = usuario.perfisUsuario.split(",");
				perfisUsuario.forEach(function(d,i){
					if(d.trim() == 'ADMINISTRADOR' || d.trim() == 'CURADOR_PESAGEM_DIVERSOS' ){						
						$scope.isAdmin = true;						
					}
				});					
			}				
		});
	}
	
	$scope.setClearTransporteFunc = function(directiveFn){$scope.clearveiculoId = directiveFn;};
	$scope.setTextTransporteFunc = function(directiveFn) {$scope.setveiculoId = directiveFn;};
	$scope.setClearProdutoFunc = function(directiveFn){$scope.clearprodutoId = directiveFn;};
	$scope.setTextProdutoFunc  = function(directiveFn){$scope.setprodutoId   = directiveFn;};
	$scope.setClearClienteFunc = function(directiveFn){$scope.clearclienteId = directiveFn;};
	$scope.setTextClienteFunc  = function(directiveFn){$scope.setclienteId   = directiveFn;};
	$scope.setClearPagadorFunc = function(directiveFn){$scope.clearpagadorId = directiveFn;};
	$scope.setTextPagadorFunc  = function(directiveFn){$scope.setpagadorId   = directiveFn;};
	
	$scope.balancas = [
		 {key: "BX", value: "TODAS"},
  	     {key: "B1", value: "B1"},
  	     {key: "B2", value: "B2"},
  	     {key: "B3", value: "B3"},
		 {key: "B4", value: "B4"},
  	];

	$scope.estados = [
		 {key: "0", value: "INCOMPLETA"},
  	     {key: "1", value: "COMPLETA"},
  	     {key: "2", value: "CANCELADO"},
  	];
	
	$scope.autocompleteTransporte = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterTransporte,
		aDynEntityParams : KDFilterParamsTransporte,
		aEntityDTOName   : KDEntity.kdNameTransporte,
		aAction 		 : KDLink.kdBuscarTransporte,
		aTitle           : "identificador",
		aDescription     : "id",
		aSearchfield     : "identificador",
		aOnChange		 : function(dto) {
			if(dto){				
				KDFilterParams.veiculoId = dto.id;
				KDFilterParams.veiculo = dto.identificador;
				if($scope.diversos)
					$scope.diversos.placa = dto.identificador;
			}else{
				KDFilterParams.veiculoId = KDFilterParams.veiculo = "";
			}			
		}
	});
	
	$scope.autocompleteProduto = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterProduto,
		aDynEntityParams : KDFilterParamsProduto,
		aEntityDTOName   : KDEntity.kdNameProduto,
		aAction 		 : KDLink.kdBuscarProduto,
		aTitle           : "descricao",
		aDescription     : "id",
		aSearchfield     : "descricao",
		aOnChange		 : function(dto) {
			if(dto){				
				KDFilterParams.produtoId = dto.id;
				KDFilterParams.produto   = dto.descricao;
			}else{
				KDFilterParams.produtoId = KDFilterParams.produto = "";
			}	
		}
	});
		
	$scope.autocompleteCliente = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome",
		aOnChange		 : function(dto) {
			if(dto){				
				KDFilterParams.clienteId = dto.id;
				KDFilterParams.cliente   = dto.nome;
			}else{
				KDFilterParams.clienteId = KDFilterParams.cliente = "";
			}	
		}
	});
	
	$scope.autocompletePagador = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome",
		aOnChange		 : function(dto) {
			if(dto){				
				KDFilterParams.pagadorId = dto.id;
				KDFilterParams.pagador   = dto.nome;
			}else{
				KDFilterParams.pagadorId = KDFilterParams.pagador = "";
			}	
		}
	});
	
	$scope.carregarEixos = function(){
		var coQueryObjectDyn = getCoQueryObjectDynamic({}, KDView.kdFilterEixoTolerancia);		
		$scope.requisicao.post(KDLink.kdBuscarEixoTolerancia, coQueryObjectDyn, function(data){
			var entidades = getEntities(data, KDEntity.kdNameEixoTolerancia);						
			entidades.forEach(function(item,i){							
				item.descricao = pad(item.conjunto, 2) + " EIXOS - PESO MAX => " + parseInt(item.viewpesoMaximo); //O parse int eh para tirar o .0 (200.0 Ex)				
			});				
			$scope.eixosTolerancia = _.sortBy(entidades.filter( (x) => x.classeCarga == 2), 'conjunto');
		});
	}
	
	function pad(n, width, z) {
		  z = z || '0';
		  n = n + '';
		  return n.length >= width ? n : new Array(width - n.length + 1).join(z) + n;
	}
	
	$scope.calcPesoLiquido = function(){
		$scope.diversos.pesoLiquido = "";
		if($scope.diversos.pesoTara && $scope.diversos.pesoBruto)
			$scope.diversos.pesoLiquido = Math.abs($scope.diversos.pesoTara - $scope.diversos.pesoBruto);
	}
	
	$scope.togglePopup = function(frameId){
		$(frameId).modal('toggle');
	}
	
	$scope.imprimirBilhete = function(){	
		var bilhete = $scope.gridOptions.getSelectedElement();
		if (!bilhete) {
			mostrarMensagem(KDMessage.kdSelectRegister, 'kdWarning');
			return false;
		}
		var parametros = { fileName: "BILHETE DIVERSOS", bilheteId: bilhete.id }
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
	
	$scope.salvarPesagemDiversos = function(){
		var link = ($scope.diversos.id)? KDLink.kdAlterarPesagemDiversos : KDLink.kdIncluirPesagemDiversos;
		var coQueryObject = getCoQueryObject(KDEntity.kdName, $scope.diversos);
		$scope.requisicao.post(link, coQueryObject, function(data){
			var avulso = getEntities(data, KDEntity.kdName)[0];		
			if(avulso.pesoBruto){
				mostrarMensagem("Pesagem gravada com sucesso", "kdInformation");
				$scope.gridOptions.alterar(getEntities(data, KDEntity.kdName));	
			}else{
				$scope.gridOptions.incluir(getEntities(data, KDEntity.kdName));	
				mostrarMensagem("Tara gravada com sucesso", "kdInformation");
			}										
			$scope.togglePopup('#ticketDiversos');
			$scope.diversos = null;
			Object.keys(KDFilterParams).forEach(key => { KDFilterParams[key] = ""; });	
			$("#edxVeiculoDiversos_value").val("");
			$("#edxClienteDiversos_value").val("");
			$("#edxPagadorDiversos_value").val("");
			$("#edxProdutoDiversos_value").val("");
    	});	
	}
	
	$scope.prepareCancelar = function(){		
		var pesagem = $scope.gridOptions.getSelectedElement();
		if (!pesagem) {
			mostrarMensagem(KDMessage.kdSelectRegister, 'kdInformation');
			return false;
		}
		$scope.lConfirmBox.open(KDMessage.kdConfirmacao, "Tem certeza que quer cancelar esta pesagem?", function() {		
			var coQueryObject = getCoQueryObject(KDEntity.kdName, pesagem);		
			$scope.requisicao.post(KDLink.kdCancelar, coQueryObject, function(data) {
				if(existMessageWithType(data, "kdError")) {
					mostrarMensagem(data, "kdError");
				} else {
					$scope.lFiltro.filtrar();
				}
			});		
		 });
	}
	
	$scope.prepareResetar = function(){		
		var pesagem = $scope.gridOptions.getSelectedElement();
		if (!pesagem) {
			mostrarMensagem(KDMessage.kdSelectRegister, 'kdInformation');
			return false;
		}
		
		$scope.lConfirmBox.open(KDMessage.kdConfirmacao, "Tem certeza que quer resetar esta pesagem?", function() {		
			var coQueryObject = getCoQueryObject(KDEntity.kdName, pesagem);		
			$scope.requisicao.post(KDLink.kdResetar, coQueryObject, function(data) {
				if(existMessageWithType(data, "kdError")) {
					mostrarMensagem(data, "kdError");
				} else {
					$scope.lFiltro.filtrar();
				}
			});		
		 });
	}
	
	$scope.prepareIncluir = function(){
		$scope.diversos = {taraManual: 0 }; // Vai zero aqui porque ta indo pela tela de manutenir, e nao pela tela de pesagem; So CCO ou admin tem acesso 
		$scope.togglePopup('#ticketDiversos');
	}
	
	$scope.prepareEditar = function(){
		var pesagem = $scope.gridOptions.getSelectedElement();		
		if(!pesagem) {
			mostrarMensagem(KDMessage.kdSelectRegister, "kdWarning");	
			return false;
		}
		$("#edxVeiculoDiversos_value").val(pesagem.viewveiculoId);
		$("#edxClienteDiversos_value").val(pesagem.viewclienteId);
		$("#edxPagadorDiversos_value").val(pesagem.viewpagadorId);
		$("#edxProdutoDiversos_value").val(pesagem.viewprodutoId);
		$scope.diversos = JSON.parse(JSON.stringify(pesagem));
		$scope.togglePopup('#ticketDiversos');
	}
	
	$scope.prepareFilter = function(){
		KDFilterParams.cancelado = KDFilterParams.ativo = null;
		if($scope.filterestado){
			if($scope.filterestado == 0)
				KDFilterParams.ativo = true;
			if($scope.filterestado == 1)
				KDFilterParams.ativo = false;
			if($scope.filterestado == 2)		
				KDFilterParams.cancelado = true;
		}
		$scope.lFiltro.filtrar();
	}
	
	$scope.carregarEixos();	
	$scope.carregaPerfil();
	
	//$scope.filterpesagemIni = "01/10/2019 00:00";
	//$scope.filterpesagemFim = "01/12/2019 08:00";	
}]);