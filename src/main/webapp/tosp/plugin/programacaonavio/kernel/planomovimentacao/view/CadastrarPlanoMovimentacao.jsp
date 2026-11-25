<%@page language="java" contentType="text/html; charset=ISO8859-1"
	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoJanela = function(data) {
		var errors = [];

// 		if (data.fluxoGrupoIdSel == undefined || data.fluxofluxoGrupoIdSel == "") {
// 			errors.push("<co:localization key='errofluxoGrupoIdSelNaoDefinido' />");
// 		}

// 		if (data.fluxoGrupoIdRap == undefined || data.fluxofluxoGrupoIdRap == "") {
// 			errors.push("<co:localization key='errofluxoGrupoIdRapNaoDefinido' />");
// 		}

// 		if (data.pedidoAtracacaoId == undefined || data.pedidoAtracacaoId == "") {
// 			errors.push("<co:localization key='erroOperadorModalNaoDefinido' />");
// 		}

// 		if (data.ncmId == undefined || data.ncmId == "") {
// 			errors.push("<co:localization key='erroNCMNaoDefinido' />");
// 		}
		
//  		if (data.categoria === undefined || data.categoria === "") {
// 			errors.push("<co:localization key='erroCategoriaNaoDefinida' />");
// 		}

//  		if (data.classeCarga == undefined || data.classeCarga == "") {
// 			errors.push("<co:localization key='erroClasseCargaNaoDefinida' />");
// 		}

//  		if (data.prioridade == undefined || data.prioridade == "") {
// 			errors.push("<co:localization key='erroPrioridadeNaoDefinida' />");
// 		}

//  		if (data.taxa == undefined || data.taxa == "") {
// 			errors.push("<co:localization key='erroTaxaNaoDefinida' />");
// 		}

// 		if (errors.length > 0) {
// 			mostrarMensagem(errors, "kdError");
// 			return false;
// 		}		
		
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
					<co:localization key='cadastrarPlanoMovimentacao' />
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
						<tr>

	<tr>
							<td colspan="2">
								<div>
									<label><co:localization key='labelPedidoAtracacao' />:</label>

									<angucomplete id="edxPedidoAtracacaoCad"
										placeholder="<co:localization key='labelBuscarNavio'/>"
										selectedObject="pedidoAtracacaoSelecionado"
										selectedattribute="entidade.pedidoAtracacaoId"
										autocomplete="autocompletePedidoAtracacaoCadastro"
										clearfn="setClearPedidoAtracacaoFuncCad(theClearFunc)"
										setfn="setTextPedidoAtracacaoFuncCad(theSetFunc)"	
										ng-disabled="isDisabled"
										/>

								</div>

							
							</td>
						</tr>


						<tr>

							<td>
								<div style="width: 185px;">
									<label><co:localization key='labelOperacaoModal' />:</label> <select
										ng-model="entidade.operacaoModal" class="form-control"
										ng-options="enum.key as enum.value for enum in operacoesModais"
										ng-disabled="isDisabled">
									</select>
								</div>
							</td>
							
<!-- 								<td> -->
<!-- 								<div style="width: 185px;"> -->
<%-- 									<label><co:localization key='labelestado' />:</label> <select --%>
<!-- 										ng-model="entidade.estado" class="form-control" -->
<!-- 										ng-options="enum.key as enum.value for enum in estados" -->
<!-- 										ng-disabled="isDisabled"> -->
<!-- 									</select> -->
<!-- 								</div> -->
<!-- 							</td> -->

						</tr>
						<tr>
						<tr>
							<td><label><co:localization key='labelPorao' />*:</label> 
<!-- 							<input -->
<!-- 								type="text" class="form-control" ng-model="entidade.porao" -->
<!-- 								maxlength="140" ng-disabled="isDisabled" style="width: 185px;"> -->
								<select class="form-control" ng-model="entidade.porao" style="width: 185px;" ng-disabled="isDisabled">
									<option value="01">01</option>
									<option value="02">02</option>
									<option value="03">03</option>
									<option value="04">04</option>
									<option value="05">05</option>
									<option value="06">06</option>
									<option value="07">07</option>
									<option value="08">08</option>
									<option value="09">09</option>
									<option value="10">10</option>
									<option value="11">11</option>
									<option value="12">12</option>
									<option value="13">13</option>
									<option value="14">14</option>
									<option value="15">15</option>

							</select>
							</td>

							<td>
								<label><co:localization key='labelPeso' /> (Kg):</label>
								<input id="edPesoPlano" type="text" class="form-control money2" ng-model="entidade.peso" ng-disabled="isDisabled" maxlength="18" style="width: 185px;"/>
							</td>
								
						</tr>
						
						<tr>
							<td colspan="2">
								<div>
									<label><co:localization key='labelNCM' />:</label>
										<select ng-model="entidade.ncmId"  
										class="form-control"
										ng-options="item.ncmId as item.view for item in NCMs"
										ng-disabled="isDisabled" id="selectNCM"
										ng-change="changedNCM(entidade.pedidoAtracacaoId)">
									</select>
								</div>
							</td>			
						</tr>
						
						<tr>
							<td>
								<label><co:localization key='labelMarca' />:</label> 
								<select  ng-model="entidade.marca" 
										class="form-control"
										ng-options="item.marca as item.marca for item in Marcas"
										ng-disabled="isDisabled" id="selectMarca">
								</select>
							</td>
						</tr>


					</table>
				</form>
				<div class="modal-footer">
					<button type="button" ng-click="envioFormularioCadastro()" class="btn btn-primary"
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

