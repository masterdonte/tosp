<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaDTO"%>
<%@page import="tosp.foundation.aut.generic.usuario.model.Usuario"%>
<%@page import="tosp.foundation.aut.generic.usuario.model.UsuarioDTO"%>
<%@page import="tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoriaDTO"%>
<%@page import="tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoES"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacao"%>
<%@page import="tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacaoDTO"%>
<%@page import="tosp.plugin.hardware.kernel.ajustemov.model.FluxoMercadoriaAjusteMovDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimentoDTO"%>

<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags" %>

<script type="text/javascript">

	var KDMessage = {
		"kdMsgValorEstornoInvalido" : "<co:localization key='messageValorEstornoInvalido' />",	
		"kdMsgUsuarioNaoDefinido"   : "<co:localization key='erroUsuarioNaoDefinido' />",
		"kdMsgSenhaNaoDefinido"     : "<co:localization key='erroSenhaNaoDefinido' />",
		"kdProcessadoComSucesso"    : "<co:localization key='processadoComSucesso' />",
	};		
	
 	var KDLink = {
 			"kdFiltrar" 		  		: "<c:url value='/AjusteMovimentacao/filtrar' />",
			"kdIncluir" 		  		: "<c:url value='/AjusteMovimentacao/incluir' />",		
			"kdAlterar" 		  		: "<c:url value='/AjusteMovimentacao/alterar' />",
			"kdExcluir" 		  		: "<c:url value='/AjusteMovimentacao/excluir' />",
			"kdAprovar" 		  		: "<c:url value='/AjusteMovimentacao/aprovar' />",			
			"kdTipoEstorno"				: "<c:url value='/AjusteMovimentacao/tipoEstorno' />",
			"kdEstadoAjusteMovimentacao": "<c:url value='/AjusteMovimentacao/estadosAjusteMovimentacao' />",
			"kdBuscarMotivos" 	   		: "<c:url value='/AjusteMovimentacao/motivos' />",
			"kdBuscarViagem" 	   		: "<c:url value='/NavioMovimento/buscar' />",
			"kdBuscarFluxos" 	   		: "<c:url value='/AjusteMovimentacao/filtrarFluxoMercadoria' />",
			"kdBuscarUsuarioLogado"  	: "<c:url value='/ConfiguracaoEmap/perfisUsuarioLogado' />",
			"kdBuscarGrupoMercadoria"	: "<c:url value='/Mercadoria/buscarGrupoMercadoria' />",
	};
 	
 	var KDEntity = {
			"kdName" 				    : "<%=AjusteMovimentacaoDTO.class.getName()%>",		
			"kdSimpleName" 			    : "<%=AjusteMovimentacaoDTO.class.getSimpleName()%>",
			"kdSimpleNameViagem" 	    : "<%=NavioMovimentoDTO.class.getSimpleName()%>",			
			"kdNameFluxoMercadoria"	    : "<%=FluxoMercadoriaDTO.class.getName()%>",
			"kdNameGrupoMercadoria"	    : "<%= GrupoMercadoriaDTO.class.getName()%>",
			"kdNameFluxoMercadoriaAjusteMov"	    : "<%=FluxoMercadoriaAjusteMovDTO.class.getName()%>",
	};
	
 	var KDView = {
			"kdName"		 		  : "<%= AjusteMovimentacao.class.getSimpleName() %>", 
			"kdFilter" 		 		  : "<%= AjusteMovimentacao.class.getSimpleName() %>",			
			"kdFilterViagem" 		  : "<%= NavioMovimento.class.getSimpleName()     %>",				
			"kdFilterFluxoMercadoria" : "<%= FluxoMercadoria.class.getSimpleName() %>",
			"kdFilterGrupoMercadoria" : "<%= GrupoMercadoria.class.getSimpleName()  %>",
 	};					

 	var KDFilterParams        		= {"navioMovimentoId":"", "grupoMercadoriaId":"", "estado":""};
 	var KDFilterParamsViagem  		= {"nome" : ""};
 	var KDFilterParamsFluxo   		= {"transporteMovimentoId" : "", "modal" : "<%= KDModal.kdMecanoviario.ordinal() %>"};
 	var KDFilterParamsGrupoMercadoria = { nroGrupo : "", transporteMovimentoId : ""};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelViagem'		    />", field : "viewnavioMovimentoId"},
		{name : "<co:localization key='labelGrupoMercadoria' />", field : "viewgrupoMercadoria"},
		{name : "<co:localization key='labelTipo'           />", field : "viewtipoEstorno"},		
		{name : "<co:localization key='labelValorAnterior'  />", field : "qtdEntradaAnterior",  cellFilter: 'number'},
		{name : "<co:localization key='labelQtdeEstorno'    />", field : "qtdEstorno", cellFilter: 'number'},
		{name : "<co:localization key='labelValorAjustado'  />", field : "qtdEntradaAjustada",  cellFilter: 'number'},
		{name : "<co:localization key='labelCriadoEm'  	/>",      field : "createdCoEntity", width: 150},
		{name : "<co:localization key='labelUsuario'  	     />", field : "viewcouseridcre"},
		{name : "<co:localization key='labelUsuarioAprovador'/>", field : "viewaprovadorId"},
		{name : "<co:localization key='labelFluxoMercIdEnt'  />", field : "fluxoMercadoriaEntradaId", visible: false},
		{name : "<co:localization key='labelFluxoMercIdSai'  />", field : "fluxoMercadoriaSaidaId", visible: false},
		
	];

