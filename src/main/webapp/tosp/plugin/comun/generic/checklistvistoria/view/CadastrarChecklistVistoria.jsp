<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">

	var PreCondicaoJanela = function(data) {

		var errors = [];
		if (!data.bloqueioMotivoId)
 			errors.push("Bloqueio motivo não informado.");
		
		if (!data.nome)
 			errors.push("<co:localization key='msgErrNome'/>");		
 				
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
				<h4 class="modal-title" id="exampleModalLabel">Cadastrar Checklist</h4>
			</div>
			
			<div class="modal-body clearfix">
				<form name="dialogForm">
				<div class="apl-tbl-M">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' />:</label>
							<input type="text" data-ng-model="entidade.id" class="form-control apl-rdlblue-inp" readonly>
						</div>					
					</div>
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelNome' />*:</label> 
							<input ng-model="entidade.nome" type="text" class="form-control" ng-disabled="isDisabled"/>
						</div>
						
						<div class="col-xs-6">
							<label>Tipo Veículo:</label> 
							<select  class="form-control"
								ng-model="entidade.tipoVeiculo" ng-options="enum.key as enum.value for enum in listTipoVeiculo" ng-disabled="isDisabled">
								<option value=""></option>
							</select>
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelMotivo' />*:</label>										
							<angucomplete id="edxMotivo"
			              		placeholder="<co:localization key='labelBuscarMotivo'/>"
			              		selectedattribute="entidade.bloqueioMotivoId"
			              		autocomplete="autocompleteBloqueioMotivo"
			              		clearfn="setClearBloqueioMotivo(theClearFunc)"
			              		setfn="setTextBloqueioMotivo(theSetFunc)"/>																					
						</div>						
					</div>					
	            	
				</div>
					
				<div class="modal-footer">
					<button type="button" ng-click="lForm.ok()"  class="btn btn-primary">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default" ng-click="lForm.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
				</form>		
			</div>
        </div>
    </div>
</div>