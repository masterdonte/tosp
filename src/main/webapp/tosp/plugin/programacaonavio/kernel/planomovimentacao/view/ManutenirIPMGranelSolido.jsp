
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ExMarcasNcmsGranel"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModal"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModalDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.product.alm.nucleus.generic.padroes.ncm.model.NCM"%>
<%@page import="tosp.product.alm.nucleus.generic.padroes.ncm.model.NCMDTO"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaDTO"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.area.model.AreaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.area.model.Area"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.area.model.Area.KDTipo"%>

<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoCliente"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoClienteDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamento"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomovimentacao.model.ItemPlanoMovimentacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomovimentacao.model.ItemPlanoMovimentacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolido"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDEstado"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoDTO"%>

<%@page language="java" contentType="text/html; charset=ISO8859-1" pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags" %>

<script type="text/javascript">

	var KDLink = {
		"kdIncluir" 		: "<c:url value='/ManutenirIPMGranelSolido/incluir' />",
		"kdAlterar" 		: "<c:url value='/ManutenirIPMGranelSolido/alterar' />",
		"kdExcluir" 		: "<c:url value='/ManutenirIPMGranelSolido/delete' />",
		"kdFiltrar" 		: "<c:url value='/ManutenirIPMGranelSolido/filtrar' />",
		
		"kdValidarPlano"   			: "<c:url value='/TratarPlanoMovimentacao/validar'/>",
		"kdAprovarPlano"   			: "<c:url value='/TratarPlanoMovimentacao/aprovar'/>",
		"kdReprovarPlano"   		: "<c:url value='/TratarPlanoMovimentacao/reprovar'/>",
		"kdProcessarPlano"   		: "<c:url value='/TratarPlanoMovimentacao/processar'/>",
		
		"kdIncluirSequenciamento" : "<c:url value='/ManutenirIPMGSSequenciamento/incluir' />",
	    "kdExcluirSequenciamento" : "<c:url value='/ManutenirIPMGSSequenciamento/delete' />",
	    "kdAlterarSequenciamento" : "<c:url value='/ManutenirIPMGSSequenciamento/alterar' />",
		"kdFiltrarSequenciamento" : "<c:url value='/ManutenirIPMGSSequenciamento/filtrar' />",

		"kdIncluirSequenciamentoCliente" : "<c:url value='/ManutenirIPMGSSequenciamentoCliente/incluir' />",
	    "kdExcluirSequenciamentoCliente" : "<c:url value='/ManutenirIPMGSSequenciamentoCliente/delete' />",
		"kdFiltrarSequenciamentoCliente" : "<c:url value='/ManutenirIPMGSSequenciamentoCliente/filtrar' />",
		
		"kdBuscarPedidoAtracacao"   : "<c:url value='/ManutenirPedidoAtracacao/filtrar'/>",
		"kdListarOperacoesModais"		: "<c:url value='/ConfiguracaoEmap/buscarOperacaoModalEmbarqueOuDescarga'/>",	
		"kdBuscarMarcasNCM"  : "<c:url value='/ManutenirPedidoAtracacao/filtrarMarcasNCMGranel' />", 
		"kdFiltrarOperadorItem"   : "<c:url value='/ManutenirOperadorModal/filtrar' />",
		"kdBuscarClientePedido": "<c:url value='/ManutenirPedidoAtracacao/filtrarClientesDoPedido' />",
		"kdBuscarGrupoMercadoria": "<c:url value='/Mercadoria/buscarGrupoMercadoria' />",
		"kdBuscarMercadoria": "<c:url value='/Mercadoria/buscar' />",
		"kdBuscarArea": "<c:url value='/ManutenirArea/filtrar' />",
		
	};
		
	var KDEntity = {
		"kdName" 				  			: "<%=IPMGranelSolidoDTO.class.getName()%>",
		"kdSimpleName" 			    		: "<%=IPMGranelSolidoDTO.class.getSimpleName()%>",
		"kdNameItemPlanoMovimentacao" 		: "<%=ItemPlanoMovimentacaoDTO.class.getName()%>",
		"kdSimpleNameItemPlanoMovimentacao" : "<%=ItemPlanoMovimentacaoDTO.class.getSimpleName()%>",
		"kdNamePlanoMovimentacao" 			: "<%=PlanoMovimentacaoDTO.class.getName()%>",
		"kdSimpleNamePlanoMovimentacao" 	: "<%=PlanoMovimentacaoDTO.class.getSimpleName()%>",
		"kdItemPedidoAtracacao"	   			: "<%=ItemPedidoAtracacaoDTO.class.getName()%>",	
		"kdNamePedidoAtracacao"				: "<%=PedidoAtracacaoDTO.class.getName()%>",
		"kdSimpleNamePedidoAtracacao"		: "<%=PedidoAtracacaoDTO.class.getSimpleName()%>",
		"kdNameNCM"							: "<%=NCMDTO.class.getSimpleName()%>",
		"kdNameOperadorModal" 	    		: "<%=OperadorModalDTO.class.getSimpleName()%>",
		"kdNameSequenciamento"     			: "<%=IPMGSSequenciamentoDTO.class.getName()%>",		
		"kdSimpleNameSequenciamento"		: "<%=IPMGSSequenciamentoDTO.class.getSimpleName()%>",
		"kdNameSequenciamentoCliente"     	: "<%=IPMGSSequenciamentoClienteDTO.class.getName()%>",		
		"kdSimpleNameSequenciamentoCliente"	: "<%=IPMGSSequenciamentoClienteDTO.class.getSimpleName()%>",
		"kdNameGrupoMercadoria"     		: "<%=GrupoMercadoriaDTO.class.getName()%>",
		"kdNameMercadoria"	   				: "<%=MercadoriaDTO.class.getName()%>",	
		"kdNameArea"	   					: "<%=AreaDTO.class.getName()%>",
		"kdNameExMarcasNcmsGranel"	   		: "<%=ExMarcasNcmsGranel.class.getName()%>",		
	};
	
	var KDMessage = {
		"kdGrupoNCMSelecionePedido" : "<co:localization key='labelMensagemSelecioneEntidade' />",
		"kdSelecionarPlanoMovimentacao" : "<co:localization key='labelMensagemSelecionePlanoMovimentacao' />",
		"kdSelecionarSequenciamento" : "<co:localization key='labelSelecionarSequenciamento' />",
		"kdSucessoValidarPlano"              : "<co:localization key='labelMensagemValidacaoPlano' />",
		"kdSucessoAprovarPlano"              : "<co:localization key='labelMensagemAprovacaoPlano' />",
	};	
	
	var KDView = {
		"kdName"			: "<%= IPMGranelSolido.class.getSimpleName() %>",
		"kdFilter" 			: "<%= IPMGranelSolido.class.getSimpleName() %>",
		"kdFilterPedidoAtracacao"    : "<%= PedidoAtracacao.class.getSimpleName() %>",
		"kdFilterItemPedidoAtracacao"    : "<%= ItemPedidoAtracacao.class.getSimpleName() %>",
		"kdFilterNCM"    : "<%= NCM.class.getSimpleName() %>",
		"kdFilterOperadorModal" 	 : "<%= OperadorModal.class.getSimpleName() %>",
		"kdFilterSequenciamento": "<%=IPMGSSequenciamento.class.getSimpleName()%>",
		"kdFilterSequenciamentoCliente": "<%=IPMGSSequenciamentoCliente.class.getSimpleName()%>",		
		"kdFilterGrupoMercadoria" 	 : "<%= GrupoMercadoria.class.getSimpleName() %>",	
		"kdFilterMercadoria"    : "<%= Mercadoria.class.getSimpleName() %>",
		"kdFilterArea"    : "<%= Area.class.getSimpleName() %>",
	};
	
	var KDFilterParams = {"pedidoAtracacaoId": "",};
	var KDFilterParamsPedidoAtracacao = {"nomeNavio" : "", "estadoDiferenteDe" : "<%=PedidoAtracacao.KDEstado.kdCancelado.ordinal()%>" };
 	var KDFilterParamsOperadorModalPedidoAtracacao  = {"nome" : "", "modal" : "<%= KDModal.kdPortuario.ordinal() %>"};
 	var KDFilterParamsMarcasNCM = {"pedidoAtracacaoId":""};
 	var KDFilterParamsSequenciamento = { "itemPlanoMovimentacaoId"    : "" };
 	var KDFilterParamsSequenciamentoCliente = { "ipmgsSequenciamentoId"    : "" };
 	var KDFilterParamsGrupoMercadoria = { "nroGrupo"    : "", "transporteMovimentoId": "" };
 	var KDFilterParamsMercadoria = { "grupoMercadoriaId"    : "" };
 	var KDFilterParamsArea = { "tipo"    : "<%= KDTipo.kdTransporte.ordinal() %>" };
 	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelEstado' />", field : "viewestado"},
		{name : "<co:localization key='labelEta_PedidoAtracacao' />", field : "viewpedidoAtracacaoId"},
		{name : "<co:localization key='labelOperacaoModal' />", field : "viewoperacaoModal"},
		{name : "<co:localization key='labelPorao' />", field : "porao"},
		{name : "<co:localization key='labelPeso' /> (Kg)", field : "peso", cellFilter: 'number'},		
		{name : "<co:localization key='labelNCM' />", field : "viewncmId"},
		{name : "<co:localization key='labelMarca' />", field : "marca"},
	];	

 	var KDColumnsDefsSequenciamento = [
		{name : "<co:localization key='labelID' />", field : "id"},
		{name : "<co:localization key='labelPeso' /> (Kg)", field : "peso", cellFilter: 'number'},
   		{name : "<co:localization key='labelSequencia' />", field : "sequencia"},
  	 	{name : "<co:localization key='labelFila' />", field : "fila"},
  	 	{name : "<co:localization key='labelDeslocamento' />", field : "deslocamento"},
   		{name : "<co:localization key='labelOperadorModal' />", field : "viewoperadorModalId"}, 	 
   ];

 	var KDColumnsDefsSequenciamentoCliente = [
		{name : "<co:localization key='labelID' />", field : "id"},
		{name : "<co:localization key='labelPeso' /> (Kg)", field : "peso", cellFilter: 'number'},
   		{name : "<co:localization key='labelGrupoMercadoria' />", field : "viewGrupoMercadoriaId"},
   		{name : "<co:localization key='labelCliente' />", field : "viewClienteId"},
	];

 	$('.money2').mask("#.##0,00", {reverse: true});
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4>
					<co:localization key='manutenirPlanoMovimentacao' />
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
										<label><co:localization key='labelPedidoAtracacao' />:</label>
											<angucomplete id="edxPedidoAtracacao"
											placeholder="<co:localization key='labelBuscarPedidoAtracacao'/>"
											selectedattribute="filterpedidoAtracacaoId"
											autocomplete="autocompletePedidoAtracacao"
											clearfn="setClearPedidoAtracacaoFunc(theClearFunc)"
											field-required="true"
											setfn="setTextPedidoAtracacaoFunc(theSetFunc)" />
									</div>
								</td>
							</tr>


						</table>
						<table class="apl-btflt-ap">
							<tr>
								<td>
									<button type="button" id="ncm_limpar"
										class="btn btn-warning pull-right" data-toggle="tooltip"
										data-placement="bottom"
										title="<co:localization key='buttonLimpar' />"
										ng-click="limparTodasAsGrids();">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" id="pedidoatracacao_pesquisar"
										class="btn btn-success pull-right" data-toggle="tooltip"
										data-placement="bottom"
										title="<co:localization key='buttonPesquisar' />"
										ng-click="pesquisarPlano()">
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
								<td>
									<!--  botão do relatório vermelho  -->
									<tosp:buttonReport />
									<!--  fim botão do relatório vermelho  -->
								</td>								

								
							</tr>
						</table>
					</fieldset>
				</div>
			</form>
			<div>
			
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend>
						<co:localization key='manutenirPlanoMovimentacao' />
					</legend>
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap"
							ng-click="lPainel.ativar('incluir', entidade);"
							title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom"
							title="<co:localization key='buttonAlterar' />"
							ng-click="ativarPainelEditarExcluir('alterar');">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom"
							title="<co:localization key='buttonExcluir' />"
							ng-click="ativarPainelEditarExcluir('excluir');">
							<i class="fa fa-times fa-lg"></i>
						</button>
						
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom"
							title="<co:localization key='buttonValidar' />"
							ng-click="popupValidarPlano();">
							<i class="fa fa-check fa-lg"></i>
						</button>
						
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom"
							title="<co:localization key='buttonAprovar' />"
							ng-click="popupAprovarPlano();">
							<i class="fa fa-thumbs-up fa-lg"></i>
						</button>
						
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom"
							title="<co:localization key='buttonReprovar' />"
							ng-click="popupReprovarPlano();">
							<i class="fa fa-thumbs-down fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom"
							title="<co:localization key='buttonProcessarPlano' />"
							ng-click="popupProcessarPlano();">
							<i class="fa fa-cogs fa-lg"></i>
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
					<co:localization key='labelIPMGSSequenciamento' />
				</legend>
				<div class="apl-c-grid pull-left">
					<div class="pull-left" style="margin-top: 15px;">
						<div class="row">
							
							<div class="col-xs-6">
								<input type="text" ng-model="entidadeSequenciamento.sequencia"
									maxlength="25"
									placeholder="<co:localization key='labelSequencia'/>"
									class="form-control input-sm ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength">
							</div>
							
							<div class="col-xs-6">
								<input id="edInitialPesoSeq" type="text"
									ng-model="entidadeSequenciamento.peso" maxlength="25"
									placeholder="<co:localization key='labelPeso'/>"									
									class="form-control input-sm ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength money2">
							</div>
							
						</div>
						
					</div>
					<div class="apl-bt-grd-tbs pull-right"
						style="width: 250px; padding-top: 12px;">
						
						<button type="button" class="btn" data-toggle="tooltip"
							ng-click="incluirSequenciamento()"
							data-placement="bottom" title="" data-original-title="Incluir">
							<i class="fa fa-arrow-down fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							ng-click="excluirSequenciamento()"
							data-placement="bottom" title="" data-original-title="Excluir">
							<i class="fa fa-arrow-up fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							ng-click="lPainelSequenciamento.ativar('alterar')"
							data-placement="bottom" title="" data-original-title="Alterar">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>						
						<button type="button" class="btn" data-toggle="tooltip"
							ng-click="lPainelSequenciamento.ativar('carregar')"
							data-placement="bottom" title="" data-original-title="Carregar">
							<i class="fa fa-spinner fa-lg"></i>
						</button>
					</div><!-- Aqui encerra a grid que contÃ©m os botÃµes de sequenciamento -->
				</div>
			</fieldset>

			<fieldset class="apl-fldset-flt apl-group-grdv clearfix">

				<div class="apl-panel-btns pull-right"></div>

				<div id="gridOptionsSequenciamento"
					data-ui-grid="gridOptionsSequenciamento" data-ui-grid-exporter
					data-ui-grid-selection data-ui-grid-resize-columns
					data-ui-grid-move-columns class="grid pull-left"></div>
				<footer class="apl-f-gdr pull-left">
					<button data-ng-disabled="lFiltroSequenciamento.page() == 0"
						data-ng-click="lFiltroSequenciamento.filtrar(false)" type="button"
						class="btn btn-primary btn-xs">
						<span aria-hidden="true">&larr;</span>
						<co:localization key="labelAnterior" />
					</button>
					<label>{{lFiltroSequenciamento.page() + 1}}</label>
					<button data-ng-disabled="gridOptionsSequenciamento.data.length < 20"
						data-ng-click="lFiltroSequenciamento.filtrar(true)" type="button"
						class="btn btn-primary btn-xs">
						<co:localization key="labelProximo" />
						<span aria-hidden="true">&rarr;</span>
					</button>
					<div class="apl-tf-grd pull-right">
						<co:localization key="labelNroRegistros" />
						: <span>{{gridOptionsSequenciamento.data.length}}</span>
					</div>
				</footer>
			
			</fieldset>
			
			
				<fieldset class="apl-fldset-flt clearfix">
					<legend class="ajt-legend">
						<co:localization key='labelIPMGSSequenciamentoCliente' />
					</legend>
					<div class="apl-c-grid pull-left">
						<div class="pull-left" style="margin-top: 15px;">
							<div class="row">
								
								<div class="col-xs-3">
								<label><co:localization key='labelPeso'/> (Kg):</label>	
									<input id="edInitialPesoCliente" type="text" ng-model="entidadeSequenciamentoCliente.peso"
										maxlength="25"
										placeholder="<co:localization key='labelPeso'/>"
										ng-enter="lPainelSequenciamentoCliente.ativar('incluir')"
										class="form-control input-sm ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength money2">
								</div>	
								
								<div class="col-xs-6">
									<label><co:localization key='labelGrupoMercadoria' />:</label>											
									<angucomplete id="edxGrupoMercadoria"
										placeholder="<co:localization key='labelBuscarGrupoMercadoria'/>"
										selectedattribute="entidadeSequenciamentoCliente.grupoMercadoriaId"
										autocomplete="autocompleteGrupoMercadoria"
										clearfn="setClearGrupoMercadoriaFunc(theClearFunc)"
										setfn="setTextGrupoMercadoriaFunc(theSetFunc)" 
										/>
									 
								</div>
								
								<div class="col-xs-3">
																				
									<label><co:localization key='labelMercadoria' />:</label>

									<select id="selectMercadoria"
										ng-model="entidadeSequenciamentoCliente.mercadoriaId" class="form-control"
										ng-options="item.id as item.nome for item in Mercadorias"
										></select>
									 
								</div>
								
							</div>
							
						</div>
						<div class="apl-bt-grd-tbs pull-right"
							style="width: 250px; padding-top: 20px;">
							
							<button type="button" class="btn" data-toggle="tooltip"
								ng-click="incluirSequenciamentoCliente()"
								data-placement="bottom" title="" data-original-title="Incluir">
								<i class="fa fa-arrow-down fa-lg"></i>
							</button>
							<button type="button" class="btn" data-toggle="tooltip"
								ng-click="excluirSequenciamentoCliente()"
								data-placement="bottom" title="" data-original-title="Excluir">
								<i class="fa fa-arrow-up fa-lg"></i>
							</button>
							<button type="button" class="btn" data-toggle="tooltip"
								ng-click="lPainelSequenciamentoCliente.ativar('carregar')"
								data-placement="bottom" title="" data-original-title="Carregar">
								<i class="fa fa-spinner fa-lg"></i>
							</button>
						</div>
					</div>
				</fieldset>
	
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
	
					<div class="apl-panel-btns pull-right"></div>
	
					<div id="gridOptionsSequenciamentoCliente"
						data-ui-grid="gridOptionsSequenciamentoCliente" data-ui-grid-exporter
						data-ui-grid-selection data-ui-grid-resize-columns
						data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
						<button data-ng-disabled="lFiltroSequenciamentoCliente.page() == 0"
							data-ng-click="lFiltroSequenciamentoCliente.filtrar(false)" type="button"
							class="btn btn-primary btn-xs">
							<span aria-hidden="true">&larr;</span>
							<co:localization key="labelAnterior" />
						</button>
						<label>{{lFiltroSequenciamentoCliente.page() + 1}}</label>
						<button data-ng-disabled="gridOptionsSequenciamentoCliente.data.length < 20"
							data-ng-click="lFiltro.filtrar(true)" type="button"
							class="btn btn-primary btn-xs">
							<co:localization key="labelProximo" />
							<span aria-hidden="true">&rarr;</span>
						</button>
						<div class="apl-tf-grd pull-right">
							<co:localization key="labelNroRegistros" />
							: <span>{{gridOptionsSequenciamentoCliente.data.length}}</span>
						</div>
					</footer>
				
				</fieldset>
	</div>

</div>

</div>

</div>


<div>
	<%@include file="ProcessarPlanoMovimentacao.jsp"%>
	<%@include file="CadastrarPlanoMovimentacao.jsp"%>
	<%@include file="ValidarPlanoMovimentacao.jsp"%>
	<%@include file="AprovarPlanoMovimentacao.jsp"%>
	<%@include file="ReprovarPlanoMovimentacao.jsp"%>	
	<%@include file="AlterarIPMGSSequenciamento.jsp"%>
	
</div>
