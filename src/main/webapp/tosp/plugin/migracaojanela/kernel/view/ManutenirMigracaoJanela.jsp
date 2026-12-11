<%@page import="tosp.plugin.comun.generic.parametrizacao.model.UsuarioEmapDTO"%>
<%@page import="tosp.product.alm.management.age.kernel.transportebuffer.model.TransporteBufferDTO"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimentoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela"%>
<%@page import="tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaDTO"%>
<%@page import="tosp.plugin.migracaojanela.kernel.model.MigracaoJanela"%>
<%@page import="tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaTransporteDTO"%>
<%@page import="tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaTransporte"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaDTO"%>

<%@page language="java" contentType="text/html; charset=ISO8859-1" pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags" %>

<script type="text/javascript">
	
	var KDMessage = {
		"kdSelecioneMigracaoJanela" : "<co:localization key='msgSelecioneRegistro' />",
		"kdMsgSelecioneRegistroTransporte" : "<co:localization key='msgSelecioneRegistroTransporte' />",
	};
	
	var KDLink = {
		"kdIncluir" 			      : "<c:url value='/ManutenirMigracaoJanela/incluir' />",
		"kdAlterar" 			      : "<c:url value='/ManutenirMigracaoJanela/alterar' />",
		"kdFiltrar" 			      : "<c:url value='/ManutenirMigracaoJanela/filtrar' />",							
		"kdBuscarViagem"   		      : "<c:url value='/NavioMovimento/buscar'/>",
		"kdBuscarOperacaoJanela"      : "<c:url value='/ManutenirOperacaoJanela/filtrar'/>",
		"kdBuscarGrupoMercadoria"     : "<c:url value='/Mercadoria/buscarGrupoMercadoria'/>",
		"kdBuscarCliente"		      : "<c:url value='/ManutenirCliente/filtrar'/>",
		"kdBuscarVeiculosOJO"	  	  : "<c:url value='/ManutenirMigracaoJanela/listarVeiculosOJO'/>",
		"kdIncluirVeiculoOJD" 	  	  : "<c:url value='/ManutenirMigracaoJanela/incluirVeiculoOJD' />",
		"kdListarVeiculosOJD"     	  : "<c:url value='/ManutenirMigracaoJanela/listarVeiculosOJD' />",
		"kdBuscarPerfisUsuarioLogado" : "<c:url value='/ConfiguracaoEmap/buscarPerfisUsuario' />",		
	};
		
	var KDEntity = {
		"kdName" 				  			   : "<%=MigracaoJanelaDTO.class.getName()%>",
		"kdSimpleName" 			    		   : "<%=MigracaoJanelaDTO.class.getSimpleName()%>",
		"kdNameMigracaoJanelaTransporte" 	   : "<%=MigracaoJanelaTransporteDTO.class.getName()%>",
		"kdSimpleNameMigracaoJanelaTransporte" : "<%=MigracaoJanelaTransporteDTO.class.getSimpleName()%>",
		"kdNameViagem"     					   : "<%=NavioMovimentoDTO.class.getName()%>",
		"kdNameCliente"     				   : "<%=ClienteDTO.class.getName()%>",
		"kdNameOperacaoJanela"	   			   : "<%=OperacaoJanelaDTO.class.getName()%>",
		"kdNameGrupoMercadoria"				   : "<%=GrupoMercadoriaDTO.class.getName()%>",
		"kdNameTransporteBuffer"			   : "<%=TransporteBufferDTO.class.getName()%>",
		"kdNameUsuarioEmap"	 	       		   : "<%=UsuarioEmapDTO.class.getSimpleName()%>",
	};
	
	var KDView = {
		"kdName"						   : "<%= MigracaoJanela.class.getSimpleName() %>",
		"kdFilter" 						   : "<%= MigracaoJanela.class.getSimpleName() %>",
		"kdNameMigracaoJanelaTransporte"   : "<%= MigracaoJanelaTransporteDTO.class.getSimpleName() %>",
		"kdFilterMigracaoJanelaTransporte" : "<%= MigracaoJanelaTransporte.class.getSimpleName() %>",	
		"kdFilterViagem" 			       : "<%= NavioMovimento.class.getSimpleName() %>",
		"kdFilterOperacaoJanela"           : "<%= OperacaoJanela.class.getSimpleName() %>",
		"kdFilterCliente"    		       : "<%= ClienteDTO.class.getSimpleName() %>",
		"kdFilterGrupoMercadoria"          : "<%= GrupoMercadoria.class.getSimpleName()  %>",
		
	};
	
	var KDFilterParams 						   = {"transporteMovimentoId": "", "operacaoJanelaId": "",};
	var KDFilterParamsViagem     		       = {"nome" : ""};
	var KDFilterParamsOperacaoJanelaOrigem     = { "transporteMovimentoId"    : "", "operadorModalId" : ""};
	var KDFilterParamsOperacaoJanelaDestino    = { "transporteMovimentoId"    : "", "operadorModalId" : "", "estado" : "<%= OperacaoJanela.KDEstado.kdEmOperacao.ordinal() %>"  };
	var KDFilterParamsGrupoMercadoria          = { "id"    : "" };	
 	var KDFilterParamsMigracaoJanelaTransporte = { "migracaoJanelaId"    : "", "janelaDestinoId" : "" };
 	
 	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelNavio' />", field : "viewTransporteMovimentoId"},
		{name : "<co:localization key='labelOperacaoJanelaOrigem' />", field : "viewOperacaoJanelaOrigemId"},
		{name : "<co:localization key='labelOperacaoJanelaDestino' />", field : "viewOperacaoJanelaDestinoId"},
		{name : "<co:localization key='labelOperacaoJanelaGMOrigem' />", field : "viewGrupoMercadoriaOrigemId"},
		{name : "<co:localization key='labelOperacaoJanelaGMDestino' />", field : "viewGrupoMercadoriaDestinoId"},
	
	];	

 	var KDColumnsDefsMigracaoJanelaTransporte = [
		{name : "<co:localization key='labelID' />", field : "id"},
		{name : "<co:localization key='labelTransporte' />", field : "viewTransporteId"},
   		{name : "<co:localization key='labelMotorista' />", field : "viewMotoristaId"},
  	 	{name : "<co:localization key='labelAgendamentoId' />", field : "agendamentoId"},
  	 	{name : "<co:localization key='labelTransporteMovimentoId' />", field : "transporteMovimentoId"},	 
   ];

 	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4>
					<co:localization key='labelManutenirMigracaoJanela' />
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
						<table class="apl-tbl-ap">
							<tr class="form-group">
								<td colspan="2">
									<div style="width: 408px;">
										<label><co:localization key='labelTransporteMovimento' />:</label>
											<angucomplete id="edxViagem"
											placeholder="<co:localization key='labelBuscarViagem'/>"
											selectedattribute="filtertransporteMovimentoId"
											autocomplete="autocompleteViagem"
											clearfn="setClearViagemFunc(theClearFunc)"
											field-required="true"
											setfn="setTextViagemFunc(theSetFunc)" />
									</div>
								</td>
							</tr>


						</table>
						<table class="apl-btflt-ap">
							<tr>
								<td>
									<button type="button" id="migracaojanela_limpar"
										class="btn btn-warning pull-right" data-toggle="tooltip"
										data-placement="bottom"
										title="<co:localization key='buttonLimpar' />"
										ng-click="limparTodasAsGrids();">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" id="migracaojanela_pesquisar"
										class="btn btn-success pull-right" data-toggle="tooltip"
										data-placement="bottom"
										title="<co:localization key='buttonPesquisar' />"
										ng-click="filtrarPrincipal()">
										<i class="fa fa-search"></i>
									</button>
								</td>
								<td>
									<button type="button" id="ncm_ajuda"
										class="btn btn-primary pull-right" data-toggle="tooltip"
										data-placement="bottom"
										title="<co:localization key='buttonAjuda' />">
										<i class="fa fa-question-circle"></i>
									</button>
								</td>															
							</tr>
						</table>
					</fieldset>
				</div>
			</form>
			<div>
			
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend>
						<co:localization key='labelMigracaoJanela' />
					</legend>
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap"
							ng-click="lPainel.ativar('incluir', entidade);"
							title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>												
					</div>

					<div id="grid1" data-ui-grid="gridOptions" data-ui-grid-exporter
						data-ui-grid-selection data-ui-grid-resize-columns
						data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
						<button data-ng-disabled="lFiltro.page() == 0"
							data-ng-click="lFiltro.filtrar(false)" type="button"
							class="btn btn-primary btn-xs">
							<span aria-hidden="true">&larr;</span>
							<co:localization key="labelAnterior" />
						</button>
						<label>{{lFiltro.page() + 1}}</label>
						<button data-ng-disabled="gridOptions.data.length < 20"
							data-ng-click="lFiltro.filtrar(true)" type="button"
							class="btn btn-primary btn-xs">
							<co:localization key="labelProximo" />
							<span aria-hidden="true">&rarr;</span>
						</button>
						<div class="apl-tf-grd pull-right">
							<co:localization key="labelNroRegistros" />
							: <span>{{gridOptions.data.length}}</span>
						</div>
					</footer>
			
			</fieldset>

			<fieldset class="apl-fldset-flt clearfix">
				
				<legend class="ajt-legend">
					<co:localization key='labelMigracaoJanelaTransporte' />
				</legend>
				
				<div class="apl-c-grid pull-left">
					<div class="pull-left" style="margin-top: 15px;">
						<div class="row">
							<div class="col-xs-5">
								<label><co:localization key='labelTransporte' />*:</label>													
								<select ng-model="filtertransporteBuffer" class="form-control" style="width:auto" 
								ng-options="v.nomeTransporte for v in veiculos track by v.id"></select>									
							</div>																	
						</div>
					</div>
					<div class="apl-bt-grd-tbs pull-right" style="width: 250px; padding-top: 40px;">								
						<button type="button" class="btn" data-toggle="tooltip"
							ng-click="incluirMigracaoJanelaTransporte()"
							data-placement="bottom" title="" data-original-title="Incluir">
							<i class="fa fa-arrow-down fa-lg"></i>
						</button>		
						<button type="button" class="btn" data-toggle="tooltip"
							ng-click="lPainelMigracaoJanelaTransporte.ativar('carregar')"
							data-placement="bottom" title="" data-original-title="Carregar">
							<i class="fa fa-spinner fa-lg"></i>
						</button>					
					</div>
				</div><!-- Aqui encerra a grid que contem os botoees de sequenciamento <div class="apl-panel-btns pull-right"></div> -->								

				<div id="gridOptionsMigracaoJanelaTransporte"
					data-ui-grid="gridOptionsMigracaoJanelaTransporte" data-ui-grid-exporter
					data-ui-grid-selection data-ui-grid-resize-columns
					data-ui-grid-move-columns class="grid pull-left"></div>
				<footer class="apl-f-gdr pull-left">
					<button data-ng-disabled="lFiltroMigracaoJanelaTransporte.page() == 0"
						data-ng-click="lFiltroMigracaoJanelaTransporte.filtrar(false)" type="button"
						class="btn btn-primary btn-xs">
						<span aria-hidden="true">&larr;</span>
						<co:localization key="labelAnterior" />
					</button>
					<label>{{lFiltroSequenciamento.page() + 1}}</label>
					<button data-ng-disabled="gridOptionsMigracaoJanelaTransporte.data.length < 20"
						data-ng-click="lFiltroMigracaoJanelaTransporte.filtrar(true)" type="button"
						class="btn btn-primary btn-xs">
						<co:localization key="labelProximo" />
						<span aria-hidden="true">&rarr;</span>
					</button>
					<div class="apl-tf-grd pull-right">
						<co:localization key="labelNroRegistros" />
						: <span>{{gridOptionsMigracaoJanelaTransporte.data.length}}</span>
					</div>
				</footer>
			
			</fieldset>
			
	</div>

</div>

</div>

</div>


<%@include file="CadastrarMigracaoJanela.jsp"%>

