<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">
	var PreCondicaoJanelaServicoFundeio = function(data) {
		var errors = [];	
		return true;
	}	
</script>
<div class="modal fade" id="manutenirCadastroServicoFundeio" tabindex="-1"
	data-backdrop="static" data-keyboard="false" role="dialog"
	aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lFormServicoFundeio.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='cadastrarServicoFundeio' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
					<table class="apl-tbl-M">
						<tr class="form-group">
							<td class="apl-rlt-lg">
								<div class="col-xs-5">
									<label><co:localization key='labelId' />:</label>
									<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidadeServicoFundeio.id" readonly="readonly" />
								</div>
							</td>
						</tr>
							<tr class="form-group">
							<td colspan="2">
								<div class="col-xs-12">
								<label><co:localization key='labelTipo' />:</label> 
									<select  class="form-control"
											ng-model="entidadeServicoFundeio.tipo" 
											ng-options="enum.key as enum.value for enum in tipos"
											ng-disabled="isDisabled" >
									</select>
								</div>
							</td>
						</tr>
						
						<tr class="form-group">
							<td colspan="2">
								<div class="col-xs-12">
									<label><co:localization key='labelDescricao' /> :</label> 
									<input type="text" class="form-control" ng-model="entidadeServicoFundeio.descricao" ng-disabled="isDisabled" maxlength="50" />
								</div>
							</td>
						</tr>

						<tr class="form-group">
							<td>
								<label><co:localization key='labelInicio' />:</label> 
								<input type="text" class="form-control" ng-model="entidadeServicoFundeio.inicio" ng-disabled="isDisabled"  data-datetime placeholder="<co:localization key='formatDateTime' />" />
							</td>
							<td>
								<label><co:localization key='labelFim' />:</label>
								<input id="fim" type="text" class="form-control" ng-model="entidadeServicoFundeio.fim" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" />
							</td>
						</tr>
					</table>

				</form>

				<div class="modal-footer">
					<button type="button" ng-click="lFormServicoFundeio.ok()"
						class="btn btn-primary" ng-disabled="isDisable">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default"
						ng-click="lFormServicoFundeio.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>

			</div>
		</div>
	</div>
</div>