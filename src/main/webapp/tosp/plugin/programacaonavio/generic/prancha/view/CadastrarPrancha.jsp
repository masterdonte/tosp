<%@page language="java" contentType="text/html; charset=ISO8859-1"
	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoJanela = function(data) {
		var errors = [];

 		if (data.taxa == undefined || data.taxa == "") {
			errors.push("<co:localization key='erroTaxaNaoDefinida' />");
		}

 		if (data.tipoMovimentoId == undefined || data.tipoMovimentoId == "") {
			errors.push("<co:localization key='tipoMovimentoId.notnull' />");
		}
 		
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}		
		
		return true;
	}

	

</script>
<div class="modal fade" id="manutenirCadastro" tabindex="-1"
	data-backdrop="static" data-keyboard="false" role="dialog"
	aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lForm.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='cadastrarPrancha' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
					<table class="apl-tbl-M">
						<tr class="form-group">
							<td colspan="2" class="apl-rlt-lg">
								<div class="col-xs-2">
									<label>Id:</label> 
									<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidade.id"	readonly="readonly" />
								</div>
							</td>
						</tr>
						
						<tr class="form-group">
		                	<td colspan="2">		                		
		                		<div class="col-xs-4">
									<label><co:localization key='labelTipoMovimento' />*:</label> 
									<angucomplete id="edxTipoMovimentoCad"
									placeholder="<co:localization key='labelTipoMovimento'/>"
									selectedattribute="entidade.tipoMovimentoId"
									autocomplete="autocompleteTipoMovimentoCadastro"
									clearfn="setClearTipoMovimento(theClearFunc)"
									setfn="setTextTipoMovimento(theSetFunc)"
									ng-disabled="isDisabled" />			
								</div>
		                    </td>
		                </tr>
		                <tr>							
							<td>
								<label><co:localization key='labelPrioridade' />:</label>
								<input type="text" class="form-control" ng-model="entidade.prioridade" maxlength="140" ng-disabled="isDisabled">
							</td>
						</tr>
						<tr>
							<td>
								<label><co:localization key='labelTaxa' />*:</label>
								<input type="text" class="form-control" ng-model="entidade.taxa" maxlength="140" ng-disabled="isDisabled">
							</td>
							
							<td>
								<label><co:localization key='labelTaxaParalelo' />:</label>
								<input type="text" class="form-control" ng-model="entidade.taxaParalelo" maxlength="140" ng-disabled="isDisabled">
							</td>
							
						</tr>
						<tr>							
							<td>
								<label><co:localization key='labelRapido' />:</label>
								<input type="text" class="form-control" ng-model="entidade.rapido" maxlength="140" ng-disabled="isDisabled">
							</td>
						</tr>
		                <tr>
							<td>
								<label><co:localization key='labelNCM' />:</label>
								<angucomplete id="edxNCMCad"
									placeholder="<co:localization key='labelBuscarNCM'/>"
									selectedattribute="entidade.ncmId" autocomplete="autocompletencmCadastro"
									clearfn="setClearNCMCad(theClearFunc)"
									setfn="setTextNCMCad(theSetFunc)"
									ng-disabled="isDisabled" />
							</td>
						</tr>
						<tr>	
							<td>
								<label><co:localization key='labelOperadorModal' />:</label>
								<angucomplete id="edxOperadorModalCad"
										placeholder="<co:localization key='labelBuscarOperadorModal'/>"
										selectedattribute="entidade.operadorModalId"
										autocomplete="autocompleteOperadorModalCadastro"
										clearfn="setClearOperadorModalCad(theClearFunc)"
										setfn="setTextOperadorModalCad(theSetFunc)"
										ng-disabled="isDisabled" />							
							
							</td>
							<td>
							(Obrigatoriedade)
							</td>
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