<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">
</script>

<div class="modal fade" id="popupDocumental" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<span ng-if="acao == 'excluir'" > Excluir Documental </span>
				 	<span ng-if="acao == 'alterar'"> Alterar Documental </span>  
				</h4>
			</div>
			<div class="modal-body clearfix">
					<div class="row">
						<div class="col-xs-3">
							<label>ID Documental:</label>
							<input type="number" class="form-control apl-rdlyellow-inp" ng-model="documental.id"/>					
						</div>
															
						<div class="col-xs-4 col-xs-offset-5">
							<label>&nbsp;</label>
							<button type="button" ng-click="buscarDocumental()" class="form-control btn btn-primary">
								Carregar <i class="fa fa-refresh fa-lg"></i>
							</button>	
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-6">	
							<label>Tipo Documento:</label>
							<input class="form-control" ng-model="documental.viewtipoDocumentoId" maxlength="30" ng-disabled="true" />																
						</div>
						<div class="col-xs-6">
							<label>Número do Documento:</label>
		                    <input class="form-control" ng-model="documental.documentoNew" maxlength="30" ng-disabled="acao!='alterar' || !documental.documento" />					
						</div>					
					</div>	

					<div class="row">
						<div class="col-xs-6">						
							<label>Cliente - Documentação:</label>								
							<input type="text" class="form-control" ng-model="documental.viewclienteIddoc" ng-disabled="true" />		
						</div>
						<div class="col-xs-6">
							<label>Documento:</label>
		                    <input type="text" class="form-control" ng-model="documental.viewclienteIdOOdoc" ng-disabled="true" />						
						</div>							
					</div>
					
					<div class="row">
						<div class="col-xs-6">						
							<label>Cliente - Financeiro:</label>
							<input type="text" class="form-control" ng-model="documental.viewclienteIdfin" ng-disabled="true" />			
						</div>
						<div class="col-xs-6">						
							<label>Documento:</label>
							<input type="text" class="form-control" ng-model="documental.viewclienteIdOOfin" ng-disabled="true" />				
						</div>																					
					</div>
					
					<div class="row">
						<div class="col-xs-6">						
							<label>Despachante:</label>
							<input type="text" class="form-control" ng-model="documental.viewdespachanteId" ng-disabled="true" />			
						</div>
						<div class="col-xs-6">						
							<label>Tipo de Movimento:</label>
							<input type="text" class="form-control" ng-model="documental.viewtipoMovimentoId" ng-disabled="true" />			
						</div>																					
					</div>
					
					<div class="row">					
						<div class="col-xs-12">
							<label><co:localization key='labelObservacao' />:</label>
							<textarea rows="4" ng-model="documental.observacao" class="form-control text-uppercase" ng-disabled="!documental.viewtipoDocumentoId" maxlength="512"></textarea>																			
						</div>																					
					</div>					
				
			</div>
			<div class="modal-footer">										
				<button type="button" ng-click="okDocumental()" class="btn btn-primary" >
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default" ng-click="togglePopup('#popupDocumental')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>					
			</div>
			
		</div>
	</div>
</div>