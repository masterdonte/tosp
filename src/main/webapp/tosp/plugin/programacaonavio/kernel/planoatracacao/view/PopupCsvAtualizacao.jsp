<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">
	var PreCondicaoJanelaArquivoNotaFiscal = (data) => true;
</script>

<div class="modal fade" id="popupCsvAtualizacao" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lForm.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel"> <co:localization key='titleImportarArquivoCsv' /> </h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
					<table class="apl-tbl-M">
						<tr class="form-group">
							<td colspan="2">
		                    	<div class="col-md-12">
            				 		<input class="ng-pristine ng-valid ng-empty ng-touched" 
									   id="inputfiles" 
									   style="width: 546.60px; height: 26.95px; padding-right: 1px;" 
									   data-ng-file-select type="file" 
									   accept="text/csv" 
									   data-ng-model="inputfiles"
									   />
		                        </div>
		                    </td>		                    
						</tr>
		                		                      					
					</table>
				</form>
				<div class="modal-footer">
					<button type="button" ng-click="okCsvAtualizacao()" class="btn btn-primary" ng-disabled="isDisable">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
			</div>
		</div>
	</div>
</div>