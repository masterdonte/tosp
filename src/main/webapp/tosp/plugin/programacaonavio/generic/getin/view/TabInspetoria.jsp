<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">
			
</script>

<!-- CONTEUDO DA TAB-->
<div ng-switch-when="inspetoria">
	<div class="modal-body clearfix" style="margin-top:15px; width:50%">
		<form role="form">
			<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
					<legend>Reabrir Composição</legend>				
					<div class="row">							
						<div class="col-xs-3">
							<label>Composicao ID:</label>
							<input ng-model="inspetoria.composicaoId" type="number" class="form-control" />
						</div>								
						<div class="col-xs-3">
							<label>&nbsp;</label>
							<button type="button" ng-click="reabrirComposicao()" ng-disabled="isDisable" style="text-transform: none" 
								class="form-control btn btn-primary" title="Reabrir Composicao" > Reabrir
							</button>
						</div>	
					</div>	
			</fieldset>
			
			<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
				<legend>Consultar Motorista Na Área</legend>
				<div class="row">							
					<div class="col-xs-3">
						<label>CPF Motorista:</label>
						<input ng-model="inspetoria.cpfMotorista" type="text" oninput="this.value = this.value.replace(/[^0-9]/g, '');" maxlength="11" class="form-control" />
					</div>														
					<div class="col-xs-3">
						<label> &nbsp;</label>
						<button type="button" ng-click="consultarMotorista()" style="text-transform: none" class="form-control btn btn-primary">
							Consultar
						</button>
					</div>		
				</div>				
			</fieldset>
			
		</form>
	</div>
</div>