<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<div class="modal fade" id="ticketFluxo" role="dialog">
	<div class="modal-dialog modal-md">
		<div class="modal-content">

			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" ng-click="togglePopup('#ticketFluxo')"> &times;</button>
				<h4 class="modal-title">
					<co:localization key='titleImprimirBilhete' />
				</h4>
			</div>

			<div class="modal-body">
				<div class="row">
					<div class="col-xs-2">
						<label><co:localization key='labelCodigo' />:</label>						
					</div>
					<div class="col-xs-4">
						<input type="text" class="form-control" ng-model="ticketFluxo.id" ng-disabled="true" />	
					</div>
					<div class="col-xs-1">
						<label><co:localization key='labelLogin' />:</label>						
					</div>
					<div class="col-xs-4">
						<input type="text" class="form-control" ng-model="ticketFluxo.operador" ng-disabled="true" />	
					</div>
				</div>
				<div class="row">
					<div class="col-xs-2">
						<label><co:localization key='labelTara' />:</label>						
					</div>
					<div class="col-xs-4">
						<input type="text" class="form-control" ng-model="ticketFluxo.pesoTara" ng-disabled="true" />	
					</div>
					<div class="col-xs-1">
						<label><co:localization key='labelData' />:</label>						
					</div>
					<div class="col-xs-4">
						<input type="text" class="form-control" ng-model="ticketFluxo.dataTara" ng-disabled="true" />	
					</div>
				</div>											
				<div class="row">	
					<div class="col-xs-2">
						<label><co:localization key='labelPeso' />(Bruto):</label>						
					</div>
					<div class="col-xs-4">
						<input type="text" class="form-control" ng-model="ticketFluxo.pesoBruto" ng-disabled="true" />	
					</div>
					<div class="col-xs-1">
						<label><co:localization key='labelData' />:</label>						
					</div>
					<div class="col-xs-4">
						<input type="text" class="form-control" ng-model="ticketFluxo.dataPeso" ng-disabled="true" />	
					</div>
				</div>
				<div class="row">	
					<div class="col-xs-2">
						<label><co:localization key='labelEixos' /> :</label>						
					</div>
					<div class="col-xs-4">
						<input type="text" class="form-control" ng-model="ticketFluxo.nroEixos" ng-disabled="true" />	
					</div>
					<div class="col-xs-1">
						<label><co:localization key='labelFluxo' />:</label>						
					</div>
					<div class="col-xs-4">
						<input type="text" class="form-control" ng-model="ticketFluxo.fluxo" ng-disabled="true" />	
					</div>
				</div>
				<div class="row">
					<div class="col-xs-2">
						<label><co:localization key='labelPlaca' />:</label>						
					</div>
					<div class="col-xs-9">
						<input type="text" class="form-control" ng-model="ticketFluxo.placa" ng-disabled="true" />	
					</div>
				</div>
				<div class="row">
					<div class="col-xs-2">
						<label><co:localization key='labelNavio' />:</label>						
					</div>
					<div class="col-xs-9">
						<input type="text" class="form-control" ng-model="ticketFluxo.navio" ng-disabled="true" />	
					</div>
				</div>
				<div class="row">
					<div class="col-xs-2">
						<label><co:localization key='labelDocumento' />:</label>						
					</div>
					<div class="col-xs-9">
						<input type="text" class="form-control" ng-model="ticketFluxo.documento" ng-disabled="true" />	
					</div>
				</div>
				<div class="row">
					<div class="col-xs-2">
						<label><co:localization key='labelCliente' />:</label>						
					</div>
					<div class="col-xs-9">
						<input type="text" class="form-control" ng-model="ticketFluxo.cliente" ng-disabled="true" />	
					</div>
				</div>
				<div class="row">
					<div class="col-xs-2">
						<label><co:localization key='labelMarca' />:</label>						
					</div>
					<div class="col-xs-9">
						<input type="text" class="form-control" ng-model="ticketFluxo.produto" ng-disabled="true" />	
					</div>
				</div>				
			</div>

			<div class="modal-footer">
				<button ng-click="imprimirTicket('ticketFluxo')" type="button" class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default" ng-click="togglePopup('#ticketFluxo')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>

		</div>
	</div>
</div>