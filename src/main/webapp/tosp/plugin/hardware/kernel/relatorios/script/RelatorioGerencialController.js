configureApp('/RelatorioGerencial', '/tosp/tosp/plugin/hardware/kernel/relatorios/view/RelatorioGerencial.jsp', 'RelatorioGerencialController', '');

tospApp.controller('RelatorioGerencialController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$scope.entidade = {};
	
	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.setClearClienteFunc = function(directiveFn){$scope.clearfilterclienteId = directiveFn;};
	$scope.setTextClienteFunc  = function(directiveFn){$scope.sefiltertclienteId   = directiveFn;};	
	$scope.setClearFluxoGrupoFunc = function(directiveFn) {$scope.clearfilterfluxoGrupoId = directiveFn;};	
	$scope.setTextFluxoGrupoFunc = function(setTextDirectiveFn) {$scope.setfilterfluxoGrupoId = setTextDirectiveFn;};		
	$scope.setClearGrupoNCMFunc = function(directiveFn){$scope.clearfiltergrupoNcmId = directiveFn;};
	$scope.setTextGrupoNCMFunc  = function(directiveFn){$scope.setfiltergrupoNcmId   = directiveFn;};	

	$scope.setClearSaidaInicioFunc = function(directiveFn){$scope.clearfiltersaidaInicio = directiveFn;};
	$scope.setTextSaidaInicioFunc  = function(directiveFn){$scope.setfiltersaidaInicio   = directiveFn;};	
	
	$scope.setClearSaidaFimFunc = function(directiveFn){$scope.clearfiltersaidaFim = directiveFn;};
	$scope.setTextSaidaFimFunc  = function(directiveFn){$scope.setfiltersaidaFim   = directiveFn;};	
	
	$scope.acCliente = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterCliente,
		aDynEntityParams : KDFilterParamsCliente,
		aEntityDTOName   : KDEntity.kdSimpleNameCliente,
		aAction 		 : KDLink.kdBuscarCliente,
		aTitle           : "nome",
		aDescription     : "idOO",
		aSearchfield     : "nome",
		aOnChange : function(dto) {
			
				if (dto==null ||(dto.id == undefined || dto.id == null)) {
					$scope.filterclienteId = 0;	
				}else{
					$scope.filterclienteId = dto.id;
				}	
			
		}
	});
	$scope.acFluxo = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterFluxoGrupo,
		aDynEntityParams : KDFilterParamsFluxoGrupo,
		aEntityDTOName   : KDEntity.kdSimpleNameFluxoGrupo,
		aAction 		 : KDLink.kdBuscarFluxoGrupo,
		aTitle			 : "nome",
		aDescription	 : "codigo",
		aSearchfield	 : "nome",
		aOnChange : function(dto) {
			if (dto==null ||(dto.id == undefined || dto.id == null)) {
				$scope.filterfluxoGrupoId = 0;	
			}else{
				$scope.filterfluxoGrupoId = dto.id;
			}
			
			
		}
	});		
	$scope.acGrupoNCM = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdFilterGrupoNCM,
		aDynEntityParams : KDFilterParamsGrupoNCM,
		aEntityDTOName   : KDEntity.kdSimpleNameGrupoNCM,
		aAction          : KDLink.kdBuscarGrupoNCM,
		aTitle           : "descricao",
		aDescription     : "codigo",		
		aSearchfield     : "descricaoGrupoNCM",
		aOnChange : function(dto) {
			if (dto==null ||(dto.id == undefined || dto.id == null)) {
				$scope.filtergrupoNcmId = 0;	
			}else{
				$scope.filtergrupoNcmId = dto.id;
			}
					
		}			
	});
	
}]);