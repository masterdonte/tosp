<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoJanela = function(data) {
		var errors = [];
		
 		if (data.nome == undefined || data.nome == "") {
			errors.push("<co:localization key='erroNomeNaoDefinido' />");
		}

 		if (data.cnpj == undefined || data.cnpj == "") {
			errors.push("<co:localization key='erroCnpjNaoDefinido' />");
		}else if(!ValidarCNPJ(data.cnpj)){
			errors.push("<co:localization key='erroCNPJInvalido' />");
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
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='cadastrarEmpresa' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
					<table class="apl-tbl-M">
						<tr class="form-group">
							<td colspan="2" class="apl-rlt-lg">
								<div class="col-xs-2">
									<label>Id:</label> 
									<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidade.id" readonly="readonly"/>
								</div>
							</td>
						</tr>
		                <tr class="form-group">
		                	<td>
		                		<div class="col-xs-8">
		                    		<label><co:localization key='labelNome' />*:</label>
		                        	<input type="text" class="form-control" ng-model="entidade.nome" maxlength="140" ng-disabled="isDisabled">
		                        </div>
		                    </td>
		                 </tr>
		                 <tr class="form-group">                 
		                    <td>
		                    	<div class="col-xs-8">	
		                    		<label><co:localization key='labelCnpj' />*:</label>
		                        	<input type="text" class="form-control" ng-model="entidade.cnpj" maxlength="18" ng-disabled="isDisabled" data-cnpj placeholder="<co:localization key='labelCNPJMascara'/>">
		                        </div>
		                    </td>
		                  </tr>
		                  <tr class="form-group">                 
		                    <td>
		                    	<div class="col-xs-8">	
		                    		<label><co:localization key='labelEmail' />*:</label>
		                        	<input type="text" class="form-control" ng-model="entidade.email" maxlength="60" ng-disabled="isDisabled">
		                        </div>
		                    </td>
		                  </tr>	
		                  <tr class="form-group"> 
		                    <td>
			                    <div class="col-xs-5">			             		
			                    	<input id="entidadeTipoPratico" ng-disabled="isDisabled" name="entidadeTipoPratico" type="checkbox" ng-model="entidade.kdPratico">
			                        <label for="entidadeTipoPratico"><span></span><co:localization key="kdPratico" /></label>
			                   	</div>
			                   	
			                   	<div class="col-xs-5">			             		
			                    	<input id="entidadeTipoRebocador" ng-disabled="isDisabled" name="entidadeTipoRebocador" type="checkbox" ng-model="entidade.kdRebocador">
		                        	<label for="entidadeTipoRebocador"><span></span><co:localization key="kdRebocador" /></label>
			                   	</div>

			                   	<div class="col-xs-5">			             		
			                    	<input id="entidadeTipoAmarracao" ng-disabled="isDisabled" name="entidadeTipoAmarracao" type="checkbox" ng-model="entidade.kdAmarracao">
		                        	<label for="entidadeTipoAmarracao"><span></span><co:localization key="kdAmarracao" /></label>
			                   	</div>		                   			                    	
		                    </td>
		                  </tr>	                 		               
					</table>
				</form>
				<div class="modal-footer">
					<button type="button" ng-click="lForm.ok()" class="btn btn-primary">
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