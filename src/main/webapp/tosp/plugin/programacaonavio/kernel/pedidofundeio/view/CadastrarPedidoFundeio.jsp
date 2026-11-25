<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var PreCondicaoJanela = function(data) {
		var errors = [];

 		if (data.navioId === undefined || data.navioId === "") {
 			errors.push("<co:localization key='erroNavioDefinido' />");
 		}
 		
 		if (data.portoIdDes === undefined || data.portoIdDes === "") {
 			errors.push("<co:localization key='erroPortoNaoDefinido' />"); 			
		} 

 		if (data.agenciaId === undefined || data.agenciaId === "") {
 			errors.push("<co:localization key='erroAgenciaNaoDefinida' />"); 			
		} 

 		if (data.areaFundeio === undefined || data.areaFundeio === "") {
 			errors.push("<co:localization key='erroAreaFundeioNaoDefinida' />"); 			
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
					<co:localization key='manutenirPedidoFundeio' />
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
	                    		<label><co:localization key='labelNavio' />*:</label>
								<angucomplete id="edxPedidoAtracacaoCad" 
									placeholder="<co:localization key='labelBuscarNavio'/>"  									            
								  	selectedattribute="entidade.navioId"
                                    autocomplete="autocompleteNavio"
                                    clearfn="setClearNavioFuncCad(theClearFunc)"
                                    setfn="setTextNavioFuncCad(theSetFunc)" 
                                     />	                       
		                    </td>
		                    <td>		               
                                <label><co:localization key='labelPortoDestino'/>:</label> 
								<angucomplete 
									id="edxPortoOri"
									placeholder="<co:localization key='labelBuscarPortoDestino'/>"              
									selectedattribute="entidade.portoIdDes"
									autocomplete="autocompletePorto"
									clearfn="setClearPortoDesFunc(theClearFunc)"
									setfn="setTextPortoDesFunc(theSetFunc)" />											                   			                    	                       
		                    </td>
						</tr>
						<tr class="form-group">
		                    <td ng-show="userinterno==true">		               
	                    		<label><co:localization key='labelAgencia' />*:</label>
								<angucomplete id="edxPedidoAtracacaoCad" 
									placeholder="<co:localization key='labelBuscarAgencia'/>"  									            
								  	selectedattribute="entidade.agenciaId"	
                                    autocomplete="autocompleteAgencia"
                                    clearfn="setClearAgenciaCadFunc(theClearFunc)"
                                    setfn="setTextAgenciaCadFunc(theSetFunc)" 
                                     />	                       
		                    </td>
		                    <td ng-show="userinterno==false">		               
	                    		<label><co:localization key='labelAgencia' />*:</label>
								<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.viewagenciaId" readonly="readonly"/>                   
		                    </td>
		                    <td>
									<label><co:localization key='labelAreaFundeio' />:</label>
									<select  class="form-control"
										ng-model="entidade.areaFundeio" 
										ng-options="enum.key as enum.value for enum in areasPedidoFundeio"										
										ng-disabled="isDisabled">
										<option value=""></option>
									</select>	
		                    </td>         
						</tr>				
		                <tr class="form-group">		                    
		                    <td>
								<label><co:localization key='labelChegada' />:</label>
		                        <input type="text" class="form-control" ng-model="entidade.chegada" maxlength="30" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" >		                		
		                    </td>		                  
		                    <td>
								<label><co:localization key='labelPrevisaoSaida' />:</label>
		                        <input type="text" class="form-control" ng-model="entidade.previsaoSaida" maxlength="30" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" >		                		
		                    </td>		                  
		                 </tr>
						<tr class="form-group">
		                	<td>
		                    	<label><co:localization key='labelLatitude' />:</label>
		                        <input class="form-control" ng-model="entidade.latitude" maxlength="30"  placeholder="">
		                        
		                    </td>
		                    <td>
		                    	<label><co:localization key='labelLongitude' />:</label>
		                        <input class="form-control" ng-model="entidade.longitude" maxlength="30"  placeholder="">
		                        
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