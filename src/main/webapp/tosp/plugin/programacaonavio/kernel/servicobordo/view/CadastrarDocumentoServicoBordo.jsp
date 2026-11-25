<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var PreCondicaoJanelaDocumentoServicoBordo = function(data) {
		var errors = [];
		
		return true;
	}


</script>
<!-- Janela Modal-->
<div class="modal fade" id="manutenirCadastroDocumentoServicoBordo" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lForm.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					Cadastrar Documento Serviço de bordo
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
								<label><co:localization key='labelDescricao' />:</label>
		                        <input type="text" class="form-control" ng-model="entidadeDocumentoServicoBordo.nome" maxlength="30" ng-disabled="isDisabled" >		                				
		                    </td>	 	                  
		                </tr>
		                
            	        <tr class="form-group">
			 				<td>
			 					<center>
			 						<input class="ng-pristine ng-valid ng-empty ng-touched" 
										   id="inputfile" 
										   style="width: 546.60px; height: 26.95px; padding-right: 1px;" 
										   data-ng-file-select type="file"
										   data-ng-model="inputfile"
										   />
			 					</center>
			 				</td>
						</tr>	
		             	                
					</table>
					
				</form>
				<div class="modal-footer">
					<button type="button" ng-click="okUpload()" class="btn btn-primary" ng-disabled="isDisable">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default"
						ng-click="lFormAtividadeServicoBordo.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
			</div>
		</div>
	</div>
</div>