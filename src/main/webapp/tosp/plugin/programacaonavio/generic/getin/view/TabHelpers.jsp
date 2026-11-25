<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">		
</script>

<!-- CONTEUDO DA TAB-->

<div ng-switch-when="helpers">
	<div class="modal-body clearfix" style="margin-top:15px; width:50%">
		<form role="form">		
			
			<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
				<legend>Acréscimo/Decréscimo Celulose</legend>				
				<div class="row">							
					<div class="col-xs-3">
						<label>Nº DOC1:</label>
						<input ng-model="mensagem.nroGrupo" type="number" class="form-control" />
					</div>							
					<div class="col-xs-4">
						<label><co:localization key='labelTipo' />:</label>
						<select id="cbTipoOperacao" data-ng-model="mensagem.tipo" class="form-control" data-ng-options="obj.key as obj.value for obj in tipooperacao" >
							<option value=""></option>
						</select>
					</div>
					<div class="col-xs-2">
						<label>Fardos:</label>
						<input ng-model="mensagem.fardos" type="number" class="form-control" />
					</div>					
					<div class="col-xs-3">
						<label> &nbsp;</label>
						<button type="button" ng-click="executarAjusteCelulose()"ng-disabled="isDisable"
									style="text-transform: none" class="form-control btn btn-primary" 
									title="Efetuar o acréscimo/decréscimo" >
									Executar
						</button>
					</div>
					
				</div>		
			</fieldset>
			
			<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
				<legend>Excluir Documental</legend>
				<div class="row">							
					<div class="col-xs-3">
						<label>Documental Id:</label>
						<input ng-model="mensagem.documentalId" type="number" class="form-control" />
					</div>														
					<div class="col-xs-3">
						<label> &nbsp;</label>
						<button type="button" ng-click="excluirDocumental()" style="text-transform: none" class="form-control btn btn-primary">
							Excluir
						</button>
					</div>					
				</div>				
			</fieldset>
			
			<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
				<legend>Testar Queries</legend>
				<div class="row">							
					<div class="col-xs-3">
						<label>Testar Query:</label>
						<input ng-model="mensagem.param" type="text" class="form-control" />
					</div>														
					<div class="col-xs-3">
						<label> &nbsp;</label>
						<button type="button" ng-click="testarQuery()" style="text-transform: none" class="form-control btn btn-primary">
							Testar Query
						</button>
					</div>		
				</div>				
			</fieldset>
			
			<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
				<legend>Jobs</legend>
				<div class="row">							
					<div class="col-xs-4">
						<label>NOME JOB:</label>
						<label><co:localization key='labelEstado' />:</label>
						<select id="cbNomeJob" data-ng-model="mensagem.jobName" class="form-control" >
							<option value="">SELECIONE...</option>
							<option value="JB_CANCELAR_PUXADAS">JB_CANCELAR_PUXADAS</option>
							<option value="JB_BLOQUEIO_VISTORIA">JB_BLOQUEIO_VISTORIA</option>
							<option value="JB_FATURAMENTO_CONTAINER">JB_FATURAMENTO_CONTAINER</option>
							<option value="JB_BLOQ_TURNO_TRABALHADO">JB_BLOQ_TURNO_TRABALHADO</option>
							<option value="JB_CANCELAR_PASSAGEM_NIVEL">JB_CANCELAR_PASSAGEM_NIVEL</option>
							<option value="JB_DESBLOQ_TURNO_TRABALHADO">JB_DESBLOQ_TURNO_TRABALHADO</option>		
						</select>
					</div>							
					<div class="col-xs-2">
						<label> &nbsp;</label>
						<button type="button" ng-click="executarJobEmap()" style="text-transform: none" class="form-control btn btn-primary">
							Executar Job
						</button>
					</div>					
					
				</div>		
			</fieldset>
		
		</form>
	</div>
</div>