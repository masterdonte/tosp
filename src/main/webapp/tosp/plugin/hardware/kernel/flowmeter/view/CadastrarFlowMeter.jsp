<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoJanela = function(data) {
		var errors = [];

		if (!data.operacaoJanelaId) {
			errors.push("<co:localization key='operacaoJanelaId.notnull' />");
		}

 		if (!data.fluxoCargaId) {
			errors.push("<co:localization key='erroFluxoIdNaoDefinido' />");
		}

 		if (!data.dispositivoFisicoId) {
			errors.push("<co:localization key='dispositivoFisicoId.notnull' />");
		}
 		
 		if (!data.terminalId) {
			errors.push("<co:localization key='terminalId.notnull' />");
		}

 		if (!data.peso) {
			errors.push("<co:localization key='errorPesoObrigatorio' />");
		}
 		
 		if (data.isGranelLiquido && !data.linhaId) {
			errors.push("O campo 'Linha' obrigatorio para granel liquido");
		}
		
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}	

		return true;
	}
	
	var formatWithSeparator = (x) => {
		var newItem = x.replace(/\./g, '');
		var result =  parseInt(newItem).toLocaleString("pt-BR");
		if(result == 'NaN') result = '';
		return result;		
	}
		
	
</script>

<div class="modal fade" id="manutenirCadastro" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lForm.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='cadastrarFlowMeter' />
				</h4>
			</div>
			
			<div class="modal-body clearfix">
				<div class="apl-tbl-M">
					<div class="row">
			            <div class="col-xs-12">
		            		<label><co:localization key='titleOperacaoModal' />:</label> 					
							<angucomplete id="edxOperacaoModal"
								placeholder="<co:localization key='labelBuscarOperacao'/>" 
								selectedobject = "operacaoSelected"                         
								selectedattribute="entidade.operacaoModalId"							
								autocomplete="autocompleteOperacaoModal"
								clearfn="setClearOperacaoCad(theClearFunc)"
								setfn="setTextOperacaoCad(theSetFunc)"
								ng-disabled="isDisabled" />	
		            	</div>
	            	</div>
	            	
	            	<div class="row">
	            		<div class="col-xs-12">
		            		<label><co:localization key='labelJanela' /> *:</label>													
							<select ng-model="entidade.janela" class="form-control" ng-options="jan.view for jan in janelas track by jan.id" 
								ng-change="carregarDetalhesJanelas()" ng-show="!isDisabled">
							</select>
							<input type="text" ng-show="isDisabled" ng-model="entidade.viewoperacaoJanelaId"  class="form-control apl-rdlyellow-inp"  readonly="readonly" />							
		            	</div>													
					</div>
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelGrupoMercadoria' /> :</label>
							<input type="text" ng-model="entidade.viewgrupoMercadoriaId"  class="form-control apl-rdlyellow-inp"  readonly="readonly" />
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelMercadoria' /> :</label>													
							<input type="text" ng-model="entidade.viewmercadoriaId"  class="form-control apl-rdlyellow-inp"  readonly="readonly" />								
						</div>																
					</div>
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelMovimentacao' /> :</label>													
							<input type="text" ng-model="entidade.viewtipoES"  class="form-control apl-rdlyellow-inp"  readonly="readonly" />								
						</div>
						
						<div class="col-xs-6">
							<label><co:localization key='labelFluxoCarga' />*:</label>
							<select ng-model="entidade.fluxoCargaId" class="form-control" ng-options="fluxo.id as fluxo.view for fluxo in fluxos" ng-disabled="isDisabled"
								ng-change="carregarDispositivos(entidade.fluxoCargaId)">
								<option value=""></option>
							</select>								
						</div>
						
					</div>
					
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelDispositivo' />*:</label>
							<select id="cmbDispositivoFisico" ng-model="entidade.dispositivoFisicoId" class="form-control" 
								ng-options="device.id as device.descricao for device in devices" 														
								ng-disabled="!entidade.fluxoCargaId || isDisabled"/>
							</select>
						</div>

						<div class="col-xs-6">
		            		<label><co:localization key='labelTerminal' />:</label> 					
							<angucomplete id="edxTerminal"
								placeholder="<co:localization key='labelBuscarTerminal'/>"              
								selectedattribute="entidade.terminalId"							
								autocomplete="autocompleteTerminal"
								clearfn="setClearTerminalCad(theClearFunc)"
								setfn="setTextTerminalCad(theSetFunc)"
								ng-disabled="isDisabled" />	
		            	</div>
		            </div>
		            
		            <div class="row">
		            	<div class="col-xs-6">
		            		<label><co:localization key='labelLinha' />:</label> 					
							<angucomplete id="edxLinha"
								placeholder="Buscar Linha"              
								selectedattribute="entidade.linhaId"							
								autocomplete="autocompleteLinha"
								clearfn="setClearLinhaCad(theClearFunc)"
								setfn="setTextLinhaCad(theSetFunc)"
								ng-disabled="!entidade.isGranelLiquido || isDisabled" />	
		            	</div>
						<div class="col-xs-6">
							<label><co:localization key='labelPeso'/> (Kg) :</label> 
						  	<input id="txtPesoCarga" type="text" class="form-control" oninput="this.value = formatWithSeparator(this.value)" ng-model="entidade.peso" ng-disabled="isDisabled" maxlength="10" />
						</div>																
					</div>
					
					<div class="row" ng-show="isDisabled">					
						<div class="col-xs-12">
							<label>Justificativa:</label>
							<textarea rows="3" ng-model="entidade.observacao" class="form-control text-uppercase" maxlength="512"></textarea>																			
						</div>																					
					</div>
									
	        </div>
			
			<div class="modal-footer">
				<button type="button" ng-click="ok()" class="btn btn-primary"
					ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default"
					ng-click="lForm.cancelar()" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>
			
		</div>
	</div>
</div>