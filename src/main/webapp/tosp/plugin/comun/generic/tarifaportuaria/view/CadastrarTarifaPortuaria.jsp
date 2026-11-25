<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoJanela = function(data) {
		var errors = [];
		
 		if (data.codigo == undefined || data.codigo == "") {
			errors.push("<co:localization key='erroCodigoNaoDefinido' />");
		}
		
//  		if (data.descricao == undefined || data.descricao == "") {
// 			errors.push("<co:localization key='descricaocaoNaoDefinida' />");
// 		}
 	
 /*		if (data.responsavel == undefined || data.responsavel == "") {
			errors.push("<co:localization key='erroTipoNaoDefinido' />");
		} 	*/
 	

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
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='cadastrarTarifaPortuaria' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
					<table class="apl-tbl-M">
						<tr class="form-group">
							<td colspan="2" class="apl-rlt-lg">
								<div class="col-xs-2">
									<label>Id:</label> <input type="text"
										class="form-control apl-rdlblue-inp" ng-model="entidade.id"
										readonly="readonly" />
								</div>
							</td>
						</tr>

						<tr class="form-group">
							<td>
								<div class="col-xs-4">
									<label><co:localization key='labelCodigo' />*:</label>
									<input type="text" class="form-control"
									ng-model="entidade.codigo" maxlength="5"
									ng-disabled="isDisabled">
								</div>
							</td>
						</tr>

						<tr class="form-group">
							<td><label><co:localization key='labelDescricao' />:</label> <input
								type="text" class="form-control" ng-model="entidade.descricao"
								maxlength="50" ng-disabled="isDisabled"></td>
						</tr>
				
						
						<tr class="form-group">
							<td>
								<fieldset class="apl-fldset-flt" style="width:100%">
									<legend><co:localization key='labelResponsavel' />*:</legend>

									<div>
										<div class="col-md-6">
				                        	<input id="tipo" name="kdTipoAgencia" ng-model="entidade.kdTipoAgencia" type="checkbox">
				                        	<label for="tipo"><span>Agência</span></label>
			                        	</div>
			                        </div>

									<div>
										<div class="col-md-6">
				                        	<input id="tipo" name="kdTipoCliente" ng-model="entidade.kdTipoCliente" type="checkbox">
				                        	<label for="tipo"><span>Cliente</span></label>
			                        	</div>
			                        </div>
			                        
									<div>
										<div class="col-md-6">
				                        	<input id="tipo"  name="kdTipoCarrier" ng-model="entidade.kdTipoCarrier" type="checkbox">
				                        	<label for="tipo"><span>Carrier</span></label>
			                        	</div>
			                        </div>
			                        
			                        
									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoCondutor" ng-model="entidade.kdTipoCondutor" type="checkbox">
				                        	<label for="tipo"><span>Condutor</span></label>
			                        	</div>
			                        </div>


									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoComissaria" ng-model="entidade.kdTipoComissaria" type="checkbox">
				                        	<label for="tipo"><span>Comissária</span></label>
			                        	</div>
			                        </div>
			                        

									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoDespachante" ng-model="entidade.kdTipoDespachante" type="checkbox">
				                        	<label for="tipo"><span>Despachante</span></label>
			                        	</div>
			                        </div>
			                        			                        
									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoExportador" ng-model="entidade.kdTipoExportador" type="checkbox">
				                        	<label for="tipo"><span>Exportador</span></label>
			                        	</div>
			                        </div>
			                        

									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoFornecedor" ng-model="entidade.kdTipoFornecedor" type="checkbox">
				                        	<label for="tipo"><span>Fornecedor</span></label>
			                        	</div>
			                        </div>
			                        			                        
									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoFiscal" ng-model="entidade.kdTipoFiscal" type="checkbox">
				                        	<label for="tipo"><span>Fiscal</span></label>
			                        	</div>
			                        </div>			                        			                        

									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoIportador" ng-model="entidade.kdTipoIportador" type="checkbox">
				                        	<label for="tipo"><span>Importador</span></label>
			                        	</div>
			                        </div>	
			                        
									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoMotorista" ng-model="entidade.kdTipoMotorista" type="checkbox">
				                        	<label for="tipo"><span>Motorista</span></label>
			                        	</div>
			                        </div>	
			                        
									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoNvocc" ng-model="entidade.kdTipoNvocc" type="checkbox">
				                        	<label for="tipo"><span>Nvocc</span></label>
			                        	</div>
			                        </div>	

									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoOperadorModal" ng-model="entidade.kdTipoOperadorModal" type="checkbox">
				                        	<label for="tipo"><span>Operador Modal</span></label>
			                        	</div>
			                        </div>	
			                        
									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoProfissional" ng-model="entidade.kdTipoProfissional" type="checkbox">
				                        	<label for="tipo"><span>Profissional</span></label>
			                        	</div>
			                        </div>				                			                        			                        


									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoTerminal" ng-model="entidade.kdTipoTerminal" type="checkbox">
				                        	<label for="tipo"><span>Terminal</span></label>
			                        	</div>
			                        </div>	
			                        
									<div>
										<div class="col-md-6">
				                        	<input id="tipo" ng-disabled="isDisabled" name="kdTipoVisitante" ng-model="entidade.kdTipoVisitante" type="checkbox">
				                        	<label for="tipo"><span>Visitante</span></label>
			                        	</div>
			                        </div>				                        			                        			                        			                    			                    			                        
		                        </fieldset>
		                    </td>
	                        
						</tr>
						
						<tr class="form-group">
							<td>
								<div class="col-xs-12">
									<label><co:localization key='labelResponsavelDefault' />*:</label> 
									<select ng-model="entidade.responsavelDefault"
										    class="form-control"
											ng-options="enum.key as enum.value for enum in responsaveis"
											ng-disabled="isDisabled">
									</select>
								</div>
							</td>
						</tr>
						
						<tr class="form-group">
							<td>
								<div class="col-xs-12">
									<label><co:localization key='labelParametroTarifa' />*:</label> 
									<select ng-model="entidade.parametroTarifa"
										    class="form-control"
											ng-options="enum.key as enum.value for enum in parametrosTarifa"
											ng-disabled="isDisabled">
									</select>
								</div>
							</td>
						</tr>
						
						<tr class="form-group">
							<td><label><co:localization key='labelConstante' />:</label> <input
								type="text" class="form-control" ng-model="entidade.constante"
								maxlength="50" ng-disabled="isDisabled"></td>
						</tr>
						
					</table>
				</form>
				<div class="modal-footer">
					<button type="button" ng-click="lForm.ok()" class="btn btn-primary"
						ng-disabled="isDisable">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default"
						ng-click="lForm.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
			</div>
		</div>
	</div>
</div>