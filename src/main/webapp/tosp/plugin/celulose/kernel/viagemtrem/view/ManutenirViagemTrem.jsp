<%@page import="tosp.product.alm.nucleus.generic.transportes.trem.model.Trem.KDTipo"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporte"%>
<%@page import="tosp.plugin.comun.generic.parametrizacao.model.UsuarioEmapDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.TipoComposicaoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.TipoComposicao"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.condutor.model.Condutor"%>
<%@page	import="tosp.product.alm.nucleus.generic.colaboradores.condutor.model.CondutorDTO"%>
<%@page	import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page	import="tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimento"%>
<%@page import="tosp.plugin.celulose.kernel.viagemtrem.model.ViagemTremDTO"%>
<%@page	import="tosp.product.alm.nucleus.generic.transportes.trem.model.Trem"%>
<%@page	import="tosp.product.alm.nucleus.generic.transportes.trem.model.TremDTO"%>
<%@page	import="tosp.product.alm.nucleus.generic.colaboradores.carrier.model.Carrier"%>
<%@page	import="tosp.product.alm.nucleus.generic.colaboradores.carrier.model.CarrierDTO"%>
<%@page	import="tosp.product.alm.nucleus.generic.transportes.linhaservico.model.LinhaServico"%>
<%@page	import="tosp.product.alm.nucleus.generic.transportes.linhaservico.model.LinhaServicoDTO"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">

	var KDMessage = {
		"kdSelecioneRegistro" 				: "<co:localization key='msgSelecioneRegistro' />",
		"kdErroArquivoNaoDefinido" 			: "<co:localization key='msgErroArquivoNaoDefinido' />",		
		"kdProcessamentoArquivoOK" 			: "<co:localization key='msgInfStatusProcessamentoArquivoOK' />",
		"kdConfirmarOperacao"               : "<co:localization key='msgConfirmarOperacao'/>",
	};
	
	var KDLink = {
		"kdIncluir" 						: "<c:url value='/ManutenirViagemTrem/incluir'></c:url>",
		"kdAlterar" 						: "<c:url value='/ManutenirViagemTrem/alterar'></c:url>",
		"kdExcluir" 						: "<c:url value='/ManutenirViagemTrem/excluir'></c:url>",
		"kdFiltrar" 						: "<c:url value='/ManutenirViagemTrem/filtrar'></c:url>",
		
		"kdBuscarCarriers"					: "<c:url value='/Carrier/buscar'></c:url>",
		"kdBuscarLocomotiva"				: "<c:url value='/ManutenirTrem/filtrar'></c:url>",		
		"kdBuscarCondutores"				: "<c:url value='/ManutenirCondutor/filtrar'></c:url>",		
		"kdBuscarLinhasServico"				: "<c:url value='/LinhaServico/buscar'></c:url>",		
		"kdListarEstados"					: "<c:url value='/Transporte/listar/estados'></c:url>",		
		"kdBuscarPerfisUsuario"			    : "<c:url value='/ConfiguracaoEmap/buscarPerfisUsuario' />",
		"kdFiltrarComposicaoTransporte"     : "<c:url value='/Composicao/filtrarTransporte' />",
		"kdIncluirComposicaoTransporte"     : "<c:url value='/Composicao/incluirTransporte' />",
		"kdExcluirComposicaoTransporte"     : "<c:url value='/ManutenirViagemTrem/excluirTransporte' />",
		"kdUploadComposicaoTransporte"      : "<c:url value='/ManutenirViagemTrem/uploadComposicao' />",
		"kdReabrirComposicao"      			: "<c:url value='/SuporteBilhete/reabrirComposicao' />",
	};

	var KDEntity = {
		"kdName" 						: "<%=ViagemTremDTO.class.getName()%>",
		"kdSimpleName" 					: "<%=ViagemTremDTO.class.getSimpleName()%>",
		"kdNameCarrier" 				: "<%=CarrierDTO.class.getName()%>",
		"kdNameLocomotiva"	 			: "<%=TremDTO.class.getName()%>",
		"kdNameTipoComposicao" 			: "<%=TipoComposicaoDTO.class.getName()%>",					
		"kdNameCondutor" 				: "<%=CondutorDTO.class.getName()%>",
		"kdNameLinhaServico" 			: "<%=LinhaServicoDTO.class.getName()%>",
		"kdNameComposicaoTransporte" 	: "<%=ComposicaoTransporteDTO.class.getName()%>",
		"kdSimpleNameUsuarioEmap"	 	: "<%=UsuarioEmapDTO.class.getSimpleName()%>",
	};

	var KDView = {
		"kdFilter" 							: "<%= TremMovimento.class.getSimpleName() %>",
		"kdFilterCarrier" 					: "<%= Carrier.class.getSimpleName() %>",		
		"kdFilterLocomotiva" 				: "<%= Trem.class.getSimpleName() %>",		
		"kdFilterCondutor" 					: "<%= Condutor.class.getSimpleName() %>",
		"kdFilterLinhaServico" 				: "<%= LinhaServico.class.getSimpleName() %>",	
		"kdFilterComposicaoTransporte"		: "<%= ComposicaoTransporte.class.getSimpleName() %>",
	};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelId' />", 			field : "id", width: 150},
		{name : "<co:localization key='labelEstado' />", 		field : "estadoNome"},
		{name : "<co:localization key='labelLocomotiva' />", 	field : "viewtransporteId"},
		{name : "<co:localization key='labelCarrier' />", 		field : "viewcarrierId"},
		{name : "<co:localization key='labelETA' />", 			field : "previsaoChegada"},
		{name : "<co:localization key='labelChegada' />", 		field : "chegada"},
		{name : "<co:localization key='labelSaida' />", 		field : "saida"}
	];
	
	var KDColumnsDefsComposicaoTransporte = [
		{name : "<co:localization key='labelId' />", field : "id", width: 150},
   		{name : "<co:localization key='labelComposicao' />", field : "viewcomposicaoId"},
   		{name : "<co:localization key='labelTransporte' />", field : "viewtransporteId"},
   		{name : "<co:localization key='labelNroEixos' />", field : "nroEixos", visible: false},
   		{name : "<co:localization key='labelNumero' />", field : "numero", visible: false},
   		{name : "<co:localization key='labelDispositivoFisico' />", field : "viewdispositivoFisicoId", visible: false},
   		{name : "<co:localization key='labelDesativado' />", field : "desativado"},
   		{name : "<co:localization key='labelFluxo' />", field : "viewfluxoId", visible: false}
   	];
		
	var KDFilterParams = {"id": "", "etaDataInicial": "", "etaDataFinal": "", "estado": "","carrierId": "", "linhaServicoId": "","locomotivaId": "", "isLocomotiva": true};	
	var KDFilterParamsComposicaoTransporte = {"transporteMovimentoId" : ""};
	var KDFilterParamsCarrier =    { "nome" 	: "", "modal" : "<%= KDModal.kdFerroviario.ordinal() %>" };
	var KDFilterParamsLocomotiva = { "nome" : "", "tipo" : "<%=KDTipo.kdLocomotiva.ordinal()%>" };
	var KDFilterParamsVagao = { "nome" : "", "tipo" : "<%=KDTipo.kdVagao.ordinal()%>" };
	var KDFilterParamsCondutor = { "nome" : "", "modal" : "<%= KDModal.kdFerroviario.ordinal() %>"};		
	var KDFilterParamsLinhaServico = { "nome" : "" };

	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);
