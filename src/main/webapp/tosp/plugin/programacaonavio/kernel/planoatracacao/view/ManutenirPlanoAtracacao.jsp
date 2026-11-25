<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.Navio"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.porto.model.Porto"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.porto.model.PortoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.padroes.ncm.model.NCMDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModalDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModal"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.product.alm.nucleus.generic.padroes.ncm.model.NCM"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planoatracacao.model.ItemPlanoAtracacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planoatracacao.model.ItemPlanoAtracacaoDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planoatracacao.model.PlanoAtracacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planoatracacao.model.PlanoAtracacaoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDEstado"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var mascaraHoras = "HHH:MM";

	var KDMessage = {
			"kdSelecionarRegistro"     : "<co:localization key='kdSelecionarRegistro' />",							
			"kdOperacaoSucesso"        : "<co:localization key='operacaoSucesso' />",
			"kdDadosInvalidos"         : "<co:localization key='errorDadosInvalidos' />",
			"kdDadosInformados"        : "<co:localization key='msgDadosJaInformados' />",
			"kdProcessadoComSucesso"   : "<co:localization key='processadoComSucesso' />",
			"kdErroArquivoIndefinido"  : "<co:localization key='ErroArquivoNaoDefinido' />",
	};	
	
 	var KDLink = {
 			"kdFiltrar" 		         : "<c:url value='/ManutenirPlanoAtracacao/filtrar' />",
			"kdIncluir" 		         : "<c:url value='/ManutenirPlanoAtracacao/incluir' />",
			"kdAlterar" 		         : "<c:url value='/ManutenirPlanoAtracacao/alterar' />",
			"kdExcluir" 		         : "<c:url value='/ManutenirPlanoAtracacao/delete' />",			
			"kdFiltrarItemPlano" 	     : "<c:url value='/ManutenirPlanoAtracacao/filtrarItemPlano' />",			
			"kdIncluirItemPlano" 	     : "<c:url value='/ManutenirPlanoAtracacao/incluirItemPlano' />",			
			"kdAlterarItemPlano" 	     : "<c:url value='/ManutenirPlanoAtracacao/alterarItemPlano' />",			
			"kdExcluirItemPlano" 	     : "<c:url value='/ManutenirPlanoAtracacao/excluirItemPlano' />",			
			"kdBuscarPedidoAtracacao"    : "<c:url value='/ManutenirPedidoAtracacao/filtrar'/>",
			"kdBuscarFluxoGrupo"		 : "<c:url value='/ManutenirFluxoGrupo/filtrar' />",
			"kdBuscarOperacaoModal"		 : "<c:url value='/OperacaoModal/filtrar'/>",
			"kdBuscarCliente"         	 : "<c:url value='/ManutenirCliente/filtrar' />",
			"kdBuscarNCM"     	      	 : "<c:url value='/ManutenirNCM/filtrar' />",
			"kdBuscarOperador"       	 : "<c:url value='/ManutenirOperadorModal/filtrar' />",
			"kdBuscarCarga"       	   	 : "<c:url value='/ConfiguracaoEmap/buscarCarga' />",
			"kdProcessarCsvAtualizacao"  : "<c:url value='/ManutenirPlanoAtracacao/processarCsvAtualizacao' />",
			"kdCalcularCobrancasNavio"   : "<c:url value='/ManutenirPlanoAtracacao/calcularCobrancasNavio' />",
			"kdBuscarTiposItemPA"  		 : "<c:url value='/ConfiguracaoEmap/buscarTiposItemPA' />",
			"kdBuscarPorto" 	         : "<c:url value='/ManutenirPorto/filtrar' />",		
			"kdBuscarNavio" 	         : "<c:url value='/Navio/buscar' />",
			"kdBuscarFilas" 	         : "<c:url value='/ManutenirPlanoAtracacao/filas' />",
			"kdBuscarOpcoes"  		 : "<c:url value='/ConfiguracaoEmap/buscarOpcoes' />",
	};
 	

 	var KDEntity = {
			"kdName" 				       : "<%=PlanoAtracacaoDTO.class.getName()%>",		
			"kdSimpleName" 		           : "<%=PlanoAtracacaoDTO.class.getSimpleName()%>",
			"kdNameItemPlano" 			   : "<%=ItemPlanoAtracacaoDTO.class.getName()%>",
			"kdNamePedidoAtracacao"        : "<%=PedidoAtracacaoDTO.class.getSimpleName()%>",
			"kdNameOperador" 	           : "<%=OperadorModalDTO.class.getSimpleName()%>",
			"kdNameCliente" 	           : "<%=ClienteDTO.class.getSimpleName()%>",
			"kdNameNCM" 	               : "<%=NCMDTO.class.getSimpleName()%>",
			"kdNameFluxoGrupo"			   : "<%=FluxoGrupoDTO.class.getSimpleName()%>",
			"kdNameOperacaoModal"		   : "<%=OperacaoModalDTO.class.getName()%>",
			"kdNamePorto" 			 	   : "<%=PortoDTO.class.getSimpleName()%>",							
			"kdNameNavio" 			       : "<%=NavioDTO.class.getSimpleName()%>",
	};

 	var KDView = {
			"kdName"			      : "<%=PlanoAtracacao.class.getSimpleName()%>",
			"kdFilter" 			      : "<%=PlanoAtracacao.class.getSimpleName()%>",
			"kdNameItemPlano"		  : "<%=ItemPlanoAtracacao.class.getSimpleName() %>",
			"kdFilterItemPlano"	      : "<%=ItemPlanoAtracacao.class.getSimpleName() %>",
			"kdFilterPedidoAtracacao" : "<%=PedidoAtracacao.class.getSimpleName()%>",
			"kdFilterOperador" 	      : "<%=OperadorModal.class.getSimpleName() %>",			
			"kdFilterCliente"	      : "<%=Cliente.class.getSimpleName() %>",
			"kdFilterNCM"	 	      : "<%=NCM.class.getSimpleName() %>",
			"kdFilterFluxoGrupo"      : "<%=FluxoGrupo.class.getSimpleName() %>",
			"kdFilterOperacaoModal"	  : "<%=OperacaoModal.class.getSimpleName() %>",
			"kdFilterPorto" 	      : "<%= Porto.class.getSimpleName() %>",			
			"kdFilterNavio" 	      : "<%= Navio.class.getSimpleName() %>",
 	};
 	
 	var KDFilterParams = {"pedidoAtracacaoId" : ""};
 	var KDFilterParamsItemPlano = { "planoAtracacaoId" : "" };
 	var KDFilterParamsPedidoAtracacao = {"nomeNavio": "", "agenciaId" : "", "estadoDiferenteDe" : <%= KDEstado.kdCancelado.ordinal() %>};
 	var KDFilterParamsPedidoFilter = {"nomeNavio": "", "agenciaId" : ""};
	var KDFilterParamsFluxoGrupo = {"nome" : "", "modal" : <%= KDModal.kdPortuario.ordinal() %> };
	var KDFilterParamsOperacaoModal = { "nomeTransporte"	: "", "transporteMovimentoId": "" }; /*"aberta" : true, */
	var KDFilterParamsOperador   = {"nome" : "", "modal" : "<%= KDModal.kdPortuario.ordinal() %>"};
 	var KDFilterParamsCliente    = {"nome" : ""};
 	var KDFilterParamsNCM        = {"nome" : ""}; 
 	var KDFilterParamsPorto         = {"nome" : ""};
 	var KDFilterParamsNavio         = {"nome" : ""};
 	var KDColumnsDefs = [
 		{name : "<co:localization key='labelId'              />" , field : "id", width: 60},
   		{name : "<co:localization key='labelPedidoAtracacao'  />", field : "viewpedidoAtracacaoId", width: 200},
   		{name : "<co:localization key='kdFila'/>" 			     , field : "viewfilaId", visible: false},
   		{name : "<co:localization key='labelFluxoGrupo'       />", field : "viewfluxoGrupoPrevId", width: 120},
   		{name : "<co:localization key='labelNor'      />", 		   field : "nor", width: 150},
   		{name : "<co:localization key='labelETB'              />", field : "etb", width: 150},
   		{name : "<co:localization key='labelETS'              />", field : "ets", width: 150},
   		{name : "<co:localization key='labelProntidao'        />", field : "prontidao", width: 150},
   		{name : "<co:localization key='labelHorasPlan'        />", field : "viewHorasPlan", width: 100},
   		{name : "<co:localization key='labelHorasExcludentes' />", field : "viewHorasExcl", width: 100},
   		{name : "<co:localization key='labelPrancha'          />", field : "prancha", width: 100},
   		{name : "<co:localization key='labelAcordo'          />" , field : "viewacordo", width: 100},
   		{name : "<co:localization key='labelMareAdicional'   />" , field : "viewmareAdicional", visible: false},
   		{name : "<co:localization key='labelDesatracouCarga' />" , field : "viewdesatracouCarga", visible: false},
   		{name : "<co:localization key='labelMareDesatracacao'/>" , field : "mareDesatracacao", visible: false}
   	];

 	var KDColumnsDefsItemPlano = [
    	{name : "<co:localization key='labelCliente' />",  		field : "viewclienteId"},
    	{name : "<co:localization key='labelOperador' />",  	field : "viewoperadorModalId"},
    	{name : "<co:localization key='labelNcm' />", 	   		field : "viewncmId"},
    	{name : "<co:localization key='labelPeso' />", 	   		field : "peso", cellFilter: 'formatMilhar'},
    	{name : "<co:localization key='labelQtd' />", 	   		field : "qtd", cellFilter: 'formatMilhar'},    	
    	{name : "<co:localization key='labelCarga' />",    		field : "viewcarga"},
    	{name : "<co:localization key='labelTipo' />",     		field : "viewtipo"},
    	{name : "<co:localization key='labelProntidaoDoc' />",  field : "prontidaoDoc"},
    	{name : "<co:localization key='labelProntidaoOper' />", field : "prontidaoOper"}
 	];
 	 	
	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='manutenirPlanoAtracacao' /></h4>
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
								<td >
									<div style="width: 408px;">
										<label><co:localization key='labelPedidoAtracacao' />:</label>
										<angucomplete id="edxPedidoAtracacao"
											placeholder="<co:localization key='labelBuscarNavio'/>"
											selectedattribute="filterpedidoAtracacaoId"
											autocomplete="acPedidoAtracacaoFilter"
											clearfn="setClearPedidoAtracacaoId(theClearFunc)"
											setfn="setTextPedidoAtracacaoId(theSetFunc)" 
											field-required="true"/>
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
										ng-click="lFiltro.limparFiltro();">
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
					<legend><co:localization key='manutenirPlanoAtracacao' /></legend>			
					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn pull-left" data-toggle="tooltip" data-placement="bottom" ng-click="lPainel.ativar('detalhar');" title="<co:localization key='buttonDetalhar' />">
							<i class="fa fa-list fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"
							data-whatever="@twbootstrap" ng-click="lPainel.ativar('incluir', entidade);"
							title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							 ng-click="lPainel.ativar('alterar');">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" 
							 title="<co:localization key='buttonExcluir' />"
							 ng-click="lPainel.ativar('excluir');">
							<i class="fa fa-times fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" 
							 title="Informar Acordo"
							 ng-click="prepareValidarAcordo()">
							<i class="fa fa-check-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							title="<co:localization key='titleImportarArquivoCsv' />"
							data-ng-click="showPopupCsvAtualizacao()">
							<i class="fa fa-upload fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							title="Cobranças Navio"
							data-ng-click="calcularCobrancasNavio()">
							<i class="fa fa-calculator fa-lg"></i>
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
					<legend>Item Plano Atracação</legend>
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"title="<co:localization key='buttonIncluir' />"
							data-ng-click="lPainelItemPlano.ativar('incluir', preparaItem('incluir'))">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							 data-ng-click="lPainelItemPlano.ativar('alterar', preparaItem('alterar'))">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" title="<co:localization key='buttonExcluir' />"
							 data-ng-click="lPainelItemPlano.ativar('excluir', preparaItem('excluir'))">
							<i class="fa fa-times fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"	data-placement="bottom" title="<co:localization key='buttonCarregarFormato' />"
							 data-ng-click="lPainelItemPlano.ativar('carregar')">
							<i class="fa fa-spinner fa-lg"></i>
						</button>
						
					</div>
				
					<div id="gridOptionsItemPlano" ui-grid="gridOptionsItemPlano" ui-grid-exporter ui-grid-selection ui-grid-resize-columns ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					  <button ng-disabled="lFiltroItemPlano.page() == 0" data-ng-click="filtrarItemPlano(false)" type="button" class="btn btn-primary btn-xs"><span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/></button>
					  <label>{{lFiltroItemPlano.page() + 1}}</label>
					  <button ng-disabled="gridOptionsItemPlano.data.length < 20" data-ng-click="filtrarItemPlano(true)" type="button" class="btn btn-primary btn-xs"><co:localization key="labelProximo"/> <span aria-hidden="true">&rarr;</span></button>
					  <div class="apl-tf-grd pull-right"><co:localization key="labelNroRegistros"/>: <span>{{gridOptionsItemPlano.data.length}}</span></div>
					</footer>
				</fieldset>	
						
			</div>
		</div>				
	</div>
</div>
<div>
	<%@include file="CadastrarPlanoAtracacao.jsp" %>
	<%@include file="CadastrarItemPlanoAtracacao.jsp" %>
	<%@include file="InformarAcordo.jsp" %>
	<%@include file="PopupCsvAtualizacao.jsp" %>
</div>

