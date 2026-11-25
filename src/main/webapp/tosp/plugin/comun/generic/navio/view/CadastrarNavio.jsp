<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<script type="text/javascript">
	var PreCondicaoJanela = function(data) {
		
		data.modal = "<%=Configuracao.KDModal.kdPortuario%>";
		var list = [];
		if (data.nome == undefined || data.nome == "") {
			list.push("<co:localization key='erroNomeNaoDefinido' />");
		}
		if (data.identificador == undefined || data.identificador == "") {
			list.push("<co:localization key='erroIMONaoDefinido' />");
		}
		if (data.paisId == undefined || data.paisId == "") {
			list.push("<co:localization key='erroPaisNaoDefinido' />");
		}
		if (data.chamada == undefined || data.chamada == "") {
			list.push("<co:localization key='erroChamadaNaoDefinida' />");
		}
		if (list.length > 0) {
			mostrarMensagem(list, "kdError");
			return false;
		}
		return true;
	}
</script>
<div class="modal fade" id="manutenirCadastro" tabindex="-1" role="dialog" data-backdrop="static" data-keyboard="false"
	aria-labelledby="modalLabel" aria-hidden="true">

	<div class="modal-dialog" style="height: 1500px;">
		<div class="modal-content">

			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" data-ng-click="lForm.cancelar()"
					aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="modalLabel">
					<co:localization key='titleCadastroNavio' />
				</h4>
				<p>A.0032.01</p>
			</div>

			<div class="modal-body clearfix">
				<form name="dialogForm">
					<input type="hidden" ng-model="entidade.id" />

					<table class="apl-tbl-M">
		                <tr class="form-group">
		                    <td colspan="2">
		                        <div class="col-xs-2">
		                        	<label for="recipient-name" class="control-label"><co:localization key='labelId' />:</label>
									<input name="id" type="text" ng-model="entidade.id" class="form-control apl-rdlblue-inp"
										ng-disabled="isDisabled" readonly="readonly">
		                        </div>
		                    </td>
		                </tr>
		                <tr class="form-group">
		                	<td colspan="2">
		                		<label for="recipient-name" class="control-label"><co:localization key='labelNome' />*:</label>
								<input name="module" type="text" ng-model="entidade.nome" class="form-control text-uppercase" maxlength="60" 
									ng-disabled="isDisabled">
		                    </td>
		                </tr>
		                <tr>
		                	<td>
		                		<label for="message-text" class="control-label"><co:localization key='labelClasse' />*:</label>
		                		<select ng-model="entidade.classe" ng-disabled="isDisabled" class="form-control" ng-options="enum.key as enum.value for enum in classes">
									<option value=""></option>
								</select>
							</td>
							<td>
								<label for="message-text" class="control-label"><co:localization key='labelClasseCarga' />:</label>
		                		<select ng-model="entidade.classeCarga" ng-disabled="isDisabled" class="form-control" ng-options="enum.key as enum.value for enum in classeCargas">
									<option value=""></option>
								</select></td>
		                	</td>
		                </tr>
		                <tr class="form-group">
		               	   <td>
								<label for="imo" class="control-label"><co:localization key='labelImoId' />*:</label>
								<!-- <input name="entity" type="text" ng-model="entidade.identificador" class="form-control" maxlength="10"
									ng-disabled="isDisabled">  -->
								
								<input name="imo" type="text" ng-model="entidade.identificador"  ng-pattern="/^\d{7}$/" class="form-control"
       								maxlength="7" ng-disabled="isDisabled" required>
									<span class="text-danger" ng-show="dialogForm.imo.$error.pattern">
									  O número IMO deve ter exatos 7 dígitos.
									</span>
		                   </td>
							<td><label><co:localization key='labelPais' />*:</label>
								<angucomplete 
			                    	 	  id="edxPais"
							              placeholder="<co:localization key='labelBuscarPais'/>"
							              selectedobject="ObjPaisDTO"
							              ng-disabled="isDisabled"
							              selectedattribute="entidade.paisId"
							              autocomplete="autocompletePais"
							              clearfn="acClearpaisId(theClearFunc)"
							              setfn="acSetpaisId(theSetFunc)"/>
							</td>
		                </tr>
		                <tr class="form-group">
		               	   <td>
								<label for="message-text" class="control-label"><co:localization key='labelChamada' />*:</label>
								<input name="entity" type="text" ng-model="entidade.chamada" class="form-control" maxlength="10"
									ng-disabled="isDisabled">
		                   </td>
		                   <td>
								<label for="message-text" class="control-label"><co:localization key='labelSpec' />:</label>
								<input name="entity" type="text" ng-model="entidade.spec" class="form-control" maxlength="10"
									ng-disabled="isDisabled">
		                   </td>
		               	</tr>
		               	</table>
		               	<div>
			               	<fieldset class="apl-fldset-flt apl-group-grdv clearfix" style="width:100%">	
				               		<table class="apl-tbl-M">	 
						               	<tr class="form-group">
						               	   <td>
												<label for="message-text" class="control-label"><co:localization key='labelComprimento' />:</label>
												<input name="entity" type="text" ng-model="entidade.vpComprimento" class="form-control" oninput="this.value = this.value.replace(/[^0-9.]/g, '')"; maxlength="10"
													ng-disabled="isDisabled">
						                   </td>
						                   <td>
												<label for="message-text" class="control-label"><co:localization key='labelLargura' />:</label>
												<input name="entity" type="text" ng-model="entidade.vpLargura" class="form-control" oninput="this.value = this.value.replace(/[^0-9.]/g, '')"; maxlength="10"
													ng-disabled="isDisabled">
						                   </td>
						               	</tr>
						               	<tr class="form-group">
						               	   <td>
												<label for="message-text" class="control-label"><co:localization key='labelAnoConstrucao' />:</label>
												<input name="entity" type="text" ng-model="entidade.vpAnoConstrucao"  oninput="this.value = this.value.replace(/[^0-9]/g, '')"; class="form-control" maxlength="10"
													ng-disabled="isDisabled">
						                   </td>
						                   <td>
												<label for="message-text" class="control-label"><co:localization key='labelPorte' />:</label>
												<input name="entity" type="text" ng-model="entidade.vpPorte" class="form-control" oninput="this.value = this.value.replace(/[^0-9.]/g, '')"; maxlength="10"
													ng-disabled="isDisabled">
						                   </td>
						               	</tr>
						               	<tr class="form-group">
						               	   <td>
												<label for="message-text" class="control-label"><co:localization key='labelArqueacaoBruta' />:</label>
												<input name="entity" type="text" ng-model="entidade.vpArqueacaoBruta"  oninput="this.value = this.value.replace(/[^0-9.]/g, '')" class="form-control" maxlength="10"
													ng-disabled="isDisabled">
						                   </td>
						                   <td>
												<label for="message-text" class="control-label"><co:localization key='labelArqueacaoLiquida' />:</label>
												<input name="entity" type="text" ng-model="entidade.vpArqueacaoLiquida" oninput="this.value = this.value.replace(/[^0-9.]/g, '')" class="form-control" maxlength="10"
													ng-disabled="isDisabled">
						                   </td>
						               	</tr>
						            </table>
				             	</fieldset>
			               	</div>
	            </form>
			</div>

			<div class="modal-footer">
				<button type="button" data-ng-click="lForm.ok()"	class="btn btn-primary"
					ng-disabled="dialogForm.name.$invalid || dialogForm.constant.$invalid">
					<co:localization key='buttonOk' />				
				</button>
				<button type="button" class="btn btn-default" data-ng-click="lForm.cancelar()" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>
		</div>
	</div>
</div>
