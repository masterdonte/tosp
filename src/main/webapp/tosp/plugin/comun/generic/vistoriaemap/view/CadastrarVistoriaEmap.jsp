<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">
	var PreCondicaoJanela = function(data) {
		var errors = [];

 		if (!data.transporteId) {
			errors.push("<co:localization key='erroTransporteNaoDefinido' />");
		}
 		
 		if (!data.rntrc) {
			errors.push("RNTRC não foi informado.");
		}
 		
 		if (!data.vistoria) {
			errors.push("<co:localization key='data.notnull'/>");
		}
 		
 		if (!data.checklistVistoriaId) {
			errors.push("Checklist não foi informado.");
		}else if(!data.dias && data.checklistVistoriaId == 1){
			errors.push("O número de dias deve ser informado.");
		}

		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}		
		
		return true;
	}
</script>
<div class="modal fade" id="manutenirCadastro" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lForm.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel"> <co:localization key='titleCadastroVistoria' /> </h4>
			</div>
			
			<div class="modal-body clearfix">
				<div class="apl-tbl-M">

					<div class="row">
						<div class="col-xs-3">
							<label>Id:</label>
							<input type="text" data-ng-model="entidade.id" class="form-control apl-rdlblue-inp" readonly>
						</div>
						
						<div class="col-xs-6 col-xs-offset-3">
							<label><co:localization key='labelUsuario' />:</label> 
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.view" readonly="readonly"/>
						</div>						
					</div>
					<div class="row">
			            <div class="col-xs-6">
		            		<label><co:localization key='labelTransporte' />*:</label>
	                        <angucomplete id="edxTransporte"
				              placeholder="<co:localization key='labelBuscarTransporte'/>"
				              ng-disabled="isDisabled"
				              selectedobject="ObjTransporteDTO"
				              selectedattribute="entidade.transporteId"
				              autocomplete="autocompleteTransporte"
				              clearfn="setCleartransporteId(theClearFunc)"
				              setfn="setTexttransporteId(theSetFunc)" />
		            	</div>
		            	<div class="col-xs-4">
		            		<label><co:localization key='labelRNTRC' />*:</label> 
							<input type="text" class="form-control" ng-model="entidade.rntrc" ng-disabled="isDisabled" maxlength="30"/>
		            	</div>
		            	<div class="col-xs-2">
							<label><co:localization key='labelNroDias' />:</label> 
							<input type="text" class="form-control" ng-model="entidade.dias" ng-disabled="entidade.checklistVistoriaId != 1 || isDisabled" oninput="this.value = this.value.replace(/[^0-9]/g, '');"  maxlength="3"/>
						</div>
	            	</div>

	            	<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelChecklist' />*:</label>							
							<!--<select ng-model="checklist" class="form-control" ng-options="ch.nome for ch in checklists track by ch.id"/> -->							
							<select ng-model="entidade.checklistVistoriaId" class="form-control" ng-options="ch.id as ch.nome for ch in checklists" ng-disabled="isDisabled">
								<option value=""></option>
							</select>
						</div>							
					</div>	            		            			                                    
	            	<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelObservacao' />:</label>												
							<textarea rows="4" ng-model="entidade.observacao" ng-disabled="isDisabled" class="form-control" maxlength="512"></textarea>
						</div>											
					</div>	            		            			                                    
				</div>
					
				<div class="modal-footer">
					<button type="button" ng-click="lForm.ok()" ng-disabled="isDisabled"  class="btn btn-primary">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default" ng-click="lForm.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
				
			</div>
						
		</div>
	</div>
</div>