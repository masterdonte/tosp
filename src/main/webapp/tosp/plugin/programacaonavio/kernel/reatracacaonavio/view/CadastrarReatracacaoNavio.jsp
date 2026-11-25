<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">

	var PreCondicaoJanela = function(data) {

		var errors = [];
	
		if (isNaN(data.operacaoId))
			errors.push("Informe a operação do navio a ser reatracado");
		
		if (!data.motivo || data.motivo.trim().length < 10)
			errors.push("O motivo deve ter pelo menos 10 caracteres");
					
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
				<h4 class="modal-title">Cadastrar Reatracação Navio</h4>
			</div>
			
			<div class="modal-body clearfix">
				<div class="apl-tbl-M">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' />:</label>
							<input type="text" data-ng-model="entidade.id" class="form-control apl-rdlblue-inp" readonly>
						</div>					
					</div>
					<div class="row">
			            <div class="col-xs-12">
		            		<label><co:localization key='labelOperacao' />:</label> 					
							<angucomplete id="edxOperacaoModal"
								placeholder="<co:localization key='labelBuscarOperacao'/>"              
								selectedattribute="entidade.operacaoId"							
								autocomplete="autocompleteOperacaoModal"
								clearfn="setClearOperacaoCad(theClearFunc)"
								setfn="setTextOperacaoCad(theSetFunc)"
								ng-disabled="isDisabled" />	
		            	</div>
	            	</div>
	            	
					<div class="row">
	            		<div class="col-xs-12">
                    		<label><co:localization key='labelMotivo' />:</label>												
							<textarea rows="3" ng-model="entidade.motivo" class="form-control" ng-disabled="isDisabled" maxlength="512"></textarea>
		                </div>				
					</div>           		            			                                    
	            	     		            			                                    
				</div>
					
				<div class="modal-footer">
					<button type="button" ng-click="lForm.ok()" ng-disabled="isDisabled"  class="btn btn-primary">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default" ng-click="lForm.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
					
			</div>
        </div>
    </div>
</div>