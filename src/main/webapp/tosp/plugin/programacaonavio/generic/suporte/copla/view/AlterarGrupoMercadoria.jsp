<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">
</script>

<div class="modal fade" id="popupAlterarGM" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					Alterar Dados GM
				</h4>
			</div>
			<div class="modal-body clearfix">
				<div class="row">
					<div class="col-xs-3">
						<label><co:localization key='labelId'/>:</label>
						<input type="number" class="form-control apl-rdlblue-inp" ng-model="grupomerc.id" readonly/>					
					</div>
				</div>
				
				<div class="row">
					<div class="col-xs-12">
						<label><co:localization key='labelGrupoMercadoria' />:</label>											
						<angucomplete id="edxGrupoMercadoria"
							placeholder="<co:localization key='labelBuscarGrupoMercadoria'/>"
							selectedattribute="grupomerc.grupoMercadoriaId"
							autocomplete="autocompleteGrupoMercadoria"
							clearfn="setClearGrupoMercadoriaCad(theClearFunc)"
							setfn="setTextGrupoMercadoriaCad(theSetFunc)"/>	
					</div>
				</div>
					
				<div class="row">
					<div class="col-xs-6">	
						<label><co:localization key='labelTipoDeMovimento' />:</label>
						<input class="form-control" ng-model="grupomerc.viewtipoMovimentoId" maxlength="30" ng-disabled="true" />																
					</div>
					<div class="col-xs-6">
						<label><co:localization key='labelChave' />/CE Merc *:</label>
	                    <input class="form-control" ng-model="grupomerc.chaveNew" maxlength="30"/>					
					</div>					
				</div>
				
				<div class="row">
					<div class="col-xs-12">
						<label><co:localization key="labelPorto"/> <co:localization key="labelDe"/> <co:localization key="labelOrigem"/>*:</label>
	            		<angucomplete id="edxPortoOri"
				              placeholder="<co:localization key='labelBuscarPorto'/>"					              
				              selectedattribute="grupomerc.portoIdoriNew"
				              autocomplete="autocompletePorto"
				              clearfn="setClearPortoOrigem(theClearFunc)"
				              setfn="setTextPortoOrigem(theSetFunc)"
				              ng-disabled="isDisabled"/>	
					</div>
				</div>
				
				<div class="row">
					<div class="col-xs-12">
						<label><co:localization key="labelPorto"/> <co:localization key="labelAnterior"/>*:</label>
	             		<angucomplete id="edxPortoAnt"
			              placeholder="<co:localization key='labelBuscarPorto'/>"
			              selectedattribute="grupomerc.portoIdNew"
			              autocomplete="autocompletePorto"
			              clearfn="setClearPortoAnterior(theClearFunc)"
			              setfn="setTextPortoAnterior(theSetFunc)"
			              ng-disabled="isDisabled"/>	
					</div>
				</div>
				
				<div class="row">
					<div class="col-xs-12">
						<label><co:localization key="labelPorto"/> <co:localization key="labelDestino"/> <co:localization key="labelFinal"/>*:</label>
	             		<angucomplete id="edxPortoDfi"
			              placeholder="<co:localization key='labelBuscarPorto'/>"
			              selectedattribute="grupomerc.portoIddfiNew"
			              autocomplete="autocompletePorto"
			              clearfn="setClearPortoProximo(theClearFunc)"
			              setfn="setTextPortoProximo(theSetFunc)"
			              ng-disabled="isDisabled"/>	
					</div>
				</div>
				
				<div class="row">					
					<div class="col-xs-12">
						<label><co:localization key='labelObservacao' />:</label>
						<textarea rows="4" ng-model="grupomerc.observacao" class="form-control text-uppercase" ng-disabled="!grupomerc.id" maxlength="512"></textarea>																			
					</div>																					
				</div>
				
			</div>
			
			<div class="modal-footer">										
				<button type="button" ng-click="alterarGM()" class="btn btn-primary" >
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default" ng-click="togglePopup('#popupAlterarTicket')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>					
			</div>
			
		</div>
	</div>
</div>