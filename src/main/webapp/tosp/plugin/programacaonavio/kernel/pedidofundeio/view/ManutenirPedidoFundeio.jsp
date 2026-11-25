<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.agencia.model.Agencia"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.agencia.model.AgenciaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.porto.model.Porto"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.Navio"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.porto.model.PortoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidofundeio.model.PedidoFundeio"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidofundeio.model.PedidoFundeioDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidofundeio.model.ServicoFundeio"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidofundeio.model.ServicoFundeioDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var KDMessage = {
			"kdSelecionarPedidoFundeio" : "<co:localization key='labelMensagemSelecionePedidoFundeio' />",	
			"kdNavioNaoPreenchido"      : "<co:localization key='msgInformarNavio' />",
			"kdOperacaoSucesso"         : "<co:localization key='operacaoSucesso' />",	
	};	
	
 	var KDLink = {
 			"kdFiltrar" 		        : "<c:url value='/ManutenirPedidoFundeio/filtrar' />",
			"kdIncluir" 		        : "<c:url value='/ManutenirPedidoFundeio/incluir' />",
			"kdAlterar" 		        : "<c:url value='/ManutenirPedidoFundeio/alterar' />",
			"kdExcluir" 		        : "<c:url value='/ManutenirPedidoFundeio/delete' />",			


			"kdBuscarAreasFundeio"         : "<c:url value='/ManutenirPedidoFundeio/buscarAreasFundeio' />",
			"kdBuscarTiposServicosFundeio" : "<c:url value='/ManutenirPedidoFundeio/buscarTiposServicoFundeio' />",
			"kdBuscarPorto" 	           : "<c:url value='/ManutenirPorto/filtrar' />",
			"kdBuscarPIClub" 	           : "<c:url value='/ManutenirPiClub/filtrar' />",
			"kdBuscarNavios" 	           : "<c:url value='/Navio/buscar' />",
			"kdBuscarAgencia" 	           : "<c:url value='/ManutenirAgencia/filtrar' />",
			
			"kdFiltrarServicoFundeio"   : "<c:url value='/ManutenirPedidoFundeio/filtrarServicoFundeio' />",
			"kdIncluirServicoFundeio"   : "<c:url value='/ManutenirPedidoFundeio/incluirServicoFundeio' />",
		    "kdExcluirServicoFundeio"   : "<c:url value='/ManutenirPedidoFundeio/deletarServicoFundeio' />",
			"kdAlterarServicoFundeio"   : "<c:url value='/ManutenirPedidoFundeio/alterarServicoFundeio' />",
			
			"kdBuscarClienteLogado"     : "<c:url value='/Cliente/findUsuarioLogado' />",						
	};

 	var KDEntity = {
			"kdName" 				       : "<%=PedidoFundeioDTO.class.getName()%>",		
			"kdSimpleName" 		           : "<%=PedidoFundeioDTO.class.getSimpleName()%>",
			"kdNameNavio"                  : "<%=NavioDTO.class.getSimpleName()%>",
			"kdNamePorto"       	       : "<%=PortoDTO.class.getSimpleName()%>",
			"kdNameAgencia" 		       : "<%=AgenciaDTO.class.getSimpleName()%>",	
			"kdNameServicoFundeio"         : "<%=ServicoFundeioDTO.class.getName()%>",	
			"kdNameClienteLogado"	       : "<%=ClienteDTO.class.getName()%>",
	};

 	var KDView = {
			"kdName"			      : "<%=PedidoFundeio.class.getSimpleName()%>",
			"kdFilter" 			      : "<%=PedidoFundeio.class.getSimpleName()%>",
			"kdFilterNavio"           : "<%=Navio.class.getSimpleName()%>",
			"kdFilterPorto"           : "<%=Porto.class.getSimpleName()%>",
			"kdFilterAgencia" 	      : "<%=Agencia.class.getSimpleName() %>",
			"kdFilterServicoFundeio"  : "<%=ServicoFundeio.class.getSimpleName() %>",
 	};
 	

 	var KDFilterParams = {
 		 	"id"                : "",
 			"areaFundeio" 		: "",
 		 	"inicio" 		    : "",
			"fim" 			    : "",
			"criadoIni" 		: "",
			"criadoFim" 		: "",			
			"navioId" 			: "",			
			"agenciaId"			: "",
	};

 	var KDFilterParamsPorto             = {"nome" : ""};
 	var KDFilterParamsNavio             = {"nome" : "", "id" : ""};
 	var KDFilterParamsAgencia           = {"nome" : ""};
 	var KDFilterParamsServicoFundeio    = {"pedidoFundeioId" : ""};

	
 	
 	var KDFilterParamsPorto = {"nomePorto": ""};
 	var KDFilterParamsNavio = {"nomeNavio": ""};
 	var KDFilterParamsPedidoFundeioCadastro = {"nomeNavio": ""};
 	var KDFilterParamsRebocadorManobra = { "pedidoFundeioId"    : "" };

 	var KDColumnsDefs = [
   		{name : "<co:localization key='labelId'              />", field : "id"},
   		{name : "<co:localization key='labelAreaFundeio'     />", field : "viewareaFundeio"},
   		{name : "<co:localization key='labelNavio'           />", field : "viewnavioId"},
   		{name : "<co:localization key='labelLatitude'        />", field : "latitude"},
   		{name : "<co:localization key='labelLongitude'       />", field : "longitude"},
   		{name : "<co:localization key='labelChegada'         />", field : "chegada"},
   		{name : "<co:localization key='labelPrevisaoSaida'   />", field : "previsaoSaida"},
   		{name : "<co:localization key='labelPortoDestino'    />", field : "viewportoIdDes"},
   	];

 	var KDColumnsDefsServicoFundeio = [
    	{name : "<co:localization key='labelID' />", field : "id"},
    	{name : "<co:localization key='labelTipo' />", field : "viewtipo"},
    	{name : "<co:localization key='labelDescricao' />", field : "descricao"},
    	{name : "<co:localization key='labelInicio' />", field : "inicio"},
    	{name : "<co:localization key='labelFim' />", field : "fim"},

   	];
 	
	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='manutenirPedidoFundeio' /></h4>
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
									<div class="col-xs-4">
										<label><co:localization key='labelAreaFundeio' />:</label>
										<select ng-model="filterareaFundeio" class="form-control" ng-options="enum.key as enum.value for enum in areasPedidoFundeio"></select>									
									</div>
								</td>								
							</tr>	
						

						
							<tr class="form-group">
								<td colspan="2">				
				                    <div class="col-xs-4">			             		
				                    	<label><co:localization key='labelInicio' />:</label>
										<input ng-model="filterinicio" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
				                   	</div>				              				              
				                   	<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelFim' />:</label>
										<input ng-model="filterfim" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
				                   	</div>			     														
								</td>								
							</tr>	
							<tr class="form-group">
								<td colspan="2">				
				                    <div class="col-xs-4">			             		
				                    	<label><co:localization key='labelCriadoDe' />:</label>
										<input ng-model="filtercriadoIni" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
				                   	</div>				              				              
				                   	<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelCriadoAte' />:</label>
										<input ng-model="filtercriadoFim" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
				                   	</div>			     														
								</td>								
							</tr>								
							<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-9">
										<label><co:localization key='labelNavio' />:</label>
										<angucomplete 
											id="edxNavio"
											placeholder="<co:localization key='labelBuscarNavio'/>"              
											selectedattribute="filternavioId"											
											autocomplete="autocompleteNavio"
											clearfn="setClearNavioFunc(theClearFunc)"
											setfn="setTextNavioFunc(theSetFunc)" />																					
									</div>
								</td>								
							</tr>								
							<tr class="form-group" ng-show="userinterno">
								<td colspan="2">				
				                    <div class="col-xs-9">			             		
				                    	<label><co:localization key='labelAgente' />:</label>										
										<angucomplete 
											id="edxAgencia" placeholder="<co:localization key='labelBuscarAgencia'/>" 											             
											selectedattribute="filteragenciaId"
											autocomplete="autocompleteAgencia"
											clearfn="setClearAgenciaFunc(theClearFunc)"
											setfn="setTextAgenciaFunc(theSetFunc)" />				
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
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" ng-click="filtrarPrincipal()">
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
								<!--<td><tosp:buttonReport /></td>-->		
							</tr>
						</table>
					</fieldset>
				</div>
			</form>
			<div>
				<!-- GridView da Consulta de Sessao-->
								
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='manutenirPedidoFundeio' /></legend>	
					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"
							data-whatever="@twbootstrap" ng-click="lPainel.ativar('incluir', prepareCadastrar());"
							title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							 ng-click="lPainel.ativar('alterar');">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" ng-show="userinterno"
							data-placement="bottom" title="<co:localization key='buttonExcluir' />"
							 ng-click="lPainel.ativar('excluir');">
							<i class="fa fa-times fa-lg"></i>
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
				
				<!-- Segunda Grid -->
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend>
						<co:localization key='labelServicoFundeio' />
					</legend>
	
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"
							title="<co:localization key='buttonCarregar' />"
							data-ng-click="lPainelServicoFundeio.ativar('filtrar')">
							<i class="fa fa-spinner fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							title="<co:localization key='buttonIncluir' />"
							data-ng-click="lPainelServicoFundeio.ativar('incluir', prepareCadastrarServico())">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom"
							title="<co:localization key='buttonExcluir' />"
							data-ng-click="lPainelServicoFundeio.ativar('excluir')">
							<i class="fa fa-times fa-lg"></i>
						</button>	
					</div>
		
					<div id="gridOptionsServicoFundeio"
						ui-grid="gridOptionsServicoFundeio" ui-grid-exporter
						ui-grid-selection ui-grid-resize-columns ui-grid-move-columns
						class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
						<button ng-disabled="lFiltroServicoFundeio.page() == 0"
							data-ng-click="filtrarServicoFundeio(false)" type="button"
							class="btn btn-primary btn-xs">
							<span aria-hidden="true">&larr;</span>
							<co:localization key="labelAnterior" />
						</button>
						<label>{{lFiltroServicoFundeio.page() + 1}}</label>
						<button ng-disabled="gridOptionsServicoFundeio.data.length < 20"
							data-ng-click="filtrarServicoFundeio(true)" type="button"
							class="btn btn-primary btn-xs">
							<co:localization key="labelProximo" />
							<span aria-hidden="true">&rarr;</span>
						</button>
						<div class="apl-tf-grd pull-right">
							<co:localization key="labelNroRegistros" />
							: <span>{{gridOptionsServicoFundeio.data.length}}</span>
						</div>
					</footer>
				</fieldset>
			</div>
		</div>				
	</div>
</div>

<div>
	<%@include file="CadastrarPedidoFundeio.jsp" %>
</div>
<div>
	<%@include file="CadastrarServicoFundeio.jsp" %>
</div>
