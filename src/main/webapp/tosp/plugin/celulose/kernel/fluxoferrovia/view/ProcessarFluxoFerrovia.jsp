<%@page import="tosp.plugin.celulose.kernel.fluxoferrovia.model.FluxoFerroviaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporte"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.condutor.model.CondutorDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.condutor.model.Condutor"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.Fluxo"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>

<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var KDMessage = {		
		"kdNenhumRegistroEncontrado"  : "<co:localization key='kdNenhumRegistroEncontrado' />",
		"kdErroCondutorNotFound"      : "<co:localization key='msgCondutorNaoEncontrado' />",
		"kdCondutorObrigatorio"       : "<co:localization key='erroCondutorNaoDefinido' />",
		"kdErroGateNaoDefinido"       : "<co:localization key='erroGateNaoDefinido' />",
		"kdErroTipoESNaoDefinido"     : "<co:localization key='erroTipoESNaoDefinido' />",
		"kdErroTremMovNaoDefinido"    : "<co:localization key='msgSelecioneViagemTrem' />",		
		"kdFluxoProcessadoComSucesso" : "<co:localization key='infoFluxoProcessadoComSucesso' />",
		"kdSemTransporteSelecionado"  : "<co:localization key='erroTransporteNaoDefinido' />",
		"kdSemClasseCarga"  		  : "<co:localization key='erroClasseCargaNaoDefinida' />",
	};

	var KDLink = {
		"kdFiltrar" 					: "<c:url value='/FluxoFerroviaEmap/filtrarTransporte' />",
		
		"kdProcessar" 					: "<c:url value='/FluxoFerroviaEmap/processar' />",		
		
		"kdBuscarFluxo"					: "<c:url value='/Fluxo/buscar'/>",
		"kdBuscarCondutor"				: "<c:url value='/ManutenirCondutor/filtrar'/>",
		"kdFiltrarTransporteMovimento" 	: "<c:url value='/Transporte/buscarMovimento' />",
		"kdListarClasses"    			: "<c:url value='/ConfiguracaoEmap/buscarClasseCarga'/>",
	};
		
	var KDEntity = {
		"kdName" 					  : "<%=ComposicaoTransporteDTO.class.getName()%>",
		
		"kdNameFluxoFerrovia" 		  : "<%=FluxoFerroviaDTO.class.getName()%>",
		"kdNameFluxo"				  : "<%=FluxoDTO.class.getName()%>",
		"kdNameCondutor" 		      : "<%=CondutorDTO.class.getName()%>",
		"kdNameTransporteMovimento"	  : "<%=TransporteMovimentoDTO.class.getName()%>",
	};	
	//  "kdName"	        	   	   : "<%= ComposicaoTransporte.class.getSimpleName() %>",
	var KDView = {		
		"kdName"	        	   	   : "FluxoFerrovia",
		"kdFilter"	        	       : "<%= ComposicaoTransporte.class.getSimpleName() %>",
			
		"kdFilterFluxo"	        	   : "<%= Fluxo.class.getSimpleName() %>",
		"kdFilterCondutor" 	           : "<%= Condutor.class.getSimpleName() %>",
		"kdFilterTransporteMovimento"  : "<%= TransporteMovimento.class.getSimpleName() %>",		
	};

	var KDFilterParams = {
			"tipoes": "",
			"tremMovimentoId" : ""
	}

	var KDFilterParamsProcessar = {
		"nome" 			: "",
		"cnpj" 			: "",
		"tipo" 			: "",
		"classeCarga"	: "",
		"modal" 		: "<%=KDModal.kdFerroviario.ordinal() %>",
	};
	
	var KDFilterParamsFluxo      		   = {"modal":"<%= KDModal.kdFerroviario.ordinal() %>", "carga" : "", "nome"  : "", "estado" : "1"};
	var KDFilterParamsCondutor   		   = {"modal": "<%=KDModal.kdFerroviario.ordinal() %>","idOO":""};
	var KDFilterParamsViagemTrem 		   = {"nomeTransporte" : "", "emoperacao": true, "modal":"<%=KDModal.kdFerroviario.ordinal() %>" };	
	
	var KDColumnsDefs = [
		{name: "#", width: 90, cellTemplate: '<input type="checkbox" style="left: 25%; top: 0%;" data-ng-click="grid.options.marcarcheck(row.entity)"/>'},
		{name : "<co:localization key='labelId'/>", 		field : "id"},
 		{name : "<co:localization key='labelTransporte'/>", field : "viewtransporteId"},
 		{name : "<co:localization key='labelComposicao'/>", field : "viewcomposicaoId"},		
	];
	
	var PreCondicaoJanela = true;	
</script>

<style>
	
