<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">
	var PreCondicaoJanelaComposicaoTransporte = (data) => true;
	/*var PreCondicaoJanelaComposicaoTransporte = function(data) {
		var errors = [];
		console.log(JSON.stringify(data));
		
		var files = $('#inputfiles').prop("files");
		
		if (!files || files.length == 0) {
			errors.push("<co:localization key='msgErroArquivoNaoDefinido' />");
		}
		
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}

		return true;
	}*/
</script>

<!-- Janela Modal-->
<div class="modal fade" id="uploadComposicaoTransporte" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true" data-backdrop="static" data-keyboard="false">
	<div class="modal-dialog">
    	<div class="modal-content">
	    	<div class="modal-header apl-title-M">
	       		<button type="button" class="close" data-ng-click="lFormComposicaoTransporte.cancelar()" data-dismiss="modal" aria-label="Close"><i class="fa fa-times"></i></button>
	       		<h4 class="modal-title" id="exampleModalLabel"><co:localization key='titleImportarArquivoCsv' /></h4>	       		
			</div>
   			<div class="modal-body">

				<table class="apl-tbl-M">
					<tr class="form-group">
						<td colspan="2" class="apl-rlt-lg">
							<div>
								<label><co:localization key='labelComposicao' /> :</label> 
								<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidadeComposicaoTransporte.viewcomposicaoId" readonly="readonly" />
							</div>
						</td>
					</tr>					
					<tr class="form-group">
							<td>
								<div id="upload_inputfiles">
									<div>
										<input id="inputfiles" 
											ng-file-select type="file" 
											ng-model="inputfiles" style="width: 100%;" multiple="false"
											accept="application/csv, application/xls, application/xlsx, application/xlsv, *.*" />
									</div>
									<div class="progressbar" ng-show="inputfilesProgress > 0">
										<progress class="bar" value="{{inputfilesBar}}" max="100"></progress>
										<span class="status">{{inputfilesStatus}}</span>	
									</div>
<!-- 									<div> -->
<!-- 										<input id="filetags" type="text" data-role="tagsinput" /> -->
<!-- 									</div> -->
								</div> 
							</td>
						</tr>
				</table>
			</div>
	    	<div class="modal-footer">
				<%--<button type="button" data-ng-click="lFormComposicaoTransporte.ok()" class="btn btn-primary"><co:localization key='buttonOk' /></button> --%>
	    		<button type="button" data-ng-click="okUploadComposicaoCvs()" class="btn btn-primary"><co:localization key='buttonOk' /></button>
				<button type="button" class="btn btn-default" data-ng-click="lFormComposicaoTransporte.cancelar()" data-dismiss="modal"><co:localization key='buttonCancelar' /></button>
	    	</div>
		</div>
	</div>
</div>