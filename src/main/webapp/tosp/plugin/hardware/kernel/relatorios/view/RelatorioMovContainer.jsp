<%@page import="tosp.product.alm.nucleus.generic.padroes.codigoiso.model.CodigoISO"%>
<%@page import="tosp.product.alm.nucleus.generic.padroes.codigoiso.model.CodigoISODTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento"%>
<%@page import="tosp.plugin.hardware.kernel.relatorios.model.RelatorioMovContainer"%>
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
		"kdFiltrar" 		            : "<c:url value='/RelatorioContainer/filtrar' />",
		"kdBuscarGrupoMercadoria"   	: "<c:url value='/Mercadoria/buscarGrupoMercadoria'></c:url>",
		"kdBuscarModalidade" 	    	: "<c:url value='/Configuracao/buscarModalidade'></c:url>",
		"kdBuscarEstado"		 		: "<c:url value='/Mercadoria/estado'></c:url>",
		"kdBuscarCheioVazio" 			: "<c:url value='/RelatorioContainer/buscarCheioVazio' />",
		"kdBuscarCodigoISO"		    	: "<c:url value='/CodigoISO/buscar'></c:url>",
		"kdImprimirRelatorio" 			: "<c:url value='/ConfiguracaoEmap/report' />",
		"kdBuscarCategoria" 	    	: "<c:url value='/Configuracao/buscarCategorias'></c:url>",
		"kdBuscarRegime"				: "<c:url value='/ContainerMovimento/buscarRegime' />",
	};

 	var KDEntity = {
		"kdName" 				        : "<%=RelatorioMovContainer.class.getName()%>",		
		"kdSimpleName" 			        : "<%=RelatorioMovContainer.class.getSimpleName()%>",
		"kdNameTransporteMovimento"		: "<%=TransporteMovimentoDTO.class.getSimpleName()%>",
		"kdSimpleNameCliente"	        : "<%=ClienteDTO.class.getSimpleName()%>",
		"kdNameGrupoMercadoria" 		: "<%=GrupoMercadoriaDTO.class.getName() %>",
		"kdNameCodigoISO" 			  	: "<%=CodigoISODTO.class.getName() %>",
	}; 		
	
	var KDView = {
		"kdName"			          : "<%=RelatorioMovContainer.class.getSimpleName() %>",
		"kdFilter" 			          : "<%=RelatorioMovContainer.class.getSimpleName() %>",
		"kdFilterTransporteMovimento" : "<%=TransporteMovimento.class.getSimpleName()%>",
		"kdFilterCliente"	          : "<%= Cliente.class.getSimpleName() %>",
		"kdFilterGrupoMercadoria" 	  : "<%= GrupoMercadoria.class.getSimpleName() %>",
		"kdFilterCodigoISO" 	      : "<%= CodigoISO.class.getSimpleName()  %>",
 	};

	var KDFilterParams = {
			"fileName": "RELATORIO_CONTAINER",
			"navioMovimentoId" 		: "",
			"labelNavioMovimento"   : " ",
			"clienteId" 			: "",			
			"labelCliente"			: " ",
			"clienteIdFin" 			: "",
			"labelClienteFin"		: " ",
			"grupoMercadoriaId" : "",
			"labelGrupoMercadoria": " ",
			"modalidadeGm" : "",
			"labelModalidade": " ",
			"codigoIsoId" : "",
			"labelCodigoIso": " ",
			"cheioVazio" : "",
			"labelCheioVazio": " ",
			"estado" : "",
			"labelEstado": " ",
			"nroContainer" : " ",
			"categoria": "",
			"labelCategoria": " ",
			"regime": "",
			"labelRegime": " ",
			"chave": " ",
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
			"grupoIso" : "0",
	};
	
	var KDFilterParamsFonteDados = {
			"fonteDadoId"      : "",
			"relatorioId" 	   : "",
			"bilheteId"        : "",
	};
	
 	var KDFilterParamsTransporteMovimento = {"nomeTransporte" : "", "modal" : "<%=KDModal.kdPortuario.ordinal()%>"};	
	var KDFilterParamsCliente    = {"nome" : ""};
	var KDFilterParamsCodigoISO = {
		"codigoLike" : ""
	};
	var KDFilterParamsGrupoMercadoria = {
		"nroGrupo" : ""
	};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelNavio' />", field : "navio"},
		{name : "<co:localization key='labelContainer' />", 	  field : "nroContainer"},
		{name : "<co:localization key='labelModalidadeNavio' />", field : "modalidadeNavio"},
		{name : "<co:localization key='labelModalidadeGm' />", 	  field : "modalidadeGm"},
		{name : "<co:localization key='labelCategoria' />", 	  field : "categoriaGm"},
		{name : "<co:localization key='labelNroGrupo' />", 		  field : "nroGrupo"},
		{name : "<co:localization key='labelDetalhe' />",         field : "detalhe"},
		{name : "<co:localization key='labelCliente' />",         field : "cliente"},
		{name : "<co:localization key='labelClienteFin' />",      field : "clienteFin"},
		{name : "<co:localization key='labelTaraContainer' />",   field : "taraContainer"},
		{name : "<co:localization key='labelPesoManifiestadoMercadoria' />", field : "pesoManifestadoMercadoria"},
		{name : "<co:localization key='labelPesoLiquidoMercadoria' />", field : "pesoLiquidoMercadoria"},
		{name : "<co:localization key='labelDataEntrada' />", field : "dataEntrada"},
		{name : "<co:localization key='labelDataSaida' />", field : "dataSaida"},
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
					<co:localization key='relatorioTituloMovContainer' />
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
									<div class="col-xs-3">
										<label><co:localization key='titleNavio' />:</label>
										<angucomplete id="edxMovimento"
											placeholder="<co:localization key='titleNavio'/>"
											selectedattribute="viagemFiltro"
											autocomplete="autocompleteTransporteMovimento"
											clearfn="setClearTransporteMovimentoFunc(theClearFunc)"
											setfn="setTextTransporteMovimentoFunc(theClearFunc)"
											ng-disabled="entidade.id != null" />
									</div>
									
									<div class="col-xs-3">											
										<label><co:localization key='labelCliente' />:</label>										
										<angucomplete id="edxClienteId"
											placeholder="<co:localization key='labelBuscarCliente'/>"              
											selectedattribute="clienteFiltro"
											autocomplete="acCliente"
					              			clearfn="setClearClienteFunc(theClearFunc)"
					              			setfn="setTextClienteFunc(theSetFunc)"/>									 
									</div>
									
									<div class="col-xs-3">											
										<label><co:localization key='labelClienteFin' />:</label>										
										<angucomplete id="edxClienteIdFin"
											placeholder="<co:localization key='labelBuscarCliente'/>"              
											selectedattribute="filterclienteIdFin"
											autocomplete="acClienteFin"
					              			clearfn="setClearClienteFinFunc(theClearFunc)"
					              			setfn="setTextClienteFinFunc(theSetFunc)"/>									 
									</div>
									
			                    	<div class="col-xs-3">
			                        	<label><co:localization key='labelNumeroGrupo' />:</label>
		                                <angucomplete id="edxGrupoMercadoria"
												placeholder="<co:localization key='labelBuscarGrupoMercadoria'/>"
												selectedattribute="filtergrupoMercadoriaId"
												autocomplete="autocompleteCampoGrupoMercadoria"
												clearfn="setClearfiltergrupoMercadoriaId(theClearFunc)" />
			                        </div>
								</div>
								
								<div class="row">
								
									<div class="col-xs-3">
			                            <label><co:localization key='labelCodigoISO' />:</label>
				                            <angucomplete id="edxCodigoISO"
												placeholder="<co:localization key='labelBuscarCodigoISO'/>"					              
												selectedattribute="filtercodigoIsoId"
												autocomplete="autocompleteCodigoISOFtr"
												clearfn="setClearCodigoISOFuncFtr(theClearFunc)" />
								    </div>	
			
                 	                <div class="col-xs-3">
			                        	<label><co:localization key='labelModalidadeGm' />:</label>
										<select
										    id="filtermodalidadeGm"
											data-ng-model="filtermodalidadeGm" 
											class="form-control" data-ng-options="enum.key as enum.value for enum in kdModalidades"
											ng-change="changeModalidadeGm(filtermodalidadeGm)">
											<option value=""></option>
										</select>
			                        </div>
				                    <div class="col-xs-3">
										<label><co:localization key='labelEstado' />:</label>
										<select
											id="filterestado"
											data-ng-model="filterestado" class="form-control" 
											data-ng-options="enum.key as enum.value for enum in kdEstado"
											ng-change="changeEstado(filterestado)">
											<option value=""></option>										
										</select>							                       
				                    </div>

			                    	<div class="col-xs-3">
			                        	<label><co:localization key='labelContainer'/>:</label>
		                                <input type="text" data-ng-model="filternroContainer" class="form-control" maxlength="60">
			                        </div>
			                    	
								</div>	
								
								<div class="row">
								
									<div class="col-xs-3">
			                        	<label><co:localization key='labelChave' />:</label>
		                                <input type="text" data-ng-model="filterchave" class="form-control">
			                        </div>

			                        <div class="col-xs-3">
										<label><co:localization key='labelCheioVazio' />:</label>
										<select
										    id="filtercheioVazio"
											data-ng-model="filtercheioVazio" class="form-control" 
											data-ng-options="enum.key as enum.value for enum in kdCheioVazio"
											ng-change="changeCheioVazio(filtercheioVazio)">
											<option value=""></option>										
										</select>							                       
				                    </div>	

			                        <div class="col-xs-3">
			                        	<label><co:localization key='labelCategoria' />:</label>
										<select id="filtercategoria"
												data-ng-model="filtercategoria" 
												class="form-control"
												data-ng-options="enum.key as enum.value for enum in kdCategorias"
												ng-change="changeCategoria(filtercategoria)">
											<option value=""></option>
										</select>
			                        </div>
			                        
                                   <div class="col-xs-3">                				
		                				<label><co:localization key='labelRegime' />:</label>
										<select 
												id="filterregime"
												data-ng-model="filterregime"  
												ng-options=" obj.key as obj.value for obj in regimesCad" 
												class="form-control" 
												ng-disabled="isDisabled"
												ng-change="changeRegime(filterregime)">
											<option value=""></option>
										</select>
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

								
			                    <div class="row">
									<div class="col-xs-12" style="padding-top: 10px;">
										<label><co:localization key='labelGrupoISO' />:</label>
									</div>
								</div>
								
 								<div class="row">
									<div class="col-xs-3">
										<div>								
											<input id="filterkdDB" name="filterkdDB" type="checkbox" ng-model="filterkdDB" ng-change="calculaBitMap()"> 
											<label for="filterkdDB" title="<co:localization key="kdDBTooltip" />" ><span></span><co:localization key="kdDBTooltip" /></label>									
										</div>
									</div>							
									<div class="col-xs-3">
										<div>								
											<input id="filterkdHB" name="filterkdHB" type="checkbox" ng-model="filterkdHB" ng-change="calculaBitMap()"> 
											<label for="filterkdHB" title="<co:localization key="kdHBTooltip" />" ><span></span><co:localization key="kdHBTooltip" /></label>									
										</div>
									</div>
									<div class="col-xs-3">
										<div>								
											<input id="filterkdRE" name="filterkdRE" type="checkbox" ng-model="filterkdRE" ng-change="calculaBitMap()"> 
											<label for="filterkdRE" title="<co:localization key="kdRETooltip" />" ><span></span><co:localization key="kdRETooltip" /></label>
										</div>
									</div>						
									<div class="col-xs-3">
										<div>								
											<input id="filterkdOT" name="filterkdOT" type="checkbox" ng-model="filterkdOT" ng-change="calculaBitMap()"> 
											<label for="filterkdOT" title="<co:localization key="kdOTTooltip" />" ><span></span><co:localization key="kdOTTooltip" /></label>
										</div>
									</div>
									<div class="col-xs-3">
										<div>								
											<input id="filterkdFR" name="filterkdFR" type="checkbox" ng-model="filterkdFR" ng-change="calculaBitMap()"> 
											<label for="filterkdFR" title="<co:localization key="kdFRTooltip" />" ><span></span><co:localization key="kdFRTooltip" /></label>
										</div>
									</div>
									<div class="col-xs-3">
										<div>								
											<input id="filterkdPL" name="filterkdPL" type="checkbox" ng-model="filterkdPL" ng-change="calculaBitMap()"> 
											<label for="filterkdPL" title="<co:localization key="kdPLTooltip" />" ><span></span><co:localization key="kdPLTooltip" /></label>
										</div>
									</div>
									<div class="col-xs-3">
										<div>								
											<input id="filterkdTA" name="filterkdTA" type="checkbox" ng-model="filterkdTA" ng-change="calculaBitMap()"> 
											<label for="filterkdTA" title="<co:localization key="kdTA" />" ><span></span><co:localization key="kdTATooltip" /></label>
										</div>
									</div>
									<div class="col-xs-3">
										<div>								
											<input id="filterkdFT" name="filterkdFT" type="checkbox" ng-model="filterkdFT" ng-change="changeFreeTime()"> 
											<label for="filterkdFT" title="Free Time" > Free Time	</label>
										</div>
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