<%@page import="tosp.foundation.aut.generic.usuario.model.UsuarioDTO"%>
<%@page import="tosp.foundation.aut.generic.usuario.model.Usuario"%>
<%@page import="tosp.plugin.comun.generic.parametrizacao.model.UsuarioEmapDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.carrier.model.Carrier"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.carrier.model.CarrierDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso"%>
<%@page import="tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcessoDTO"%>
<%@page import="tosp.plugin.celulose.kernel.passagemnivel.model.TremPassagemNivel"%>
<%@page import="tosp.plugin.celulose.kernel.passagemnivel.model.TremPassagemNivelDTO"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags" %>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>

<script type="text/javascript">

	var KDMessage = {
			"kdSelecionarRegistro"                  : "<co:localization key='msgSelecionarRegistro'/>",
			"kdConfirmarOperacao"                   : "<co:localization key='msgConfirmarOperacao'/>",
			"kdTitleAprovarPN"                  	: "<co:localization key='titleAprovarPN'  />",
			"kdTitleIniciarPN"                  	: "<co:localization key='titleIniciarPN'  />",
			"kdTitleCancelarPN"                 	: "<co:localization key='titleCancelarPN' />",
			"kdTitleConcluirPN"                 	: "<co:localization key='titleConcluirPN' />",
	};

	var KDLink = {
			"kdFiltrar" 		        			: "<c:url value='/ManutenirTremAutorizacaoAcesso/filtrar' />",
			"kdIncluir" 		      				: "<c:url value='/ManutenirTremAutorizacaoAcesso/incluir' />",
			"kdAlterar" 		      				: "<c:url value='/ManutenirTremAutorizacaoAcesso/alterar' />",
			"kdExcluir" 		      				: "<c:url value='/ManutenirTremAutorizacaoAcesso/delete' />",
			"kdBuscarTremMovimento"     			: "<c:url value='/Transporte/buscarMovimento' />",
			"kdBuscarCarriers"						: "<c:url value='/Carrier/buscar'></c:url>",	
			"kdListarTipos"						    : "<c:url value='/ManutenirTremAutorizacaoAcesso/buscarTipos'></c:url>",
			"kdListarEstados"						: "<c:url value='/ManutenirTremAutorizacaoAcesso/buscarEstados'></c:url>",
			"kdListarSituacoes"						: "<c:url value='/ManutenirTremAutorizacaoAcesso/buscarSituacoes'></c:url>",
			"kdListarCondicoes"						: "<c:url value='/ManutenirTremAutorizacaoAcesso/buscarCondicoes'></c:url>",
			"kdAprovarAcesso" 		      			: "<c:url value='/ManutenirTremAutorizacaoAcesso/aprovarAcesso' />",
			"kdReprovarAcesso" 		      			: "<c:url value='/ManutenirTremAutorizacaoAcesso/reprovarAcesso' />",
			"kdIniciarAcesso" 		      			: "<c:url value='/ManutenirTremAutorizacaoAcesso/iniciarAcesso' />",
			"kdCancelarAcesso" 		      			: "<c:url value='/ManutenirTremAutorizacaoAcesso/cancelarAcesso' />",
			"kdConcluirAcesso" 		      			: "<c:url value='/ManutenirTremAutorizacaoAcesso/concluirAcesso' />",
			
			"kdFiltrarTremPN" 	     				: "<c:url value='/ManutenirTremAutorizacaoAcesso/filtrarTremPN' />",
			"kdIncluirTremPN" 	     				: "<c:url value='/ManutenirTremAutorizacaoAcesso/incluirTremPN' />",
			"kdAlterarTremPN" 	     				: "<c:url value='/ManutenirTremAutorizacaoAcesso/alterarTremPN' />",
			"kdExcluirTremPN" 	     				: "<c:url value='/ManutenirTremAutorizacaoAcesso/excluirTremPN' />",
			"kdBuscarUsuarioLogado"  	 			: "<c:url value='/ConfiguracaoEmap/buscarPerfisUsuario' />",

			"kdListarUsuarios"						:"<c:url value='/Usuario/autocomplete'/>",
	};
	
	var KDView = {
			"kdName"				        		: "<%=TremAutorizacaoAcesso.class.getSimpleName()%>",
			"kdFilter"	 			        		: "<%=TremAutorizacaoAcesso.class.getSimpleName()%>",
			"kdNameTransporteMovimento"	  			: "<%=TransporteMovimento.class.getSimpleName()%>",
			"kdFilterCarrier" 						: "<%= Carrier.class.getSimpleName() %>",
			"kdNameTremPN"				        	: "<%=TremPassagemNivel.class.getSimpleName()%>",
			"kdFilterUsuario" 						: "<%= Usuario.class.getSimpleName() %>"
 	};

	var KDEntity = {
			"kdName" 				       			: "<%=TremAutorizacaoAcessoDTO.class.getName()%>",
			"kdSimpleName" 		           			: "<%=TremAutorizacaoAcessoDTO.class.getSimpleName()%>",
			"kdNameTransporteMovimento"    			: "<%=TransporteMovimentoDTO.class.getSimpleName()%>",
			"kdNameCarrier" 						: "<%=CarrierDTO.class.getName()%>",
			"kdNameTremPN"							: "<%=TremPassagemNivelDTO.class.getName()%>",
			"kdNameUsuarioEmap"	 	       			: "<%=UsuarioEmapDTO.class.getSimpleName()%>",
			"kdNameUsuario"							: "<%=UsuarioDTO.class.getSimpleName() %>",	
	};

	var KDColumnsDefs = [
   		{name : "<co:localization key='labelId'/>", 				field : "id",      width: 100},
		{name : "<co:localization key='labelTrem'/>", 				field : "viewtremMovimentoId", width: 170},
		{name : "<co:localization key='labelCarrier' />", 			field : "viewcarrierId"},
		{name : "<co:localization key='labelSolicitante' />", 		field : "viewuserSolicitacao", width: 170},
		{name : "<co:localization key='labelData' />", 				field : "solicitacao", width: 170},
		{name : "<co:localization key='labelTipo' />", 				field : "viewtipo"},
		{name : "<co:localization key='labelSituacao' />", 			field : "viewsituacao"},
		{name : "<co:localization key='labelEstado' />", 			field : "viewestado"},
		{name : "<co:localization key='labelPrevisao' />", 			field : "previsao", width:170},
		{name : "<co:localization key='labelDuracao' />(min)", 		field : "duracao",  visible: false, width:100},
		{name : "<co:localization key='labelQtdInterdicoes' />", 	field : "interdicoes",  visible: false, width:100},
		{name : "<co:localization key='labelPeso' />(ton)", 		field : "peso",  visible: false, width:100},
   	];
	
	var KDColumnsDefsTremPN = [
		{name : "<co:localization key='labelInicio'/>",		  field : "dataInicio",      width: 250},
		{name : "<co:localization key='labelFim' />",		  field : "dataFim",         width: 250},
		{name : "<co:localization key='labelQtdVagao' />",	  field : "qtdVagoes",       width: 200},		
		{name : "<co:localization key='labelHouveImpacto' />",field : "viewimpacto",     width: 200},	
		{name : "<co:localization key='labelQtdVeiculo' />",  field : "qtdVeiculos",     width: 200},
		{name : "<co:localization key='labelObservacao' />",  field : "observacao",      width: 500},
		{name : "<co:localization key='labelUsuario' />", 	  field : "viewuserCriador", visible: false, width:200},		
	];
	
	var KDFilterParams = {
			"tremMovimentoId" 						: "",
			"solicitacaoDataIni"					: "",
			"solicitacaoDataFim"					: "",		
			"estado" 								: "",	
			"carrierId" 							: "",
			"usuarioId" 							: "",
	};
	
	var KDFilterParamsTremPN = {"tremAutorizacaoAcessoId"				: ""};
	var KDFilterParamsUsuario = {"name"	: ""};
	var KDFilterParamsTremMovimento = {"nomeTransporte"	 	: "", "modal" :"<%=KDModal.kdFerroviario.ordinal() %>"}; 
	var KDFilterParamsCarrier = {"nome" : "", "modal": "<%= KDModal.kdFerroviario.ordinal() %>"};

	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);	

