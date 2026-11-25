<%@page import="tosp.plugin.hardware.kernel.produtodiversos.model.ProdutoDiversosDTO"%>
<%@page import="tosp.plugin.hardware.kernel.produtodiversos.model.ProdutoDiversos"%>
<%@page import="tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversos"%>
<%@page import="tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversosDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags"%>

<script type="text/javascript">

 	var KDMessage = {		
		"kdSelectRegister"		  : "<co:localization key='msgSelectRegister'/>",
		"kdConfirmacao"           : "<co:localization key='msgConfirmacao' />",
	};
 	
 	var KDLink = {
		"kdFiltrar" 		            : "<c:url value='/ManutenirPesagemDiversos/filtrar' />",
		"kdResetar" 		            : "<c:url value='/ManutenirPesagemDiversos/resetar' />",
		"kdCancelar" 		            : "<c:url value='/ManutenirPesagemDiversos/cancelar' />",
		"kdBuscarCliente"               : "<c:url value='/ManutenirCliente/filtrar' />",
		"kdBuscarProduto"       		: "<c:url value='/ManutenirProdutoDiversos/filtrar' />",
		"kdBuscarTransporte"            :  "<c:url value='/Transporte/buscar' />",
		"kdBuscarPerfisUsuarioLogado"   : "<c:url value='/ConfiguracaoEmap/perfisUsuarioLogado' />",
		"kdImprimir" 					: "<c:url value='/ConfiguracaoEmap/report' />",
	};

 	var KDEntity = {
		"kdName" 				        : "<%=PesagemDiversosDTO.class.getName()%>",		
		"kdSimpleName" 			        : "<%=PesagemDiversosDTO.class.getSimpleName()%>",
		"kdNameCliente"	        		: "<%=ClienteDTO.class.getSimpleName()%>",
		"kdNameProduto"	        		: "<%=ProdutoDiversosDTO.class.getSimpleName()%>",
		"kdNameTransporte"              : "<%=TransporteDTO.class.getSimpleName()%>",		
	}; 		
	
	var KDView = {
		"kdName"			          : "<%= PesagemDiversos.class.getSimpleName() %>",
		"kdFilter" 			          : "<%= PesagemDiversos.class.getSimpleName() %>",		
		"kdFilterProduto" 	  		  : "<%= ProdutoDiversos.class.getSimpleName() %>",
		"kdFilterCliente"	          : "<%= Cliente.class.getSimpleName() %>",
		"kdFilterTransporte" 		  : "<%= Transporte.class.getSimpleName()%>",
 	};

	var KDFilterParams        	 = {"id": "", "clienteId":"", "pagadorId":"", "produtoId":"", "veiculoId":"", "pesagemIni": "", "pesagemFim": "", "balanca": ""};
	var KDFilterParamsTransporte = {"identificador" : "", "modal" : "<%= KDModal.kdRodoviario.ordinal() %>"};		
	var KDFilterParamsCliente    = {"nome" : ""};
	var KDFilterParamsProduto    = {"descricao" : ""};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelTicket' />",  	  field : "id", width: 80},
		{name : "Bal.",  	  field : "balanca", width: 70},
		{name : "<co:localization key='labelPlaca' />",   	  field : "viewveiculoId", width: 80},
		{name : "<co:localization key='labelCliente' />", 	  field : "viewclienteId"},
		{name : "<co:localization key='labelPagador' />", 	  field : "viewpagadorId"},
		{name : "<co:localization key='labelMercadoria' />",  field : "viewprodutoId"},
		{name : "<co:localization key='labelData' />",	  	  field : "dataTara"},
		{name : "<co:localization key='labelTara' />",        field : "pesoTara", width: 70},
		{name : "<co:localization key='labelDataPeso' />",    field : "dataPeso"},
		{name : "<co:localization key='labelPesoBruto' />",   field : "pesoBruto", width: 110},
		{name : "<co:localization key='labelPesoLiquido' />", field : "pesoLiquido", width: 110},
		{name : "<co:localization key='labelCancelado' />",   field : "cancelado"}
	];
	
	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);
	var PreCondicaoJanela  = true;
	
	$("button[title='Download CSV']").parent().remove();
	
</script>

