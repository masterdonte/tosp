<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoJanelaItemPlano = function(data) {
		var errors = [];
		
 		if (isNaN(data.carga)) {
			errors.push("<co:localization key='kdCargaNaoDefinida' />");
		}
 		
 		if (!data.ncmId) {
			errors.push("<co:localization key='erroNCMNaoDefinido' />");
		}
 		
 		if (!data.qtd) {
			errors.push("<co:localization key='msgErrQtd' />");
		}
 		
 		if (!data.peso) {
			errors.push("<co:localization key='errorPesoObrigatorio' />");
		}
 		
 		if (isNaN(data.tipo)) {
			errors.push("Entrada/saída não foi definido");
		}
 		
 		if (!data.clienteId) {
			errors.push("<co:localization key='errroClienteNaoDefinido' />");
		}	
 		
 		if (!data.operadorModalId) {
			errors.push("<co:localization key='erroOperadorModalNaoDefinido' />");
		}	
 		
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}		
		
		return true;
	}

	var formataMilhar = (x) => {
		var newItem = x.replace(/\./g, '');
		var result =  parseInt(newItem).toLocaleString("pt-BR");
		if(result == 'NaN') result = '';
		return result;		
	}

</script>

<div class="modal fade" id="manutenirItemPlano" tabindex="-1" data-backdrop="static" data-keyboard="false" 
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" ng-click="lFormItemPlano.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					Cadastrar Item Plano
				</h4>
			</div>
			<div class="modal-body clearfix">
				<div class="apl-tbl-S">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' />:</label>
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidadeItemPlano.id" readonly />
						</div>
						
						<div class="col-xs-3 col-xs-offset-6" style="margin-top:20px">
							<label for="shiptoship"><span>Ship-to-Ship</span></label>
							<input id="shiptoship" ng-disabled="isDisabled" ng-model="entidadeItemPlano.shipToShip" type="checkbox">
						</div>
																		
					</div>
					
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelNCM' />:</label> 
							<angucomplete
								id="edxNCMCad"
								placeholder="<co:localization key='labelBuscarNCM'/>"								
								selectedattribute="entidadeItemPlano.ncmId"
								autocomplete="autocompleteNCM"
								clearfn="setClearNcmCad(theClearFunc)"
								setfn="setTextNcmCad(theSetFunc)"
								ng-disabled="isDisabled"/>
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelQtd' /> :</label> 
							<input type="text" class="form-control" ng-model="entidadeItemPlano.qtd" ng-disabled="isDisabled" oninput="this.value = formataMilhar(this.value)" maxlength="10" />
						</div>						
						<div class="col-xs-6">
							<label><co:localization key='labelPeso' /> (Kg):</label>
							<input type="text" class="form-control" ng-model="entidadeItemPlano.peso" ng-disabled="isDisabled" oninput="this.value = formataMilhar(this.value)" maxlength="11" />
						</div>					
					</div>
					
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelCarga' />:</label> 
							<select  class="form-control"
									ng-model="entidadeItemPlano.carga" 
									ng-options="enum.key as enum.value for enum in cargas"
									ng-disabled="isDisabled" >
							</select>	
						</div>						
						<div class="col-xs-6">
							<label><co:localization key='labelTipo' />:</label> 
							<select  class="form-control"
									ng-model="entidadeItemPlano.tipo" 
									ng-options="enum.key as enum.value for enum in tiposItem"
									ng-disabled="isDisabled" >
									<option value=""></option>
							</select>
						</div>				
					</div>
					
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelCliente' />:</label>
							<angucomplete id="edxClienteItemCad"
								placeholder="<co:localization key='labelBuscarCliente'/>"
								selectedattribute="entidadeItemPlano.clienteId"
								autocomplete="autocompleteCliente"
								clearfn="setClearClienteCad(theClearFunc)"
								setfn="setTextClienteCad(theSetFunc)"
								ng-disabled="isDisabled" />
						</div>						
						<div class="col-xs-6">
							<label><co:localization key='labelOperador' />:</label>
							<angucomplete id="edxOperadorItemCad"
								placeholder="<co:localization key='labelBuscarOperadorModal'/>"
								selectedattribute="entidadeItemPlano.operadorModalId"
								autocomplete="autocompleteOperador"
								clearfn="setClearOperadorCad(theClearFunc)"
								setfn="setTextOperadorCad(theSetFunc)"
								ng-disabled="isDisabled" />
						</div>				
					</div>
					
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelProntidaoDoc' />:</label>
							<input type="text" class="form-control" ng-model="entidadeItemPlano.prontidaoDoc" maxlength="30" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" >
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelProntidaoOper' />:</label>
							<input type="text" class="form-control" ng-model="entidadeItemPlano.prontidaoOper" maxlength="30" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" >
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelOrigemCarga' />:</label>
							<angucomplete id="edxItemOriCarga"
								placeholder="<co:localization key='labelBuscarOrigemCarga'/>"
								selectedattribute="entidadeItemPlano.portoItemIdOri"
								autocomplete="autocompleteCargaPorto"
								clearfn="setClearPortoItemOriCad(theClearFunc)"
								setfn="setTextPortoItemOriCad(theSetFunc)"
								ng-disabled="isDisabled"/>
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelDestinoCarga' />:</label>
							<angucomplete id="edxItemDesCarga"
								placeholder="<co:localization key='labelBuscarDestinoCarga'/>"
								selectedattribute="entidadeItemPlano.portoItemIdDes"
								autocomplete="autocompleteCargaPorto"
								clearfn="setClearPortoItemDesCad(theClearFunc)"
								setfn="setTextPortoItemDesCad(theSetFunc)"
								ng-disabled="isDisabled"/>
						</div>
					</div>
					
					<div class="row" ng-show="[3,7].includes(entidadeItemPlano.tipo)">
						<div class="col-xs-6">
							<label><co:localization key='labelNavio' /> Origem:</label> 
							<angucomplete id="edxItemNavioOri"
								placeholder="<co:localization key='labelBuscarNavio'/>" 
								selectedattribute="entidadeItemPlano.navioIdOri"										
								autocomplete="autocompleteNavio"
								clearfn="setClearNavioOriFuncCad(theClearFunc)"
								setfn="setTextNavioOriFuncCad(theSetFunc)" 
								ng-disabled="isDisabled" />
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelNavio' /> Destino:</label> 
							<angucomplete id="edxItemNavioDes"
								placeholder="<co:localization key='labelBuscarNavio'/>" 
								selectedattribute="entidadeItemPlano.navioIdDes"										
								autocomplete="autocompleteNavio"
								clearfn="setClearNavioDesFuncCad(theClearFunc)"
								setfn="setTextNavioDesFuncCad(theSetFunc)" 
								ng-disabled="isDisabled" />
						</div>
					</div>
					
				</div>

				<div class="modal-footer">
					<button type="button" ng-click="okItemPlano()"
						class="btn btn-primary" ng-disabled="isDisable">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default"
						ng-click="lFormItemPlano.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>

			</div>
		</div>
	</div>
</div>