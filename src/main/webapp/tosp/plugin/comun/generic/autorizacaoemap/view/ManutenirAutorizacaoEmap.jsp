<%@page import="tosp.product.alm.nucleus.generic.colaboradores.carrier.model.Carrier"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.carrier.model.CarrierDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoTipo"%>
<%@page import="tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoTipoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.motorista.model.Motorista"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.motorista.model.MotoristaDTO"%>
<%@page import="tosp.foundation.core.kernel.couser.model.CoUser"%>
<%@page import="tosp.foundation.core.kernel.couser.model.CoUserDTO"%>
<%@page import="tosp.plugin.comun.generic.autorizacaoemap.model.AutorizacaoEmapDTO"%>
<%@page import="tosp.plugin.comun.generic.parametrizacao.model.UsuarioEmapDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.autorizacao.model.Autorizacao"%>
<%@page import="tosp.product.alm.nucleus.segregated.autorizacao.model.Autorizacao.KDEstado"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags"%>

<script type="text/javascript">
var KDMessage = {
		"kdSelecioneRegistro"           : "<co:localization key='msgSelecioneRegistro' />",
		"kdConfirmacao"                 : "<co:localization key='msgConfirmacao' />",
		"msgTransporteIndefinido"       : "<co:localization key='erroTransporteNaoDefinido' />",			
		"msgClienteIndefinido"          : "Cliente não preenchido",			
		"msgCarrierIndefinido"          : "Transportadora não preenchido",			
		"msgCondutorIndefinido"         : "Motorista não preenchido",			
		"msgTipoEsIndefinido"           : "Entrada/Saida não preenchido",			
		"msgAutorizacaoTipoIndefinido"  : "Tipo Autorização não preenchido",			
		"msgNroEixoIndefinido"          : "Nro de eixos não preenchido",					
		"msgAutorizacaoCriada"          : "Autorização criada com sucesso",					
	};

	var KDLink = {
		"kdFiltrar" 				 : "<c:url value='/AutorizacaoEmap/filtrar' />",
		"kdIncluir" 				 : "<c:url value='/AutorizacaoEmap/autorizar' />",
		"kdAlterar" 				 : "<c:url value='/ManutenirAutorizacao/alterar' />",
		"kdExcluir" 				 : "<c:url value='/ManutenirAutorizacao/delete' />",
		"kdAutorizar" 				 : "<c:url value='/ManutenirAutorizacao/autorizar' />",
		"kdNaoAutorizar" 			 : "<c:url value='/ManutenirAutorizacao/naoAutorizar' />",
		"kdCancelar" 			     : "<c:url value='/ManutenirAutorizacao/cancelar' />",
		"kdImprimirTicket" 			 : "<c:url value='/ManutenirAutorizacao/imprimirTicket' />",
		"kdBuscarTransporte"  	     : "<c:url value='/Transporte/buscar' />",
		"kdBuscarTransportadora"     : "<c:url value='/ManutenirCarrier/filtrar' />",
		"kdBuscarCliente"            : "<c:url value='/ManutenirCliente/filtrar' />",
		"kdBuscarUsuarioAut"         : "<c:url value='/CoUser/list/users' />",		
		"kdBuscarCondutor"           : "<c:url value='/ManutenirMotorista/filtrar' />",		
		"kdListarEstadosAutorizacao" : "<c:url value='/AutorizacaoEmap/buscarEstadosAutorizacao'/>",
		"kdListartiposAutorizacao"   : "<c:url value='/ManutenirAutorizacaoTipo/filtrar'/>",
		"kdListarEntradaSaida"       : "<c:url value='/AutorizacaoEmap/buscarEntradaSaida'/>",
		"kdBuscarUsuarioLogado"  	 : "<c:url value='/ConfiguracaoEmap/buscarPerfisUsuario' />",		
	};
		
	var KDEntity = {
		"kdName" 			       : "<%=AutorizacaoDTO.class.getName()%>",		
		"kdSimpleName" 		 	   : "<%=AutorizacaoDTO.class.getSimpleName()%>",
		"kdNameCliente" 	       : "<%=ClienteDTO.class.getSimpleName()%>",
		"kdNameTransporte"	 	   : "<%=TransporteDTO.class.getSimpleName()%>",
		"kdNameTransportadora"	   : "<%=CarrierDTO.class.getSimpleName()%>",
		"kdNameUsuario"	 	       : "<%=CoUserDTO.class.getSimpleName()%>",
		"kdNameCondutor"	 	   : "<%=MotoristaDTO.class.getSimpleName()%>",
		"kdNameTipoAutorizacao"    : "<%=AutorizacaoTipoDTO.class.getSimpleName()%>",
	};
	
	var KDView = {
		"kdName"			   		: "<%=Autorizacao.class.getSimpleName() %>",
		"kdFilter" 			   		: "<%=Autorizacao.class.getSimpleName() %>",
		"kdNameEstado"        		: "<%=Autorizacao.class.getSimpleName() %>",
		"kdFilterCliente"	   		: "<%=Cliente.class.getSimpleName() %>",		
		"kdFilterTransporte"   		: "<%=Transporte.class.getSimpleName()%>",	
		"kdFilterTransportadora"    : "<%=Carrier.class.getSimpleName()%>",
		"kdFilterUsuario"      		: "<%=CoUser.class.getSimpleName()%>",
		"kdFilterCondutor"     		: "<%=Motorista.class.getSimpleName()%>",
		"kdFilterTipoAutorizacao"   : "<%=AutorizacaoTipo.class.getSimpleName()%>",
	};
	
	var KDFilterParams = {
		"transporteId" : "", 
		"condutorId" : "", 
		"tipoES" : "", 
		"estado": "",
		"validadeInicio" : "", 
		"validadeFim" : "",
		"usuarioId" : "", 
		"clienteId": "", 
		"autorizacaoTipoId": "", 
		"carrierId": "",
		"clienteLogadoId": "",
	};

	var KDFilterParamsCliente      = {
			"nome" : ""
	};

	var KDFilterParamsUsuarioAut   = {
			"name" : ""
	};

	var KDFilterParamsCondutor      = {
			"nome" : ""
	};
	
	var KDFilterParamsTipoAutorizacao = {
			"nome" : ""
	};

	var KDFilterParamsValInicio      = {
			"validadeInicio" : ""
	};

	var KDFilterParamsValFim      = {
			"validadeFim" : ""
	};
	
	var KDFilterParamsTransportadora      = {
			"nome" : ""
	};
	
	var KDFilterParamsTransporte = {
		"nome" : "",
		"modal": "<%= KDModal.kdRodoviario.ordinal()%>"
	};

	var KDColumnsDefs = [
		{name : "Placa",          field : "viewtransporteId"},
		{name : "Motorista",      field : "viewcondutorId"},
		{name : "Cliente",        field : "viewclienteIdFin"},
		{name : "Estado ",        field : "viewestado"},
		{name : "Validade",       field : "validade"},
		{name : "Autorizador",    field : "viewusuarioIdAut"},			
		{name : "Entrada/Saída",  field : "viewtipoES"},	
	];	

	
	var KDEnumEstadoAutorizacao = {
		"kdProposto" : "<%= KDEstado.kdProposto.ordinal() %>",
	};
	
	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				Cadastro de Autorização
				<button type="button" class="apl-ad-fav pull-right" data-toggle="tooltip" 
					data-placement="bottom" title="Adicionar favorito">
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
									<label>Transporte:</label>
			                        <angucomplete id="edxTransporteFilter"
						              placeholder="Transporte"						              						             
						              selectedattribute="filtertransporteId"
						              autocomplete="autocompleteTransporte"
						              clearfn="setClearTransporteFilter(theClearFunc)"
						              setfn="setTextTransporteFilter(theSetFunc)" />									
								</div>
								<div class="col-xs-4">				             		
			                    	<label>Motorista:</label>
									<angucomplete id="edxcondutorIdFilter"
										placeholder="Buscar Motorista"
										selectedattribute="filtercondutorId"
										autocomplete="autocompleteCondutor"
										clearfn="setClearCondutorFilter(theClearFunc)"
										setfn="setTextCondutorFilter(theSetFunc)" />	                   										
								</div>
								<div class="col-xs-4">
									<label><co:localization key='labelEstado' />:</label>
									<select ng-model="filterestado" class="form-control" ng-options="enum.key as enum.value for enum in estadosAutorizacao">
										<option></option>
									</select>
								</div>
							</div>
							
							<div class="row">
								<div class="form-group">              				              
				                   	<div class="col-xs-4">		
				                    	<label>Validade Inicio:</label>		             		
										<input ng-model="filtervalidadeInicio" type="text" class="form-control col-xs-2" data-datetime placeholder="<co:localization key='formatDateTime' />" 
										/>
				                   	</div>              				              
				                   	<div class="col-xs-4">
				                   		<label>Validade Fim:</label>
				                   		<input ng-model="filtervalidadeFim" type="text" class="form-control col-xs-2" data-datetime placeholder="<co:localization key='formatDateTime' />" 
				                   		/>
				                   	</div>
									<div class="col-xs-4">
										<label>Entrada/Saída:</label>
										<select ng-model="filtertipoES" class="form-control" ng-options="enum.key as enum.value for enum in entradaSaida">
											<option></option>
										</select>
									</div>	
								</div>
							</div>
							
							<div class="row">
								<div class="form-group">										
									<div class="col-xs-4">			             		
				                    	<label>Usuário Autorizador:</label>
										<angucomplete id="edxUsuarioIdFilter"
											placeholder="Buscar Autorizador"
											selectedattribute="filterusuarioId"
											autocomplete="autocompleteUsuarioAut"
											clearfn="setClearUsuarioAutFilter(theClearFunc)"
											setfn="setTextUsuarioAutFilter(theSetFunc)" />
				                   	</div>										
									<div class="col-xs-4">			             		
				                    	<label>Cliente:</label>
										<angucomplete id="edxClienteFilter"
											placeholder="Buscar Cliente"
											selectedattribute="filterclienteId"
				              				ng-disabled="clienteLogadoId != null"
											autocomplete="autocompleteCliente"
											clearfn="setClearClienteFilter(theClearFunc)"
											setfn="setTextClienteFilter(theSetFunc)" />
				                   	</div>	
								</div>
							</div>
						</div>													
						<table class="apl-btflt-ap">
							<tr>								
								<td>
									<button type="button" id="ncm_limpar" class="btn btn-warning pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonLimpar' />" ng-click="limparTodasAsGrids();">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" id="ncm_pesquisar" class="btn btn-success pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" ng-click="filtrarPrincipal();">
										<i class="fa fa-search"></i>
									</button>
								</td>
								<td>
									<button type="button" id="ncm_ajuda" class="btn btn-primary pull-right" data-toggle="tooltip"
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
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend>Autorização</legend>					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn pull-left" data-toggle="tooltip" data-placement="bottom" ng-click="lPainel.ativar('detalhar');" title="<co:localization key='buttonDetalhar' />">
							<i class="fa fa-list fa-lg"></i>
						</button>
					
						<button type="button" class="btn" data-toggle="tooltip" title="<co:localization key='buttonIncluir' />"
							data-whatever="@twbootstrap" ng-click="lPainel.ativar('incluir', prepareCadastrar());">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						
						<button type="button" class="btn" data-toggle="tooltip" title="Cancelar"
							data-whatever="@twbootstrap" ng-click="cancelar();">
							<i class="fa fa-times-circle fa-lg"></i>
						</button>
						
						<button type="button" class="btn btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonImprimir' />"
							ng-click="imprimirAutorizacao();">
						    <i class="fa fa-print fa-lg"></i>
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
				
			</div>
		</div>				
	</div>
</div>

<div>
	<%@include file="AutorizacaoEmap.jsp"%>
</div>
