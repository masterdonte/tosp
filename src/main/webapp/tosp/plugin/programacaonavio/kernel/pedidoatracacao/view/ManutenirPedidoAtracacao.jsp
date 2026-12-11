<%@page import="tosp.product.alm.nucleus.generic.transportes.linhaservico.model.LinhaServico"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.linhaservico.model.LinhaServicoDTO"%>
<%@page import="tosp.plugin.comun.generic.parametrizacao.model.UsuarioEmapDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.HistoricoPedidoAtracacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.HistoricoPedidoAtracacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ArquivoPedidoAtracacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ArquivoPedidoAtracacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.BloqueioPedidoAtracacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.BloqueioPedidoAtracacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.BloqueioPedidoAtracacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.TarifaPedidoAtracacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.TarifaPedidoAtracacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.product.alm.nucleus.generic.padroes.ncm.model.NCM"%>
<%@page import="tosp.product.alm.nucleus.generic.padroes.ncm.model.NCMDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModal"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModalDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.agencia.model.Agencia"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.agencia.model.AgenciaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.Navio"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioDTO"%>
<%@page import="tosp.plugin.comun.generic.piclub.model.PIClubDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.porto.model.PortoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.carrier.model.CarrierDTO"%>
<%@page import="tosp.plugin.comun.generic.piclub.model.PIClub"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.porto.model.Porto"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.carrier.model.Carrier"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags" %>

