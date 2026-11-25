<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">

	var PreCondicaoJanela = function(data) {

		var errors = [];
		if (!data.fluxoGrupoId)
 			errors.push("<co:localization key='erroBercoNaoDefinido'/>");
		
		if (!data.nome)
 			errors.push("<co:localization key='msgErrNome'/>");
		
		if (data.nome && data.nome.length < 4)
 			errors.push("O campo 'nome' precisa ter pelo menos 4 caracteres");
		
		if (!data.sigla)
 			errors.push("<co:localization key='siglaNaoDefinida'/>");
		
		if (data.sigla && data.sigla.length < 3)
 			errors.push("O campo 'sigla' precisa ter pelo menos 3 caracteres");
		
		if(isNaN(parseInt(data.polegada)))
 			errors.push("O campo 'polegada' precisa ser preenchido");
 				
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
				<h4 class="modal-title" id="exampleModalLabel">Cadastrar Linha</h4>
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
							<label><co:localization key='labelFluxoGrupo' />*:</label>										
							<angucomplete id="edxFluxoGrupo"
								placeholder="<co:localization key='labelBuscarFluxoGrupo'/>"              
								selectedattribute="entidade.fluxoGrupoId"
								autocomplete="autocompleteFluxoGrupo"
								clearfn="setClearFluxoGrupoCad(theClearFunc)"
								setfn="setTextFluxoGrupoCad(theSetFunc)" ng-disabled="isDisabled" />																					
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelNome' />*:</label> 
							<input ng-model="entidade.nome" type="text" class="form-control" ng-disabled="isDisabled"/>
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-6">
							<label>Polegadas*:</label> 
							<input name="pol"  ng-model="entidade.polegada" type="text" ng-pattern="/^\d+$/" class="form-control" maxlength="5" required/>
							<span class="text-danger" ng-show="dialogForm.pol.$error.pattern">
							  Por favor, insira apenas números.
							</span>
							
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelSigla' />*:</label> 
							<input ng-model="entidade.sigla" type="text" class="form-control"/>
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