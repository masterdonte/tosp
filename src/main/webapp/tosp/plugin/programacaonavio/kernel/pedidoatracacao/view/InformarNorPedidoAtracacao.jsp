<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript"></script>

<div class="modal fade" id="informarNORPedidoPopup" role="dialog">
	<div class="modal-dialog modal-md">
		<div class="modal-content">
			
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title">
					<co:localization key='titleInformarNorPedidoAtracacao' />
				</h4>
			</div>

			<div class="modal-body">
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<label><co:localization key='labelNor' />:</label>
						<input type="text" class="form-control" ng-model="pedidoatracacao.nor" maxlength="140" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" />
					</div>
				</div>
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<label><co:localization key='labelAreaFundeio' />:</label>
						<select  class="form-control"
							ng-model="pedidoatracacao.areaFundeio"
							ng-options="enum.key as enum.value for enum in areasFundeio"										
							ng-disabled="isDisabled"
							required>
							<option value=""></option>
						</select>	
					</div>
				</div>
			</div>

			<div class="modal-footer">
				<button type="button" ng-click="atualizarNOR()"
					class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default"
					ng-click="togglePopup('#informarNORPedidoPopup')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>

		</div>
	</div>
</div>