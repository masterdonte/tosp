<%@page language="java" contentType="text/html; charset=ISO8859-1" pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var PreCondicaoComposicaoTransporte = function(data) {
		var errors = [];		
		getError(errors, data.composicaoId, "<co:localization key='msgErrComposicao' />");
		getError(errors, data.transporteId, "<co:localization key='msgErrTransporte' />");
		
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}
		return true;
	}
	
	function getError(errors, val, msgErr) {
		if (!isDefinedVar(val)) errors.push(msgErr);
	}
	
	function isDefinedVar(val) {
		return !(val==undefined || val=="" || val==null);
	}
</script>

<div class="modal fade" id="manutenirComposicaoTransporte" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close" data-ng-click="lFormComposicaoTransporte.cancelar()">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel"><co:localization key='titleCadastroComposicaoTransporte' /></h4>				
			</div>
			<div class="modal-body clearfix">
	            <div class="apl-tbl-M">
	            	<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' />:</label>
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidadeComposicaoTransporte.id" readonly="readonly" />
						</div>						
					</div>
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelComposicao' /> :</label> 
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidadeComposicaoTransporte.viewcomposicaoId" readonly="readonly" />
						</div>						
					</div>
	            	<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelTransporte' />:*</label>
							<angucomplete 
	                    	 	  id="edxVagaoId"
	                    	 	  placeholder="<co:localization key='labelTransporte' />"
					              selectedattribute="entidadeComposicaoTransporte.tremTransporteId"
					              autocomplete="autocompleteVagao"
					              ng-disabled="isDisabled"
					              clearfn="setClearVagaoCad(theClearFunc)"
					              setfn="setTextVagaoCad(theSetFunc)"/>
						</div>
					</div>
				</div>
				<div class="modal-footer">
					<button type="button" data-ng-click="lFormComposicaoTransporte.ok()" class="btn btn-primary"><co:localization key='labelOk' /></button>
					<button type="button" data-ng-click="lFormComposicaoTransporte.cancelar()" class="btn btn-default" data-dismiss="modal"><co:localization key='labelCancelar' /></button>
				</div>
			</div>
		</div>
	</div>
</div>
