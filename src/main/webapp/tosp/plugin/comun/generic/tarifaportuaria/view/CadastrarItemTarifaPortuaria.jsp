<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoItemTarifaPortuaria = function(data) {
		var errors = [];
		
 		if (data.embarcacao === undefined || data.embarcacao === "" || data.embarcacao == -1) {
			errors.push("<co:localization key='embarcacaoNaoDefinida' />");
		}
 		
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}		
		
		return true;
	}

</script>
<div class="modal fade" id="manutenirItemTarifaPortuaria" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lFormItemTarifaPortuaria.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='cadastrarITemTarifaPortuaria' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
					<table class="apl-tbl-M">
						<tr class="form-group">
							<td colspan="2" class="apl-rlt-lg">
								<div class="col-xs-2">
									<label>Id:</label> <input type="text"
										class="form-control apl-rdlblue-inp" ng-model="entidadeItemTarifaPortuaria.id"
										readonly="readonly" />
								</div>
							</td>
						</tr>
						
						<tr class="form-group">
							<td>
								<div class="col-xs-6">
									<label><co:localization key='labelEmbarcacao' />*:</label> 
									<select ng-model="entidadeItemTarifaPortuaria.embarcacao"
										    class="form-control"
											ng-options="enum.key as enum.value for enum in embarcacoes"
											ng-disabled="isDisabled">
									</select>
								</div>
							</td>
						</tr>
						
						<tr class="form-group">
							<td>
								<div class="col-xs-6">
									<label><co:localization key='labelObjetivoAtracacao' />:</label> 	
									<select ng-model="entidadeItemTarifaPortuaria.objetivoAtracacao"
										class="form-control"
										ng-options="enum.key as enum.value for enum in objetivosatracacao"
										ng-disabled="isDisabled">
										<option value=""></option>
									</select>
								</div>
							</td>
						</tr>
						
						<tr class="form-group">
							<td>
								<div class="col-xs-6">
									<label><co:localization key='labelclasseCarga' />:</label>
									<select ng-model="entidadeItemTarifaPortuaria.carga"
											class="form-control"
											ng-options="enum.key as enum.value for enum in cargas"
											ng-disabled="isDisabled">
											<option value=""></option>
									</select>
								</div>
							</td>
						</tr>
						
					</table>
				</form>
				<div class="modal-footer">
					<button type="button" ng-click="lFormItemTarifaPortuaria.ok()" class="btn btn-primary" ng-disabled="isDisable">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default" ng-click="lFormItemTarifaPortuaria.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
			</div>
		</div>
	</div>
</div>