<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">

var PreCondicaoItemChecklistVistoria = function(data) {
	var errors = [];
	
	if (data.ordem === undefined || data.ordem == 0)
		errors.push("Ordem não informada devidamente.");
	
	if (!data.descricao)
		errors.push("<co:localization key='descricaocaoNaoDefinida'/>");		
				
	if (errors.length > 0) {
		mostrarMensagem(errors, "kdError");
		return false;
	}
	
	return true;	
}

	
</script>

<div class="modal fade" id="manutenirItemChecklistVistoria" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lForm.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">Cadastrar Item Checklist</h4>
			</div>
			
			<div class="modal-body clearfix">
				<form name="dialogForm">
				<div class="apl-tbl-M">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' />:</label>
							<input type="text" data-ng-model="entidadeItemChecklistVistoria.id" class="form-control apl-rdlblue-inp" readonly>
						</div>					
					</div>
					
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelDescricao' />*:</label> 
							<input ng-model="entidadeItemChecklistVistoria.descricao" type="text" class="form-control" ng-disabled="isDisabled"/>
						</div>						
					</div>
					
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelOrdem' />*:</label> 
							<input ng-model="entidadeItemChecklistVistoria.ordem" type="number" class="form-control" ng-disabled="isDisabled"/>
						</div>
						
						<div class="col-xs-6" style="top: 15px;">
							<input id="ativo" type="checkbox" ng-model="entidadeItemChecklistVistoria.estado" name="ativo" class="ng-valid ng-dirty ng-valid-parse ng-touched" ng-disabled="isDisabled" style="display: inline;" checked="checked">
							<label for="ativo"><co:localization key='labelAtivo' /></label>
						</div>
					</div>
						            	
				</div>
					
				<div class="modal-footer">
					<button type="button" ng-click="lFormItemChecklistVistoria.ok()"  class="btn btn-primary">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default" ng-click="lFormItemChecklistVistoria.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
				</form>		
			</div>
        </div>
    </div>
</div>