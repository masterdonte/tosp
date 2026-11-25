<%@page import="tosp.foundation.aut.generic.perfil.model.PerfilDTO"%>
<%@page import="tosp.foundation.aut.generic.perfil.model.Perfil"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteUsuarioDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteUsuario"%>
<%@page import="tosp.plugin.comun.generic.piclub.model.PIClub"%>
<%@page import="tosp.plugin.comun.generic.piclub.model.PIClubDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var PreCondicaoJanela = true;
	
	var KDLink = {
		"kdFiltrar"   		: "<c:url value='/ConfiguracaoEmap/consultaClienteUsuario' />",
		"kdTrocarMaster"    : "<c:url value='/ConfiguracaoEmap/trocarMasterCliente' />",
		"kdFiltrarPerfil"   : "<c:url value='/ConfiguracaoEmap/consultaPerfilUsuario' />",
		"kdBuscarCliente"   : "<c:url value='/ManutenirCliente/filtrar' />",
	};
		
	var KDEntity = {
		"kdName" 				: "<%=ClienteUsuarioDTO.class.getName()%>",		
		"kdSimpleName" 			: "<%=ClienteUsuarioDTO.class.getSimpleName()%>",
		"kdNameCliente" 	    : "<%=ClienteDTO.class.getSimpleName()%>",
		"kdNamePerfil" 	    	: "<%=PerfilDTO.class.getName()%>"
	};
	
	var KDView = {
			"kdName"				: "<%= ClienteUsuario.class.getSimpleName() %>",
			"kdFilter" 				: "<%= ClienteUsuario.class.getSimpleName() %>",
			"kdFilterCliente"		: "<%= Cliente.class.getSimpleName() %>",
			"kdFilterPerfil"		: "<%= Perfil.class.getSimpleName() %>"
	};
	
	var KDMessage = {
		"kdSelecioneRegistro"     : "<co:localization key='msgSelecioneRegistro' />",
		"kdSelecioneUsuario" 	  : "<co:localization key='erroSelecioneUsuario' />"
		
	};	
	
	var KDFilterParams = {
		"clienteid": "",
	};
	
	var KDFilterParamsPerfil = {
		"login": "",
	};
		
	
	var KDFilterParamsCliente    = {"nome" : ""};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelId' />",   field : "coUserId"},
		{name : "<co:localization key='labelNome' />", field : "name"},
		{name : "<co:localization key='labelCpf' />",  field : "userdoc"},
		{name : "<co:localization key='labelEmail' />", field : "email"},
		{name : "<co:localization key='labelMaster' />", field : "viewmasterId"},
		{name : "<co:localization key='labelVetado' />", field : "vetado"},
	];	
	
	var KDColumnsDefsPerfil = [
		{name : "<co:localization key='labelId'   />", field : "id"},
		{name : "<co:localization key='labelNome' />", field : "nome"}, 		
	];
		
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4>Consulta Empresa Usuario</h4>
				<button type="button" class="apl-ad-fav pull-right"
					data-toggle="tooltip" data-placement="bottom"
					title="Adicionar favorito">

					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>

			<!------------------------------------------------------------------------------------------------------------------------------------------------->
			<form role="form">
				<div>				
					<fieldset class="apl-fldset-flt" style="z-index: 1;">
						<legend><co:localization key='titleFiltro' /></legend>
						<table class="apl-tbl-ap">							
							<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-9">
										<label>Empresa:</label>
										<!-- <input style="width: 366px;" maxlength="140" ng-model="filternome" type="text" class="form-control" />-->
										<angucomplete id="edxClienteFilter"
											placeholder="Buscar Empresa"
											selectedattribute="filterclienteid"
											autocomplete="autocompleteCliente"
											clearfn="setClearClienteFunc(theClearFunc)"
											setfn="setTextClienteFunc(theSetFunc)" />
									</div>
								</td>								
							</tr>							
						</table>
						<table class="apl-btflt-ap">
							<tr>								
								<td>
									<button type="button" id="ncm_limpar"
										class="btn btn-warning pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonLimpar' />"
										ng-click="limparTodasAsGrids();">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" id="ncm_pesquisar"
										class="btn btn-success pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" ng-click="lFiltro.filtrar()">
										<i class="fa fa-search"></i>
									</button>
								</td>
								<td>
									<button type="button" id="ncm_ajuda"
										class="btn btn-primary pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonAjuda' />">
										<i class="fa fa-question-circle"></i>
									</button>
								</td>
							</tr>
						</table>
					</fieldset>
				</div>
			</form>
			<div>
				<!------------------------------------------------------------------------------------------------------------------------------------------>
				<!-- GridView da Consulta de Sessao-->
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend>Consulta Empresa Usuario</legend>					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="Trocar Master"
							 ng-click="trocarMaster();">
							<i class="fa fa-exchange fa-lg"></i>
						</button>
					</div>
				
					<div id="grid1" data-ui-grid="gridOptions" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					    <button data-ng-disabled="lFiltro.page() == 0" data-ng-click="lFiltro.filtrar(false)" type="button" class="btn btn-primary btn-xs">
					        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
					    </button>
					    <label>{{lFiltro.page() + 1}}</label>
					    <button data-ng-disabled="gridOptions.data.length < 20" data-ng-click="lFiltro.filtrar(true)" type="button" class="btn btn-primary btn-xs">
					        <co:localization key="labelProximo"/> 
					        <span aria-hidden="true">&rarr;</span>
					    </button>
					    <div class="apl-tf-grd pull-right">
					        <co:localization key="labelNroRegistros"/>: <span>{{gridOptions.data.length}}</span>
					    </div>
					</footer>
				</fieldset>		
				
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend>Perfil</legend>					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"	data-placement="bottom" title="Carregar Perfis"
							 data-ng-click="lPainelPerfil.ativar('carregar')">
							<i class="fa fa-spinner fa-lg"></i>
						</button>
					</div>
				
					<div id="gridOptionsPerfil" data-ui-grid="gridOptionsPerfil" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					    <button data-ng-disabled="lFiltroPerfil.page() == 0" data-ng-click="filtrarPerfil(false)" type="button" class="btn btn-primary btn-xs">
					        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
					    </button>
					    <label>{{lFiltroPerfil.page() + 1}}</label>
					    <button data-ng-disabled="gridOptionsPerfil.data.length < 20" data-ng-click="filtrarPerfil(true)" type="button" class="btn btn-primary btn-xs">
					        <co:localization key="labelProximo"/> 
					        <span aria-hidden="true">&rarr;</span>
					    </button>
					    <div class="apl-tf-grd pull-right">
					        <co:localization key="labelNroRegistros"/>: <span>{{gridOptionsPerfil.data.length}}</span>
					    </div>
					</footer>
				</fieldset>			
			</div>
		</div>
	</div>				
</div>
