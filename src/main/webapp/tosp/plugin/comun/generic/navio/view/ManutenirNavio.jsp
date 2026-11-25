<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.pais.model.Pais"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.Navio"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.pais.model.PaisDTO"%>
<%@page import="tosp.foundation.core.kernel.coproperty.model.CoPropertyDTO"%>
<%@page import="tosp.foundation.core.kernel.coproperty.model.CoProperty"%>

<%@page language="java" contentType="text/html; charset=ISO8859-1" pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">

	var KDLink = {
		"kdIncluir" 		   : "<c:url value='/ManutenirNavio/incluir' />",
		"kdAlterar" 		   : "<c:url value='/ManutenirNavio/alterar' />",
		"kdExcluir" 		   : "<c:url value='/ManutenirNavio/excluir' />",
		"kdFiltrar" 		   : "<c:url value='/ManutenirNavio/filtrar' />",
	
	    "kdListarPaises" 	   : "<c:url value='/Pais/buscar'></c:url>",
	    "kdBuscarClasses" 	   : "<c:url value='/Transporte/listar/classes'></c:url>",
	    "kdBuscarClasseCargas" : "<c:url value='/Transporte/listar/classeCargas'></c:url>",
	    
	    "kdIncluirCoProperty" : "<c:url value='/MaintainCoProperty/insert' />",
		"kdExcluirCoProperty" : "<c:url value='/MaintainCoProperty/delete' />",
		"kdFiltrarCoProperty" : "<c:url value='/MaintainCoProperty/filter' />"
	};
	
	var KDEntity = {
		"kdName" 		: "<%=NavioDTO.class.getName() %>",
		"kdSimpleName" 	: "<%=NavioDTO.class.getSimpleName() %>",
		"kdNamePais"   	: "<%=PaisDTO.class.getName()%>",
		"kdNameCoProperty"		 : "<%=CoPropertyDTO.class.getName()%>",
		"kdSimpleNameCoProperty" : "<%=CoPropertyDTO.class.getSimpleName()%>"
	};
	
	var KDMessage = {
			"kdUndefinedCoPropertyKey"   : "<co:localization key='kdUndefinedCoPropertyKey' />",
			"kdUndefinedCoPropertyValue" : "<co:localization key='kdUndefinedCoPropertyValue' />",
			"kdNavioObrigatorio"			 : "<co:localization key='labelSelecionarNavio' />",
			"kdSelecioneCoProperty"		 : "<co:localization key='msgSelecioneCoProperty' />"
		};	
	
	var KDView = {
			"kdName"	: "<co:localization key='titleNavio' />",
			"kdFilter" : "<%= Navio.class.getSimpleName() %>",
			"kdFilterPais" : "<%= Pais.class.getSimpleName() %>",
			
			"kdFilterCoProperty"	: "<%= CoProperty.class.getSimpleName() %>"
		};
	
	var KDColumnsDefs =  [	        
	        { name: "<co:localization key='labelNome' />", field: "nome" },
	        { name: "<co:localization key='labelImoId' />", field: "identificador", width: '20%'},
	  		{ name:	"<co:localization key='labelClasse' />", 			field: "viewclasse"},
	  		{ name:	"<co:localization key='labelClasseCarga' />", 		field: "viewclasseCarga"},
	        { name: "<co:localization key='labelPais' />", field: "viewpaisId" },
	        { name: "<co:localization key='labelChamada' />", field: "chamada" },
	        { name: "<co:localization key='labelSpec' />", field: "spec" }
		];
	
	var KDColumnsDefsCoProperty = [
 		{name : "<co:localization key='labelKey' />", field : "key"},
 		{name : "<co:localization key='labelValue' />", field : "value"}
 	];
	
	var KDFilterParams = {
		"identificador" : "",
		"nome" 			: "",
		"paisId" 		: "",
		"chamada"		: "",
		"spec"			: ""
	};
	
	var KDFilterParamsPais = {
			"nome" : ""
		};
	
	var KDFilterParamsCoProperty = {
			"key" 	: "",
			"value" : ""
		};
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">

			<header class="clearfix">
				<h4><co:localization key='titleManutenirNavio' /> - A.0032.00</h4>
				<button type="button" class="apl-ad-fav" data-toggle="tooltip" data-placement="bottom" title="Adicionar favorito">
					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>

			<form role="form">
				<div>
					<!-- Filtro -->
					<fieldset class="apl-fldset-flt over" style="z-index: 1;">
						<legend><co:localization key='titleFiltro' /></legend>

						<div class="apl-tbl-ap">
							<div class="row">
								<div class="col-xs-4">
									<label><co:localization key='labelNome' />:</label>
									<input type="text" data-ng-model="filternome" maxlength="60"  class="form-control">		
								</div>
								<div class="col-xs-4">
									<label><co:localization key='labelImoId' />:</label>
									<input type="text" data-ng-model="filteridentificador" maxlength="10"  class="form-control">	
								</div>
							</div>
							<div class="row">
								<div class="col-xs-4">
									<label><co:localization key='labelChamada' />:</label>
									<input type="text" data-ng-model="filterchamada" maxlength="60"  class="form-control">	
								</div>
								<div class="col-xs-4">
									<label><co:localization key='labelSpec' />:</label>
									<input type="text" data-ng-model="filterspec" maxlength="10"  class="form-control">		
								</div>
							</div>
						</div>

						<table class="apl-btflt-ap">
							<tr>
								<td>
									<button type="button"
										class="btn btn-warning pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonLimpar' />"
										data-ng-click="lFiltro.limparFiltro()">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button"
										class="btn btn-success pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" data-ng-click="lFiltro.filtrar()">
										<i class="fa fa-search"></i>
									</button>
								</td>
								<td>
									<button type="button"
										class="btn btn-primary pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonAjuda' />">
										<i class="fa fa-question-circle"></i>
									</button>
								</td>
								<td><tosp:buttonReport/></td>
							</tr>
						</table>
					</fieldset>
				</div>
			</form>

			<div>
				<!-- Grid -->
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='titleNavio' /></legend>
					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" data-ng-click="lPainel.ativar('incluir', entidade)"
							title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonAlterar' />" 
							data-ng-click="lPainel.ativar('alterar')">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonExcluir' />"
							 data-ng-click="lPainel.ativar('excluir')">
							<i class="fa fa-times fa-lg"></i>
						</button>
						<button type="button" class="btn pull-left" data-toggle="tooltip" data-placement="bottom" 
							data-ng-click="lPainel.ativar('detalhar')" 
							title="<co:localization key='buttonDetalhar' />">
							<i class="fa fa-list fa-lg"></i>
						</button>
					</div>

					<div id="grid1" ui-grid="gridOptions" ui-grid-exporter ui-grid-selection ui-grid-resize-columns ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
		              <button ng-disabled="lFiltro.page() == 0" data-ng-click="lFiltro.filtrar(false)" type="button" class="btn btn-primary btn-xs"><span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/></button>
		              <label>{{lFiltro.page() + 1}}</label>
		              <button ng-disabled="gridOptions.data.length < 20" data-ng-click="lFiltro.filtrar(true)" type="button" class="btn btn-primary btn-xs"><co:localization key="labelProximo"/> <span aria-hidden="true">&rarr;</span></button>
		              <div class="apl-tf-grd pull-right"><co:localization key="labelNroRegistros"/>: <span>{{gridOptions.data.length}}</span></div>
		            </footer>
				</fieldset>
				<!------------------------------------------------------------------------------------------------------------------------->
				<!-- GridView da Consulta de CoProperty -->
				<fieldset class="apl-fldset-flt clearfix">
					<legend><co:localization key='titleCoProperty' /></legend>
					<div class="pull-left" style="width:40%; margin-top:15px;">
		             	<div class="row">
		                 	<div class="col-xs-4">
		                    	<input id="entidadeCoPropertyKey" type="text" ng-model="entidadeCoProperty.key"
		                    	ng-enter="lPainelCoProperty.ativar('incluir')"
		                    	placeholder="<co:localization key='labelKey' />"
		                    	maxlength="90" class="form-control input-sm apl-des-upcase">
		                    </div>
		                    <div class="col-xs-1" style="padding-top:5px;">
		                    	<label>=</label>
		                    </div>
		                    <div class="col-xs-7">
		                    	<input id="entidadeCoPropertyValue" type="text" ng-model="entidadeCoProperty.value"
		                    	ng-enter="lPainelCoProperty.ativar('incluir')" 
		                    	placeholder="<co:localization key='labelValue' />" 
		                    	maxlength="120" class="form-control input-sm apl-des-upcase">
		                    </div>
		                 </div>
					</div>
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"
            					title="<co:localization key='labelCarregar' />" 
            					ng-click="lPainelCoProperty.ativar('carregarCoProperty')">
            				<i class="fa fa-spinner fa-lg"></i>
        				</button>
						<button type="button" class="btn" data-toggle="tooltip"
	            				data-placement="bottom" 
	            				ng-click="lPainelCoProperty.ativar('incluir')"
	            				title="<co:localization key='labelIncluir' />">
	            			<i class="fa fa-long-arrow-down fa-lg"></i>
	        			</button>
	        			<button type="button" class="btn" data-toggle="tooltip"
	            				data-placement="bottom" title="<co:localization key='labelExcluir' />"
	            				ng-click="lPainelCoProperty.ativar('excluir')">
	            			<i class="fa fa-long-arrow-up fa-lg"></i>
	        			</button>
    				</div>
    				<div id="grid2" ui-grid="gridOptionsCoProperty" ui-grid-exporter ui-grid-selection ui-grid-resize-columns ui-grid-move-columns class="grid pull-left apl-des-upcase"></div>
					<footer class="apl-f-gdr pull-left">
        				<button ng-disabled="lFiltroCoProperty.page() == 0" ng-click="filtrarCoProperty(false)" 
        						type="button" class="btn btn-primary btn-xs">
        					<span aria-hidden="true">&larr;</span>
        					<co:localization key="labelAnterior"/>
        				</button>
        				<label>{{lFiltroCoProperty.page() + 1}}</label>
        				<button ng-disabled="gridOptionsCoProperty.data.length < 20" 
        						ng-click="filtrarCoProperty(true)" type="button" 
        						class="btn btn-primary btn-xs">
        					<co:localization key="labelProximo"/> 
        					<span aria-hidden="true">&rarr;</span>
        				</button>
        				<div class="apl-tf-grd pull-right">
        					<co:localization key="labelNroRegistros"/>: 
        					<span>{{gridOptionsCoProperty.data.length}}</span>
        				</div>
        			</footer>
				</fieldset>
				
			</div>
		</div>

	</div>
</div>

<div>
	<%@include file="CadastrarNavio.jsp"%>
</div>
