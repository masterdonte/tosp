<%@page import="tosp.plugin.hardware.kernel.relatorios.model.RelatorioCargaGeral"%>
<%@page import="tosp.product.alm.nucleus.generic.padroes.codigoiso.model.CodigoISO"%>
<%@page import="tosp.product.alm.nucleus.generic.padroes.codigoiso.model.CodigoISODTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaDTO"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional.kdPerfilOO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1"
	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags"%>

<script type="text/javascript">

 	var KDMessage = {		
		"kdSelectRegister"		: "<co:localization key='msgSelectRegister' />",
	};
 	
 	var KDLink = {
		"kdBuscarTransporteMovimento" 	: "<c:url value='/Transporte/buscarMovimento' />",	
		"kdBuscarTransporte"            :  "<c:url value='/Transporte/buscar' />",
		"kdFiltrarOO" 			        : "<c:url value='/ConsultarOrgOperacional/filtrar' />",
		"kdBuscarCliente"               : "<c:url value='/ManutenirCliente/filtrar' />",
		"kdFiltrar" 		            : "<c:url value='/RelatorioCargaGeral/filtrar' />",
		"kdBuscarGrupoMercadoria"   	: "<c:url value='/Mercadoria/buscarGrupoMercadoria'></c:url>",
		"kdBuscarModalidade" 	    	: "<c:url value='/Configuracao/buscarModalidade'></c:url>",
		"kdBuscarEstado"		 		: "<c:url value='/Mercadoria/estado'></c:url>",
		"kdBuscarCodigoISO"		    	: "<c:url value='/CodigoISO/buscar'></c:url>",
		"kdImprimirRelatorio" 			: "<c:url value='/ConfiguracaoEmap/report' />",
		"kdBuscarCategoria" 	    	: "<c:url value='/Configuracao/buscarCategorias'></c:url>",
		"kdBuscarRegime"				: "<c:url value='/ContainerMovimento/buscarRegime' />",
	};

 	var KDEntity = {
		"kdName" 				        : "<%=RelatorioCargaGeral.class.getName()%>",		
		"kdSimpleName" 			        : "<%=RelatorioCargaGeral.class.getSimpleName()%>",
		"kdNameTransporteMovimento"		: "<%=TransporteMovimentoDTO.class.getSimpleName()%>",
		"kdSimpleNameCliente"	        : "<%=ClienteDTO.class.getSimpleName()%>",
		"kdNameGrupoMercadoria" 		: "<%=GrupoMercadoriaDTO.class.getName() %>",
	}; 		
	
	var KDView = {
		"kdName"			          : "<%=RelatorioCargaGeral.class.getSimpleName() %>",
		"kdFilter" 			          : "<%=RelatorioCargaGeral.class.getSimpleName() %>",
		"kdFilterTransporteMovimento" : "<%=TransporteMovimento.class.getSimpleName()%>",
		"kdFilterCliente"	          : "<%= Cliente.class.getSimpleName() %>",
		"kdFilterGrupoMercadoria" 	  : "<%= GrupoMercadoria.class.getSimpleName() %>",
 	};

	var KDFilterParams = {
			"fileName": "RELATORIO_CONTAINER",
			"navioMovimentoId" 		: "",
			"labelNavioMovimento"   : " ",
			"clienteIdFin" 			: "",
			"labelClienteFin"		: " ",
			"grupoMercadoriaId" : "",
			"labelGrupoMercadoria": " ",
			"modalidadeGm" : "",
			"labelModalidade": " ",
			"estado" : "",
			"labelEstado": " ",
			"categoria": "",
			"labelCategoria": " ",
			"marca": " ",
			"cemercante": " ",
			"kdDB" : "",
			"kdHB" : "",
			"kdRE" : "",
			"kdOT" : "",
			"kdFR" : "",
			"kdPL" : "",
			"kdTA" : "",
			"kdFT" : "",
			"dataEntradaInicio" : " ",
			"dataEntradaFim" : " ",
			"dataSaidaInicio" : " ",
			"dataSaidaFim" : " ",
	};
	
	var KDFilterParamsFonteDados = {
			"fonteDadoId"      : "",
			"relatorioId" 	   : "",
			"bilheteId"        : "",
	};
	
 	var KDFilterParamsTransporteMovimento = {"nomeTransporte" : "", "modal" : "<%=KDModal.kdPortuario.ordinal()%>"};	
	var KDFilterParamsCliente    = {"nome" : ""};
	var KDFilterParamsGrupoMercadoria = {
		"nroGrupo" : ""
	};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelNavio' />", 		  					field : "navio"},
		{name : "<co:localization key='labelModalidadeGm' />", 	  					field : "modalidade"},
		{name : "<co:localization key='labelCategoria' />", 	  					field : "categoria"},
		{name : "<co:localization key='labelNroGrupo' />", 		  					field : "nroGrupo"},
		{name : "<co:localization key='labelCemercante' />", 	  					field : "cemercante"},
		{name : "<co:localization key='labelDetalhe' />", 	  	  					field : "detalhe"},
		{name : "<co:localization key='labelMarca' />", 	  	  					field : "marca"},
		{name : "<co:localization key='labelCliente' />",      	  					field : "cliente"},
		{name : "<co:localization key='labelClienteFin' />",      					field : "clienteFinanceiro"},
		{name : "<co:localization key='labelPbm' />", 								field : "pbm"},
		{name : "<co:localization key='labelPrevisto' />", 							field : "qtdPrevisto"},
		{name : "<co:localization key='labelEntrado' />", 							field : "qtdEntrado"},
		{name : "<co:localization key='labelSaido' />", 							field : "qtdSaido"},
		{name : "<co:localization key='labelSaldo' />", 							field : "saldo"},
	];
	
	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);
	
	var PreCondicaoJanela = true;

