<%@page import="tosp.plugin.hardware.kernel.fluxos.model.FluxoPainel"%>
<%@page import="tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelDTO"%>
<%@page import="tosp.common.aam.generic.dispositivo.model.DispositivoDTO"%>
<%@page import="tosp.common.aam.generic.dispositivo.model.Dispositivo"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<style>
	.circle {
		width:15px;
		height:15px;
		border-radius:50%;
		font-size:10px;
		color:#fff;
		line-height:15px;
		margin:0 auto;
		background:transparent;
		valign:center !important;
	}
	.circle-dv-0 {background:#E6E6E6 !important; margin-top:6px;}/*kdEmProcessamento*/
	.circle-dv-1 {background:#40FF00 !important; margin-top:6px;}/*kdProcessamentoOk*/
	.circle-dv-2 {background:red !important; margin-top:6px;}	 /*kdProcessamentoErro*/
	.circle-dv-3 {background:red !important; margin-top:6px;}	 /*kdProcessamentoAbortado*/
	.valign      {margin-top:6px; margin-left:2px;}	
	.sucesso     {font-weight: bold; font-size: 13px;}
	.centro      {text-align: center;}
	 /*kdEmProcessamento, kdProcessamentoOk, kdProcessamentoErro, kdProcessamentoAbortado;*/
	.msg-dv-0  {color: gray;  font-size: 14px; font-weight: bold; !important}
	.msg-dv-1  {color: green; font-size: 14px; font-weight: bold; !important}
	.msg-dv-2  {color: red;   font-size: 14px; font-weight: bold; !important}
	.msg-dv-3  {color: red;   font-size: 14px; font-weight: bold; !important}
	.msg-dv-10 {color: blue;  font-size: 14px; font-weight: bold; !important} /*Quando o dispositivo fisico nao foi ativado nos ultimos 10 min*/
	
	/*kdLidoErro-0, kdLidoOk-1, kdEmProcessamento-2, kdTimeout-3, kdProcessamentoOk-4, kdProcessamentoOkk-5, kdProcessamentoErro-6*/  
	.msg-df-0  {color: red;    font-size: 14px; font-weight: bold; !important}
	.msg-df-1  {color: gray;   font-size: 14px; font-weight: bold; !important}
	.msg-df-2  {color: gray;   font-size: 14px; font-weight: bold; !important}
	.msg-df-3  {color: gray;   font-size: 14px; font-weight: bold; !important} /*Era yellow*/
	.msg-df-4  {color: green;  font-size: 14px; font-weight: bold; !important}
	.msg-df-5  {color: green;  font-size: 14px; font-weight: bold; !important}
	.msg-df-6  {color: red;    font-size: 14px; font-weight: bold; !important}
	
	.msg-veic  {color: orange; font-size: 14px; font-weight: bold; !important}
</style>

<script type="text/javascript">
 	
	var PreCondicaoJanela = true;
	var mascaraPlaca = "<co:localization key='labelPlacaMascara' />";
	var mascaraCpf = "<co:localization key='labelCPFMascara' />";
	var mascaraContainer = "CCCC000000-0";
 	
 	var KDLink = {
 			"kdFindDevice" : "<c:url value='/ManutenirDispositivo/filtrar' />",
			"kdPainel"     : "<c:url value='/FluxoPainel/painel' />",
			"kdFiltrar"    : "<c:url value='/FluxoPainel/filtrarAtivacao' />",
			"kdProcessar"  : "<c:url value='/FluxoPainel/processarFluxoPan' />",
	};
 	
	var KDEntity = {
			"kdName"       : "<%=FluxoPainelDTO.class.getName()%>",		
			"kdSimpleName" : "<%=FluxoPainelDTO.class.getSimpleName()%>",
			"kdNameDevice" : "<%=DispositivoDTO.class.getName()%>",			
	};
	
	var KDView = {
		"kdName"         : "<%=FluxoPainelDTO.class.getSimpleName()%>",
		"kdFilter"       : "<%=FluxoPainel.class.getSimpleName()%>",
		"kdFilterDTO"    : "<%=FluxoPainelDTO.class.getSimpleName()%>",	
		"kdFilterDevice" : "<%= Dispositivo.class.getSimpleName() %>",
	};

	var KDColumnsDefs = [
					{name : "<co:localization key='labelId'       />",   field : "id", width: 70, visible: false},
					{name : "<co:localization key='labelData'     />",   field : "ocorrencia", width: 130, visible: false},
             		{name : "#"										 ,   width: 30,  cellTemplate: '<div class="{{row.entity.circleStatus}}" title="status" ></div>'},
             		{name : "<co:localization key='labelPlaca'    />",   width: 75,  cellTemplate: '<div class="{{row.entity.columnClass}}">{{row.entity.placa}}</div>'},	             		
             		{name : "<co:localization key='labelCPF'      />",   width: 100, cellTemplate: '<div class="{{row.entity.columnClass}}">{{row.entity.cpf}}</div>'},				             		
             		{name : "<co:localization key='labelMotorista'/>",   width: 270, cellTemplate: '<div class="{{row.entity.columnClass}}">{{row.entity.msgCpf}}</div>'},
             		{name : "<co:localization key='labelContainer'/> 1", width: 110, cellTemplate: '<div class="{{row.entity.columnClass}}">{{row.entity.container1}}</div>'},
             		{name : "<co:localization key='labelContainer2'/>",  width: 110, cellTemplate: '<div class="{{row.entity.columnClass}}">{{row.entity.container2}}</div>'},
             		{name : "<co:localization key='labelMessage'  />",   field : "mensagem"},           			             				           			
    ];
	
</script>

<div id="shared_content">
					
	<form role="form">
					
		<fieldset class="apl-fldset-flt" style="z-index: 1;">
			<legend><co:localization key='titleManutenirMensagemProcesso' /></legend>							
			<div class="apl-tbl-ap" style="width:100%">
				<div class="row">				
                    <div class="col-xs-7">			             		
                    	<div class="row">				
		                    <div class="col-xs-12">			             		
		                    	<label><co:localization key='labelMessage' />:</label>
		                    	<pre><code class="{{painel.classSistema}}">{{painel.mensagem}}</code></pre>
		                   	</div>				              				              				     					                   		     													
						</div>								
						
						<div class="row">											
							<div class="col-xs-8">
								<div class="row">
									<div class="col-xs-12">
										<label><co:localization key='labelPlaca' />:</label>
										<pre><code class="{{painel.classOrc}}">{{painel.msgPlaca}}</code></pre>
									</div>
								</div>
								<div class="row">
									<div class="col-xs-4">
										<label><co:localization key='labelMarca' />:</label>
										<pre><code class="msg-veic">{{painel.marcaVeiculo}}</code></pre>	             										
									</div>
									<div class="col-xs-4">			             		
										<label><co:localization key='labelModelo' />:</label>
										<pre><code class="msg-veic">{{painel.modeloVeiculo}}</code></pre>	
									</div>
									<div class="col-xs-4">			             		
										<label><co:localization key='labelCor' />:</label>
										<pre><code class="msg-veic">{{painel.corVeiculo}}</code></pre>	
									</div>
								</div>
								<div class="row">
									<div class="col-xs-12">
										<label><co:localization key='labelCPF' />:</label>
										<pre><code class="{{painel.classBio}}">{{painel.msgCpf}}</code></pre>
									</div>
								</div>		             										
							</div>
							<div class="col-xs-4">			             		
								<label>Imagem:</label>								
								<div ng-show="painel.msgPlaca">
									<pre><img src="data:image/jpg;base64,{{painel.encodedImage}}" width="100%" height="90"/></pre>
								</div>
							</div>										              				              				     					                   		     																												
						</div>
						
						<div class="row">											
							<div class="col-xs-4">
								<label><co:localization key='labelContainer' /> 1:</label>
								<pre><code class="{{painel.classOrc}}">{{painel.container1}}</code></pre>	             										
							</div>
							<div class="col-xs-4">			             		
								<label><co:localization key='labelContainer' /> 2:</label>
								<pre><code class="{{painel.classOrc}}">{{painel.container2}}</code></pre>	
							</div>										              				              				     					                   		     																												
						</div>
							                    		
                   	</div>
                   	
                   	<div class="col-xs-5">	
                   		<fieldset class="apl-fldset-flt" style="z-index: 1;width:100%; font-weight:bold;">
                   			<legend><co:localization key='labelProcessar' /></legend>	                    	
							<div class="row">				
			                    <div class="col-xs-4">			             		
			                    	<label><co:localization key='labelPlaca' />:</label>                  	
									<input id="placa" type="text" class="form-control"/>					                    			
			                   	</div>
			                   	<div class="col-xs-4">			             		
			                    	<label><co:localization key='labelCPF' />:</label>
									<input id="cpf" type="text" class="form-control"/>										
				                </div>
				                <div class="col-xs-3 col-xs-offset-1">			             		
			                    	<label>&nbsp;</label><br/>                		             	
			                    	<button type="button" ng-click="processar()" class="form-control btn btn-primary pull-right" style="text-transform:none">
							    		<co:localization key='labelProcessar' />
									</button>											
				                </div>
							</div>
							<div class="row">				
			                    <div class="col-xs-4">			             		
			                    	<label><co:localization key='labelContainer' /> 1:</label>                  	
									<input id="container1" type="text" class="form-control"/>					                    			
			                   	</div>
			                   	<div class="col-xs-4">			             		
			                    	<label><co:localization key='labelContainer2' />:</label>
									<input id="container2" type="text" class="form-control"/>										
				                </div>
				                <div class="col-xs-3 col-xs-offset-1">	
				                	<label>&nbsp;</label><br/>                		             	
			                    	<button type="button" id="ncm_limpar" class="form-control btn btn-warning pull-right" data-placement="bottom" data-toggle="tooltip"
			                    		title="<co:localization key='buttonLimpar' />"  ng-click="limparCampos()">
										<i class="fa fa-eraser"></i>
									</button>									
			                   	</div>	
							</div>
						</fieldset>					                    			
                   	</div>	
                   	                   		              				              				     					                   		     												
				</div>																																							
			</div>																			

			<div>
				<button type="button" class="btn" data-toggle="tooltip" ng-click="copyPlaca()" title="Copiar placa">
					<i class="fa fa-copy fa-lg"></i> <co:localization key='labelPlaca' />
				</button>				
				<button type="button" class="btn" data-toggle="tooltip" ng-click="copyCPF()"   title="Copiar CPF">
					<i class="fa fa-copy fa-lg"></i> <co:localization key='labelCPF' />
				</button>
				<button type="button" class="btn" data-toggle="tooltip" ng-click="copyContainer1()"   title="Copiar Container 1">
					<i class="fa fa-copy fa-lg"></i> <co:localization key='labelContainer' /> 1
				</button>
				<button type="button" class="btn" data-toggle="tooltip" ng-click="copyContainer2()"   title="Copiar Container 2">
					<i class="fa fa-copy fa-lg"></i> <co:localization key='labelContainer' /> 2
				</button>					
			</div>						
		</fieldset>
	</form>

	<!------------------------------------------------------------------------------------------------------------------------------------------>
	<!-- GridView da Consulta de Sessao-->		
	<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
		<legend><co:localization key='menuAtivacao' /></legend>					
		<div class="apl-panel-btns pull-right">				
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" data-ng-click="filtrar()">
					<i class="fa fa-spinner fa-lg"></i>
			</button>
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" data-ng-click="mostrarMensagemPainel()" ng-show="false">
					<i class="fa fa-dot-circle-o fa-lg"></i>
			</button>									
		</div>

		<div id="grid1" data-ui-grid="gridOptions" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
		<footer class="apl-f-gdr pull-left">
		    <button data-ng-disabled="true" data-ng-click="lFiltro.filtrar(false)" type="button" class="btn btn-primary btn-xs">
		        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
		    </button>
		    <label>{{lFiltro.page() + 1}}</label>
		    <button data-ng-disabled="true" data-ng-click="lFiltro.filtrar(true)" type="button" class="btn btn-primary btn-xs">
		        <co:localization key="labelProximo"/> 
		        <span aria-hidden="true">&rarr;</span>
		    </button>
		    <div class="apl-tf-grd pull-right">
		        <co:localization key="labelNroRegistros"/>: <span>{{gridOptions.data.length}}</span>
		    </div>
		</footer>
	</fieldset>	
	
</div>

<div class="modal fade" id="painelResposta" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog modal-md">
		<div class="modal-content">

			<div class="modal-header apl-title-M">
				<!-- <button type="button" class="close" data-dismiss="modal" ng-click="togglePopup('#painelResposta')"> &times;</button>  -->
				<h4 class="modal-title">
					<co:localization key='titleMensagemProcessada' />
				</h4>
			</div>

			<div class="modal-body">
				<div class="row">
					<div class="col-xs-6">
						<label><co:localization key='labelPlaca' />:</label>
						<pre><code class="msg-dv-10">{{resposta.placa}}</code></pre>					
					</div>
					<div class="col-xs-6">
						<label><co:localization key='labelCpf' />:</label>
						<pre><code class="msg-dv-10">{{resposta.cpf}}</code></pre>
					</div>					
				</div>
				<div class="row">
					<div class="col-xs-12">
						<label><co:localization key='labelNome' />:</label>
						<pre><code class="msg-dv-10">{{resposta.msgCpf}}</code></pre>	
					</div>						
				</div>
				<div class="row">
					<div class="col-xs-6">
						<label><co:localization key='labelContainer' /> 1:</label>
						<pre><code class="msg-dv-10">{{resposta.container1}}</code></pre>					
					</div>
					<div class="col-xs-6">
						<label><co:localization key='labelContainer' /> 2:</label>
						<pre><code class="msg-dv-10">{{resposta.container2}}</code></pre>
					</div>					
				</div>										
				<div class="row">					
					<div class="col-xs-12">
						<label><co:localization key='labelMensagem' />:</label>
						<pre><code class="{{resposta.classSistema}} text-uppercase">{{resposta.mensagem}}</code></pre>																															
					</div>																					
				</div>			
			</div>
	
			<div class="modal-footer">
				<button ng-click="togglePopup('#painelResposta')" ng-disabled="!resposta.mensagem" type="button" class="btn btn-primary">
					<co:localization key='buttonOk' />
				</button>				
			</div>

		</div>
	</div>
</div>