<!-- Janela Modal-->
<script type="text/javascript">
	var PreCondicaoJanela = function(data) {		
		var errors = [];
		
		if (!data.carrierId)
 			errors.push("<co:localization key='carrier.notnull'/>");
		if (!data.transporteId)
 			errors.push("<co:localization key='ErroLocomotivaNaoDefinida'/>");
		if (!data.condutorId)
 			errors.push("<co:localization key='erroCondutorNaoDefinido'/>");
		if (!data.previsaoChegada)
 			errors.push("ETA não foi definido.");
		if (!data.previsaoSaida)
 			errors.push("ETD não foi definido.");

		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}
		
		return true;
	}
</script>
<div class="modal fade" id="manutenirCadastro" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog" style="height: 1500px;">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					aria-label="Close" data-ng-click="lForm.cancelar()">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='titleCadViagemTrem' />
				</h4>				
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
					<table class="apl-tbl-M">
					
		            	<tr class="form-group">
		                	<td colspan="2">
		                    	<div class="col-xs-2">
		                            <label><co:localization key='labelId' />:</label>
		                            <input ng-model="entidade.id" type="text" class="form-control apl-rdlblue-inp" readonly="readonly">
		                        </div>
		                    </td>
		                </tr>
		                
		                <tr class="form-group">
		                    <td colspan="2">
		                    	<label><co:localization key='labelCarrier' />*:</label>
		                    	<angucomplete 
	                    	 	  id="edxTransporteCarrier"	                    	 	  
					              placeholder="<co:localization key='labelBuscarCarrier'/>"
					              selectedattribute="entidade.carrierId"
					              autocomplete="autocompleteCarrier"
					              clearfn="setClearCarrierCad(theClearFunc)"
					              setfn="setTextCarrierCad(theSetFunc)" ng-disabled="isDisabled" />
		                    </td>
		                </tr>
		                
		                <tr class="form-group">
		                    <td colspan="2">
		                    	<label><co:localization key='labelLocomotiva' />*:</label>
		                        <angucomplete 
	                    	 	  id="edxLocomotiva" placeholder="<co:localization key='labelBuscarLocomotiva'/>"
	                    	 	  selectedobject="locomotiva"					              
					              selectedattribute="entidade.transporteId"
					              autocomplete="autocompleteLocomotiva"
					              clearfn="setClearLocomotivaCad(theClearFunc)"
					              setfn="setTextLocomotivaCad(theSetFunc)" ng-disabled="entidade.id != null" />
		                    </td>
		                </tr>
		                
		                <tr class="form-group">
		                	<td colspan="2" class="apl-rlt-lg">
		                    	<label><co:localization key='labelCondutor' />:</label>
		                    	<angucomplete 
	                    	 	  id="edxCondutor"
					              placeholder="<co:localization key='labelBuscarCondutor'/>"
					              selectedattribute="entidade.condutorId"
					              autocomplete="autocompleteCondutorIDCad"
					              clearfn="setClearCondutorId(theClearFunc)"
					              setfn="setTextCondutorId(theSetFunc)" ng-disabled="isDisabled"/>
		                    </td>
		                </tr>	
		                
		                <tr class="form-group">
		                	<td>
		                    	<label><co:localization key='labelETA' />:</label>
		                        <input ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" id="eta" ng-model="entidade.previsaoChegada" type="text" class="form-control">
		                    </td>
		                    <td>
		                    	<label><co:localization key='labelETD' />:</label>
		                        <input ng-disabled="isDisabled" data-datetime id="etd" placeholder="<co:localization key='formatDateTime' />" ng-model="entidade.previsaoSaida" type="text" class="form-control">
		                    </td>
		                </tr>
		                <tr class="form-group">
		                	<td>
		                    	<label><co:localization key='labelChegada' />:</label>
		                        <input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.chegada" readonly="readonly"/>
		                    </td>
		                    <td class="apl-rlt-lg">
		                    	<label><co:localization key='labelSaida' />:</label>
		                    	<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.saida" readonly="readonly"/>		                      
		                    </td>
		                </tr>
					</table>					
				</form>
				
				<div class="modal-footer">
					<button type="button" data-ng-click="lForm.ok()" class="btn btn-primary"
						ng-disabled="dialogForm.nome.$invalid">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default"
						data-ng-click="lForm.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
			</div>
		</div>
	</div>
</div>