</script>


<div class="container-fluid conteudo">
	<h1 style="width: 100%; background-color: rgb(250, 215, 215);" ng-show="false">
		<center>HOMOLOGAÇÃO</center>
	</h1>
	
	<div class="row-fluid">
		<div class="apl-bg-forms">

			<header class="clearfix">
				<h4>
					<co:localization key='menuPassagemNivel' />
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
						<legend><co:localization key='titleFiltro' /></legend>
						<div class="apl-tbl-ap">
							<div class="row">
								<div class="col-xs-10">
									<label><co:localization key='labelTrem' />:</label>
									<angucomplete id="edxTremMovimento"
										placeholder="<co:localization key='labelBuscarTremMovimento'/>"              
										selectedattribute="filtertremMovimentoId"											
										autocomplete="autocompleteTremMovimento"
										clearfn="setClearTremMovimentoFunc(theClearFunc)"
										setfn="setTextTremMovimentoFunc(theSetFunc)" />																					
								</div>	
							</div>
							
							<div class="row">
								<div class="col-xs-4">
									<label><co:localization key='labelStatus' />:</label>
									<select ng-model="filterestado" class="form-control" ng-options="enum.key as enum.value for enum in estados">
										<option value=""></option>
									</select>
								</div>
								<div class="col-xs-3">
									<label><co:localization key='labelDataInicio' />:</label> 
									<input ng-model="filtersolicitacaoDataIni" type="text" data-datetime maxlength="16" class="form-control" 
									placeholder="<co:localization key='formatDateTime' />" />
								</div>
								<div class="col-xs-3">
									<label><co:localization key='labelDataFim' />:</label>
									<input ng-model="filtersolicitacaoDataFim" type="text" data-datetime maxlength="16" class="form-control"
									placeholder="<co:localization key='formatDateTime' />" />
								</div>								
							</div>
							
							<div class="row">
								<div class="col-xs-5">
									<label><co:localization key='labelCarrier' />:</label>
									<angucomplete id="edxFiltroCarrier"
										placeholder="<co:localization key='labelBuscarCarrier'/>"
										selectedattribute="filtercarrierId"
										autocomplete="autocompleteFiltroCarrier"
										clearfn="setClearfiltercarrierId(theClearFunc)" />
								</div>
								<div class="col-xs-5">
									<label><co:localization key="labelSolicitante"/>:</label>
									 <angucomplete 
										  id="edxusuarios"										 
										  placeholder="Buscar Solicitante"										  
										  selectedattribute="filterusuarioId"
										  autocomplete="autocompleteUsuario"
										  clearfn="setClearUsuarioFunc(theClearFunc)"/>
								</div>
							</div>							
						</div>
						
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
								<td><tosp:buttonReport /></td>
							</tr>
						</table>
					</fieldset>
				</div>
			</form>

			<div>
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend>
						<co:localization key='menuPassagemNivel'/>
					</legend>	

					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn pull-left" data-toggle="tooltip" data-placement="bottom" ng-click="lPainel.ativar('detalhar', prepareItem());" title="<co:localization key='buttonDetalhar' />">
							<i class="fa fa-list fa-lg"></i>
						</button>
					
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"
							ng-click="lPainel.ativar('incluir', prepareCadastrar());"
							title="<co:localization key='buttonIncluir'/>">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						
						<button type="button" class="btn" data-toggle="tooltip" ng-show="podeEditar"
							data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							 ng-click="lPainel.ativar('alterar', prepareItem());">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						
						<button type="button" class="btn" data-toggle="tooltip" ng-show="false"
							data-placement="bottom" title="<co:localization key='buttonExcluir' />"
							 ng-click="lPainel.ativar('excluir');">							
							<i class="fa fa-times fa-lg"></i>
						</button>
						
						<button type="button" class="btn" data-toggle="tooltip" ng-show="user.interno"
							data-placement="bottom" title="<co:localization key='buttonAprovar' />"
							 ng-click="prepareOperacao(operacao.aprovar)">
							<i class="fa fa-thumbs-up fa-lg"></i>
						</button>
						
						<button type="button" class="btn" data-toggle="tooltip" ng-show="user.interno"
							data-placement="bottom" title="<co:localization key='buttonReprovar' />"
							 ng-click="prepareReprovarAcesso()">
							<i class="fa fa-thumbs-down fa-lg"></i>
						</button>
						
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonCancelar' />"
							 ng-click="prepareOperacao(operacao.cancelar)">
							<i class="fa fa-ban fa-lg"></i>
						</button>
						
						<button type="button" class="btn" data-toggle="tooltip" ng-show="user.interno"
								data-placement="bottom" title="<co:localization key='labelIniciar' />" 
								ng-click="prepareOperacao(operacao.iniciar)">
							<i class="glyphicon glyphicon-play"></i>
						</button>
						
						<button type="button" class="btn" data-toggle="tooltip" ng-show="user.interno"
							data-placement="bottom" title="Finalizar autorização"
							 ng-click="prepareOperacao(operacao.concluir)">
							<i class="fa fa-check-circle-o fa-lg"></i>
						</button>
					</div>

					<div id="grid1" data-ui-grid="gridOptions" data-ui-grid-exporter data-ui-grid-selection 
						data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left">
					</div>
					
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
					<legend><co:localization key='titleRegistrarPN'/></legend>
					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn pull-left" data-toggle="tooltip" data-placement="bottom" ng-click="lPainelTremPN.ativar('detalhar');" title="<co:localization key='buttonDetalhar' />">
							<i class="fa fa-list fa-lg"></i>
						</button>
					
						<button type="button" class="btn" data-toggle="tooltip" ng-show="user.interno"
							title="<co:localization key='buttonIncluir' />"
							data-ng-click="lPainelTremPN.ativar('incluir', preparaTremPN())">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						
						<button type="button" class="btn" data-toggle="tooltip" ng-show="podeEditar"
							 data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							 data-ng-click="lPainelTremPN.ativar('alterar', preparaAlterarTremPN())">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>

						<button type="button" class="btn" data-toggle="tooltip" ng-show="podeEditar" 
							 data-placement="bottom" title="<co:localization key='buttonExcluir' />"
							 data-ng-click="lPainelTremPN.ativar('excluir')">
							<i class="fa fa-times fa-lg"></i>
						</button>

						<button type="button" class="btn" data-toggle="tooltip"	data-placement="bottom" title="Carregar registros"
							 data-ng-click="lPainelTremPN.ativar('carregar')">
							<i class="fa fa-spinner fa-lg"></i>
						</button>
					</div>
					
					<div id="gridOptionsTremPN" ui-grid="gridOptionsTremPN" ui-grid-exporter ui-grid-selection ui-grid-resize-columns ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					  <button ng-disabled="lFiltroTremPN.page() == 0" data-ng-click="filtrarTremPN(false)" type="button" class="btn btn-primary btn-xs"><span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/></button>
					  <label>{{lFiltroTremPN.page() + 1}}</label>
					  <button ng-disabled="gridOptionsTremPN.data.length < 20" data-ng-click="filtrarTremPN(true)" type="button" class="btn btn-primary btn-xs"><co:localization key="labelProximo"/> <span aria-hidden="true">&rarr;</span></button>
					  <div class="apl-tf-grd pull-right"><co:localization key="labelNroRegistros"/>: <span>{{gridOptionsTremPN.data.length}}</span></div>
					</footer>
				</fieldset>
			</div>

		</div>
	</div>
</div>

<div>
	<%@include file="ReprovarAcessoPopup.jsp" %>	
	<%@include file="RegistrarPassagemNivel.jsp"%>	
	<%@include file="CadastrarPassagemNivel.jsp"%>	
	<jsp:include page="/tosp/foundation/core/web/views/components/ConfirmBox.jsp"></jsp:include>
</div>