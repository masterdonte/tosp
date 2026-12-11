<%@page import="tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional"%>
<%@page import="tosp.plugin.programacaonavio.kernel.servicobordo.model.AcessoServicoBordo"%>
<%@page import="tosp.plugin.programacaonavio.kernel.servicobordo.model.AcessoServicoBordoDTO"%>
<%@page import="tosp.plugin.comun.generic.parametrizacao.model.UsuarioEmapDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.motorista.model.MotoristaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento"%>
<%@page import="tosp.plugin.programacaonavio.kernel.servicobordo.model.DocumentoServicoBordo"%>
<%@page import="tosp.plugin.programacaonavio.kernel.servicobordo.model.DocumentoServicoBordoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.Navio"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioDTO"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.EmpresaDTO"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.Empresa"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.EmpresaObjetoDTO"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.EmpresaObjeto"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordo"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.Empresa.KDTipo"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags"%>

<script type="text/javascript">

	var KDLink = {
		"kdIncluir" 						: "<c:url value='/ManutenirServicoBordo/incluir' />",
		"kdAlterar" 						: "<c:url value='/ManutenirServicoBordo/alterar' />",
		"kdExcluir" 						: "<c:url value='/ManutenirServicoBordo/delete' />",
		"kdFiltrar" 						: "<c:url value='/ManutenirServicoBordo/filtrar' />",
		"kdBuscarCliente" 					: "<c:url value='/ManutenirCliente/filtrar' />",
		"kdBuscarPedidoAtracacao"    		: "<c:url value='/ManutenirPedidoAtracacao/filtrar'/>",
	    "kdBuscarEmpresa"      				: "<c:url value='/ManutenirEmpresaEmap/filtrar'/>",
	    "kdListarEstadoServicoBordo"        :  "<c:url value='/ManutenirServicoBordo/estados'/>",
		"kdBuscarNavios"					: "<c:url value='/Navio/buscar'/>",
		"kdUploadDocumentoServicoBordo"     : "<c:url value='/ManutenirServicoBordo/uploadDocumento'/>",
		"kdFiltrarDocumentoServicoBordo"    : "<c:url value='/ManutenirServicoBordo/filtrarDocumento'/>",
		"kdExcluirDocumetoServicoBordo"     : "<c:url value='/ManutenirServicoBordo/excluirDocumento'/>",
		"kdDownloadDocumentoServicoBordo"   : "<c:url value='/ManutenirServicoBordo/downloadDocumento'/>",
		"kdBuscarTransporte"                :  "<c:url value='/Transporte/buscar' />",
		"kdFiltrarOO" 			            : "<c:url value='/ConsultarOrgOperacional/filtrar' />",
		"kdBuscarPerfisUsuarioLogado"       : "<c:url value='/ConfiguracaoEmap/buscarPerfisUsuario' />",
		"kdFiltrarAcessoServicoBordo"       : "<c:url value='/ManutenirServicoBordo/filtrarAcesso' />",
		"kdIncluirAcessoServicoBordo"       : "<c:url value='/ManutenirServicoBordo/registrarEntrada' />",
		"kdRegistrarSaidaAcessoServicoBordo": "<c:url value='/ManutenirServicoBordo/registrarSaida' />",
		"kdMudarEstadoServicoBordo"         : "<c:url value='/ManutenirServicoBordo/mudarEstado' />",
		"kdListarAtividadesServicoBordo"    : "<c:url value='/ManutenirServicoBordo/atividades' />",
		"kdFiltrarOrganizacaoOperacional"   : "<c:url value='/ManutenirServicoBordo/filtrarMotoristas'/>",
		"kdListarModalidade"            	: "<c:url value='/ConfiguracaoEmap/buscarModalidade' />",
		"kdBuscarTiposFornecimento"        	: "<c:url value='/ConfiguracaoEmap/buscarTiposFornecimento' />",
	};
		
	var KDEntity = {
		"kdName" 				            : "<%=ServicoBordoDTO.class.getName()%>",		
		"kdSimpleName" 					    : "<%=ServicoBordoDTO.class.getSimpleName()%>",
		"kdNameCliente" 	    			: "<%=ClienteDTO.class.getSimpleName()%>",
		"kdNamePedidoAtracacao" 			: "<%=PedidoAtracacaoDTO.class.getName()%>",
		"kdNameEmpresa"	        			: "<%=EmpresaDTO.class.getSimpleName()%>",
		"kdNameNavio"						: "<%=NavioDTO.class.getName()%>",
		"kdNameDocumentoServicoBordo"		: "<%=DocumentoServicoBordoDTO.class.getName()%>",
		"kdNameTransporte"                  : "<%=TransporteDTO.class.getSimpleName()%>",
		"kdNameMotorista" 				    : "<%=MotoristaDTO.class.getName()%>",
		"kdNameUsuarioEmap"	 	            : "<%=UsuarioEmapDTO.class.getSimpleName()%>",
		"kdNameAcessoServicoBordo"		    : "<%=AcessoServicoBordoDTO.class.getName()%>",
		"kdNameOrganizacaoOperacional" 		: "<%=OrganizacaoOperacionalDTO.class.getName()%>",
	};
	
	var KDMessage = {
		"kdSelecionarServicoBordo" 		  : "<co:localization key='msgSelecionarServicoBordo' />",
		"kdSelecionarEntradaJaRegistrada" : "<co:localization key='msgEntradaJaRegistrada' />",
		"kdOperacaoSucesso" 			  : "<co:localization key='operacaoSucesso' />",
		"kdMsgArquivoIndisponivel" 		  : "<co:localization key='labelArquivoIndisponivel' />",
		"kdConfirmacao"					  : "<co:localization key='msgConfirmacao' />",
		"kdMsgConfirmacao"			      : "<co:localization key='msgConfirmacaoPopup' />",
		"kdSelecioneRegistro"             : "<co:localization key='selecioneUmRegistro' />",
		"kdServicoBordoJaAprovado"        : "<co:localization key='erroServicoBordoJaAprovado' />",
		"kdNaoPermitidoAlterar"           : "<co:localization key='erroNaoPermitidoAlterar' />",
		"kdEntradaJaRegistrada"           : "<co:localization key='erroEntradaJaRegistrada' />",
		"kdSaidaJaRegistrada"             : "<co:localization key='erroSaidaJaRegistrada' />"
	};	
	
	var KDView = {
		"kdName"						: "<%=ServicoBordo.class.getSimpleName()%>",
		"kdFilter" 						: "<%=ServicoBordo.class.getSimpleName()%>",
		"kdFilterCliente" 				: "<%=Cliente.class.getSimpleName()%>",
		"kdFilterPedidoAtracacao" 		: "<%=PedidoAtracacao.class.getSimpleName()%>",
		"kdFilterEmpresa"   			: "<%=Empresa.class.getSimpleName()%>",
		"kdFilterNavio" 				: "<%=Navio.class.getSimpleName()%>",
		"kdNameDocumentoServicoBordo"	: "<%=DocumentoServicoBordo.class.getSimpleName()%>",
		"kdFilterOO" 				    : "<%= OrganizacaoOperacional.class.getSimpleName() %>",
		"kdFilterTransporte" 		    : "<%=Transporte.class.getSimpleName()%>",
		"kdNameAcessoServicoBordo"		: "<%=AcessoServicoBordo.class.getSimpleName()%>",
		"kdFilterOrganizacaoOperacional" : "<%= OrganizacaoOperacional.class.getSimpleName() %>",
	};
	
	var KDFilterParams = {
		"navioId" : "",
		"pedidoAtracacaoId" : "",
		"estado": "",
		"dataEntrada": " ",
		"dataSaida": " ",
		"labelNavio": " ",
		"labelPedidoAtracacao": " ",
		"labelEstado": " "
	};
		
	var KDFilterParamsDocumentoServicoBordo = {
			"servicoBordoId": ""
	};
	
	var KDFilterParamsAcessoServicoBordo = {
			"servicoBordoId": ""
	};
	
	var KDFilterParamsNavio             = {"nome" : "", "id" : ""};	
	var KDFilterParamsPedidoAtracacao   = {"nomeNavio": ""};
	var KDFilterParamsTransporte        = {"identificador" : "", "modal" : "<%= KDModal.kdRodoviario.ordinal() %>"};
	var KDFilterParamsOO         	    = {"nome" : ""};
	var KDFilterParamsCliente           = {"nome" : ""};
	var KDFilterParamsClienteExecutante = {"nome" : ""};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelId' />", field 				    : "id", width: 100},
		{name : "<co:localization key='labelBerco' />", field 				: "viewfluxoGrupoId", width: 100},
		{name : "<co:localization key='labelNavio' />", field 				: "viewnavioId"},
		{name : "<co:localization key='labelModalidade' />", field 			: "viewmodalidade"},
		{name : "<co:localization key='labelPedidoAtracaoId' />", field     : "pedidoAtracacaoId", visible: false},
		{name : "<co:localization key='labelUsuario' />", field     		: "usuarioSolicitacao", visible: true},
		{name : "<co:localization key='labelEmail' />", field     			: "emailUsuarioSolicitacao", visible: false},
		{name : "<co:localization key='labelEmpresa' />", field     		: "empresaSolicitacao", visible: true},
		{name : "<co:localization key='labelClienteFin' />", field 			: "viewclienteFinId", visible: false},
		{name : "<co:localization key='labelEmpresaExecutante' />", field 	: "viewempresaExecutanteId"},
		{name : "<co:localization key='labelTipo' />", field 				: "viewtipoFornecimento"},
		{name : "<co:localization key='kdAtividade' />", field 			    : "viewtipoAtividade"},
		{name : "<co:localization key='labelPeso' />", field 				: "peso", width: 100},
		{name : "<co:localization key='labelData' />", field 		        : "data"},
		{name : "<co:localization key='labelEstado' />", field 				: "viewestado"},
		{name : "<co:localization key='labelObservacao' />", field 			: "observacao"},
	];
	
	var KDColumnsDefsDocumentoServicoBordo = [
		{name : "<co:localization key='labelNome' />", field 				: "nome"},
		{name : "<co:localization key='labelData' />", field 				: "createdCoEntity"},
	]
	
	var KDColumnsDefsAcessoServicoBordo = [
		{name : "<co:localization key='labelMotorista' />", field 				: "viewmotoristaId"},
		{name : "<co:localization key='labelPlaca' />", field 					: "viewveiculoId"},
		{name : "<co:localization key='labelEntrada' />", field 				: "entrada"},
		{name : "<co:localization key='labelSaida' />", field 					: "saida"},
	]
	
	var PreCondicaoJanela = false;

	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4>Serviço de bordo</h4>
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
								<div class="row">
									<div class="col-xs-4">	 
			                    		<label><co:localization key='labelNavio' />:</label> 
										<angucomplete 
											id="edxNavioCadFilter"
											placeholder="<co:localization key='labelBuscarNavio'/>" 
											selectedobject = "navioSelectedDtoFilter"             
											selectedattribute="filternavioId"										
											autocomplete="autocompleteNavioFilter"
											clearfn="setClearNavioFuncFilter(theClearFunc)"
											setfn="setTextNavioFuncFilter(theSetFunc)" />
									 </div>
									 
									 <div class="col-xs-4">	 
			                    		<label><co:localization key='labelEstado' />:</label> 
										<select ng-model="filterestado" class="form-control"
											ng-options="enum.key as enum.value for enum in estadosServicoBordo"
											ng-change="mudaEstado('labelEstado', filterestado)"
											>
										</select>
									 </div>
									 
									 <!-- <div class="col-xs-6">
									 <label><co:localization key='labelPedidoAtracacao' />*:</label>
										<angucomplete id="edxPedidoAtracacaoCadFilter" 
											placeholder="<co:localization key='labelBuscarNavio'/>"  									            
										  	selectedattribute="filterpedidoAtracacaoId"
		                                    autocomplete="autocompletePedidoAtracacaoCadastroFilter"
		                                    clearfn="setClearPedidoAtracacaoIdFilter(theClearFunc)"
		                                    setfn="setTextPedidoAtracacaoIdFilter(theSetFunc)" /> 
										
									 </div> -->
									 			
								</div>
								
								<div class="row">
									
									<div class="col-xs-4">
										<label>De</label>
		                        		<input type="text" class="form-control" ng-model="filterdataEntrada" maxlength="140" data-datetime placeholder="<co:localization key='formatDate' />" />		                		
									</div>
									
									<div class="col-xs-4">
										<label>Até</label>
		                        		<input type="text" class="form-control" ng-model="filterdataSaida" maxlength="140" data-datetime placeholder="<co:localization key='formatDate' />" />		                		
									</div> 
								</div>
							</div>
							
							<table class="apl-btflt-ap">
								<tr>								
									<td>
										<button type="button" id="ncm_limpar"
											class="btn btn-warning pull-right" data-toggle="tooltip"
											data-placement="bottom" title="<co:localization key='buttonLimpar' />"
											ng-click="limparTodasAsGrids()">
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

			
				<!------------------------------------------------------------------------------------------------------------------------------------------>
				<!-- GridView da Consulta de Sessao-->
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
				<legend>Manutenir serviço de bordo</legend>	
				<div>				
					<div class="apl-panel-btns pull-right">						
						<button type="button" class="btn pull-left" data-toggle="tooltip" data-placement="bottom" ng-click="lPainel.ativar('detalhar');" title="<co:localization key='buttonDetalhar' />">
								<i class="fa fa-list fa-lg"></i>
						</button>
						<button 
							ng-show="perfis.includes('admin') || perfis.includes('cco') ||  perfis.includes('agencia')"
							type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap" ng-click="lPainel.ativar('incluir', prepareEntidade());"
							title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						
						<button 
							ng-show=" perfis.includes('admin') ||  perfis.includes('cco') ||  perfis.includes('agencia')"
							type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							 ng-click="lPainel.ativar('alterar',  prepareEntidadeAlterar());">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						
						<button
							ng-show=" perfis.includes('admin') ||  perfis.includes('cco')"
							type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap" ng-click="mudarEstado(1)"
							title="<co:localization key='buttonAprovar' />">
							<i class="fa fa-thumbs-up fa-lg"></i>
						</button>
						
						<button
							ng-show=" perfis.includes('admin') ||  perfis.includes('cco')"
							type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap" ng-click="prepareAprovadoRestricao()"
							title="<co:localization key='buttonAprovarRestricao' />">
							<i class="fa fa-thumbs-o-up fa-lg"></i>
						</button>
						
						<button
							ng-show=" perfis.includes('admin') ||  perfis.includes('cco')"
							type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap" ng-click="mudarEstado(2)"
							title="<co:localization key='buttonReprovar' />">
							<i class="fa fa-thumbs-down fa-lg"></i>
						</button>

						<!-- <button
							ng-show="perfil == 'admin' || perfil == 'cco'"
							type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap" ng-click="mudarEstado(4)"
							title="<co:localization key='buttonCancelar' />">
							<i class="fa fa-ban fa-lg"></i>
						</button> -->
																
						<button 
							ng-show="perfis.includes('admin') ||  perfis.includes('cco') ||  perfis.includes('agencia') "
							type="button" class="btn" data-toggle="tooltip"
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
				
				
				<!-- GridView Item serviço de bordo -->
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend>Documentos e registro de acessos</legend>
				
					
					<!-- INICIO TABS -->
					<div role="tabpanel" >
						<!-- Nav tabs -->
						<ul class="nav nav-tabs">
							<li data-ng-class="{active : tab == 'tabDocumentoServicoBordo'}"><a data-ng-click="tab = 'tabDocumentoServicoBordo'"><co:localization key="labelDocumentos" /></a></li>
							<li data-ng-class="{active : tab == 'tabAcessoServicoBordo'}"><a data-ng-click="tab = 'tabAcessoServicoBordo'"><co:localization key="labelAcessoServicoBordo" /></a></li>
						</ul>
						<!-- Tab panes -->
						<div class="tab-content apl-content-tbs clearfix text-left" ng-switch="tab">
							<%@include file="TabDocumentoServicoBordo.jsp" %>
							<%@include file="TabAcessoServicoBordo.jsp" %>
						</div>
					</div>
					<!-- FIM TABS -->

				</fieldset>	
			</div>
		</div>				
	</div>
</div>

<div>
	<%@include file="CadastrarServicoBordo.jsp" %>
	<%@include file="CadastrarDocumentoServicoBordo.jsp" %>
	<%@include file="AprovarRestricaoModal.jsp" %>
	<%@include file="RegistrarEntradaModal.jsp" %>
</div>

<div>
	<jsp:include page="/tosp/foundation/core/web/views/components/ConfirmBox.jsp"></jsp:include>
</div>