</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='manutenirAjusteMovimentacao' /></h4>
				<button type="button" class="apl-ad-fav pull-right"
					data-toggle="tooltip" data-placement="bottom"
					title="Adicionar favorito">
					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>
							
			<fieldset class="apl-fldset-flt" style="z-index: 1;">
				<legend><co:localization key='titleFiltro' /></legend>
	
				<div class="apl-tbl-ap">
					<div class="row">
						<div class="col-xs-10">	 
                    		<label><co:localization key='labelViagem' />:</label>									
							<angucomplete id="edxViagem"
								placeholder="<co:localization key='labelBuscarViagem'/>"              
								selectedattribute="filternavioMovimentoId"
								autocomplete="autocompleteViagemFilter"
								clearfn="setClearViagemFilter(theClearFunc)"
								setfn="setTextViagemFilter(theSetFunc)" />
						 </div>
					</div>
					<div class="row">
						<div class="col-xs-5">
							<label><co:localization key='labelGrupoMercadoria' />:</label> 
							<angucomplete id="edxGrupoMercadoria"
		                   	 	  placeholder="<co:localization key='labelGrupoMercadoria' />"			                   	 				                   	 	 
					              selectedattribute="filtergrupoMercadoriaId"
					              autocomplete="autocompleteGM"
					              clearfn="setClearGMFunc(theClearFunc)"
								  setfn="setTextGMFunc(theSetFunc)" />
						</div>
						<div class="col-xs-5">
							<label><co:localization key='labelEstado' />:</label>
							<select ng-model="filterestado" class="form-control" ng-options="enum.key as enum.value for enum in estadosAjusteMovimentacao">
								<option></option>
							</select>
						</div>
					</div>					
				</div>

				<div class="apl-btflt-ap">
					<div class="row">
						<div class="col-xs-12 text-right">
							<button type="button" id="btn_limpar" class="btn btn-warning"
								data-placement="bottom" title="<co:localization key='buttonLimpar' />"
								data-toggle="tooltip" ng-click="limparTodasAsGrids();">
								<i class="fa fa-eraser"></i>
							</button>
				
							<button type="button" id="btn_pesquisar" class="btn btn-success"
								data-placement="bottom" title="<co:localization key='buttonPesquisar' />"
								data-toggle="tooltip" ng-click="filtrarPrincipal();">
								<i class="fa fa-search"></i>
							</button>
				
							<button type="button" id="btn_ajuda" class="btn btn-primary"
								data-toggle="tooltip" data-placement="bottom"
								title="<co:localization key='buttonAjuda' />">
								<i class="fa fa-question-circle"></i>
							</button>
						</div>
					</div>
				</div>
			</fieldset>
		
			<!------------------------------------------------------------------------------------------------------------------------------------------>
			<!-- GridView da Consulta de Sessao-->
			<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
				<legend><co:localization key='menuAjusteMovimentacao' /></legend>					
				<div class="apl-panel-btns pull-right">
					<button type="button" class="btn pull-left" data-toggle="tooltip" data-placement="bottom" ng-click="lPainel.ativar('detalhar');" title="<co:localization key='buttonDetalhar' />">
						<i class="fa fa-list fa-lg"></i>
					</button>
					<button type="button" class="btn" data-toggle="tooltip"
						data-whatever="@twbootstrap" ng-click="lPainel.ativar('incluir', prepareIncluir());"
						title="<co:localization key='buttonIncluir' />">
						<i class="fa fa-plus-circle fa-lg"></i>
					</button>
					<button type="button" class="btn" data-toggle="tooltip"
						data-placement="bottom" title="<co:localization key='buttonAlterar' />"
						 ng-click="lPainel.ativar('alterar', prepareAlterar());">
						<i class="fa fa-pencil-square-o fa-lg"></i>
					</button>
					<button type="button" class="btn" data-toggle="tooltip"
						data-placement="bottom" title="<co:localization key='buttonExcluir' />"
						 ng-click="lPainel.ativar('excluir', prepareExcluir());">
						<i class="fa fa-times fa-lg"></i>
					</button>		
					<button type="button" class="btn" data-toggle="tooltip"
						 data-placement="bottom" title="<co:localization key='buttonAprovar' />"
						 ng-click="lPainel.ativar('aprovar', prepareAprovar());">
						<i class="fa fa-thumbs-up fa-lg"></i>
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
		</div>
	</div>				
</div>

<div>
	<%@include file="CadastrarAjusteMovimentacao.jsp" %>
</div>

