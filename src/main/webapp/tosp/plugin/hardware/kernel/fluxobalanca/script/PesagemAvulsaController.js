tospApp.controller('PesagemAvulsaController', ['$scope','$interval','$http','$controller','initView',
function($scope, $interval, $http, $controller, initView) {
	
	$scope.avulso = {};
	$scope.ticketAvulso = {};
	
	$scope.setClearTransporteFunc = function(directiveFn){$scope.clearveiculoAvulsoId = directiveFn;};
	$scope.setTextTransporteFunc = function(directiveFn) {$scope.setveiculoAvulsoId = directiveFn;};
	$scope.setClearProdutoFunc = function(directiveFn){$scope.clearprodutoId = directiveFn;};
	$scope.setTextProdutoFunc  = function(directiveFn){$scope.setprodutoId   = directiveFn;};
	$scope.setClearClienteFunc = function(directiveFn){$scope.clearclienteId = directiveFn;};
	$scope.setTextClienteFunc  = function(directiveFn){$scope.setclienteId   = directiveFn;};
	$scope.setClearPagadorFunc = function(directiveFn){$scope.clearpagadorId = directiveFn;};
	$scope.setTextPagadorFunc  = function(directiveFn){$scope.setpagadorId   = directiveFn;};
	
	$scope.autocompleteTransporte = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterTransporte,
		aDynEntityParams : KDFilterParamsTransporte,
		aEntityDTOName   : KDEntity.kdSimpleNameTransporte,
		aAction 		 : KDLink.kdBuscarTransporte,
		aTitle           : "identificador",
		aDescription     : "id",
		aSearchfield     : "identificador",
		aOnChange		 : function(dto) {limparDadosAvulso(dto);}
	});
	$scope.autocompleteProduto = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterProduto,
		aDynEntityParams : KDFilterParamsProduto,
		aEntityDTOName   : KDEntity.kdSimpleNameProduto,
		aAction 		 : KDLink.kdBuscarProduto,
		aTitle           : "descricao",
		aDescription     : "id",
		aSearchfield     : "descricao"
	});	
	$scope.autocompleteCliente = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdSimpleNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome"
	});
	
	function limparDadosAvulso(veiculo){		
		$scope.avulso = new Object();
		if(veiculo && veiculo.id != null){
			$scope.avulso.veiculoId = veiculo.id;
			$scope.avulso.placa     = veiculo.identificador;
			//KDFilterParamsVisitanteMovimento.placa = veiculo.identificador;			
		}
		$scope.avulso.taraManual = 0;
		$scope.pesoBalanca = null;
		$("#edxVeiculoAvulso_value").val('');
		$("#edxClienteAvulso_value").val('');
		$("#edxProdutoAvulso_value").val('');
	}
	
	$scope.prepararAvulso = function(){		
		limparDadosAvulso(null);		
		$scope.togglePopup('#ticketAvulso');
	}
	
	$scope.capturarDadosAvulso = function(){		
		var promise = new Promise(function(resolve, reject) {		 
			var coQueryObjectDyn = getCoQueryObjectDynamic(KDFilterParams, KDView.kdFilter);
			$scope.requisicao.post(KDLink.kdBuscarUltimaPesagem, coQueryObjectDyn, function(data){					
				var entities = getEntities(data, KDEntity.kdName);			
				if(entities.length > 0){					
					resolve(entities[0].peso);
				}else{	
					reject(Error("Falha ao tentar recuperar a ultima pesagem do dispositivo"));
				}			
			});		  
		});		
		promise.then(function(valor){
			$scope.processarDadosAvulso(valor);
		}, function(message){
			mostrarMensagem(message, "kdError");
		});
	}
	
	$scope.processarDadosAvulso = function(valor){		
		if(!$scope.avulso.veiculoId){
			mostrarMensagem("Nenhum veiculo foi selecionado", "kdError");
			return false;
		}
		
		$scope.pesoBalanca = valor;
		
		$scope.carregarDadosPesagem(function(data){
 		   popularDadosAvulso(data);		
 		}, $scope.avulso.veiculoId);
			    		
	}
	
	$scope.carregarDadosPesagem = function(callBack, veiculoId){
		KDFilterParamsPesagemDiversos.veiculoId = veiculoId;
		var coQueryObjectDyn = getCoQueryObjectDynamic(KDFilterParamsPesagemDiversos, KDView.kdFilterPesagemDiversos);
		$scope.requisicao.post(KDLink.kdBuscarPesagemDiversos, coQueryObjectDyn, function(data){
			var entities = getEntities(data, KDEntity.kdNamePesagemDiversos);			
			if(entities.length > 0){
				return callBack(entities[0]);					
			}else{		
				return callBack(null);					
			}
		});
	}
	
	function popularDadosAvulso(registro){		
		var d = new Date();
		if(registro == null){			
			$scope.avulso.pesoTara = $scope.pesoBalanca;			
			$scope.avulso.dataTara = d.toLocaleDateString() + " " + d.toLocaleTimeString();			
		}else{
			$scope.avulso = registro;			
			$scope.avulso.dataPeso     = d.toLocaleDateString() + " " + d.toLocaleTimeString();
			$scope.avulso.pesoBruto    = $scope.pesoBalanca;
			$scope.avulso.pesoLiquido  = Math.abs($scope.pesoBalanca - registro.pesoTara);
			$scope.avulso.balanca 	   = KDFilterParams.balanca;
			$("#edxClienteAvulso_value").val('');
			$("#edxProdutoAvulso_value").val('');
		}		
	}
	
	$scope.salvarPesagemAvulsa = function(){
		var link = ($scope.avulso.id)? KDLink.kdAlterarPesagemDiversos : KDLink.kdIncluirPesagemDiversos;
		var coQueryObject = getCoQueryObject(KDEntity.kdNamePesagemDiversos, $scope.avulso);
		$scope.requisicao.post(link, coQueryObject, function(data){
			popularTicketAvulso(data);
			if($scope.ticketAvulso.pesoBruto){
				$scope.imprimirTicket('ticketAvulso');
			}else{
				mostrarMensagem("Tara do veiculo gravada com sucesso", "kdInformation");
				$scope.togglePopup('#ticketAvulso');
			}												
    	});	
	}
	
	function popularTicketAvulso(data){
		var avulso = getEntities(data, KDEntity.kdNamePesagemDiversos)[0];
		$scope.ticketAvulso.ticket      = avulso.id;
		$scope.ticketAvulso.balanca     = KDFilterParams.codigoBal;
		$scope.ticketAvulso.placa       = avulso.viewveiculoId;
		$scope.ticketAvulso.pesoTara    = avulso.pesoTara;
		$scope.ticketAvulso.dataTara    = avulso.dataTara;
		$scope.ticketAvulso.pesoBruto   = avulso.pesoBruto;
		$scope.ticketAvulso.dataPeso    = avulso.dataPeso;
		$scope.ticketAvulso.pesoLiquido = avulso.pesoLiquido;
		$scope.ticketAvulso.operador    = avulso.viewoperador;
		$scope.ticketAvulso.cliente     = avulso.viewclienteId;
		$scope.ticketAvulso.produto     = avulso.viewprodutoId;
		$scope.ticketAvulso.nroEixos    = avulso.vieweixosId;
		$scope.ticketAvulso.observacao  = avulso.observacao;	
	}
	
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
	
	$scope.carregarEixos();	
}]);
