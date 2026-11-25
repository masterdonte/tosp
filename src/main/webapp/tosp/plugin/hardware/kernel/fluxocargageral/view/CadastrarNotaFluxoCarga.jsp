<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">
	var PreCondicaoJanelaNotaFluxoCarga = true;
</script>
<div class="modal fade" id="manutenirNotaFluxoCarga" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lFormEmpresaObjeto.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='titleProcessarNotaFluxoCargaGeral' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
				
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId'/>:</label>
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidadeNotaFluxoCarga.id" readonly="readonly"/>					
						</div>
						<div class="col-xs-6 col-xs-offset-3">
							<label><co:localization key='labelTransporteMovimento'/>:</label>
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidadeNotaFluxoCarga.viewtransporteMovimentoId" readonly="readonly"/>					
						</div>					
					</div>
										
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelTurno' />:</label>
							<select ng-model="entidadeNotaFluxoCarga.turno" class="form-control" 
								ng-options="enum.key as enum.value for enum in turnos" ng-disabled="isDisabled">
							</select>					
						</div>	
						<div class="col-xs-6">
							<label><co:localization key='labelDispositivo' />:</label>
							<angucomplete 
	                    	 	  id="edxDispositivo"
					              placeholder="<co:localization key='labelBuscarDispositivo'/>"
					              ng-disabled="isDisabled"
					              selectedattribute="entidadeNotaFluxoCarga.dispositivoId"
					              autocomplete="autocompleteDispositivo"
					              clearfn="acCleardispositivoId(theClearFunc)"
					              setfn="acSetdispositivoId(theSetFunc)"/>				
						</div>						
					</div>
					
					<div class="row">
						<div class="col-xs-4">
							<label><co:localization key='labelOperacaoJanela'/>:</label>							
							<select ng-model="operacaoJanelaDto" class="form-control" ng-change="atualizarDadosOperacaoJanela(operacaoJanelaDto)" 
								ng-options="op.view for op in operacaoJanelaList track by op.id">
							</select>					
						</div>	
						<div class="col-xs-4">
							<label><co:localization key='labelTransporte'/>:</label>
							<select ng-model="composicaoTransporteDto" class="form-control" ng-change="atualizarDadosTransporte(composicaoTransporteDto)" 
								ng-options="v.viewtransporteId for v in veiculos track by v.id">
							</select>			
						</div>	
						<div class="col-xs-4">
							<label><co:localization key='titleOcorrencia'/>:</label>
							<input ng-model="entidadeNotaFluxoCarga.ocorrencia" type="text" class="form-control" data-datapura placeholder="<co:localization key='formatDate' />" />		
						</div>						
					</div>
					
					<div class="row">
			             <div class="col-xs-12">
			             	<legend ng-if="'11' == '11'"><co:localization key='TituloNotaFiscal' /></legend>				    	       		
			             </div>			            
		           </div>

					<div id="gridOptionsNotaFiscal" ui-grid="gridOptionsNotaFiscal" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-auto-resize data-ui-grid-resize-columns data-ui-grid-move-columns class="grid grid-central-controle pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					    <button data-ng-disabled="lFiltroNotaFiscal.page() == 0" data-ng-click="filtrarNotasNaoProcessadas(false)" type="button" class="btn btn-primary btn-xs">
					        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
					    </button>
					    <label>{{lFiltroNotaFiscal.page() + 1}}</label>
					    <button data-ng-disabled="gridOptionsNotaFiscal.data.length < 20" data-ng-click="filtrarNotasNaoProcessadas(true)" type="button" class="btn btn-primary btn-xs">
					        <co:localization key="labelProximo"/><span aria-hidden="true">&rarr;</span>
					    </button>
					    <div class="apl-tf-grd pull-right">
					        <co:localization key="labelNroRegistros"/>: <span>{{gridOptionsNotaFiscal.data.length}}</span>
					    </div>
					</footer>
					
					<div style="float:right">
						<label><co:localization key='labelTotal'/> <co:localization key='labelPBMNovo'/>:</label>
						{{totalNotas}}
					</div>
					
				</form>
				
				</div>
								
				<div class="modal-footer">
					<button type="button" ng-click="processarNotas()" class="btn btn-primary"
						ng-disabled="isDisable">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default"
						ng-click="lFormNotaFluxoCarga.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
			
		</div>
	</div>
</div>