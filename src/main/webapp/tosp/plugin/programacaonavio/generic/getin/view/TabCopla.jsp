<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">
			
</script>

<!-- CONTEUDO DA TAB-->
<div ng-switch-when="copla">
<div class="modal-body clearfix" style="margin-top:15px; width:50%">
	<form role="form">
	
		<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
				<legend>Reabrir Liberação Transporte</legend>				
				<div class="row">							
					<div class="col-xs-3">
						<label>Liberação ID:</label>
						<input ng-model="copla.liberacaoId" type="number" class="form-control" />
					</div>								
					<div class="col-xs-3">
						<label>&nbsp;</label>
						<button type="button" ng-click="reabrirLiberacao()" style="text-transform: none" title="Vai aumentar a quantidade em 500 e colocar em reserva"
							class="form-control btn btn-primary" title="Reabrir Composicao" > Reabrir
						</button>
					</div>	
				</div>	
		</fieldset>
	
		<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
				<legend>Entrada Duplicada</legend>				
				<div class="row">							
					<div class="col-xs-3">
						<label><co:localization key='labelPlaca' /></label>
						<input maxlength="10" ng-model="copla.nomeTransporte" type="text" class="form-control" />
					</div>								
					<div class="col-xs-3">
						<label>&nbsp;</label>
						<button type="button" ng-click="corrigirEntradaDuplicadaPan()" style="text-transform: none" class="form-control btn btn-primary">
							<co:localization key='labelAtualizar' />
						</button>
					</div>	
				</div>	
		</fieldset>					
		
		<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
				<legend>Liberar Documental</legend>				
				<div class="row">							
					<div class="col-xs-3">
						<label>Documental ID:</label>
						<input ng-model="copla.documentalId" type="number" class="form-control" />
					</div>
					<div class="col-xs-3">
						<label><co:localization key='labelEstado' />:</label>
						<select id="cbTipoOperacao" data-ng-model="copla.estado" class="form-control" >
							<option value="0">PROPOSTO</option>
							<option value="1">EM ANALISE</option>
							<option value="2">LIBERADO</option>
							<option value="3">VETADO</option>
						</select>
					</div>
					<div class="col-xs-3">
						<label>&nbsp;</label>
						<button type="button" ng-click="liberarDocumental()" 
							style="text-transform: none" title="Atualizar estado" class="form-control btn btn-primary">Atualizar
						</button>
					</div>	
				</div>	
		</fieldset>
		
		<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
				<legend>Eixo Errado</legend>				
				<div class="row">							
					<div class="col-xs-3">
						<label><co:localization key='labelPlaca' /></label>
						<input ng-model="copla.placa" type="text" class="form-control" />
					</div>								
					<div class="col-xs-5">
						<label><co:localization key='labelNroEixo' /></label>
						<input maxlength="3" ng-model="copla.nroEixo" type="number" class="form-control" />
					</div>
					<div class="col-xs-3">
						<label> &nbsp;</label>
						<button type="button" ng-click="atualizarEixo()" style="text-transform: none" class="form-control btn btn-primary">								
							<co:localization key='labelAtualizar' />
						</button>
					</div>	
				</div>	
		</fieldset>		
		
		<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
				<legend>Retenção</legend>				
				<div class="row">							
					<div class="col-xs-3">
						<label><co:localization key='labelIdGranel' /></label>
						<input ng-model="copla.granelId" type="number" class="form-control" />
					</div>								
					<div class="col-xs-5">
						<label><co:localization key='labelQTD' /></label>
						<input maxlength="10" ng-model="copla.qtd" type="number" class="form-control" />
					</div>
					<div class="col-xs-3">
						<label> &nbsp;</label>
						<button type="button" ng-click="atualizarRetencao()" style="text-transform: none" class="form-control btn btn-primary">
							<co:localization key='labelAtualizar' />
						</button>
					</div>	
				</div>	
		</fieldset>		
		
		<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
				<legend>Alterar Tipo Movimento</legend>				
				<div class="row">							
					<div class="col-xs-3">
						<label>Granel ID:</label>
						<input ng-model="copla.granelId" type="number" class="form-control" />
					</div>								
					<div class="col-xs-5">
						<label><co:localization key='labelTipoMovimento' />:</label>
						<select id="cbTipoMovimento" data-ng-model="copla.tipoMovimentoId" class="form-control" data-ng-options="obj.id as obj.nome for obj in tipoMovimentos" >
							<option value=""></option>
						</select>
					</div>
					<div class="col-xs-3">
						<label> &nbsp;</label>
						<button type="button" ng-click="changeTipoMovimento()"ng-disabled="isDisable"
									style="text-transform: none" class="form-control btn btn-primary" 
									title="Colocar o tipo de movimento para transbordo" >
									Alterar
						</button>
					</div>	
				</div>	
		</fieldset>
		
		<fieldset class="apl-fldset-flt" style="z-index: 1;margin-left:0px">
				<legend>Alterar Cliente</legend>				
				<div class="row">							
					<div class="col-xs-3">
						<label>Documental Id:</label>
						<input maxlength="10" ng-model="copla.documentalId" type="text" class="form-control" />
					</div>
					<div class="col-xs-3">
						<label><co:localization key='labelTipo' /> Cliente:</label>
						<select id="cbTipoOperacao" data-ng-model="copla.tipocliente" class="form-control" data-ng-options="obj.key as obj.value for obj in tiposcliente" >
							<option value=""></option>
						</select>
					</div>
					<div class="col-xs-3">
						<label><co:localization key='labelCliente' /> Id:</label>
						<input maxlength="10" ng-model="copla.clienteId" type="text" class="form-control" />
					</div>												
					<div class="col-xs-3">
						<label>&nbsp;</label>
						<button type="button" ng-click="atualizarClienteDocumental()" style="text-transform: none" class="form-control btn btn-primary">
							<co:localization key='labelAtualizar' />
						</button>
					</div>	
				</div>	
		</fieldset>	
		
	</form>
</div>
</div>