<script type="text/javascript">

	var KDMessage = {
		"kdSelecionarPedidoAtracacao"                    : "<co:localization key='labelMensagemSelecionePedidoAtracacao' />",
		"kdmsgOperacaoRealizadaComSucesso"               : "<co:localization key='msgOperacaoRealizadaComSucesso' />",
		"kdmsgOperacaoRealizadaComErro"                  : "<co:localization key='msgOperacaoRealizadaComErro' />",
		"kdmsgOperacaoRealizadaJaRealizadaNesseRegistro" : "<co:localization key='msgOperacaoRealizadaJaRealizadaNesseRegistro' />",
		"kdSelecionarItemPedidoAtracacao"                : "<co:localization key='labelMensagemSelecioneItemPedidoAtracacao' />",
		"kdSucessoGeracaoTarifas"   	                 : "<co:localization key='labelMensagemSucessoGeracaoTarifas' />",
		"kdSucessoValidacaoTarifas" 	                 : "<co:localization key='labelMensagemSucessoValidacaoTarifas' />",
		"kdSucessoCancelarPedido" 	                     : "<co:localization key='labelMensagemCancelarPedidoAtracacao' />",
		"kdMotivoCancelNaoPreenchido" 	                 : "<co:localization key='erroCancelamentoNaoPreenchido' />",				
		"kdSelecionarBloqueioPedido" 	                 : "<co:localization key='labelMensagemSelecioneRegistroBloqueio' />",
		"kdSelecionarNavio" 	                 		 : "<co:localization key='labelMensagemSelecioneNavio' />",		
		"kdNorNaoPreenchido" 	                 		 : "<co:localization key='labelNorNaoPreenchido' />",
		"kdSucessoAtualizarNor" 	                 	 : "<co:localization key='labelSucessoAtualizarNor' />",
		"kdNorJaInformado" 	                 	 		 : "<co:localization key='messageNorJaInformado' />",	
		"kdSelecionarRegistro"                           : "<co:localization key='kdSelecionarRegistro' />",
		"kdmsgOperacaoSucesso"                           : "<co:localization key='operacaoSucesso' />",
		"kdPedidoAtracacaoSemHistorico"                  : "<co:localization key='msgPedidoAtracacaoSemHistorico' />",
		"kdSelecioneAreaFundeio"                  		 : "<co:localization key='msgAreaFundeioNaoInformada' />",
		"kdTitleProntidaoVazia"                  		 : "Prontidão não informada.",
		"kdTitleProntidaoDoc"                  		 	 : "Informar Prontidão Cliente dos Itens Selecionados",
		"kdTitleProntidaoOper"                  		 : "Informar Prontidão Operacional dos Itens Selecionados"
	};
	
 	var KDLink = {
			"kdIncluir" 		       : "<c:url value='/ManutenirPedidoAtracacao/incluir' />",
			"kdAlterar" 		       : "<c:url value='/ManutenirPedidoAtracacao/alterar' />",
			"kdExcluir" 		       : "<c:url value='/ManutenirPedidoAtracacao/delete' />",
			"kdFiltrar" 		       : "<c:url value='/ManutenirPedidoAtracacao/filtrar' />",			
			"kdCancelarPedido"         : "<c:url value='/ManutenirPedidoAtracacao/cancelarPedido' />",
							           
			"kdBuscarCarrier" 	       : "<c:url value='/ManutenirCarrier/filtrar' />",
			"kdBuscarPorto" 	       : "<c:url value='/ManutenirPorto/filtrar' />",
			"kdBuscarPIClub" 	       : "<c:url value='/ManutenirPiClub/filtrar' />",
			"kdBuscarNavios" 	       : "<c:url value='/Navio/buscar' />",
			"kdBuscarAgencia" 	       : "<c:url value='/ManutenirAgencia/filtrar' />",
			"kdBuscarOperador"         : "<c:url value='/ManutenirOperadorModal/filtrar' />",			
			                           
			"kdEstado" 	  		       : "<c:url value='/ManutenirPedidoAtracacao/buscarEstados' />",
			"kdObjAtracacao"           : "<c:url value='/ConfiguracaoEmap/buscarObjetivoAtracacao' />",
			"kdCategoria"              : "<c:url value='/ConfiguracaoEmap/buscarCategoria' />",
			"kdModalidade"             : "<c:url value='/ConfiguracaoEmap/buscarModalidade' />",
			"kdBordo"                  : "<c:url value='/ConfiguracaoEmap/buscarBordos' />",
			"kdCarga"       	       : "<c:url value='/ConfiguracaoEmap/buscarCarga' />",
			"kdBuscarAreasFundeio"     : "<c:url value='/ManutenirPedidoFundeio/buscarAreasFundeio' />",
			"kdBuscarNiveisSeguranca"  : "<c:url value='/ConfiguracaoEmap/buscarNiveisSeguranca' />",
			"kdBuscarTiposEquipamento" : "<c:url value='/ConfiguracaoEmap/buscarTiposEquipamentos' />",
			"kdShipType"               : "<c:url value='/ConfiguracaoEmap/buscarShipType' />",			
			
			"kdBuscarClienteMatriz"   : "<c:url value='/ManutenirPedidoAtracacao/filtrarClientesMatrizes' />",
			"kdBuscarClientePedido"   : "<c:url value='/ManutenirPedidoAtracacao/filtrarClientesDoPedido' />",
			"kdBuscarOOPedidoTarifa"  : "<c:url value='/ManutenirPedidoAtracacao/filtrarOOFromPedidoByTarifa' />",
					
			"kdBuscarNCM"     	      : "<c:url value='/ManutenirNCM/filtrar' />",
			"kdFiltrarItemPedido"     : "<c:url value='/ManutenirPedidoAtracacao/filtrarItemPedido' />",   			
			"kdIncluirItemPedido"     : "<c:url value='/ManutenirPedidoAtracacao/incluirItemPedido' />",
			"kdAlterarItemPedido"     : "<c:url value='/ManutenirPedidoAtracacao/alterarItemPedido' />",
			"kdExcluirItemPedido"     : "<c:url value='/ManutenirPedidoAtracacao/deletarItemPedido' />",
			                          
			"kdFiltrarTarifario"      : "<c:url value='/ManutenirPedidoAtracacao/filtrarTarifario' />",
			"kdAlterarTarifario"      : "<c:url value='/ManutenirPedidoAtracacao/alterarTarifario' />",
			"kdGerarTarifario"        : "<c:url value='/ManutenirPedidoAtracacao/gerarTarifario' />  ",			                          			
						
			"kdFiltrarClienteItem"    : "<c:url value='/ManutenirPedidoAtracacao/filtrarClienteItem' />",
			"kdFiltrarOperadorItem"   : "<c:url value='/ManutenirPedidoAtracacao/filtrarOperadorItem' />",

			"kdIncluirBloqueioPedido" : "<c:url value='/ManutenirPedidoAtracacao/bloquearPedidoAtracacao' />",
			"kdDesbloquearPedido"     : "<c:url value='/ManutenirPedidoAtracacao/desbloquearPedidoAtracacao' />",
			"kdFiltrarBloqueioPedido" : "<c:url value='/ManutenirPedidoAtracacao/filtrarBloqueioPedidoAtracacao' />",

			"kdFiltrarArquivoPedidoAtracacao"  : "<c:url value='/ManutenirPedidoAtracacao/filtrarArquivoPedidoAtracacao' />",
			"kdUploadArquivoPedidoAtracacao"   : "<c:url value='/ManutenirPedidoAtracacao/uploadArquivoPedidoAtracacao' />",
			"kdDownloadArquivoPedidoAtracacao" : "<c:url value='/ManutenirPedidoAtracacao/downloadArquivoPedidoAtracacao' />",
			"kdAlterarArquivoPedidoAtracacao"  : "<c:url value='/ManutenirPedidoAtracacao/alterarArquivoPedidoAtracacao' />",
			"kdExcluirArquivoPedidoAtracacao"  : "<c:url value='/ManutenirPedidoAtracacao/deletarArquivoPedidoAtracacao' />",
			
			"kdBuscarHistoricoPedido"  		   : "<c:url value='/ManutenirPedidoAtracacao/filtrarHistoricoPedidoAtracacao' />",
			"kdBuscarPerfisUsuarioLogado"      : "<c:url value='/ConfiguracaoEmap/buscarPerfisUsuario' />",
			"kdBuscarLinhaServico"      	   : "<c:url value='/LinhaServico/buscar' />",
			"kdImprimir" 					   : "<c:url value='/ConfiguracaoEmap/report' />",
			"kdBuscarTiposItemPA"  		       : "<c:url value='/ConfiguracaoEmap/buscarTiposItemPA' />",
			"kdProntidaoDoc"  		           : "<c:url value='/ManutenirPedidoAtracacao/informarProntidaoDoc' />",
			"kdProntidaoOper"  		           : "<c:url value='/ManutenirPedidoAtracacao/informarProntidaoOper' />",
			"kdBuscarTiposArquivoPA"  		   : "<c:url value='/ConfiguracaoEmap/buscarTiposArquivoPA' />",
			"kdGerarPlanoAtracacao" 	       : "<c:url value='/ManutenirPlanoAtracacao/gerarPlanoAtracacao' />",			
	};

 	var KDEntity = {
			"kdName" 				       : "<%=PedidoAtracacaoDTO.class.getName()%>",		
			"kdSimpleName" 			       : "<%=PedidoAtracacaoDTO.class.getSimpleName()%>",
			"kdNameItemPedido" 	           : "<%=ItemPedidoAtracacaoDTO.class.getName()%>",
			"kdNameTarifario" 	     	   : "<%=TarifaPedidoAtracacaoDTO.class.getName()%>",
			"kdNameBloqueio" 	     	   : "<%=BloqueioPedidoAtracacaoDTO.class.getName()%>",
			"kdNameArquivoPedidoAtracacao" : "<%=ArquivoPedidoAtracacaoDTO.class.getName()%>",		
			"kdNameCarrier" 		       : "<%=CarrierDTO.class.getSimpleName()%>",
			"kdNamePorto" 			 	   : "<%=PortoDTO.class.getSimpleName()%>",
			"kdNamePIClub" 			       : "<%=PIClubDTO.class.getSimpleName()%>",							
			"kdNameNavio" 			       : "<%=NavioDTO.class.getSimpleName()%>",
			"kdNameAgencia" 		       : "<%=AgenciaDTO.class.getSimpleName()%>",	
			"kdNameOperador" 	           : "<%=OperadorModalDTO.class.getSimpleName()%>",
			"kdNameCliente" 	           : "<%=ClienteDTO.class.getSimpleName()%>",
			"kdNameNCM" 	               : "<%=NCMDTO.class.getSimpleName()%>",
			"kdNameHistoricoPedido"        : "<%=HistoricoPedidoAtracacaoDTO.class.getName()%>",
			"kdNameUsuarioEmap"	 	       : "<%=UsuarioEmapDTO.class.getSimpleName()%>",
			"kdNameLinhaServico" 	       : "<%=LinhaServicoDTO.class.getSimpleName()%>",
	};
 	
 	var KDView = {
			"kdName"			             : "<%= PedidoAtracacao.class.getSimpleName() %>",
			"kdFilter" 			             : "<%= PedidoAtracacao.class.getSimpleName() %>",
			"kdNameItemPedido"               : "<%= ItemPedidoAtracacao.class.getSimpleName() %>",		
			"kdFilterItemPedido"             : "<%= ItemPedidoAtracacao.class.getSimpleName() %>",						
			"kdNameTarifario"                : "<%= TarifaPedidoAtracacao.class.getSimpleName() %>",		
			"kdFilterTarifario"              : "<%= TarifaPedidoAtracacao.class.getSimpleName() %>",
			"kdNameBloqueio"                 : "<%= BloqueioPedidoAtracacao.class.getSimpleName() %>",		
			"kdFilterBloqueio"               : "<%= BloqueioPedidoAtracacao.class.getSimpleName() %>",	
			"kdFilterCarrier" 	             : "<%= Carrier.class.getSimpleName() %>",			
			"kdFilterPorto" 	             : "<%= Porto.class.getSimpleName() %>",
			"kdFilterPIClub" 	             : "<%= PIClub.class.getSimpleName() %>",
			"kdFilterNavio" 	             : "<%= Navio.class.getSimpleName() %>",
			"kdFilterAgencia" 	             : "<%= Agencia.class.getSimpleName() %>",
			"kdFilterOperador" 	             : "<%= OperadorModal.class.getSimpleName() %>",			
			"kdFilterCliente"	             : "<%= Cliente.class.getSimpleName() %>",
			"kdFilterNCM"	 	             : "<%= NCM.class.getSimpleName() %>",
			"kdFilterArquivoPedidoAtracacao" : "<%= ArquivoPedidoAtracacao.class.getSimpleName() %>",
			"kdFilterHistoricoPedido"        : "<%= HistoricoPedidoAtracacao.class.getSimpleName() %>",
			"kdFilterLinhaServico"           : "<%= LinhaServico.class.getSimpleName() %>",	
 	};					

 	var KDFilterParams = {
 		 	"id": "",
 			"estado" 			: "",
 			"etainicio" 		: "",
			"etafim" 			: "",
			"criadoIni" 		: "",
			"criadoFim" 		: "",			
			"armadorId"			: "",
			"navioId" 			: "",			
			"agenciaId"			: "",
			"operadorId" 		: "",
			"clienteLogadoId"   : "",
			"portoIdOri" 		: "",
			"portoIdPro"   		: ""
	};

	var KDFilterParamsCarrier       = {"nome" : "", "modal" : "<%= KDModal.kdPortuario.ordinal() %>"};
 	var KDFilterParamsPorto         = {"nome" : ""};
 	var KDFilterParamsPIClub        = {"nome" : ""};
 	var KDFilterParamsNavio         = {"nome" : "", "id" : ""};
 	var KDFilterParamsAgencia       = {"nome" : ""};
 	var KDFilterParamsOperador      = {"nome" : "", "modal" : "<%= KDModal.kdPortuario.ordinal() %>"};
 	var KDFilterParamsCliente       = {"nome" : ""};
 	var KDFilterParamsNCM           = {"nome" : ""};
 	var KDFilterParamsItemPedido    = {"pedidoAtracacaoId" : "", "clienteLogadoId" : ""}; 	
 	var KDFilterParamsTarifario     = {"pedidoAtracacaoId" : "", "clienteId" : "" , "nome" : "", "responsaveisTarifa" : "", "responsavelId" : "" };
 	var KDFilterParamsBloqueio      = {"pedidoAtracacaoId" : "",};
 	var KDFilterParamsArquivoPedido = {"pedidoAtracacaoId" : "", "clienteLogadoId" : ""};
 	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelEstado'     />", 		field : "viewestado", width: 110},
		{name : "<co:localization key='labelCriadoEm'   />", 		field : "createdCoEntity", width: 150},
		{name : "<co:localization key='labelUsuario'    />", 		field : "viewusuarioCreatedId", visible: false},
		{name : "<co:localization key='labelAgencia'    />", 		field : "viewagenciaId"},		
		{name : "<co:localization key='labelArmador'    />", 		field : "viewarmadorId"},
		{name : "<co:localization key='labelNavio'      />", 		field : "viewnavioId"},
		{name : "<co:localization key='labelPortoOri'   />", 		field : "viewportoIdOri"},
		{name : "<co:localization key='labelObjetivoAtracacao' />", field : "viewobjetivoAtracacao"},
		{name : "<co:localization key='labelEta'        />", 		field : "eta", width: 150},
		{name : "<co:localization key='labelNor'        />",        field : "nor", width: 150},
		{name : "<co:localization key='labelAreaFundeio'/>", 		field : "viewareaFundeio", width: 70, visible: false}
	];

	var KDColumnsDefsItemPedido = [
		
		{name : "<co:localization key='labelNro'/> Atrac", width: 100, cellTemplate: "<div style='margin-top:5px; margin-left:50%;'><b>{{row.entity.atracacao}}</b></div>"},
		{name : "<co:localization key='labelOrigemCarga'   />", field : "viewportoItemIdOri"},
		{name : "<co:localization key='labelDestinoCarga' />",  field : "viewportoItemIdDes"},
		{name : "<co:localization key='labelMarca'/>", 		    field : "marca"},
		{name : "<co:localization key='labelQtd'/>", 		    field : "qtd", width: 90, visible: false},
		{name : "<co:localization key='labelPeso'/> (Kg)", 	    field : "peso", cellFilter: 'number'},
		{name : "<co:localization key='labelCarga'/>", 		    field : "viewcarga", visible: false},
		{name : "<co:localization key='labelTipo'/>", 		    field : "viewtipo"},
		{name : "<co:localization key='labelNCM'/>", 			field : "viewncmId", visible: false},
		{name : "<co:localization key='labelOperador'/>", 	    field : "viewoperadorModalId"},
		{name : "<co:localization key='labelCliente'/>", 		field : "viewobjetoClienteId"},
		{name : "<co:localization key='labelProntidaoDoc'/>", 	field : "prontidaoDoc"},
		{name : "<co:localization key='labelProntidaoOper'/>",	field : "prontidaoOper"},
	];

	var KDColumnsDefsTarifario = [
		{name : "<co:localization key='labelId'/>"      	   , field : "id", width: 70, visible: false},
   		{name : "<co:localization key='labelTarifaPortuaria'/>", field : "viewtarifaPortuariaId"},
   		{name : "<co:localization key='labelCNPJ'/>"           , field : "viewcnpjCliente", width: 130}, 
   		{name : "<co:localization key='labelCliente'/>"        , field : "viewclienteTarifaId"},
   		{name : "<co:localization key='labelCNPJDoc'/>"        , field : "viewcnpjClienteFat", width: 130},
   		{name : "<co:localization key='labelClienteFat'/>"     , field : "viewclienteFaturamentoId"},
   	];	

	var KDColumnsDefsBloqueio = [
			{name : "<co:localization key='labelCliente'   			/>"    , field : "viewclienteId"},
			{name : "<co:localization key='labelTipoBloqueio' 	    />"    , field : "viewtipoBloqueio"},
	   		{name : "<co:localization key='labelBloqueio'   		/>"    , field : "bloqueio"},
	   		{name : "<co:localization key='lblUserBloqueioPedido'   />"    , field : "viewusuarioIdBlo"},
	   		{name : "<co:localization key='labelObsBloqueio' 	    />"    , field : "observacao"},
	   		{name : "<co:localization key='labelDesbloqueio'	    />"    , field : "desbloqueio"},
			{name : "<co:localization key='lblUserDesbloqueioPedido'/>"    , field : "viewusuarioIdDes"},  
			{name : "<co:localization key='labelObsDesbloqueio'			/>"    , field : "obsDesbloqueio"},
	];	

	var KDColumnsDefsArquivoPedidoAtracacao = [
   			{name : "<co:localization key='labelDescricao' />", field : "descricao"},
   			{name : "<co:localization key='labelArquivo' />",   field : "view"},
   			{name : "<co:localization key='labelTipo' />",      field : "viewtipo"},
   			{name : "<co:localization key='labelSigilo' />",    field : "viewsigilo"},
   			{name : "<co:localization key='labelData'   />", 	field : "createdCoEntity"},
   	];
	
	var KDColumnsDefsHistorico = [
			{name : "<co:localization key='labelTipo'       />"    , field : "viewtipo",      width: 100},
	   		{name : "<co:localization key='labelValor'      />"    , field : "valor",         width: 130},	   		
	   		{name : "<co:localization key='labelUsuario'    />"    , field : "viewusuarioId", width: 200},  		
			{name : "<co:localization key='labelOcorrencia' />"    , field : "ocorrencia",    width: 140},  
	];	
	
	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);
	$('.money2').mask("#.##0,00", {reverse: true});
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='manutenirPedidoAtracacao' /></h4>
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
								<div class="form-group">
									<div class="col-xs-4" ng-show="usuario.interno">
										<label><co:localization key='labelId' />:</label>
										<input ng-model="filterid" type="text" class="form-control" />
									</div>
									
									<div class="col-xs-4">
										<label><co:localization key='labelEstado' />:</label>
										<select ng-model="filterestado" class="form-control" ng-options="enum.key as enum.value for enum in estadosPedidoAtracacao"></select>									
									</div>						
								</div>
							</div>	
							
							<div class="row">
								<div class="form-group">									
									<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelEtaInicio' />:</label>
										<input ng-model="filteretainicio" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
				                   	</div>				              				              
				                   	<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelEtaFim' />:</label>
										<input ng-model="filteretafim" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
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
							
							<div class="row">
								<div class="form-group">
									<div class="col-xs-5">
				                   		<label><co:localization key='labelNavio' />:</label>
										<angucomplete 
											id="edxNavio"
											placeholder="<co:localization key='labelBuscarNavio'/>"              
											selectedattribute="filternavioId"											
											autocomplete="autocompleteNavio"
											clearfn="setClearNavioFunc(theClearFunc)"
											setfn="setTextNavioFunc(theSetFunc)" />		             		
				                   	</div>									
									<div class="col-xs-5">
										<label><co:localization key='labelArmador' />:</label>										
										<angucomplete 
											id="edxArmador"
											placeholder="<co:localization key='labelBuscarArmador'/>"              
											selectedattribute="filterarmadorId"
											autocomplete="autocompleteCarrier"
											clearfn="setClearArmadorFunc(theClearFunc)"
											setfn="setTextArmadorFunc(theSetFunc)" />		             		
				                   	</div>				              				              
								</div>
							</div>	
							
							<div class="row">
								<div class="form-group">
									<div class="col-xs-5" ng-hide="usuario.perfilAgencia">
				                   		<label><co:localization key='labelAgente' />:</label>										
										<angucomplete 
											id="edxAgencia" placeholder="<co:localization key='labelBuscarAgencia'/>" 											             
											selectedattribute="filteragenciaId"
											autocomplete="autocompleteAgencia"
											clearfn="setClearAgenciaFunc(theClearFunc)"
											setfn="setTextAgenciaFunc(theSetFunc)" />	             		
				                   	</div>									
									<div class="col-xs-5">
										<label><co:localization key='labelOperador' />:</label>
				                    	<angucomplete 
											id="edxOperador"
											placeholder="<co:localization key='labelBuscarOperadorModal'/>"              
											selectedattribute="filteroperadorId"
											autocomplete="autocompleteOperador"
											clearfn="setClearOperadorFunc(theClearFunc)"
											setfn="setTextOperadorFunc(theSetFunc)" />		             		
				                   	</div>				              				              
								</div>
							</div>						
							
							<div class="row">
								<div class="form-group">
									<div class="col-xs-5">
				                   		<label><co:localization key='labelPortoOrigem' />:</label>										
										<angucomplete 
											id="edxAgencia" placeholder="<co:localization key='labelBuscarPortoOrigem'/>" 											             
											selectedattribute="filterportoIdOri"
											autocomplete="autocompletePorto"
											clearfn="setClearPortoOriFunc(theClearFunc)"
											setfn="setTextPortoOriFunc(theSetFunc)" />	             		
				                   	</div>									
									<div class="col-xs-5">
										<label><co:localization key='labelPortoProximo' />:</label>
				                    	<angucomplete 
											id="edxOperador"
											placeholder="<co:localization key='labelBuscarPortoProximo'/>"              
											selectedattribute="filterportoIdPro"
											autocomplete="autocompletePorto"
											clearfn="setClearPortoProFunc(theClearFunc)"
											setfn="setTextPortoProFunc(theSetFunc)" />		             		
				                   	</div>				              				              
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
								<!--<td><tosp:buttonReport /></td>-->		
							</tr>
						</table>
					</fieldset>
				</div>
			</form>
			<div>
				<!------------------------------------------------------------------------------------------------------------------------------------------>
				<!-- GridView da Consulta de Sessao-->
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='menuPedidoAtracacao' /></legend>					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn pull-left" data-toggle="tooltip" data-placement="bottom" ng-click="listarHistoricoPedido();" 
							title="<co:localization key='buttonDetalharHistorico' />" ng-show="usuario.interno">
							<i class="fa fa-list fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" ng-click="lPainel.ativar('detalhar')" title="" data-original-title="Detalhar">
							<i class="fa fa-eye fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap" ng-click="lPainel.ativar('incluir', prepareCadastrar());"
							title="<co:localization key='buttonIncluir' />" ng-show="usuario.interno || usuario.perfilAgencia" >
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							 ng-click="lPainel.ativar('alterar');" ng-show="usuario.interno || usuario.perfilAgencia">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonExcluir' />"
							 ng-click="lPainel.ativar('excluir');" ng-show="false">
							<i class="fa fa-times fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonNOR' />"
							 ng-click="prepareInformarNOR();" ng-show="usuario.interno || usuario.perfilAgencia">
							<i class="fa fa-calendar-check-o fa-lg"></i>
						</button>																	
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonCancelar' />"
							 ng-click="prepareCancelarPedido();" ng-show="usuario.interno || usuario.perfilAgencia">
							<i class="fa fa-ban fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="Gerar <co:localization key='manutenirPlanoAtracacao' />"
							 ng-click="gerarPlanoAtracacao();" ng-show="usuario.interno">
							<i class="fa fa-cog fa-lg"></i>
						</button>
						<button type="button" class="btn btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonImprimir' />"
							ng-click="imprimirPedido();">
						    <i class="fa fa-print fa-lg"></i>
						</button>
						<!-- <span ng-show="usuario.interno"><tosp:buttonPrinter titulo="Imprimir Pedido"/></span>	-->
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
					
					<!-- INICIO TABS -->
					<div role="tabpanel" >
						<!-- Nav tabs -->
						<ul class="nav nav-tabs">
							<li data-ng-class="{active : tab == 'itempedido'}"><a data-ng-click="tab = 'itempedido'"><co:localization key="labelItemPedidoAtracacao" /></a></li>
							<li data-ng-class="{active : tab == 'tarifario'}"><a data-ng-click="tab = 'tarifario'"><co:localization key="labelTarifario" /></a></li>
							<li data-ng-class="{active : tab == 'bloqueio'}"><a data-ng-click="tab = 'bloqueio'"><co:localization key="labelBloqueio" /></a></li>							
							<li data-ng-class="{active : tab == 'arquivo'}"><a data-ng-click="tab = 'arquivo'"><co:localization key="labelArquivo" /></a></li>							
						</ul>
						<!-- Tab panes -->
						<div class="tab-content apl-content-tbs clearfix text-left" ng-switch="tab">
							<%@include file="TabItemPedido.jsp" %>												
							<%@include file="TabTarifario.jsp" %>
							<%@include file="TabBloqueio.jsp" %>	
							<%@include file="TabArquivo.jsp" %>	
						</div>
					</div>
					<!-- FIM TABS -->	
					</fieldset>	
		    	</div>
					
			</div>
		</div>				
	</div>
</div>

<div>
	<%@include file="CadastrarPedidoAtracacao.jsp" %>
	<%@include file="CancelarPedidoAtracacao.jsp" %>
	<%@include file="InformarNorPedidoAtracacao.jsp" %>
	<%@include file="HistoricoPedidoAtracacao.jsp" %>
	<%@include file="InformarProntidao.jsp" %>
	<%@include file="ExtraPopups.jsp" %>
	<%@include file="GerarPlanoAtracacao.jsp" %>
</div>