</script>
<style>
	.spacerow {
	    border-spacing: 1px !important; 
	    border-collapse: separate;
	}
</style>

<div class="container-fluid conteudo">	
		
	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4>
					<co:localization key='relatorioTituloCargaGeral' />
				</h4>
				<button type="button" class="apl-ad-fav pull-right"
					data-toggle="tooltip" data-placement="bottom"
					title="Adicionar favorito">
					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>

			<form role="form">
				<div>
					<fieldset class="apl-fldset-flt" style="z-index: 1;">
						<legend>
							<co:localization key='titleFiltro' />
						</legend>

       					<div class="apl-tbl-M spacerow">
       						<div class="pull-left" style="width:1000px; margin-left:10px">
   								<div class="row">	
									<div class="col-xs-6">
										<label><co:localization key='titleNavio' />:</label>
										<angucomplete id="edxMovimento"
											placeholder="<co:localization key='titleNavio'/>"
											selectedattribute="viagemFiltro"
											autocomplete="autocompleteTransporteMovimento"
											clearfn="setClearTransporteMovimentoFunc(theClearFunc)"
											setfn="setTextTransporteMovimentoFunc(theClearFunc)"
											ng-disabled="entidade.id != null" />
									</div>
									
									<!--  <div class="col-xs-4">											
										<label><co:localization key='labelClienteFin' />:</label>										
										<angucomplete id="edxClienteIdFin"
											placeholder="<co:localization key='labelBuscarCliente'/>"              
											selectedattribute="filterclienteIdFin"
											autocomplete="acClienteFin"
					              			clearfn="setClearClienteFinFunc(theClearFunc)"
					              			setfn="setTextClienteFinFunc(theSetFunc)"/>									 
									</div>-->
									
									<div class="col-xs-6">
			                        	<label><co:localization key='labelNumeroGrupo' />:</label>
		                                <angucomplete id="edxGrupoMercadoria"
												placeholder="<co:localization key='labelBuscarGrupoMercadoria'/>"
												selectedattribute="filtergrupoMercadoriaId"
												autocomplete="autocompleteCampoGrupoMercadoria"
												clearfn="setClearfiltergrupoMercadoriaId(theClearFunc)" />
			                        </div>
									
								</div>
								
								<div class="row">
								
                 	                <div class="col-xs-4">
			                        	<label><co:localization key='labelModalidadeGm' />:</label>
										<select
										    id="filtermodalidadeGm"
											data-ng-model="filtermodalidadeGm" 
											class="form-control" data-ng-options="enum.key as enum.value for enum in kdModalidades"
											ng-change="changeModalidadeGm(filtermodalidadeGm)">
											<option value=""></option>
										</select>
			                        </div>
				                    <div class="col-xs-4">
										<label><co:localization key='labelEstado' />:</label>
										<select
											id="filterestado"
											data-ng-model="filterestado" class="form-control" 
											data-ng-options="enum.key as enum.value for enum in kdEstado"
											ng-change="changeEstado(filterestado)">
											<option value=""></option>										
										</select>							                       
				                    </div>


                	                <div class="col-xs-4">
			                        	<label><co:localization key='labelCategoria' />:</label>
										<select id="filtercategoria"
												data-ng-model="filtercategoria" 
												class="form-control"
												data-ng-options="enum.key as enum.value for enum in kdCategorias"
												ng-change="changeCategoria(filtercategoria)">
											<option value=""></option>
										</select>
			                        </div>
			                        
			                    	
								</div>	
								
								<div class="row">

               						<div class="col-xs-6">
			                        	<label><co:localization key='labelCemercante' />:</label>
		                                <input type="text" data-ng-model="filterlcemercante" class="form-control">
			                        </div>

			                        
									<div class="col-xs-6">
			                        	<label><co:localization key='labelMarca' />:</label>
		                                <input type="text" data-ng-model="filtermarca" class="form-control">
			                        </div>
							
								</div>
								
			                   											
								<div class="row">
				                    <div class="col-xs-3">			             		
				                    	<label><co:localization key='labelDataEntradaInicio' />:</label>
										<input
											id="dataEntradaInicio"
											ng-model="filterdataEntradaInicio"
											ng-keyup="changeEntradaInicio(filterdataEntradaInicio)"
											type="text" class="form-control" data-datetime placeholder="DD/MM/YYYYY HH:MM" />
				                   	</div>				              				              
				                   	<div class="col-xs-3">			             		
				                    	<label><co:localization key='labelDataEntradaFim' />:</label>
										<input ng-model="filterdataEntradaFim" type="text" class="form-control" data-datetime placeholder="DD/MM/YYYYY HH:MM" />
				                   	</div>	
 									<div class="col-xs-3">			             		
				                    	<label><co:localization key='labelDataSaidaInicio' />:</label>
										<input ng-model="filterdataSaidaInicio" type="text" class="form-control" data-datetime placeholder="DD/MM/YYYYY HH:MM" />
				                   	</div>				              				              
				                   	<div class="col-xs-3">			             		
				                    	<label><co:localization key='labelDataSaidaFim' />:</label>
										<input ng-model="filterdataSaidaFim" type="text" class="form-control" data-datetime placeholder="DD/MM/YYYYY HH:MM" />
				                   	</div>	
								</div>

 							
							</div>
						</div>
						<table class="apl-btflt-ap">
							<tr>
								<td>
									<button type="button" id="limpar" class="btn btn-warning pull-right"
										data-placement="bottom" title="<co:localization key='buttonLimpar' />"
										 data-toggle="tooltip" ng-click="lFiltro.limparFiltro()">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" id="pesquisar" class="btn btn-success pull-right" ng-show="!isRestrito"
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" 
										data-toggle="tooltip" ng-click="prepareFilter()">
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
								<td><tosp:buttonReport /></td>
							</tr>
						</table>
						
					</fieldset>
				</div>
				<div>
					<!------------------------------------------------------------------------------------------------------------------------------------------>
					<!-- GridView da Consulta de Sessao-->
					<fieldset class="apl-fldset-flt apl-group-grdv clearfix" ng-show="!isRestrito">
						<legend><co:localization key='SubtituloMovimentacao' /></legend>
						
						<div class="apl-panel-btns pull-right">				
								 <button id="sumirLinkId" type="button" class="btn" data-toggle="tooltip" ng-show="false"
										data-placement="bottom" data-ng-click="calculaBitMap()">
										<i class="fa fa-cog fa-lg"></i>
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

			</form>
			<div></div>
		</div>
	</div>
</div>