</style>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='menuFluxoFerrovia' /></h4>
				<button type="button" class="apl-ad-fav pull-right"
					data-toggle="tooltip" data-placement="bottom"
					title="Adicionar favorito">

					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>
		
			<div>				
				<fieldset class="apl-fldset-flt" style="z-index: 1;">
					<legend><co:localization key='menuFluxoFerrovia' /></legend>
					<div class="apl-tbl-ap" style="width:40%">							
						
						<div class="row">							
							<div class="col-xs-4">
								<label><co:localization key='labelGate' />*:</label>
								<select ng-model="filterfluxoId" class="form-control" ng-options="fluxo.id as fluxo.nome for fluxo in fluxos" >
									<option value=""> </option>
								</select>																								
							</div>								
							<div class="col-xs-4">
								<label><co:localization key='labelTipoES' />*:</label>
								<select ng-model="filtertipoes" class="form-control" ng-options="enum.value as enum.name for enum in tipos" ng-change="resetListaTransporte()" >
									<option value=""> </option>
								</select>
							</div>
							<div class="col-xs-4">
								<label><co:localization key='labelClasseCarga' />*:</label>
								<select ng-model="filterclasseCarga" class="form-control" ng-options="enum.key as enum.value for enum in classes" >
									<option value=""> </option>
								</select>
							</div>
						</div>							
						
						<div class="row">	
							<div class="col-xs-6">
								<label for="message-text" class="control-label"><co:localization key='labelCondutor' />*:</label>								
				                <input id="entidadedocumento" ng-model="filterdocumento" type="text" maxlength="18" title="<co:localization key='labelDocumento' />" class="form-control" ng-disabled="isDisabled" oninput="this.value = this.value.replace(/[^0-9]/g, '');" placeholder="<co:localization key='labelDocumento' />">
		                    </div>							
							<div class="col-xs-6">
								<label for="message-text" class="control-label"></label>									
								<input id="entidadenome" type="text" maxlength="100" title="primeiro nome" ng-model="filternome" class="form-control apl-rdlyellow-inp" ng-disabled="isDisabled" readonly="readonly" placeholder="<co:localization key='labelNome' />" style="margin-top: 17px;">
							</div>																			
						</div>	
						
						<div class="row">															
							<div class="col-xs-12">
								<label><co:localization key='labelViagem' />:</label>										
								<angucomplete id="edxViagemTrem"
									placeholder="<co:localization key='labelBuscarLocomotiva'/>"              
									selectedattribute="filtertremMovimentoId"
									selectedobject = "viagemLocomotiva"
									autocomplete="autocompleteViagemTrem"
									clearfn="setClearViagemTremFunc(theClearFunc)"
									setfn="setTextViagemTremFunc(theSetFunc)" />																														
							</div>																											
						</div>																					
					</div>
					<div class="apl-btflt-ap">
						<div class="row">
							<div class="col-xs-3 col-xs-offset-3">
								<button type="button" class="btn btn-warning pull-right" data-toggle="tooltip"
									data-placement="bottom" title="<co:localization key='buttonLimpar' />" ng-click="limparFiltros()">
									<i class="fa fa-eraser"></i>
								</button>
							</div>
							<div class="col-xs-3">
								<button type="button" class="btn btn-success pull-right" data-toggle="tooltip"
									data-placement="bottom" title="<co:localization key='buttonPesquisar' />" ng-click="filtrarVagoes()">
									<i class="fa fa-search"></i>
								</button>
							</div>
							<div class="col-xs-3">
								<button type="button" class="btn btn-primary pull-right" data-toggle="tooltip"
									data-placement="bottom" title="Processar" ng-click="processar()" >
									<i class="fa fa-cogs"></i>
								</button>
							</div>
						</div>
					</div>					
				</fieldset>
				<fieldset class="apl-fldset-flt">
			    	<legend><co:localization key='labelComposicaoTrem' /></legend>
			    					
				    	<table class="table table-fixed table-bordered table-striped scrolldown">
				    		<thead>
				    			<th width="5%">#</th>    		
				    			<th width="5%" style="text-align: center"><input type="radio" id="checkAll" title="Marcar todos" data-ng-click="marcartodos()"/></th>
				    			<th width="30%"><co:localization key='labelId'/></th>
				    			<th width="30%"><co:localization key='labelTransporte'/></th>
				    			<th width="30%"><co:localization key='labelComposicao'/></th>
				    		</thead>			    		
								<tbody>					
										
									<tr ng-repeat="x in records">
										<th>{{$index + 1}}</th>
										<th><input type="checkbox" id="{{x.transporteId}}" style="left: 40%; top: 0%;" data-ng-click="marcarcheck({{x.transporteId}})"/></th>
						    			<th>{{x.id}}</th>
						    			<th>{{x.viewtransporteId}}</th>
						    			<th>{{x.viewcomposicaoId}}</th>				    			
									</tr>
								</tbody>						
				    	</table>
				    
			    	<!-- 
			    	<div id="grid1" data-ui-grid="gridOptions" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
						<div class="apl-tf-grd pull-right">
							<co:localization key="labelNroRegistros" />:<span>{{gridOptions.data.length}}</span>
						</div>
					</footer>
					 -->
				</fieldset>
			
			</div>							
				
		</div>				
	</div>
</div>

<div>
	
</div>

