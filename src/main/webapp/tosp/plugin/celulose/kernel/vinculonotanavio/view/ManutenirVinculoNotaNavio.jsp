<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoDTO"%>
<%@page import="tosp.plugin.celulose.kernel.vinculonotanavio.model.VinculoNotaNavio"%>
<%@page import="tosp.plugin.celulose.kernel.vinculonotanavio.model.VinculoNotaNavioDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var KDMessage = {		
		"kdProcessadoComSucesso"  : "<co:localization key='msgInfStatusProcessamentoArquivoOK' />",
		"kdErroViagemIndefinida"  : "<co:localization key='erroNroViagemNaoDefinido' />",
		"kdErroArquivoIndefinido" : "<co:localization key='msgErroArquivoNaoDefinido' />",	
	};	

	var KDLink = {
		"kdIncluir" 		: "<c:url value='/ManutenirVinculoNotaNavio/incluir' />",
		"kdAlterar" 		: "<c:url value='/ManutenirVinculoNotaNavio/alterar' />",
		"kdExcluir" 		: "<c:url value='/ManutenirVinculoNotaNavio/delete' />",
		"kdFiltrar" 		: "<c:url value='/ManutenirVinculoNotaNavio/filtrar' />",
		
		"kdFiltrarTransporteMovimento" 	: "<c:url value='/Transporte/buscarMovimento' />",
		"kdProcessar" 		: "<c:url value='/ManutenirVinculoNotaNavio/processar' />",

	};
		
	var KDEntity = {
		"kdName" 				    : "<%=VinculoNotaNavioDTO.class.getName()%>",		
		"kdSimpleName" 			    : "<%=VinculoNotaNavioDTO.class.getSimpleName()%>",
		"kdNameTransporteMovimento"	: "<%=TransporteMovimentoDTO.class.getName()%>",
	};

	var KDView = {
		"kdName"					  : "<%= VinculoNotaNavio.class.getSimpleName() %>",
		"kdFilter" 			 		  : "<%= VinculoNotaNavio.class.getSimpleName() %>",
		"kdFilterTransporteMovimento" : "<%= TransporteMovimento.class.getSimpleName() %>",
	};
	
	var KDFilterParams = {
		"nroNota" : "",
		"navioMovimentoId"      : "",
		"transporteMovimentoId" : "",		
	};
	
	var KDFilterParamsTransporteMovimento = {"nomeTransporte" : "", "modal":"<%=KDModal.kdPortuario.ordinal() %>" };

	var KDColumnsDefs = [		
		{name : "<co:localization key='labelNavio' />",     field : "viewnavioMovimentoId"},
		{name : "<co:localization key='labelTrem' />",      field : "viewtransporteMovimentoId"},		
		{name : "<co:localization key='labelNota' />",      field : "nroNotaFiscal"},
		{name : "<co:localization key='labelOcorrencia'/>", field : "ocorrencia"},		
	];
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='menuVincularNotaNavio' /></h4>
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
						<div class="apl-tbl-ap">																						
							<div class="row">															
								<div class="col-xs-5">
									<label><co:localization key='labelViagem' />:</label>										
									<angucomplete id="edxNavioMovimentoCon"
										placeholder="<co:localization key='labelBuscarTransporteMovimento'/>"              
										selectedattribute="filtertransporteMovimentoId"
										autocomplete="autocompleteNavioMovimento"
										clearfn="setClearNavioMovimentoFunc(theClearFunc)"
										setfn="setTextNavioMovimentoFunc(theSetFunc)" />																														
								</div>
								<div class="col-xs-5">
									<label><co:localization key='labelNota'/> :</label> 
									<input type="text" class="form-control" ng-model="filternroNota" ng-disabled="isDisabled" oninput="this.value = this.value.replace(/[^0-9]/g, '');" maxlength="10" />																																					
								</div>																														
							</div>																					
						</div>	
						<div class="apl-btflt-ap">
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
									<button type="button" id="btn_pesquisar"
										class="btn btn-success pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" ng-click="lFiltro.filtrar()">
										<i class="fa fa-search"></i>
									</button>
								</td>
								<td>
									<button type="button" id="btn_ajuda"
										class="btn btn-primary pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonAjuda' />">
										<i class="fa fa-question-circle"></i>
									</button>
								</td>
							</tr>
						</div>
					</fieldset>
				</div>
			</form>
			<div>
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='menuVincularNotaNavio' /></legend>					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" ng-click="lPainel.ativar('incluir', entidade)" title="Cadastrar vinculo nota"><i class="fa fa-upload fa-lg"></i></button>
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
		</div>				
	</div>
</div>

<div>
	<%@include file="CadastrarVinculoNota.jsp" %>
</div>
