<%@page import="tosp.common.aam.generic.dispositivo.model.DispositivoFisico"%>
<%@page import="tosp.common.aam.generic.dispositivo.model.DispositivoFisicoDTO"%>
<%@page import="tosp.plugin.comun.generic.parametrizacao.model.UsuarioEmapDTO"%>
<%@page import="tosp.common.exd.generic.fontedado.model.FonteDado"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaDTO"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria"%>
<%@page import="tosp.plugin.hardware.kernel.fluxos.model.BilhetePesagem"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.motorista.model.MotoristaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional.kdPerfilOO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags"%>

<script type="text/javascript">

 	var KDMessage = {		
		"kdSelectRegister"		: "<co:localization key='msgSelectRegister' />",
	};
 	
 	var KDLink = {
		"kdBuscarTransporteMovimento" 	: "<c:url value='/Transporte/buscarMovimento' />",
		"kdBuscarOperacaoModal"		    : "<c:url value='/OperacaoModal/filtrar'/>",
		"kdBuscarTransporte"            :  "<c:url value='/Transporte/buscar' />",
		"kdFiltrarOO" 			        : "<c:url value='/ConsultarOrgOperacional/filtrar' />",
		"kdBuscarCliente"               : "<c:url value='/ManutenirCliente/filtrar' />",
		"kdFiltrar" 		            : "<c:url value='/RelatorioPesagem/filtrar' />",
		"kdBuscarClienteLogado"         : "<c:url value='/Cliente/findUsuarioLogado' />",
		"kdBuscarGrupoMercadoria"       : "<c:url value='/Mercadoria/buscarGrupoMercadoria' />",
		"kdImprimir" 					: "<c:url value='/ConfiguracaoEmap/report' />",
		"kdBuscarPerfisUsuarioLogado"   : "<c:url value='/ConfiguracaoEmap/perfisUsuarioLogado' />",
		"kdPesagemReport"		        : "<c:url value='/RelatorioPesagem/pesagemReport' />",
		"kdBuscarDispositivoFisico"     : "<c:url value='/ManutenirDispositivoFisico/filtrar' />",
	};

 	var KDEntity = {
		"kdName" 				        : "<%=BilhetePesagem.class.getName()%>",		
		"kdSimpleName" 			        : "<%=BilhetePesagem.class.getSimpleName()%>",
		"kdNameTransporteMovimento"		: "<%=TransporteMovimentoDTO.class.getSimpleName()%>",
		"kdNameOperacaoModal"		    : "<%=OperacaoModalDTO.class.getName()%>",
		"kdNameTransporte"              : "<%=TransporteDTO.class.getSimpleName()%>",
		"kdNameMotorista" 				: "<%=MotoristaDTO.class.getName()%>",
		"kdSimpleNameCliente"	        : "<%=ClienteDTO.class.getSimpleName()%>",
		"kdNameBilhete"			        : "<%=BilhetePesagem.class.getName()%>",
		"kdNameClienteLogado" 			: "<%=ClienteDTO.class.getName()%>",
		"kdNameGrupoMercadoria"     	: "<%=GrupoMercadoriaDTO.class.getName()%>",
		"kdNameUsuarioEmap"	 	        : "<%=UsuarioEmapDTO.class.getSimpleName()%>",
		"kdNameDispositivoFisico"	    : "<%=DispositivoFisicoDTO.class.getName()%>",
	}; 		
	
	var KDView = {
		"kdName"			          : "<%=BilhetePesagem.class.getSimpleName() %>",
		"kdFilter" 			          : "<%=BilhetePesagem.class.getSimpleName() %>",
		"kdFilterTransporteMovimento" : "<%=TransporteMovimento.class.getSimpleName()%>",
		"kdFilterOperacaoModal"	      : "<%=OperacaoModal.class.getSimpleName() %>",
		"kdFilterTransporte" 		  : "<%=Transporte.class.getSimpleName()%>",
		"kdFilterOO" 				  : "<%= OrganizacaoOperacional.class.getSimpleName() %>",
		"kdFilterCliente"	          : "<%= Cliente.class.getSimpleName() %>",
		"kdFilterBilhete"             : "<%= BilhetePesagem.class.getSimpleName() %>",
		"kdFilterGrupoMercadoria" 	  : "<%= GrupoMercadoria.class.getSimpleName() %>",
		"kdFilterFonteDado" 	  	  : "<%= FonteDado.class.getSimpleName() %>",
		"kdFilterDispositivoFisico"   : "<%=DispositivoFisico.class.getSimpleName() %>",
 	};

	var KDFilterParams = {
			"navioMovimentoId" 		: 0,
			"labelNavioMovimento"	: "",
			"operacaoModalId" 		: 0,
			"labelOperacaoModal"	: "",
			"veiculoId" 			: 0,
			"labelVeiculo"		    : "",
			"motoristaId" 			: 0,
			"labelMotorista"		: "",
			"clienteId" 			: 0,
			"labelCliente"          : "",
			"operadorId" 			: 0,
			"labelOperador"         : "",
			"produtoId" 			: 0,
			"labelProduto"			: "",
			"clienteUsuarioId"      : 0,
			"carrierId"      	    : 0,
			"despachanteId"      	: 0,
			"agenciaId"      	    : 0,
			"ticket"                : 0,
			"balanca"               : "BX",
			"pesagemIni" 			: "",
			"pesagemFim" 			: "",
			"dispositivoFisicoId"   : "",
			"labelDispositivoFisico": "",
	};

 	var KDFilterParamsTransporteMovimento = {"nomeTransporte" : "", "modal" : "<%=KDModal.kdPortuario.ordinal()%>"};
 	var KDFilterParamsOperacaoModal = { "nomeTransporte"	: ""};
	var KDFilterParamsTransporte = {"identificador" : "", "modal" : "<%= KDModal.kdRodoviario.ordinal() %>"};	
	var KDFilterParamsMotorista = {"perfil" : <%=kdPerfilOO.MOTORISTA.getValorDecimal()%>,"nome" : ""};	
	var KDFilterParamsCliente    = {"nome" : ""};
	var KDFilterParamsGrupoMercadoria = { "nroGrupo" : ""};
	var KDFilterParamsDispositivoFisico = {"descricao" : "", "nome" : ""};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelTicket' />", field : "ticket"},
		{name : "<co:localization key='labelPlaca' />", field : "placa"},
		{name : "<co:localization key='labelCliente' />", field : "cliente"},
		{name : "<co:localization key='labelFluxo' />", field : "fluxo", visibble: false},
		{name : "<co:localization key='labelGrupoMercadoria' />", field : "produto"},
		{name : "<co:localization key='labelDispositivo' />", field : "coletor", visible : true},
		{name : "<co:localization key='kdBalanca' />", field : "balanca"},
		{name : "<co:localization key='labelDataTara' />", field : "dataTara"},
		{name : "<co:localization key='labelTara' />", field : "pesoTara"},
		{name : "<co:localization key='labelDataPeso' />", field : "dataPeso"},
		{name : "<co:localization key='labelPesoBruto' />", field : "pesoBruto"},
		{name : "<co:localization key='labelPesoLiquido' />", field : "pesoLiquido"}
	];
	
	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);
	
	var PreCondicaoJanela = true;
