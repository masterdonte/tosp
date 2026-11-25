<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">
	var PreCondicaoJanelaEtiquetaViagemEntrada = true;
</script>
<div class="modal fade" id="manutenirEtiquetaViagemEntrada" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lFormEmpresaObjeto.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='titleEtiquetaViagemEntrada' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
				
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId'/>:</label>
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidadeEtiquetaViagemEntrada.id" readonly="readonly"/>					
						</div>
						<div class="col-xs-4">
							<label><co:localization key='labelTransporteMovimento'/>:</label>
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidadeEtiquetaViagemEntrada.viewtremMovimentoId" readonly="readonly"/>					
						</div>		
						<div class="col-xs-4">
							<label><co:localization key='labelTurno' />:</label>
							<select ng-model="entidadeEtiquetaViagemEntrada.turno" class="form-control" 
								ng-options="enum.key as enum.value for enum in turnos" ng-disabled="isDisabled">
							</select>					
						</div>			
					</div>							
				
					<div class="row">
							<div class="col-xs-3">
								<label><co:localization key='TituloNotaFiscal' />:</label>
								<select ng-model="filterNotaFiscal" class="form-control" ng-options="n.nroGrupo for n in listaNotasFiscais track by n.nroGrupo"></select>						            			    	       	
			                </div>
			                <div class="col-xs-4">
								<label><co:localization key='labelSaldo'/>:</label>
								<input type="text" class="form-control apl-rdlyellow-inp" ng-model="listaNotasFiscais.length" readonly="readonly" title="Qtd de notas a processar"/>					
							</div>							            
		           </div>

				
			     	
			     	<!-- <div id="gridOptionsNotasFiscais" ui-grid="gridOptionsNotasFiscais" 
			     	 data-ui-grid-auto-resize
			     	  class="grid  pull-left"></div>    
			        <footer class="apl-f-gdr pull-left">			             
			              <div class="apl-tf-grd pull-right"><co:localization key="labelNroRegistros"/>: <span>{{gridOptionsNotasFiscais.data.length}}</span></div>
			     	</footer> -->
			
				</form>
				
				</div>
								
				<div class="modal-footer">
					<button type="button" ng-click="processarEtiquetaViagemEntrada()" class="btn btn-primary"
						ng-disabled="isDisable">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default"
						ng-click="lFormEmpresaObjeto.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
			
		</div>
	</div>
</div>