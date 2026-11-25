<%@page import="tosp.product.alm.nucleus.generic.padroes.ncm.model.GrupoNCMDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.padroes.ncm.model.GrupoNCM"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags" %>

<script type="text/javascript">

 	var KDMessage = {		
		"kdSelectRegister"					: "<co:localization key='msgSelectRegister' />"
	};

 	var KDLink = {
 		"kdBuscarCliente"      : "<c:url value='/ManutenirCliente/filtrar' />",
 		"kdBuscarFluxoGrupo"   : "<c:url value='/ManutenirFluxoGrupo/filtrar' />",
 		"kdBuscarGrupoNCM"     : "<c:url value='/ManutenirGrupoNCM/filtrar' />",	 		
	};

 	var KDEntity = {
		"kdNameFluxoGrupo"			: "<%=FluxoGrupoDTO.class.getName()%>",
		"kdSimpleNameFluxoGrupo"	: "<%=FluxoGrupoDTO.class.getSimpleName()%>",
		"kdNameCliente"	    		: "<%=ClienteDTO.class.getName()%>",
		"kdSimpleNameCliente"	    : "<%=ClienteDTO.class.getSimpleName()%>",
		"kdNameGrupoNCM"	    	: "<%=GrupoNCMDTO.class.getName()%>",
		"kdSimpleNameGrupoNCM"	    : "<%=GrupoNCMDTO.class.getSimpleName()%>",
	}; 		
	
	var KDView = {
		"kdFilterFluxoGrupo"	: "<%= FluxoGrupo.class.getSimpleName() %>",
		"kdFilterCliente"	    : "<%= Cliente.class.getSimpleName() %>",
		"kdFilterGrupoNCM"    	: "<%= GrupoNCM.class.getSimpleName() %>",
 	};

	var KDFilterParams = {
		"fluxoGrupoId" : 0,
		"clienteId"    : 0,
		"grupoNcmId"   : 0,
		"saidaInicio"  : 0,
		"saidaFim"     : 0		
	};
	
	var KDFilterParamsFluxoGrupo = {"nome"  : "","modal" : "<%= KDModal.kdPortuario.ordinal()%>"};	
	var KDFilterParamsCliente    = {"nome" : ""};
	var KDFilterParamsNCM        = {"nome" : ""};
	var KDFilterParamsGrupoNCM   = {"descricaoGrupoNCM" : ""};
	
	var KDColumnsDefs =  [];
	var PreCondicaoJanela = function(data) {
		var errors = [];
		return true;
	}

	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='menuRelatoriosEmap' /></h4>
				<button type="button" class="apl-ad-fav pull-right"
					data-toggle="tooltip" data-placement="bottom"
					title="Adicionar favorito">
					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>

			<form role="form">							
				<div>				
					<fieldset class="apl-fldset-flt" style="z-index: 1;">
						<legend><co:localization key='titleFiltro' /></legend>
						<table class="apl-tbl-ap">											
							<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-7">
										<label><co:localization key='labelCliente' />:</label>										
										<angucomplete id="edxClienteId"
												placeholder="<co:localization key='labelBuscarCliente'/>"              
												selectedattribute="filterclienteTempId"
												autocomplete="acCliente"
						              			clearfn="setClearClienteFunc(theClearFunc)"
						              			setfn="setTextClienteFunc(theSetFunc)"/>																													
									</div>
								</td>																												
							</tr>		
							<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-7">
										<label><co:localization key='labelBerco' />:</label>										
										<angucomplete id="edxFluxoGrupoId"
												placeholder="<co:localization key='labelBuscarFluxoGrupo'/>"              
												selectedattribute="filterfluxoGrupoTempId"
												autocomplete="acFluxo"
						              			clearfn="setClearFluxoGrupoFunc(theClearFunc)"
						              			setfn="setTextFluxoGrupoFunc(theSetFunc)"/>																													
									</div>
								</td>																												
							</tr>
							<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-7">
										<label><co:localization key='labelGrupoNCM' />:</label> 
										<angucomplete id="edxGrupoNCM"
												placeholder="<co:localization key='labelBuscarGrupoNCM'/>"								
												selectedattribute="filtergrupoNcmTempId"
												autocomplete="acGrupoNCM"
												clearfn="setClearGrupoNCMFunc(theClearFunc)"
												setfn="setTextGrupoNCMFunc(theSetFunc)"/>
									</div>
								</td>
							</tr>
							<tr class="form-group">
								<td colspan="2">				
				                    <div class="col-xs-4">			             		
				                    	<label><co:localization key='labelInicio' />:</label>
										<input ng-model="filtersaidaInicio" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
				                   	</div>				              				              
				                   	<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelFim' />:</label>
										<input ng-model="filtersaidaFim" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
				                   	</div>			     														
								</td>								
							</tr>																			
						</table>
						<table class="apl-btflt-ap">
							<tr>								
								<td>
									<button type="button" id="btn_limpar"
										class="btn btn-warning pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonLimpar' />"
										ng-click="lFiltro.limparFiltro()">
										<i class="fa fa-eraser"></i>
									</button>
								</td>								
								<td>
									<button type="button" id="btn_ajuda"
										class="btn btn-primary pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonAjuda' />">
										<i class="fa fa-question-circle"></i>
									</button>
								</td>
								<td><tosp:buttonReport /></td>
							</tr>
						</table>
					</fieldset>
				</div>
			</form>
			<div>				
			</div>				
		</div>
	</div>				
</div>