</script>

<style>
	.spacerow {
	    border-spacing: 1px !important; 
	    border-collapse: separate;
	}
</style>

<div class="container-fluid conteudo">	
		
	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4>
					<co:localization key='menuRelatoriosEmap' />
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

       					<div class="apl-tbl-M spacerow">
       						<div class="pull-left" style="width:900px; margin-left:10px">
       							
       							<div class="row">
									<div class="col-xs-4">
										<label><co:localization key='titleNavio' />:</label>
										<angucomplete id="edxViagem"
											placeholder="<co:localization key='labelBuscarViagem'/>"
											selectedattribute="filternavioMovimentoId"
											autocomplete="autocompleteTransporteMovimento"
											clearfn="setClearTransporteMovimentoFunc(theClearFunc)"
											setfn="setTextTransporteMovimentoFunc(theClearFunc)" />
									</div>									
									<div class="col-xs-4">
										<label><co:localization key='labelOperacaoModal' />:</label>
										<angucomplete id="edxOperacaoModalFunc" placeholder="<co:localization key='labelBuscarOperacao'/>"  									            
										  	selectedattribute="filteroperacaoModalId"
			                                autocomplete="autocompleteOperacaoModal"
			                                clearfn="setClearOperacaoModalFunc(theClearFunc)"
			                                setfn="setTextOperacaoModalFunc(theSetFunc)"/>
									</div>																											
									<div class="col-xs-4">
										<label><co:localization key='labelVeiculo' />:</label>
										<angucomplete 
											id="edxNavio"
											placeholder="<co:localization key='labelBuscarTransporte'/>"              
											selectedattribute="filterveiculoId"											
											autocomplete="autocompleteTransporte"
											clearfn="setClearTransporteFunc(theClearFunc)"
											setfn="setTextTransporteFunc(theSetFunc)" />	
									</div>									
								</div>
       							
   								<div class="row">
									<div class="col-xs-3">											
										<label><co:localization key='labelCliente' />:</label>										
										<angucomplete id="edxClienteId"
											placeholder="<co:localization key='labelBuscarCliente'/>"              
											selectedattribute="filterclienteId"
											autocomplete="acCliente"
					              			clearfn="setClearClienteFunc(theClearFunc)"
					              			setfn="setTextClienteFunc(theSetFunc)"/>									 
									</div>
									<div class="col-xs-3">
										<label><co:localization key='labelGrupoMercadoria' />:</label>											
										<angucomplete id="edxGrupoMercadoria"
											placeholder="<co:localization key='labelBuscarGrupoMercadoria'/>"
											selectedattribute="filterprodutoId"
											autocomplete="autocompleteGrupoMercadoria"
											clearfn="setClearGrupoMercadoriaFunc(theClearFunc)"
											setfn="setTextGrupoMercadoriaFunc(theSetFunc)"/>	
									</div>
									<div class="col-xs-3">
                                       <label><co:localization key='labelMotorista' />:</label>
                                        <angucomplete id="edxoo"
								              placeholder="<co:localization key='labelBuscarMotorista'/>"
								              selectedobject="objetomotomov"
								              selectedattribute="filtermotoristaId"
								              autocomplete="autocompleteMotorista"
								              clearfn="setClearMotoristaFunc(theClearFunc)"
								              setfn="setTextMotoristaFunc(theSetFunc)" />	
									</div>
									<div class="col-xs-3">									
					            		<label><co:localization key='labelDispositivo' />:</label>
										<angucomplete id="edxFiltroDispositivoFisico"
								          placeholder="<co:localization key='labelDispositivo'/>"
					         			  selectedattribute="filterdispositivoFisicoId"
							              autocomplete="autocompleteDispositivoFisico"
							              clearfn="setClearDispositivoFisicoFunc(theClearFunc)"
							              setfn="setTextDispositivoFisicoFunc(theSetFunc)" />
									</div>																																			
								</div>															
																
								<div class="row">
									<div class="col-xs-3">			             		
				                    	<label><co:localization key='labelTicket' />:</label>
										<input ng-model="filterticket" type="text" ng-blur="updateField('ticket', filterticket)" class="form-control" oninput="this.value = this.value.replace(/[^0-9]/g, '');" maxlength="7" />
				                   	</div>
				                   	<div class="col-xs-3">
										<label><co:localization key='kdBalanca' />:</label>
										<select ng-model="filterbalanca" class="form-control" ng-options="enum.key as enum.value for enum in balancas"></select>
									</div>									
				                    <div class="col-xs-3">			             		
				                    	<label><co:localization key='labelInicio' />:</label>
										<input ng-model="filterpesagemIni" type="text" ng-blur="updateField('pesagemIni', filterpesagemIni)" class="form-control" data-datetime placeholder="DD/MM/YYYYY HH:MM" />
				                   	</div>				              				              
				                   	<div class="col-xs-3">			             		
				                    	<label><co:localization key='labelFim' />:</label>
										<input ng-model="filterpesagemFim" type="text" ng-blur="updateField('pesagemFim', filterpesagemFim)" class="form-control" data-datetime placeholder="DD/MM/YYYYY HH:MM" />
				                   	</div>	

								</div>
							</div>
						</div>
						<table class="apl-btflt-ap">
							<tr>
								<td>
									<button type="button" id="limpar" class="btn btn-warning pull-right"
										data-placement="bottom" title="<co:localization key='buttonLimpar' />"
										 data-toggle="tooltip" ng-click="lFiltro.limparFiltro()">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" id="pesquisar" class="btn btn-success pull-right" ng-show="!isRestrito"
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" 
										data-toggle="tooltip" ng-click="prepareFilter()">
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
				<div>
					<!------------------------------------------------------------------------------------------------------------------------------------------>
					<!-- GridView da Consulta de Sessao-->
					<fieldset class="apl-fldset-flt apl-group-grdv clearfix" ng-show="!isRestrito">
						<legend><co:localization key='SubtituloRePesagem' /></legend>
						
						<div class="apl-panel-btns pull-right">				
								<button type="button" class="btn" data-toggle="tooltip" title="Imprimir Bilhete" ng-show="true"
										data-placement="bottom" data-ng-click="imprimirBilhete()">
										<i class="fa fa-ticket fa-lg"></i>
								</button>
								<button type="button" class="btn" data-toggle="tooltip" title="Imprimir Todos" ng-show="true"
										data-placement="bottom" data-ng-click="imprimirTodos()">
										<i class="fa fa-print fa-lg"></i>
								</button>
								 <button id="sumirLinkId" type="button" class="btn" data-toggle="tooltip" ng-show="false"
										data-placement="bottom" data-ng-click="sumirLink()">
										<i class="fa fa-cog fa-lg"></i>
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
				</div>

			</form>
			<div></div>
		</div>
	</div>
</div>