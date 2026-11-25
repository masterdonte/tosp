<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript"></script>

<div class="modal fade" id="pobPopup" role="dialog">
	<div class="modal-dialog modal-md">
		<div class="modal-content">
			
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" ng-click="togglePopup('#pobPopup')" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='titleInformarPraticoABordo' />
				</h4>	
			</div>

			<div class="modal-body">
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<label><co:localization key='labelABordoPOB' />:</label>
						<input type="text" class="form-control" ng-model="dataPOB" maxlength="140" data-datetime placeholder="<co:localization key='formatDateTime' />" />
					</div>
				</div>			
			</div>

			<div class="modal-footer">
				<button type="button" ng-click="informarPOB()" class="btn btn-primary">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default" ng-click="togglePopup('#pobPopup')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>

		</div>
	</div>
</div>