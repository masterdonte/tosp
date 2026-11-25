<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">
	var PreCondicaoJanela = function(data) {
		var errors = [];

 		if (!data.transporteId) {
			errors.push("<co:localization key='erroTransporteNaoDefinido' />");
		}
 		
 		if (!data.clienteId) {
			errors.push("Cliente não preenchido");
		}
 		
 		if (!data.carrierId) {
			errors.push("Transportadora não preenchido");
		}
 		
 		if (!data.condutorId) {
			errors.push("Motorista não preenchido");
		}

 		if (data.tipoES ==  null) {
			errors.push("Entrada/Saida não preenchido");
		}
 		
 		if (!data.autorizacaoTipoId) {
			errors.push("Tipo Autorização não preenchido");
		}
 		
 		if (!data.eixo) {
			errors.push("Nro de eixos não preenchido");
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
				<h4 class="modal-title" id="exampleModalLabel"> Cadastro de Autorização</h4>
			</div>
			
			<div class="modal-body clearfix">
				<div class="apl-tbl-M">

					<div class="row">						
						<div class="col-xs-6">
							<label><co:localization key='labelCliente' />*:</label> 	
							<angucomplete id="edxCliente"
				              placeholder="<co:localization key='labelBuscarCliente'/>"
				              ng-disabled="entidade.clienteIdFin != null"
				              selectedobject="ObjClienteDTO"
				              selectedattribute="entidade.clienteIdFin"
				              autocomplete="autocompleteCliente"
				              clearfn="setClearClienteIdFin(theClearFunc)"
				              setfn="setTextClienteIdFin(theSetFunc)" />
						</div>	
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
					</div>
					<div class="row">
		            	<div class="col-xs-6">
		            		<label><co:localization key='labelTransportadora' />*:</label> 
							<angucomplete id="edxtransportadora"
				              placeholder="transportadora"
				              ng-disabled="isDisabled"
				              selectedobject="ObjCarrierDTO"
				              selectedattribute="entidade.carrierId"
				              autocomplete="autocompleteCarrier"
				              clearfn="setClearCarrierId(theClearFunc)"
				              setfn="setTextCarrierId(theSetFunc)" />
		            	</div>	
						<div class="col-xs-6">
							<label><co:localization key='labelMotorista' />*:</label>							
	                        <angucomplete id="edxMotorista"
				              placeholder="<co:localization key='labelBuscarMotorista'/>"
				              ng-disabled="isDisabled"
				              selectedobject="ObjMotoristaDTO"
				              selectedattribute="entidade.condutorId"
				              autocomplete="autocompleteCondutor"
				              clearfn="setClearCondutor(theClearFunc)"
				              setfn="setTextCondutor(theSetFunc)" />
						</div>	
	            	</div>
	            	<div class="row">		
						<div class="col-xs-6">
							<label>Entrada/Saída*:</label>
							<select ng-model="entidade.tipoES" class="form-control" ng-disabled="isDisabled" ng-options="enum.key as enum.value for enum in entradaSaida">
								<option></option>
							</select>
						</div>
		            	<div class="col-xs-6">
		            		<label>N° Eixos:</label> 
							<input type="text" class="form-control" ng-model="entidade.nroEixos" ng-disabled="isDisabled" maxlength="30"/>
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
					<button type="button" ng-click="criarAutorizacao()" ng-disabled="isDisabled"  class="btn btn-primary">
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