configureApp('/CoplaSuporte', '/tosp/tosp/plugin/programacaonavio/generic/suporte/copla/view/ManutenirCoplaSuporte.jsp', 'CoplaSuporteController', '');
tospApp.controller('CoplaSuporteController', [ '$scope', '$http', '$controller', 'initView', function($scope, $http, $controller, initView) {

	$.extend(this, $controller('JanelaController', {
		$scope : $scope,
		initView : initView,
		$http : $http
	}));
	
	$scope.acao = null;
	$scope.documental = null;
	$scope.grupomerc = null;
	$scope.togglePopup = function(frameId){ $(frameId).modal('toggle');}
	

	const cleanAllPopups = () => {
		$('[id^="popup"]').each(function () { //^=comeca com 
		  $(this).find('input, select, textarea').val('');
		  $(this).find('input[type="checkbox"], input[type="radio"]').prop('checked', false);
		  $(this).find('input[type="file"]').val('');
		});
	}
	
	$scope.preparePopup = (popupName, acao) =>{
		$scope.acao = acao;
		cleanAllPopups();
		$scope.documental = {};
		$scope.grupomerc  = {};
		$scope.togglePopup('#' + popupName);
	}
	
	$scope.buscarDocumental = function() {
		const id = $scope.documental?.id;

		if (!id) {
			mostrarMensagem("O campo ID Documental é obrigatório", 'kdError');
			return;
		}

		const coQueryDynamic = getCoQueryObjectDynamic($scope.documental, KDView.kdNameDocumental);

		$scope.requisicao.post(KDLink.kdBuscarDocumental, coQueryDynamic, function(data) {
			const entities = getEntities(data, KDEntity.kdNameDocumental);

			if (entities.length === 0) {
				mostrarMensagem(`Nenhum documental foi encontrado com o ID ${id}`, 'kdError');
				return;
			}

			$scope.documental = entities[0];
			$scope.documental.documentoNew = $scope.documental.documento;
		});
	}
	
	$scope.excluirDocumental = function(){
		if (!$scope.documental.observacao || $scope.documental.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 caracteres", 'kdError');
			return false;
		}
		var coQueryObject = getCoQueryObject(KDEntity.kdNameCopla, {documentalId: $scope.documental.id, ...$scope.documental});
		$scope.requisicao.post(KDLink.kdExcluirDocumental, coQueryObject, function(data){
			$scope.gridOptions.incluir(getEntities(data, KDEntity.kdName));
			$scope.togglePopup('#popupDocumental');
		});
	}
	
	$scope.alterarDocumental = function(){
		const objeto = $scope.documental;
		if (!objeto.documentoNew) {
			mostrarMensagem("O campo Número Documento é obrigatório", 'kdError');
			return false;
		}
		if (!objeto.observacao || objeto.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 caracteres!", 'kdError');
			return false;
		}
		
		const oldObject = {documentalId: objeto.id, documento: objeto.documento};
		const newObject = {
			documentalId: objeto.id, 
			documento: objeto.documentoNew,
			observacao: objeto.observacao
		};
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameCopla, [oldObject, newObject]);
		$scope.requisicao.post(KDLink.kdAlterarDocumental, coQueryObject, function(data){
			$scope.gridOptions.incluir(getEntities(data, KDEntity.kdName));
			$scope.togglePopup('#popupDocumental');
		});
	}
	
	$scope.okDocumental = function(){
		if($scope.acao=='excluir'){
			$scope.excluirDocumental();
		}
		if($scope.acao=='alterar'){
			$scope.alterarDocumental();
		}
	}
	
	/*FUNCIONALIDADES GRUPOMERCADORIA*/
	
	$scope.setClearPortoOrigem = function(directive) {$scope.clearportoIdoriNew = directive;}
	$scope.setTextPortoOrigem = function(directive) {$scope.setportoIdoriNew = directive;}
	$scope.setClearPortoAnterior = function(directive) {$scope.clearportoIdNew = directive;}
	$scope.setTextPortoAnterior = function(directive) {$scope.setportoIdNew = directive;}
	$scope.setClearPortoProximo = function(directive) {$scope.clearportoIddfiNew = directive;}
	$scope.setTextPortoProximo = function(directive) {$scope.setportoIddfiNew = directive;}
	
	$scope.autocompletePorto = $.fn.autocomplete({
		aDynEntityName : KDView.kdNamePorto,
		aDynEntityParams : KDFilterParamsPorto,
		aEntityDTOName : KDEntity.kdNamePorto,
		aAction : KDLink.kdBuscarPorto,
		aTitle: "nomesigla",
		aSearchfield: "sigla"
	});
	
	$scope.setClearGrupoMercadoriaCad = function(directiveFn) {$scope.cleargrupoMercadoriaId = directiveFn;};
	$scope.setTextGrupoMercadoriaCad  = function(directiveFn) {$scope.setgrupoMercadoriaId = directiveFn;};
	
	const tratarGrupoMerc = (dto) => {
		$scope.grupomerc = {};
		$('#edxPortoOri_value').val(dto?.viewportoIdori);
		$('#edxPortoAnt_value').val(dto?.viewportoId);
		$('#edxPortoDfi_value').val(dto?.viewportoIddfi);
		if(!dto) return;
		$scope.grupomerc = {grupoMercadoriaId : dto.id, ...dto};
		$scope.grupomerc.portoIdoriNew = dto.portoIdori;
		$scope.grupomerc.portoIdNew    = dto.portoId;
		$scope.grupomerc.portoIddfiNew = dto.portoIddfi;
		$scope.grupomerc.chaveNew = dto.chave;
	}
	
	$scope.autocompleteGrupoMercadoria = new $.fn.autocomplete({
		aDynEntityName   : KDView.kdNameGrupoMercadoria,
		aDynEntityParams : KDFilterParamsGrupoMercadoria,
		aEntityDTOName   : KDEntity.kdNameGrupoMercadoria,
		aAction 		 : KDLink.kdBuscarGM,
		aTitle           : "nroGrupo",
		aDescription     : "id",
		aSearchfield     : "nroGrupo",
		aOnChange		 : tratarGrupoMerc
	});
	
	$scope.alterarGM = function() {
		const objeto = $scope.grupomerc;
		if (!objeto.grupoMercadoriaId || !objeto.portoIdoriNew || !objeto.portoIdNew || !objeto.portoIddfiNew) {
			mostrarMensagem("Os campos com * são obrigatórios", 'kdError');
			return false;
		}
		if (!objeto.observacao || objeto.observacao.trim().length < 10){
			mostrarMensagem("A observacao deve ter pelo menos 10 caracteres!", 'kdError');
			return false;
		}
		
		const oldObject = {grupoMercadoriaId: objeto.id, chave: objeto.chave, portoIdori: objeto.portoIdori, portoId: objeto.portoId,  portoIddfi: objeto.portoIddfi };
		const newObject = {
			grupoMercadoriaId: objeto.id, 
			chave: objeto.chaveNew, 
			portoIdori: objeto.portoIdoriNew, 
			portoId: objeto.portoIdNew,  
			portoIddfi: objeto.portoIddfiNew,
			observacao: objeto.observacao
		};
		
		var coQueryObject = getCoQueryObject(KDEntity.kdNameCopla, [oldObject, newObject]);
		$scope.requisicao.post(KDLink.kdAlterarGM, coQueryObject, function(data){
			$scope.gridOptions.incluir(getEntities(data, KDEntity.kdName));
			$scope.togglePopup('#popupAlterarGM');
		});
	}
	
}]);
