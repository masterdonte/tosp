<%@page import="tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobraDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomanobra.model.RebocadorManobra"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomanobra.model.RebocadorManobraDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDEstado"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.Empresa"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.EmpresaDTO"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.Empresa.KDTipo"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.EmpresaObjetoDTO"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.EmpresaObjeto"%>
<%@page import="tosp.plugin.programacaonavio.kernel.planomanobra.model.CabecosDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo"%>
<%@page import="tosp.plugin.comun.generic.parametrizacao.model.UsuarioEmapDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var KDMessage = {
			"kdSelecionarPedidoAtracacao"                    : "<co:localization key='labelMensagemSelecionePedidoAtracacao' />",	
			"kdSelecionarMarcacaoManobra"                    : "<co:localization key='msgSelecionarMarcacaoManobra' />",	
			"kdSelecionarRebocadorManobra"                   : "<co:localization key='msgSelecionarRebocadorManobra' />",
			"kdABordoPOBNaoPreenchido"                       : "<co:localization key='msgInformarABordoPOB' />",
			"kdABordoPOBJaInformado"                         : "<co:localization key='msgABordoPOBJaInformado' />",
			"kdOperacaoInvalida"                             : "<co:localization key='msgOperacaoInvalida' />",
			"kdDadosEfetivosInformados"                      : "<co:localization key='msgDadosEfetivosInformados' />",
			"kdMotivoIndefinido"               				 : "<co:localization key='errorMotivoNaoDefinido' />",
			"kdOperacaoSucesso"               				 : "<co:localization key='operacaoSucesso' />",
			"kdConfirmacao"                                  : "<co:localization key='msgConfirmacao' />",
			"kdConfirmarOperacao"                            : "<co:localization key='msgConfirmarOperacao' />",
			"kdOperacaoNaoPermitida"                         : "<co:localization key='errorOperacaoNaoPermitida' />",
			"kdApenasOperacaoDesatracacao"                   : "Operação permitida apenas em manobra de desatracação.",
	};	
	
 	var KDLink = {
 			"kdFiltrar" 		            : "<c:url value='/ManutenirMarcacaoManobra/filtrar' />",
			"kdIncluir" 		            : "<c:url value='/ManutenirMarcacaoManobra/incluir' />",
			"kdAlterar" 		            : "<c:url value='/ManutenirMarcacaoManobra/alterar' />",
			"kdExcluir" 		            : "<c:url value='/ManutenirMarcacaoManobra/delete' />",			
			"kdFiltrarRebocadorManobra"     : "<c:url value='/ManutenirMarcacaoManobra/filtrarRebocadorManobra' />",
			"kdIncluirRebocadorManobra"     : "<c:url value='/ManutenirMarcacaoManobra/incluirRebocadorManobra' />",
		    "kdExcluirRebocadorManobra"     : "<c:url value='/ManutenirMarcacaoManobra/deletarRebocadorManobra' />",
			"kdAlterarRebocadorManobra"     : "<c:url value='/ManutenirMarcacaoManobra/alterarRebocadorManobra' />",						
			"kdValidarManobra" 	            : "<c:url value='/ManutenirMarcacaoManobra/validarManobra'  />",
			"kdAprovarManobra" 	            : "<c:url value='/ManutenirMarcacaoManobra/aprovarManobra'  />",
			"kdReprovarManobra"	            : "<c:url value='/ManutenirMarcacaoManobra/reprovarManobra' />",
			"kdCancelarManobra"	            : "<c:url value='/ManutenirMarcacaoManobra/cancelarManobra' />",		
			"kdPraticoABordo"	            : "<c:url value='/ManutenirMarcacaoManobra/praticoABordo' />",
			"kdEfetivarManobra"	            : "<c:url value='/ManutenirMarcacaoManobra/efetivarManobra' />",
			"kdListarTiposManobra"          : "<c:url value='/ManutenirMarcacaoManobra/buscarTiposManobra'/>",	
			"kdListarEstadosManobra"        : "<c:url value='/ManutenirMarcacaoManobra/buscarEstadosManobra'/>",				
			"kdListarMotivosCancelamento"   : "<c:url value='/ManutenirMarcacaoManobra/buscarMotivosCancelamento'/>",				
			"kdBuscarPedidoAtracacao"       : "<c:url value='/ManutenirPedidoAtracacao/filtrar'/>",
			"kdBuscarEmpresaObjeto"         : "<c:url value='/ManutenirEmpresaEmap/filtrarEmpresaObjeto'/>",			
			"kdFiltrarPedidoAtracacao"      : "<c:url value='/ManutenirMarcacaoManobra/filtrarPedidoAtracacao' />",
			"kdBordo"              		    : "<c:url value='/OperacaoNavio/listar/posicaoatracacao' />",
			"kdBuscarFluxoGrupo"		    : "<c:url value='/ManutenirFluxoGrupo/filtrar' />",
			"kdBuscarCabecos"			    : "<c:url value='/ManutenirMarcacaoManobra/buscarCabecos' />",
			"kdListarDirecoes"			    : "<c:url value='/ManutenirMarcacaoManobra/buscarDirecoes' />",
			"kdBuscarClienteLogado"         : "<c:url value='/Cliente/findUsuarioLogado' />",			
			"kdListarMotivosDesatracacao"   : "<c:url value='/ManutenirMarcacaoManobra/buscarMotivosDesatracacao'/>",
			"kdBuscarEmpresaAmarracao"      : "<c:url value='/ManutenirEmpresaEmap/filtrar'/>",
			"kdBuscarUsuarioLogado"  	    : "<c:url value='/ConfiguracaoEmap/perfisUsuarioLogado' />",
			"kdDesatracarFundeioDefinitivo"	: "<c:url value='/ManutenirMarcacaoManobra/desatracarFundeioDefinitivo' />",
			"kdDesatracarDefinitivoFundeio"	: "<c:url value='/ManutenirMarcacaoManobra/desatracarDefinitivoFundeio' />",
	};

 	var KDEntity = {
		"kdName" 				          : "<%=MarcacaoManobraDTO.class.getName()%>",		
		"kdSimpleName" 		              : "<%=MarcacaoManobraDTO.class.getSimpleName()%>",
		"kdNameRebocadorManobra"     	  : "<%=RebocadorManobraDTO.class.getName()%>",		
		"kdSimpleNameRebocadorManobra"    : "<%=RebocadorManobraDTO.class.getSimpleName()%>",
		"kdNamePedidoAtracacao"           : "<%=PedidoAtracacaoDTO.class.getSimpleName()%>",
		"kdNameEmpresaObjeto"	          : "<%=EmpresaObjetoDTO.class.getSimpleName()%>",
		"kdNameFluxoGrupo"				  : "<%=FluxoGrupoDTO.class.getSimpleName()%>",
		"kdNameCabecos"		  			  : "<%=CabecosDTO.class.getName()%>",
		"kdNameEmpresa"		  			  : "<%=EmpresaDTO.class.getName()%>",
		"kdNameUsuarioEmap"	 	       	  : "<%=UsuarioEmapDTO.class.getSimpleName()%>",
	};

 	var KDView = {
		"kdName"			      : "<%=MarcacaoManobra.class.getSimpleName()%>",
		"kdFilter" 			      : "<%=MarcacaoManobra.class.getSimpleName()%>",
		"kdFilterPedidoAtracacao" : "<%=PedidoAtracacao.class.getSimpleName()%>",
		"kdFilterEmpresaObjeto"   : "<%=EmpresaObjeto.class.getSimpleName()%>",
		"kdFilterRebocadorManobra": "<%=RebocadorManobra.class.getSimpleName()%>",
		"kdFilterFluxoGrupo"      : "<%= FluxoGrupo.class.getSimpleName() %>",
		"kdFilterEmpresa"         : "<%= Empresa.class.getSimpleName() %>",
 	};
 	
 	var KDFilterParams = {"pedidoAtracacaoId" : "", "tipoManobra": "", "estado": "", "criadoIni" : "","criadoFim": "",};
 	var KDFilterParamsPedidoAtracacao    = {"nomeNavio": "", "agenciaId" : "", "estadoForManobra" : true};
 	var KDFilterParamsPedidoAtracacaoCad = {"nomeNavio": "", "estado" : "<%=PedidoAtracacao.KDEstado.kdLiberado.ordinal()%>"};
 	var KDFilterParamsPratico    = {"nome": "", "tipo": "<%= KDTipo.kdPratico.ordinal()%>" };
 	var KDFilterParamsRebocador  = {"nome": "",	"tipo": "<%= KDTipo.kdRebocador.ordinal()%>", "marcacaoManobraId": ""};
	var KDFilterParamsFluxoGrupo = {"nome" : "", "modal" : <%= KDModal.kdPortuario.ordinal() %> };

 	var KDColumnsDefs = [
   		{name : "<co:localization key='labelPedidoAtracacao' />", field : "viewpedidoAtracacaoId"},
   		{name : "<co:localization key='labelBerco'           />", field : "viewfluxoGrupoId", width: 110},
   		{name : "<co:localization key='labelEstado'          />", field : "viewestado", width: 110},
   		{name : "<co:localization key='labelTipo'            />", field : "viewtipoManobra", width: 150},
   		{name : "<co:localization key='labelEmpresaAmarracao'/>", field : "viewempresaAmarracaoId", width: 250},
   		{name : "<co:localization key='labelPrevisao'        />", field : "previsaoPOB"},
   		{name : "<co:localization key='labelPratico'         />", field : "viewpraticoId"},
   		{name : "<co:localization key='labelABordoPOB'       />", field : "abordoPOB"},   		
   		{name : "<co:localization key='labelEfetivacao'      />", field : "efetivacaoManobra"},
   		{name : "<co:localization key='labelTipoCancelamento'/>", field : "viewtipoCancelamento", visible: false,  width: 300},
   		{name : "<co:localization key='labelMotivo'          />", field : "motivo", visible: false,  width: 300},
   		{name : "<co:localization key='labelObservacao'      />", field : "observacao", visible: false,  width: 300},
   	];

 	var KDColumnsDefsRebocadorManobra = [
    	{name : "<co:localization key='labelID' />", field : "id"},
    	{name : "<co:localization key='labelRebocador' />", field : "viewrebocadorId"}
 	];
 	
 	var kdAtracacao    = "<%= MarcacaoManobra.KDTipoManobra.kdAtracacao.ordinal() %>"; 
 	var kdShift  	   = "<%= MarcacaoManobra.KDTipoManobra.kdPermutacao.ordinal() %>";
 	var kdDesatracacao = "<%= MarcacaoManobra.KDTipoManobra.kdDesatracacao.ordinal() %>";
 	var kdDesatracacaoFundeio = "<%= MarcacaoManobra.KDTipoManobra.kdDesatracacaoFundeio.ordinal() %>"; 	
 	var kdMarcacaoEstadoCancelado = "<%=MarcacaoManobra.KDEstado.kdCancelado.ordinal()%>";
 	var strDesatracacao = "DESATRACAÇÃO";
 	
	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);	
	$('[data-valor-numerico]').mask("00.00", maskOptions);
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='manutenirMarcacaoManobra' /></h4>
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
								<div class="col-xs-8">
									<label><co:localization key='labelPedidoAtracacao' />:</label>
									<angucomplete id="edxPedidoAtracacao"
										placeholder="<co:localization key='labelBuscarNavio'/>"
										selectedattribute="filterpedidoAtracacaoId"
										autocomplete="autocompletePedidoAtracacao"
										clearfn="setClearPedidoAtracacaoFunc(theClearFunc)"
										setfn="setTextPedidoAtracacaoFunc(theSetFunc)" 
										field-required="true"/>									
								</div>								
							</div>
							<div class="row">
								<div class="form-group">									
									<div class="col-xs-4">
										<label><co:localization key='labelTipoManobra' />*:</label>
										<select ng-model="filtertipoManobra" class="form-control"
											ng-options="enum.key as enum.value for enum in manobras">
										</select>	             						                    	
				                   	</div>				              				              
				                   	<div class="col-xs-4">
										<label><co:localization key='labelEstado' />:</label>
										<select ng-model="filterestado" class="form-control" ng-options="enum.key as enum.value for enum in estados">
											<option value=""></option>
										</select>									
									</div>
								</div>
							</div>
							<div class="row">
								<div class="form-group">									
									<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelCriadoDe' />:</label>
										<input ng-model="filtercriadoIni" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
				                   	</div>				              				              
				                   	<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelCriadoAte' />:</label>
										<input ng-model="filtercriadoFim" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
				                   	</div>
								</div>
							</div>
		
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
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" ng-click="pesquisarComFiltro();">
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
					<legend><co:localization key='manutenirMarcacaoManobra' /></legend>			
					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn pull-left" data-toggle="tooltip" data-placement="bottom" ng-click="lPainel.ativar('detalhar');" title="<co:localization key='buttonDetalhar' />">
							<i class="fa fa-list fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"
							data-whatever="@twbootstrap" ng-click="lPainel.ativar('incluir', prepareIncluir());"
							title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							 ng-click="lPainel.ativar('alterar', prepareEditar());">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
												
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonValidar' />"
							 ng-click="tratarMarcacaoManobra('validar');">
							<i class="fa fa-check fa-lg"></i>
						</button>
						<button type="button" class="btn btn" data-toggle="tooltip" ng-show="userinterno"
							data-placement="bottom" title="<co:localization key='buttonAprovar' />"
							ng-click="tratarMarcacaoManobra('aprovar');">
						    <i class="fa fa-thumbs-up fa-lg"></i>
						</button>
						<button type="button" class="btn btn" data-toggle="tooltip" ng-show="userinterno"
							data-placement="bottom" title="<co:localization key='buttonReprovar' />"
							ng-click="prepareCancelarReprovar('reprovar');">
						    <i class="fa fa-thumbs-down fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonCancelar' />"
							 ng-click="prepareCancelarReprovar('cancelar');">
							<i class="fa fa-ban fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" ng-show="userinterno"
							data-placement="bottom" title="<co:localization key='buttonPOB' />"
							 ng-click="prepareInformarPOB();">
							<i class="fa fa-calendar-check-o fa-lg"></i>
						</button>	
						<button type="button" class="btn" data-toggle="tooltip" ng-show="userinterno"
							data-placement="bottom" title="<co:localization key='buttonEfetivarManobra' />"
							 ng-click="prepareEfetivarManobra();">
							<i class="fa fa-anchor fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" ng-show="userinterno"
							data-placement="bottom" title="<co:localization key='buttonAlterarDesatracacao' />"
							 ng-click="mudarDesatracacao();">
							<i class="fa fa-ship fa-lg"></i>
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
						<co:localization key='labelRebocadorManobra' />
					</legend>
	
					<div class="row">
						<div class="col-md-6">
							<label><co:localization key='labelRebocador' />:</label>
							<angucomplete id="edxRebocadorCad" 
							  placeholder="<co:localization key='labelRebocador'/>"               
							  selectedattribute="entidadeRebocadorManobra.rebocadorId"
							  autocomplete="autocompleteRebocador"
							  clearfn="setClearRebocador(theClearFunc)"
							  setfn="setTextRebocador(theSetFunc)" />
						</div>
					</div>
	
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"
							title="<co:localization key='buttonIncluir' />"
							data-ng-click="lPainelRebocadorManobra.ativar('incluir_rebocador')">
							<i class="fa fa-arrow-down fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom"
							title="<co:localization key='buttonExcluir' />"
							data-ng-click="lPainelRebocadorManobra.ativar('excluir_rebocador')">
							<i class="fa fa-arrow-up fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom"
							title="<co:localization key='buttonCarregarFormato' />"
							data-ng-click="lPainelRebocadorManobra.ativar('carregar_rebocador')">
							<i class="fa fa-spinner fa-lg"></i>
						</button>
	
					</div>
		
					<div id="gridOptionsRebocadorManobra"
						ui-grid="gridOptionsRebocadorManobra" ui-grid-exporter
						ui-grid-selection ui-grid-resize-columns ui-grid-move-columns
						class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
						<button ng-disabled="lFiltroRebocadorManobra.page() == 0"
							data-ng-click="filtrarRebocadorManobra(false)" type="button"
							class="btn btn-primary btn-xs">
							<span aria-hidden="true">&larr;</span>
							<co:localization key="labelAnterior" />
						</button>
						<label>{{lFiltroItemTarifaPortuaria.page() + 1}}</label>
						<button ng-disabled="gridOptionsRebocadorManobra.data.length < 20"
							data-ng-click="filtrarRebocadorManobra(true)" type="button"
							class="btn btn-primary btn-xs">
							<co:localization key="labelProximo" />
							<span aria-hidden="true">&rarr;</span>
						</button>
						<div class="apl-tf-grd pull-right">
							<co:localization key="labelNroRegistros" />
							: <span>{{gridOptionsRebocadorManobra.data.length}}</span>
						</div>
					</footer>
				</fieldset>
				
								
			</div>
		</div>				
	</div>
</div>

<div>
	<%@include file="CadastrarMarcacaoManobra.jsp" %>
	<%@include file="ReprovarCancelarManobra.jsp" %>
	<%@include file="InformarPraticoABordo.jsp" %>
	<%@include file="EfetivarMarcacaoManobra.jsp" %>	
	<jsp:include page="/tosp/foundation/core/web/views/components/ConfirmBox.jsp"></jsp:include>
</div>

