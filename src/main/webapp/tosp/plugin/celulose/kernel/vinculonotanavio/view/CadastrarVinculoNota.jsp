<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

var PreCondicaoJanela = function(data) {
	return true;
}

</script>

<!-- Janela Modal-->
<div class="modal fade" id="manutenirCadastro" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true" data-backdrop="static" data-keyboard="false">
	<div class="modal-dialog">
    	<div class="modal-content">
	    	<div class="modal-header apl-title-M">
	       		<button type="button" class="close" data-ng-click="lForm.cancelar()" data-dismiss="modal" aria-label="Close"><i class="fa fa-times"></i></button>
	       		<h4 class="modal-title" id="exampleModalLabel">Cadastrar Vínculo Nota</h4>
			</div>
   			<div class="modal-body clearfix">
				<div class="row form-group">
						<div class="col-xs-8">
							<label><co:localization key='labelViagem' />*:</label>							
					        <angucomplete 
	                    	 	  id="edxNavioMovimentoCad"
	                    	 	  placeholder="<co:localization key='labelBuscaTransporteMovimento' />"
					              selectedattribute="entidade.navioMovimentoId"
					              selectedobject = "navioMovimentoDTO"
					              autocomplete="autocompleteNavioMovimento"					              
					              clearfn="setClearNavioMovimentoCad(theClearFunc)"
								  setfn="setTextNavioMovimentoCad(theSetFunc)"
								  ng-disabled="isDisabled" />					              
						</div>
					</div>	
				<div class="row form-group">
						<div class="col-xs-8">
							<input class="ng-pristine ng-valid ng-empty ng-touched" 
												   id="inputfiles" 
												   style="width: 546.60px; height: 26.95px; padding-right: 1px;" 
												   data-ng-file-select type="file" 
												   accept=".csv" 
												   data-ng-model="entidade.inputfiles" />
						</div>
				   </div>					
			</div>
	    	<div class="modal-footer">
	    		<button type="button" data-ng-click="okUpload()" class="btn btn-primary"><co:localization key='buttonOk' /></button>
				<button type="button" class="btn btn-default" data-ng-click="lForm.cancelar()" data-dismiss="modal"><co:localization key='buttonCancelar' /></button>
	    	</div>
		</div>
	</div>
</div>