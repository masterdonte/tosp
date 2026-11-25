<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var PreCondicaoJanela = function(data) {
		var errors = [];

 		if (data.tremMovimentoId === undefined || data.tremMovimentoId === "") {
 			errors.push("<co:localization key='erroTremMovimentoNaoDefinido' />");
 		}
 		
 		if (data.dispositivoFisicoId === undefined || data.dispositivoFisicoId === "") {
 			errors.push("<co:localization key='erroDispositivoFisicoNaoDefinido' />"); 			
		} 

 		if (data.fluxoId === undefined || data.fluxoId === "") {
 			errors.push("<co:localization key='erroFluxoNaoDefinido' />"); 			
		} 

 		if (data.avaria === undefined || data.avaria === "") {
 			errors.push("<co:localization key='erroAvariaNaoDefinida' />"); 			
		} 

 		if (data.quantidadeAvaria === undefined || data.quantidadeAvaria === "") {
 			errors.push("<co:localization key='erroQuantidadeAvariaNaoDefinida' />"); 			
		} 
 		
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}		
		
		return true;
	}

</script>
<!-- Janela Modal-->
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
					<co:localization key='manutenirEtiquetaViagem' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
					<table class="apl-tbl-M">
						<tr class="form-group">
							<td colspan="2" class="apl-rlt-lg">
								<div class="col-xs-2">
									<label><co:localization key='labelId' />:</label> 
									<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidade.id" readonly="readonly"/>
								</div>
							</td>
						</tr>

						<tr class="form-group">
		                    <td>		               
	                    		<label><co:localization key='labelTrem' />*:</label>
								<angucomplete 
											id="edxTremMovimento"
											placeholder="<co:localization key='labelBuscarTremMovimento'/>"              
											selectedattribute="entidade.tremMovimentoId"											
											autocomplete="autocompleteTremMovimento"
											clearfn="setClearTremMovimentoFuncCad(theClearFunc)"
											setfn="setTextTremMovimentoFuncCad(theSetFunc)" 
											ng-disabled="entidade.id != null"
											/>																					
									</div>                
		                    </td>
		                    <td>		               
                                <label><co:localization key='labelDispositivoFisico'/>:</label> 
								<angucomplete 
											id="edxDispositivoFisico"
											placeholder="<co:localization key='labelBuscarDispositivoFisico'/>"              
											selectedattribute="entidade.dispositivoFisicoId"											
											autocomplete="autocompleteDispositivoFisico"
											clearfn="setClearDispositivoFisicoFuncCad(theClearFunc)"
											setfn="setTextDispositivoFisicoFuncCad(theSetFunc)"
											 />																					
									</div>										                   			                    	                       
		                    </td>
						</tr>
						<tr class="form-group">
		                    <td>		               
	                    		<label><co:localization key='labelFluxo' />*:</label>
	                    		<angucomplete 
											id="edxFluxo"
											placeholder="<co:localization key='labelBuscarFluxo'/>"              
											selectedattribute="entidade.fluxoId"											
											autocomplete="autocompleteFluxo"
											clearfn="setClearFluxoFuncCad(theClearFunc)"
											setfn="setTextFluxoFuncCad(theSetFunc)" 
											ng-disabled="entidade.id != null"
											/>																					
									</div>
		                    </td>
      					
						</tr>
						<tr class="form-group">
							<td>
								<label><co:localization key='labelFluxoCarga' />:*</label>
								<select ng-model="entidade.fluxoCarga" 
									class="form-control" ng-options="enum.key as enum.value for enum in fluxoCarga" ng-disabled="true">
								</select>
							</td>	
							<td>
								<label><co:localization key='labelOperacao' />:*</label>
								<select ng-model="entidade.operacao" 
									class="form-control" ng-options="enum.key as enum.value for enum in operacoes" ng-disabled="true" >									
								</select>
							</td>		
						</tr>	
		                <tr class="form-group">
		                	<td>
		                    	<label><co:localization key='labelAvaria' />:</label>
		                        <input class="form-control" ng-model="entidade.avaria" maxlength="30"  placeholder="" ng-disabled="true">
		                        
		                    </td>
		                    <td>
		                    	<label><co:localization key='labelQuantidadeAvaria' />:</label>
		                        <input class="form-control" ng-model="entidade.quantidadeAvaria" maxlength="30"  placeholder="" ng-disabled="true">
		                    </td>	                    	                    
		                </tr>
					</table>
					
				</form>
				<div class="modal-footer">
					<button type="button" ng-click="lForm.ok()" class="btn btn-primary" ng-disabled="isDisable">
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