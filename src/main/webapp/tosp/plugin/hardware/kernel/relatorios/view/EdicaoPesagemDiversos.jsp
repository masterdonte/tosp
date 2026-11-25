<%@page import="tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoTaraTolerancia"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoTaraToleranciaDTO"%>
<%@page import="tosp.plugin.hardware.kernel.produtodiversos.model.ProdutoDiversos"%>
<%@page import="tosp.plugin.hardware.kernel.produtodiversos.model.ProdutoDiversosDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversosDTO"%>
<%@page import="tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversos"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">
	KDLink.kdIncluirPesagemDiversos   = "<c:url value='/ManutenirPesagemDiversos/incluir' />";
	KDLink.kdAlterarPesagemDiversos   = "<c:url value='/ManutenirPesagemDiversos/alterar' />";
	KDLink.kdBuscarEixoTolerancia  	  = "<c:url value='/ManutenirVeiculoTaraTolerancia/filtrar' />";														
	KDEntity.kdNameEixoTolerancia     = "<%=VeiculoTaraToleranciaDTO.class.getName()%>";
	KDView.kdFilterEixoTolerancia     = "<%=VeiculoTaraTolerancia.class.getSimpleName()%>";
</script>
<div class="modal fade" id="ticketDiversos" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" ng-click="togglePopup('#ticketDiversos')" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel"> <co:localization key='titlePesagemAvulsa' /> </h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">				
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId'/>:</label>
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="diversos.id" readonly="readonly"/>					
						</div>						
					</div>
					
					<div class="row">
						<div class="col-xs-4">	
							<label><co:localization key='labelVeiculo' />:</label>
							<angucomplete id="edxVeiculoDiversos"
										  placeholder="<co:localization key='labelPlacaMascara' />"
										  selectedobject = "veiculoSelectedDto"             
										  selectedattribute="diversos.veiculoId"											
										  autocomplete="autocompleteTransporte"
										  clearfn="setClearTransporteFunc(theClearFunc)"
										  setfn="setTextTransporteFunc(theSetFunc)"/>																	
						</div>
						<div class="col-xs-4">
							<label><co:localization key='labelTara' />:</label>
		                    <input class="form-control" ng-model="diversos.pesoTara" oninput="this.value = this.value.replace(/[^0-9]/g, '');" maxlength="5" ng-blur="calcPesoLiquido()"/>					
						</div>											
						<div class="col-xs-4">
							<label><co:localization key='labelData' />:</label>
		                    <input type="text" class="form-control" ng-model="diversos.dataTara" data-datetime placeholder="DD/MM/YYYYY HH:MM"/>	
						</div>						
					</div>	

					<div class="row">
						<div class="col-xs-4">						
							<label><co:localization key='labelPesoBruto' />:</label>								
							<input type="text" class="form-control" ng-model="diversos.pesoBruto" ng-disabled="!diversos.id" oninput="this.value = this.value.replace(/[^0-9]/g, '');" maxlength="5" ng-blur="calcPesoLiquido()"/>		
						</div>
						<div class="col-xs-4">
							<label><co:localization key='labelPesoLiquido' />:</label>
		                    <input type="text" class="form-control" ng-model="diversos.pesoLiquido" ng-disabled="true" />						
						</div>											
						<div class="col-xs-4">
							<label><co:localization key='labelData' />:</label>
		                    <input type="text" class="form-control" ng-model="diversos.dataPeso" ng-disabled="!diversos.id" data-datetime placeholder="DD/MM/YYYYY HH:MM"/>	
						</div>						
					</div>
					
					<div class="row">
						<div class="col-xs-12">						
							<label><co:localization key='labelCliente' />:</label>
							<angucomplete id="edxClienteDiversos"
								placeholder="<co:localization key='labelBuscarCliente'/>"
								selectedattribute="diversos.clienteId"
								autocomplete="autocompleteCliente"
								clearfn="setClearClienteFunc(theClearFunc)"
								setfn="setTextClienteFunc(theSetFunc)" ng-disabled="!diversos.id" />		
						</div>																					
					</div>
					
					<div class="row">
						<div class="col-xs-12">						
							<label><co:localization key='labelPagador' />:</label>
							<angucomplete id="edxPagadorDiversos"
								placeholder="BUSCAR PAGADOR"
								selectedattribute="diversos.pagadorId"
								autocomplete="autocompleteCliente"
								clearfn="setClearPagadorFunc(theClearFunc)"
								setfn="setTextPagadorFunc(theSetFunc)" ng-disabled="!diversos.id" />		
						</div>																					
					</div>	
					
					<div class="row">
						<div class="col-xs-6">						
							<label><co:localization key='labelMercadoria' />:</label>
							<angucomplete id="edxProdutoDiversos"
								placeholder="<co:localization key='labelBuscarMercadoria'/>"
								selectedattribute="diversos.produtoId"
								autocomplete="autocompleteProduto"
								clearfn="setClearProdutoFunc(theClearFunc)"
								setfn="setTextProdutoFunc(theSetFunc)" ng-disabled="!diversos.id" />			
						</div>	
						<div class="col-xs-6">
							<label><co:localization key='labelEixos' />:</label>									
							<select ng-model="diversos.eixosId" class="form-control" ng-disabled="!diversos.id"
							ng-options="eixo.id as eixo.descricao for eixo in eixosTolerancia" />												
						</div>																					
					</div>
					
					<div class="row">					
						<div class="col-xs-12">
							<label><co:localization key='labelObservacao' />:</label>
							<textarea rows="4" ng-model="diversos.observacao" class="form-control text-uppercase" ng-disabled="!diversos.id" maxlength="512"></textarea>																			
						</div>																					
					</div>							
				</form>
				
				<div class="modal-footer">										
					<button type="button" ng-click="salvarPesagemDiversos()" class="btn btn-primary" >
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default" ng-click="togglePopup('#ticketDiversos')" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>					
				</div>
			</div>
		</div>
	</div>
</div>