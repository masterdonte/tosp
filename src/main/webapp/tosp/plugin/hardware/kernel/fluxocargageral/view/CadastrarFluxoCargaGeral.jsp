<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
var PreCondicaoJanela = function(data) {
	var errors = [];
	
	getError(errors, data.carrierId, "<co:localization key='erroCarrierNaoDefinido' />");
	getError(errors, data.transporteMovimentoId, "<co:localization key='msgErroTransporteMovimentoNaoDefinido' />");
	getError(errors, data.tipoComposicaoId, "<co:localization key='erroTipoComposicaoNaoDefinido' />");
	getError(errors, data.nroEixos, "<co:localization key='errorNroEixosObrigatorio' />");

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
	return !(val == undefined || val == "" || val == null);
}
	
</script>

<div class="modal fade" id="manutenirCadastro" data-target="#manutenirCadastro" tabindex="-1" data-backdrop="static" data-keyboard="false"
    																		role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close" data-ng-click="lForm.cancelar()">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='titleCadastroComposicao' />
				</h4>
			</div>
			<div class="modal-body clearfix">
	            <div class="apl-tbl-M">
	            	<div class="row">
		            	<div class="col-md-3">
							<label>Id:</label> 
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidade.id" readonly="readonly" />
						</div>
					</div>
	           
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelTransporteMovimento' />:</label>
							<angucomplete 
	                    	 	  id="edxtrasnporteMovimentoId"
	                    	 	  placeholder="<co:localization key='labelBuscaTransporteMovimento' />"
					              selectedattribute="entidade.transporteMovimentoId"
					              autocomplete="autocompleteTransporteMovimento"
					              clearfn="setClearTransporteMovimentoId(theClearFunc)"
					              setfn="setTextTransporteMovimentoId(theSetFunc)"
					              ng-disabled="isDisabled"/>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12">
                			<label><co:localization key='labelTransportadora' />*:</label>
                    		<angucomplete
									id="edxcarrierIdCad"
									placeholder = "<co:localization key='labelBuscarTransportadora' />"
									selectedattribute = "entidade.carrierId"
									autocomplete = "autocompleteCarrier"
									clearfn = "setClearCarrierId(theClearFunc)"
									setfn="setTextCarrierId(theSetFunc)"
									ng-disabled="isDisabled"/>
						</div>
					</div>	            
					<div class="row">
						<div class="col-xs-8">
							<label><co:localization key='labelTipoComposicao' />:</label>
							<select ng-model="entidade.tipoComposicaoId" class="form-control" 
									ng-options="obj.id as obj.nome for obj in tipoComposicaoList" 
									ng-disabled="isDisabled"> 
							<option value=""></option>		
							</select>
						</div>
						<div class="col-xs-4">
							<label><co:localization key='labelEixos' />:</label>
							<input type="text" class="form-control" ng-model="entidade.nroEixos" oninput="this.value = this.value.replace(/[^0-9]/g, '');" ng-disabled="isDisabled" maxlength="2"/>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelInicio' />:</label>
							<input id="modalCad" class="form-control" 
									ng-model="entidade.inicio"
									class="form-control apl-rdlyellow-inp" 
									readonly="readonly">							
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelTermino' />:</label>
							<input id="modalCad" class="form-control" 
									ng-model="entidade.termino"
									class="form-control apl-rdlyellow-inp" 
									readonly="readonly">
						</div>
					</div>
				</div>
				<div class="modal-footer">
					<button type="button" data-ng-click="lForm.ok()" class="btn btn-primary"><co:localization key='labelOk' /></button>
					<button type="button" data-ng-click="lForm.cancelar()" class="btn btn-default" data-dismiss="modal"><co:localization key='labelCancelar' /></button>
				</div>
			</div>
		</div>
	</div>
</div>