<div class="container-fluid conteudo">	
		
	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4> <co:localization key='menuRelatorioDiversos' /> </h4>
				<button type="button" class="apl-ad-fav pull-right" data-toggle="tooltip" data-placement="bottom" title="Adicionar favorito">
					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>
			
			<form role="form">
				<fieldset class="apl-fldset-flt" style="z-index: 1;">
					<legend><co:localization key='titleFiltro' /></legend>							
					<div class="apl-tbl-ap" style="width:50%">
                    	<div class="row">				
		                    <div class="col-xs-8">			             		
		                    	<label><co:localization key='labelCliente' />:</label>
								<angucomplete id="edxCliente"
									placeholder="<co:localization key='labelBuscarCliente'/>"
									selectedattribute="filterclienteId"
									autocomplete="autocompleteCliente"
									clearfn="setClearClienteFunc(theClearFunc)"
									setfn="setTextClienteFunc(theSetFunc)"/>
		                   	</div>
		                   	<div class="col-xs-4">			             		
		                    	<label><co:localization key='labelEstado' /> Pesagem:</label>
								<select ng-model="filterestado" class="form-control" ng-options="enum.key as enum.value for enum in estados"></select>
		                   	</div>				              				              				     					                   		     													
						</div>
						
						<div class="row">				
		                    <div class="col-xs-8">			             		
		                    	<label><co:localization key='labelPagador' />:</label>
								<angucomplete id="edxPagador"
									placeholder="BUSCAR PAGADOR"
									selectedattribute="filterpagadorId"
									autocomplete="autocompletePagador"
									clearfn="setClearPagadorFunc(theClearFunc)"
									setfn="setTextPagadorFunc(theSetFunc)"/>
		                   	</div>
		                   	<div class="col-xs-4">			             		
		                    	<label><co:localization key='kdBalanca' />:</label>
								<select ng-model="filterbalanca" class="form-control" ng-options="enum.key as enum.value for enum in balancas"></select>
		                   	</div>				              				              				     					                   		     													
						</div>
															
						<div class="row">				
		                    <div class="col-xs-4">			             		
		                    	<label><co:localization key='labelVeiculo' />:</label>
								<angucomplete id="edxVeiculoAvulso"
											  placeholder="<co:localization key='labelPlacaMascara' />"
											  selectedobject = "veiculoSelectedDto"             
											  selectedattribute="filterveiculoId"											
											  autocomplete="autocompleteTransporte"
											  clearfn="setClearTransporteFunc(theClearFunc)"
											  setfn="setTextTransporteFunc(theSetFunc)"/>
		                   	</div>	
		                   	<div class="col-xs-8">			             		
		                    	<label><co:localization key='labelMercadoria' />:</label>
								<angucomplete id="edxProdutoAvulso"
									placeholder="<co:localization key='labelBuscarMercadoria'/>"
									selectedattribute="filterprodutoId"
									autocomplete="autocompleteProduto"
									clearfn="setClearProdutoFunc(theClearFunc)"
									setfn="setTextProdutoFunc(theSetFunc)" />
		                   	</div>				              				              				     					                   		     													
						</div>
						
						<div class="row">
							<div class="col-xs-4">			             		
		                    	<label><co:localization key='labelTicket' />:</label>
								<input ng-model="filterid" type="text" class="form-control" oninput="this.value = this.value.replace(/[^0-9]/g, '');" maxlength="8" />
		                   	</div>	
		                    <div class="col-xs-4">			             		
		                    	<label><co:localization key='labelInicio' />:</label>
								<input ng-model="filterpesagemIni" type="text" class="form-control" data-datetime placeholder="DD/MM/YYYYY HH:MM" />
		                   	</div>				              				              
		                   	<div class="col-xs-4">			             		
		                    	<label><co:localization key='labelFim' />:</label>
								<input ng-model="filterpesagemFim" type="text" class="form-control" data-datetime placeholder="DD/MM/YYYYY HH:MM" />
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
								<button type="button" id="pesquisar" class="btn btn-success pull-right"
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
	
				<div>
					<!------------------------------------------------------------------------------------------------------------------------------------------>
					<!-- GridView da Consulta de Sessao-->
					<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
						<legend><co:localization key='SubtituloRePesagem' /></legend>
						
						<div class="apl-panel-btns pull-right">				
								<button type="button" class="btn" data-toggle="tooltip" title="Incluir Tara" ng-show="isAdmin"
										data-placement="bottom" ng-click="prepareIncluir()">
									<i class="fa fa-plus-circle fa-lg"></i>
								</button>
								
								<button type="button" class="btn" data-toggle="tooltip" title="Editar Pesagem" ng-show="isAdmin"
										data-placement="bottom" ng-click="prepareEditar()">
									<i class="fa fa-pencil-square-o fa-lg"></i>
								</button>
								
								<button type="button" class="btn" data-toggle="tooltip" title="Resetar Pesagem" ng-show="isAdmin"
										data-placement="bottom" ng-click="prepareResetar()">
									<i class="fa fa-refresh fa-lg"></i>
								</button>
					
								<button type="button" class="btn" data-toggle="tooltip" title="Cancelar Pesagem" ng-show="isAdmin"
										data-placement="bottom" ng-click="prepareCancelar()">
									<i class="fa fa-ban fa-lg"></i>
								</button>
								
								<button type="button" class="btn" data-toggle="tooltip" title="Imprimir Bilhete" ng-show="true"
										data-placement="bottom" data-ng-click="imprimirBilhete()">
										<i class="fa fa-print fa-lg"></i>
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
		</div>
	</div>
</div>

<div>
	<%@include file="EdicaoPesagemDiversos.jsp"%>
	<jsp:include page="/tosp/foundation/core/web/views/components/ConfirmBox.jsp"></jsp:include>
</div>