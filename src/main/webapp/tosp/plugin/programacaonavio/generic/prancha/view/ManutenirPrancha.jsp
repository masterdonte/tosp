<%@page import="tosp.plugin.programacaonavio.generic.prancha.model.PranchaFluxoGrupoDTO"%>
<%@page import="tosp.plugin.programacaonavio.generic.prancha.model.PranchaFluxoGrupo"%>
<%@page import="tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimento"%>
<%@page import="tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimentoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModalDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.padroes.ncm.model.NCMDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.padroes.ncm.model.NCM"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModal"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo"%>
<%@page import="tosp.plugin.programacaonavio.generic.prancha.model.Prancha"%>
<%@page import="tosp.plugin.programacaonavio.generic.prancha.model.PranchaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var KDLink = {
		"kdIncluir" 			    : "<c:url value='/ManutenirPrancha/incluir' />",
		"kdAlterar" 			    : "<c:url value='/ManutenirPrancha/alterar' />",
		"kdExcluir" 			    : "<c:url value='/ManutenirPrancha/delete' />",
		"kdFiltrar" 			    : "<c:url value='/ManutenirPrancha/filtrar' />",	
 		"kdListarTipoMovimento"     : "<c:url value='/ManutenirTipoMovimento/filtrar'/>",
 		"kdBuscarOperadorModal"		: "<c:url value='/ManutenirOperadorModal/filtrar' />",		
		"kdBuscarNCM"				: "<c:url value='/ManutenirNCM/filtrar' />",
		"kdBuscarFluxoGrupo"        : "<c:url value='/ManutenirFluxoGrupo/filtrar' />",
		"kdIncluirPranchaFluxoGrupo": "<c:url value='/ManutenirPrancha/incluirPranchaFluxoGrupo' />",		
		"kdExcluirPranchaFluxoGrupo": "<c:url value='/ManutenirPrancha/deletarPranchaFluxoGrupo' />",		
		"kdFiltrarPranchaFluxoGrupo": "<c:url value='/ManutenirPrancha/filtrarPranchaFluxoGrupo' />",		
	};
		
	var KDEntity = {
		"kdName" 						: "<%=PranchaDTO.class.getName()%>",		
		"kdSimpleName" 					: "<%=PranchaDTO.class.getSimpleName()%>",
		"kdNameFluxoGrupo"				: "<%=FluxoGrupoDTO.class.getSimpleName()%>",
		"kdNameOperadorModal"			: "<%=OperadorModalDTO.class.getSimpleName()%>",
		"kdNameNCM"						: "<%=NCMDTO.class.getSimpleName()%>",
		"kdNameTipoMovimento"			: "<%=TipoMovimentoDTO.class.getSimpleName()%>",
		"kdNameFluxoGrupo"              : "<%=FluxoGrupoDTO.class.getSimpleName()%>",
		"kdNamePranchaFluxoGrupo"       : "<%=PranchaFluxoGrupoDTO.class.getName()%>",
			
	};
	
	var KDMessage = {
		"kdSelecionarPrancha"              : "<co:localization key='selecioneUmRegistro' />",
		"kdSelecionarPranchaFluxoGrupo"    : "<co:localization key='selecioneUmRegistro' />",
		"kdmsgExclusaoRealizadaComSucesso" : "<co:localization key='kdmsgExclusaoRealizadaComSucesso' />",
		"kdmsgOperacaoRealizadaComErro"    :  "<co:localization key='msgOperacaoRealizadaComErro' />",
	};	
	
	var KDView = {
		"kdName"					: "<%= Prancha.class.getSimpleName() %>",
		"kdFilter" 					: "<%= Prancha.class.getSimpleName() %>",
		"kdFilterFluxoGrupo" 		: "<%= FluxoGrupo.class.getSimpleName() %>",
		"kdFilterOperadorModal"	    : "<%= OperadorModal.class.getSimpleName() %>",
		"kdFilterNCM"               : "<%= NCM.class.getSimpleName() %>",
		"kdFilterPedidoAtracacao"   : "<%= PedidoAtracacao.class.getSimpleName() %>",
		"kdFilterTipoMovimento"     : "<%= TipoMovimento.class.getSimpleName() %>",
		"kdPranchaFluxoGrupo"       : "<%= PranchaFluxoGrupo.class.getSimpleName() %>",
		"kdFilterPranchaFluxoGrupo" : "<%= PranchaFluxoGrupo.class.getSimpleName() %>",
	
	};
	
	var KDFilterParams = {
		"tipoMovimentoId" 	: "",
		"carga" 			: "",
		"categoria" 		: "",
		"modalidade" 		: "",		
		"operadorModalId" 	: "",
		"ncmId" 			: "",		
	};

 	var KDFilterParamsTipoMovimento = {"nome" 			: "",};
	var KDFilterParamsOperadorModal   = {"nome" : "",        "modal" : "<%= KDModal.kdPortuario.ordinal() %>"};
 	var KDFilterParamsNCM = {"descricao" : "",};
 	var KDFilterParamsFluxoGrupo = {"nome": ""};
 	var KDFilterParamsPranchaFluxoGrupo = {"nome" : ""};

	var KDColumnsDefs = [
		{name : "<co:localization key='labelTipoMovimento' />"		, field : "viewtipoMovimentoId"},
		{name : "<co:localization key='labelNCM' />"				, field : "viewncmId"},
		{name : "<co:localization key='labelOperadorModal' />"		, field : "viewoperadorModalId"},
		{name : "<co:localization key='labelPrioridade' />"		    , field : "prioridade"},
		{name : "<co:localization key='labelTaxa' />"   		    , field : "taxa", cellFilter: 'number'},
		{name : "<co:localization key='labelTaxaParalelo' />"   	, field : "taxaParalelo", cellFilter: 'number'},
		{name : "<co:localization key='labelRapido' />"         	, field : "rapido"},
	];	


	var KDColumnsDefsPranchaFluxoGrupo = [
	                                 	{name : "<co:localization key='labelFluxoGrupo' />", field : "viewfluxoGrupoId"}
	                              	];
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='manutenirPrancha' /></h4>
				<button type="button" class="apl-ad-fav pull-right"
					data-toggle="tooltip" data-placement="bottom"
					title="Adicionar favorito">

					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>

			<!------------------------------------------------------------------------------------------------------------------------------------------------->
			<form role="form">
				<div>				
					<fieldset class="apl-fldset-flt" style="z-index: 1;">
						<legend><co:localization key='titleFiltro' /></legend>				
						<div class="apl-tbl-ap">	

								
			                <div>							
								<label><co:localization key='labelTipoMovimento' />:</label> 
								<angucomplete id="edxTipoMovimentoPesq"
									placeholder="<co:localization key='labelTipoMovimento'/>"
									selectedattribute="filtertipoMovimentoId"
									autocomplete="autocompleteTipoMovimentoPesquisa"
									clearfn="setClearTipoMovimentoPesq(theClearFunc)"
                                    setfn="setTextTipoMovimentoPesq(theSetFunc)" 
                                   />																
							</div>
																				
							<div>							
								<label><co:localization key='labelNCM' />:</label> 
								<angucomplete id="edxNCMPesq"
									placeholder="<co:localization key='labelBuscarNCM'/>"
									selectedattribute="filterncmId"
									autocomplete="autocompletencmPesquisa"
									clearfn="setClearNCMPesq(theClearFunc)"
									setfn="setTextNCMPesq(theSetFunc)" />																		
							</div>
							
							<div>							
								<label><co:localization key='labelOperadorModal' />:</label>
								<angucomplete id="edxOperadorModalPesq"
									placeholder="<co:localization key='labelBuscarOperadorModal'/>"
									selectedattribute="filteroperadorModalId"
									autocomplete="autocompleteOperadorModalPesquisa"
									clearfn="setClearOperadorModalPesq(theClearFunc)"
									setfn="setTextOperadorModalPesq(theSetFunc)" />											
							</div>
													
						</div>
						
						<table class="apl-btflt-ap">
							<tr>								
								<td>
									<button type="button" id="prancha_limpar"
										class="btn btn-warning pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonLimpar' />"
										ng-click="limparTodasAsGrids();">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" id="prancha_pesquisar"
										class="btn btn-success pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" ng-click="lFiltro.filtrar()">
										<i class="fa fa-search"></i>
									</button>
								</td>
								<td>
									<button type="button" id="prancha_ajuda"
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
					<legend><co:localization key='labelPrancha' /></legend>					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap" ng-click="lPainel.ativar('incluir', entidade);"
							title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							 ng-click="lPainel.ativar('alterar');">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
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
		    	</div>
				</fieldset>	
				
				
				<!--  INICIO SEGUNDA GRID -->
				
			<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
				<legend>
					<co:localization key='labelFluxoGrupo' />
				</legend>

					<div class="row">
					<div class="col-md-6">
					<label><co:localization key='labelFluxoGrupo' />*:</label>
					<angucomplete 
					  id="edxFluxoGrupoCad" 
					  placeholder="<co:localization key='labelFluxoGrupo'/>"               
					  selectedattribute="entidadePranchaFluxoGrupo.fluxoGrupoId"
				      autocomplete="autocompletePranchaFluxoGrupo"
				      clearfn="setClearPranchaFluxoGrupo(theClearFunc)"
				      setfn="setTextPranchaFluxoGrupo(theSetFunc)" 
				    />
				    </div>
					</div>

				<div class="apl-panel-btns pull-right">
					<button type="button" class="btn" data-toggle="tooltip"
						title="<co:localization key='buttonIncluir' />"
						data-ng-click="lPainelPranchaFluxoGrupo.incluir(preparaPranchaFluxoGrupo())">
						<i class="fa fa-arrow-down fa-lg"></i>
					</button>
					<button type="button" class="btn" data-toggle="tooltip"
						data-placement="bottom"
						title="<co:localization key='buttonExcluir' />"
						data-ng-click="lPainelPranchaFluxoGrupo.excluir()">
						<i class="fa fa-arrow-up fa-lg"></i>
					</button>
					<button type="button" class="btn" data-toggle="tooltip"
						data-placement="bottom"
						title="<co:localization key='buttonCarregarFormato' />"
						data-ng-click="lPainelPranchaFluxoGrupo.ativar('carregar')">
						<i class="fa fa-spinner fa-lg"></i>
					</button>

				</div>
				<!-- Aqui a tabela vai aparecer -->
				<div id="gridOptionsPranchaFluxoGrupo"
					ui-grid="gridOptionsPranchaFluxoGrupo" ui-grid-exporter
					ui-grid-selection ui-grid-resize-columns ui-grid-move-columns
					class="grid pull-left"></div>
				<footer class="apl-f-gdr pull-left">
					<button ng-disabled="lFiltroPranchaFluxoGrupo.page() == 0"
						data-ng-click="filtrarPranchaFluxoGrupo(false)" type="button"
						class="btn btn-primary btn-xs">
						<span aria-hidden="true">&larr;</span>
						<co:localization key="labelAnterior" />
					</button>
					<label>{{lFiltroPranchaFluxoGrupo.page() + 1}}</label>
					<button ng-disabled="gridOptionsPranchaFluxoGrupo.data.length < 20"
						data-ng-click="filtrarPranchaFluxoGrupo(true)" type="button"
						class="btn btn-primary btn-xs">
						<co:localization key="labelProximo" />
						<span aria-hidden="true">&rarr;</span>
					</button>
					<div class="apl-tf-grd pull-right">
						<co:localization key="labelNroRegistros" />
						: <span>{{gridOptionsPranchaFluxoGrupo.data.length}}</span>
					</div>
				</footer>
			</fieldset>
				
				
				<!-- FIM SEGUNDA GRID -->
				
				
				
			</div>
		</div>				
	</div>
</div>

<div>
	<%@include file="CadastrarPrancha.jsp" %>
</div>