</script>

<div class="container-fluid conteudo">
	<div class="row-fluid">
		<div class="apl-bg-forms">

			<header class="clearfix">
				<h4><co:localization key='titleManutenirViagemTrem' /></h4>
				<button type="button" class="apl-ad-fav pull-right" data-toggle="tooltip" data-placement="bottom" title="Adicionar favorito">
					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>
			
			<form role="form">
				<div>
					<fieldset class="apl-fldset-flt" style="z-index: 1;">
						<legend><co:localization key='titleFiltro' /></legend>
								
						<div class="apl-tbl-ap">
							<div class="row">
								<div class="col-xs-4">
									<label><co:localization key='labelETADe' />:</label> 
			                        <input ng-model="filteretaDataInicial" type="text" maxlength="16" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />									
								</div>			              				              
			                   	<div class="col-xs-4">			             		
			                    	<label><co:localization key='labelETAAte' />:</label>
									<input ng-model="filteretaDataFinal" type="text" maxlength="16" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
			                   	</div>				                   	
							</div>
							
							<div class="row">
								<div class="col-xs-4">			             		
			                    	<label><co:localization key='labelIdViagem' />:</label>
									<input ng-model="filterid" maxlength="10" oninput="this.value = this.value.replace(/[^0-9.]/g, '');" type="text" class="form-control" />										
			                   	</div>				              				              
			                   	<div class="col-xs-4">			             		
			                    	<label><co:localization key='labelStatus' />:</label>
									<select ng-model="filterestado" class="form-control" ng-options="enum.key as enum.value for enum in status">
										<option value=""></option>
									</select>
			                   	</div>				                   	
							</div>
							
							<div class="row">
								<div class="form-group">									
									<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelCarrier' />:</label>
										<angucomplete id="edxFiltroCarrier" placeholder="<co:localization key='labelBuscarCarrier'/>"
											selectedattribute="filtercarrierId" 
											autocomplete="autocompleteCarrier"
											clearfn="setClearCarrierFilter(theClearFunc)" />
				                   	</div>				              				              
				                   	<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelLocomotiva' />:</label> 
										<angucomplete id="edxFiltroLocomotiva" placeholder="<co:localization key='labelBuscarLocomotiva'/>"
												selectedattribute="filterlocomotivaId"
												autocomplete="autocompleteLocomotiva"
												clearfn="setClearLocomotivaFilter(theClearFunc)" />
				                   	</div>	
								</div>
							</div>
						</div>
						
						<table class="apl-btflt-ap">
							<tr>								
								<td>
									<button type="button" class="btn btn-warning pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonLimpar' />"
										data-ng-click="limparTodasAsGrids()"> <i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" class="btn btn-success pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />"
										data-ng-click="lFiltro.filtrar()"><i class="fa fa-search"></i>
									</button>
								</td>
								<td>
									<button type="button" class="btn btn-primary pull-right" data-toggle="tooltip"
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
				<!-- GridView da Consulta de Trem Movimento -->
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend> <co:localization key='titleManutenirViagemTrem' /> </legend>
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip" data-whatever="@twbootstrap"
							ng-click="lPainel.ativar('incluir', entidade);" title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							data-ng-click="lPainel.ativar('alterar');">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonExcluir' />"
							data-ng-click="lPainel.ativar('excluir');">
							<i class="fa fa-times fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" ng-show="temPermissao"
							data-placement="bottom" title="Reabrir composição" data-ng-click="prepareReabrirComposicao()">
							<i class="fa fa-refresh fa-lg"></i>
						</button>
					</div>

					<div id="grid1" ui-grid="gridOptions" ui-grid-exporter ui-grid-selection ui-grid-resize-columns ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
						<button ng-disabled="lFiltro.page() == 0" data-ng-click="lFiltro.filtrar(false)" type="button" class="btn btn-primary btn-xs">
							<span aria-hidden="true">&larr;</span>
							<co:localization key="labelAnterior" />
						</button>
						<label>{{lFiltro.page() + 1}}</label>
						<button ng-disabled="gridOptions.data.length < 20" data-ng-click="lFiltro.filtrar(true)" type="button"  class="btn btn-primary btn-xs">
							<co:localization key="labelProximo" />
							<span aria-hidden="true">&rarr;</span>
						</button>
						<div class="apl-tf-grd pull-right"> <co:localization key="labelNroRegistros" /> : <span>{{gridOptions.data.length}}</span></div>
					</footer>					
				</fieldset>
				
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='labelComposicaoTransporte' /></legend>
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" title="Incluir vagão" 
							data-ng-click="lPainelComposicaoTransporte.ativar('incluir', isPreparedCT())">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" title="Excluir vagão" 
							data-ng-click="lPainelComposicaoTransporte.ativar('excluir')">
							<i class="fa fa-times fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" title="Upload de arquivo da composição" 
							data-ng-click="lPainelComposicaoTransporte.ativar('upload', isPreparedCT())">							
							<i class="fa fa-upload fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"	data-placement="bottom" title="<co:localization key='buttonCarregar' />"
							 data-ng-click="lPainelComposicaoTransporte.ativar('carregar')">
							<i class="fa fa-spinner fa-lg"></i>
						</button>
					</div>
				
					<div id="grid2" ui-grid="gridOptionsComposicaoTransporte" ui-grid-exporter ui-grid-selection ui-grid-resize-columns ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					  <button type="button" ng-disabled="lFiltroComposicaoTransporte.page() == 0" data-ng-click="filtrarComposicaoTransporte(false)" class="btn btn-primary btn-xs">
			  		  	<span aria-hidden="true">&larr;</span>
			  		  	<co:localization key="labelAnterior"/>
					  </button>
					  <label>{{lFiltroEmpresaObjeto.page() + 1}}</label>
					  <button type="button" ng-disabled="gridOptionsComposicaoTransporte.data.length < 20" data-ng-click="filtrarComposicaoTransporte(true)" class="btn btn-primary btn-xs">
					  	<span aria-hidden="true">&rarr;</span>
					  	<co:localization key="labelProximo"/>
					  </button>
					  <div class="apl-tf-grd pull-right"><co:localization key="labelNroRegistros"/>: <span>{{gridOptionsComposicaoTransporte.data.length}}</span></div>
					</footer>
				</fieldset>	

				
			</div>
			
		</div>
	</div>
</div>

<div>
	<%@include file="CadastrarViagemTrem.jsp"%>
	<%@include file="CadastrarComposicaoTransporte.jsp"%>
	<%@include file="ImportarComposicaoTransporte.jsp"%>
	<%@include file="ReabrirComposicao.jsp"%>
	<jsp:include page="/tosp/foundation/core/web/views/components/ConfirmBox.jsp"></jsp:include>
</div>