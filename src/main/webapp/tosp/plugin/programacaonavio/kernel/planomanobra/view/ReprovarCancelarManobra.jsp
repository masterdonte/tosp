<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript"></script>

<div class="modal fade" id="reprovarCancelarManobra" role="dialog">
	<div class="modal-dialog modal-md">
		<div class="modal-content">

			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal">&times;</button>
				<h4 class="modal-title">
				 	<span ng-if="acaoManobra == 'cancelar'" > <co:localization key='titleCancelarManobra' /> </span>
				 	<span ng-if="acaoManobra == 'reprovar'">  <co:localization key='titleReprovarManobra' /> </span>  
				</h4>
			</div>

			<div class="modal-body clearfix">
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<label><co:localization key='labelTipo' />:</label>
						<select ng-model="tipoCancelamento" class="form-control" ng-options="tipos.id as tipos.nome for tipos in motivosCancelamento">
						</select>	
					</div>
				</div>
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<label><co:localization key='labelMotivo' />:</label>
						<textarea rows="4" ng-model="motivo" class="form-control" maxlength="255"></textarea>
					</div>
				</div>
			</div>

			<div class="modal-footer">
				<button type="button" ng-click="efetivarCancelarReprovar();" class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default" data-dismiss="modal"
					ng-click="togglePopup('#reprovarCancelarManobra')" >					
					<co:localization key='buttonCancelar' />
				</button>
			</div>

		</div>
	</div>
</div>