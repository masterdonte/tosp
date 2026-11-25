<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	
	var PreCondicaoJanelaTremPN = function(data) {
		var errors = [];

		if (!data.dataInicio) {
			errors.push("Data início não foi definido.");
		}

		if (!data.dataFim) {
			errors.push("Data fim não foi definida.");
		}
		
		if (isNaN(data.condicaoLocomotiva)) {
			errors.push("Campo 'Condição Locomotiva' não foi definido.");
		}
		
		if (isNaN(data.impacto)) {
			errors.push("Informe se houve impacto ou não.");
		}	

		if (isNaN(data.qtdVagoes)) {
			errors.push("<co:localization key='qtdVagoes.notnull'/>");
		}
		
		if (isNaN(data.qtdVeiculos)) {
			errors.push("Qtd veículos não definida");
		}		
		
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}		
		
		return true;
	}

</script>


<div class="modal fade" id="manutenirTremPN" tabindex="-1" data-backdrop="static" data-keyboard="false" 
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" ng-click="lFormTremPN.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel"><co:localization key='titleRegistrarPN' /></h4>
			</div>
			<div class="modal-body clearfix">
				<div class="apl-tbl-M">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' />:</label>
							<input type="text" data-ng-model="entidadeTremPN.id" class="form-control apl-rdlblue-inp" readonly>
						</div>					
					</div>					
	            	<div class="row">
	            		<div class="col-xs-6">
							<label><co:localization key='labelDataInicio' /></label>
						    <input type="text" class="form-control" ng-model="entidadeTremPN.dataInicio" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" />
						</div>
	            		<div class="col-xs-6">
		            		<label><co:localization key='labelDataFim' />:</label>
							<input type="text" class="form-control" ng-model="entidadeTremPN.dataFim" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" />
		            	</div>		     
					</div>
					
					<div class="row">
	            		<div class="col-xs-4">
	            			<label><co:localization key='labelQtdVagao' />:</label> 					
						    <input type="text" class="form-control" ng-model="entidadeTremPN.qtdVagoes"  ng-disabled="isDisabled" oninput="this.value = this.value.replace(/[^0-9]/g, '');" maxlength="7" />
						</div>
	            		<div class="col-xs-4">
	            			<label>Teve Impacto?</label> 
							<select ng-disabled="isDisabled" ng-model="entidadeTremPN.impacto" ng-change="updateQtdVeiculos()" class="form-control"
								ng-options="o.value as o.name for o in optionsSimOuNao">
							</select>		            		
		            	</div>
		            	<div class="col-xs-4">
		            		<label><co:localization key='labelQtdVeiculo' />:</label>
							<input type="text" class="form-control" ng-model="entidadeTremPN.qtdVeiculos" ng-disabled="isDisabled || !entidadeTremPN.impacto" oninput="this.value = this.value.replace(/[^0-9]/g, '');" maxlength="7" />
		            	</div>
					</div>
					
					<div class="row">	
						<div class="col-xs-4">
	            			<label>Condição Locomotiva:</label> 
							<select ng-disabled="isDisabled" ng-model="entidadeTremPN.condicaoLocomotiva" class="form-control"
								ng-options="enum.key as enum.value for enum in condicoesLocomotiva">
							</select>		            		
		            	</div>	
					</div>
						
					<div class="row">
	            		<div class="col-xs-12">
                    		<label><co:localization key='labelObservacao' />:</label>												
							<textarea rows="4" ng-model="entidadeTremPN.observacao" class="form-control" ng-disabled="isDisabled" maxlength="500"></textarea>
		                </div>				
					</div>           		            			                                    
	            	     		            			                                    
				</div>
									
				<div class="modal-footer">
					<button type="button" ng-click="lFormTremPN.ok()"
						class="btn btn-primary" ng-disabled="isDisable">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default"
						ng-click="lFormTremPN.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
			</div>
		</div>

	</div>

</div>
