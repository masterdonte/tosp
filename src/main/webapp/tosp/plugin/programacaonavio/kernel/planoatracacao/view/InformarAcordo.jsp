<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript"></script>

<div class="modal fade" id="acordoPopup" role="dialog" tabindex="-1" data-backdrop="static" data-keyboard="false">
	<div class="modal-dialog modal-md">
		<div class="modal-content">

			
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel"><co:localization key='kdAcordo' /></h4>	
			</div>

			<div class="modal-body">
				<div class="row">
					<div class="col-xs-6">
						<label><co:localization key='labelAcordo'/>:</label>
						<select ng-model="plano.acordo" class="form-control input-sm" ng-options="enum.key as enum.value for enum in optsSimNao"></select>
						<!-- <pre>{{plano.acordo | json}}</pre>  -->
					</div>
					<div class="col-xs-6">
						<label><co:localization key='labelDesatracouCarga'/>?</label>
						<select ng-model="plano.desatracouCarga" class="form-control input-sm" ng-options="enum.key as enum.value for enum in optsSimNao"></select>
					</div>
				</div>

				<div class="row">
					<div class="col-xs-6">
						<label><co:localization key='labelMareAdicional'/>?</label>
						<select ng-model="plano.mareAdicional" class="form-control input-sm" ng-options="enum.key as enum.value for enum in optsSimNao"></select>
					</div>
					<div class="col-xs-6" ng-show="plano.mareAdicional == 1">
						<label><co:localization key='labelMareDesatracacao'/>:</label>
						<input type="text" class="form-control input-sm" ng-model="plano.mareDesatracacao" maxlength="30" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" >
					</div>
				</div>
			</div>

			<div class="modal-footer">
				<button type="button" ng-click="okAcordo()" class="btn btn-primary">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>

		</div>
	</div>
</div>