<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript"></script>

<div class="modal fade" id="reabrirComposicaoPopup" role="dialog">
	<div class="modal-dialog modal-md">
		<div class="modal-content">
		
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title">Reabrir Composição</h4>
			</div>

			<div class="modal-body">
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<label>Composição <co:localization key='labelId' />:</label>
						<input type="text" ng-model="composicao.composicaoId" class="form-control" oninput="this.value = this.value.replace(/[^0-9]/g, '');" maxlength="10" />
					</div>
				</div>
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<label><co:localization key='labelObservacao' />:</label>
						<textarea rows="4" ng-model="composicao.observacao" class="form-control" maxlength="255"></textarea>
					</div>
				</div>
			</div>

			<div class="modal-footer">
				<button type="button" ng-click="reabrirComposicao()"
					class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default"
					ng-click="togglePopup('#reabrirComposicaoPopup')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>

		</div>
	</div>
</div>