<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">
</script>

<div class="modal fade" id="popupExluirTicket" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					Excluir Pesagem
				</h4>
			</div>
			<div class="modal-body clearfix">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelTicket'/>:</label>
							<input type="number" class="form-control apl-rdlyellow-inp" ng-model="bilhete.ticket"/>					
						</div>
															
						<div class="col-xs-4 col-xs-offset-5">
							<label>&nbsp;</label>
							<button type="button" ng-click="buscarBilhete()" class="form-control btn btn-primary">
								Carregar <i class="fa fa-refresh fa-lg"></i>
							</button>	
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-4">	
							<label><co:localization key='labelVeiculo' />:</label>
							<input class="form-control" ng-model="bilhete.placa" maxlength="30" ng-disabled="true" />																
						</div>
						<div class="col-xs-4">
							<label><co:localization key='labelTara' />:</label>
		                    <input class="form-control" ng-model="bilhete.pesoTara" maxlength="30" ng-disabled="true" />					
						</div>											
						<div class="col-xs-4">
							<label><co:localization key='labelData' />:</label>
		                    <input type="text" class="form-control" ng-model="bilhete.dataTara" ng-disabled="true" />	
						</div>						
					</div>	

					<div class="row">
						<div class="col-xs-4">						
							<label><co:localization key='labelPesoBruto' />:</label>								
							<input type="text" class="form-control" ng-model="bilhete.pesoBruto" ng-disabled="true" />		
						</div>
						<div class="col-xs-4">
							<label><co:localization key='labelPesoLiquido' />:</label>
		                    <input type="text" class="form-control" ng-model="bilhete.pesoLiquido" ng-disabled="true" />						
						</div>											
						<div class="col-xs-4">
							<label><co:localization key='labelData' />:</label>
		                    <input type="text" class="form-control" ng-model="bilhete.dataPeso" ng-disabled="true" />
						</div>						
					</div>
					
					<div class="row">
						<div class="col-xs-6">						
							<label><co:localization key='labelCliente' />:</label>
							<input type="text" class="form-control" ng-model="bilhete.cliente" ng-disabled="true" />			
						</div>
						<div class="col-xs-6">						
							<label><co:localization key='labelGrupoMercadoria' />:</label>
							<input type="text" class="form-control" ng-model="bilhete.bl" ng-disabled="true" />				
						</div>																					
					</div>
					
					<div class="row">
						<div class="col-xs-6">						
							<label><co:localization key='labelNavio' />:</label>
							<input type="text" class="form-control" ng-model="bilhete.navio" ng-disabled="true" />			
						</div>
						<div class="col-xs-6">						
							<label><co:localization key='labelFluxo' />:</label>
							<input type="text" class="form-control" ng-model="bilhete.fluxo" ng-disabled="true" />			
						</div>																					
					</div>
					
					<div class="row">					
						<div class="col-xs-12">
							<label><co:localization key='labelObservacao' />:</label>
							<textarea rows="4" ng-model="bilhete.observacao" class="form-control text-uppercase" ng-disabled="!bilhete.id" maxlength="512"></textarea>																			
						</div>																					
					</div>							
				
			</div>
			<div class="modal-footer">										
				<button type="button" ng-click="excluirPesagemBilhete()" class="btn btn-primary" >
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default" ng-click="togglePopup('#popupExluirTicket')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>					
			</div>
			
		</div>
	</div>
</div>