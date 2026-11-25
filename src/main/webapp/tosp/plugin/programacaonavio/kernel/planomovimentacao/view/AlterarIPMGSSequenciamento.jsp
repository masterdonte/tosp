<%@page language="java" contentType="text/html; charset=ISO8859-1"
	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoJanelaAlterarIPMGSSequenciamento = function(data) {
		var errors = [];

// 		if (data == undefined || data == "") {
// 			errors.push("<co:localization key='erroIPMGSSequenciamentoNaoDefinido' />");
// 			return false;
//  		}
		
// 		if (errors.length > 0) {
// 		   mostrarMensagem(errors, "kdError");
// 		   return false;
// 		 }
			  
	    return true;
	}

	

</script>
<div class="modal fade" id="alterarIPMGSSequenciamento" tabindex="-1"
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
					<co:localization key='alterarIPMGSSequenciamento' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
					<table class="apl-tbl-M">
						<tr class="form-group">
							<td  class="apl-rlt-lg">
								<div class="col-xs-2">
									<label><co:localization key='labelId' />:</label> 
									<input type="text" class="form-control apl-rdlblue-inp"										
										ng-model="entidadeSequenciamentoAlterar.id"
										readonly="readonly" />

								</div>
							</td>
						</tr>
						<tr class="form-group">
							<td  class="apl-rlt-lg">
								<div class="col-xs-6">
									<label><co:localization key='labelSequencia' />:</label> 
									<input type="text" 
										class="form-control input-sm ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength"
										ng-model="entidadeSequenciamentoAlterar.sequencia" />

								</div>
							</td>
							<td  class="apl-rlt-lg">
								<div class="col-xs-6">
									<label><co:localization key='labelPeso' /> (Kg):</label> 
									 <input id="edPesoSeq" type="text"  maxlength="18"
										class="form-control input-sm ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength money2"
										ng-model="entidadeSequenciamentoAlterar.peso" />								
								</div>
							</td>
						</tr>
						<tr class="form-group">
							<td  class="apl-rlt-lg">
								<div class="col-xs-6">
									<label><co:localization key='labelFila' />:</label> 
									<input type="text" ng-model="entidadeSequenciamentoAlterar.fila"
									maxlength="25"
									class="form-control input-sm ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength">
								</div>
							</td>
							<td  class="apl-rlt-lg">
								<div class="col-xs-6">
									<label><co:localization key='labelDeslocamento' />:</label> 
									 <input type="text" ng-model="entidadeSequenciamentoAlterar.deslocamento"
										class="form-control input-sm ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength" />
								</div>
							</td>
						</tr>
						<tr class="form-group">
							<td  class="apl-rlt-lg">
								<div class="col-xs-10">
									<label><co:localization key='labelOperadorModal' />:</label> 
									 <angucomplete id="edxOperadorModal"
										placeholder="<co:localization key='labelOperadorModal'/>"
										selectedObject="operadorModalSelecionado"
										selectedattribute="entidadeSequenciamentoAlterar.operadorModalId"
										autocomplete="autocompleteOperadorModal"
										clearfn="setClearOperadorModalFuncCad(theClearFunc)"
										setfn="setTextOperadorModalFuncCad(theSetFunc)"	/>

								</div>
							</td>
						</tr>
						
					</table>
				</form>
				<div class="modal-footer">
					<button type="button" ng-click="okSequenciamento()" class="btn btn-primary"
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

<script>


</script>

