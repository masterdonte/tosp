<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">
</script>

<div class="modal fade" id="popupAlterarProduto" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					Alterar Produto
				</h4>
			</div>
			<div class="modal-body clearfix">
					<div class="row">
			            <div class="col-xs-12">
		            		<label><co:localization key='labelOperacao' />:</label> 					
							<angucomplete id="edxOperacaoModal"
								placeholder="<co:localization key='labelBuscarOperacao'/>"              
								selectedattribute="entity.operacaoModalId"							
								autocomplete="autocompleteOperacaoModal"
								clearfn="setClearOperacaoCad(theClearFunc)"
								setfn="setTextOperacaoCad(theSetFunc)"
								ng-disabled="isDisabled" />	
		            	</div>
	            	</div>
	            	
	            	<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelJanela' /> Origem*:</label>													
							<select ng-model="entity.janelaOri" class="form-control" ng-options="janOri.view for janOri in janelas track by janOri.id"></select>									
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelJanela' /> Destino*:</label>													
							<select ng-model="entity.janelaDes" class="form-control" ng-options="janDes.view for janDes in janelas track by janDes.id"></select>									
						</div>																	
					</div>
					
					<div class="row">					
						<div class="col-xs-12">
							<label><co:localization key='labelObservacao' />:</label>
							<textarea rows="2" ng-model="entity.observacao" class="form-control text-uppercase" maxlength="512"></textarea>																			
						</div>																					
					</div>
					
					<div>
						<fieldset class="apl-fldset-flt apl-group-grdv clearfix" style="width: 100% !important; margin-top: 15px">
							<legend>Bilhetes a serem alterados</legend>
							<div class="pull-left">
								<div class="row">
									<div class="col-xs-5">
										<label><co:localization key='labelTicket' />*:</label>
										<input type="number" class="form-control" ng-model="entity.ticket" style="width:150px;" />													
									</div>																	
								</div>
							</div>
							<div class="apl-panel-btns pull-right">
								<button type="button" class="btn" data-toggle="tooltip" data-ng-click="incluirBilheteGrid()"
									title="<co:localization key='buttonIncluir' />" >
									<i class="fa fa-plus-circle fa-lg"></i>
								</button>
								<button type="button" class="btn" data-toggle="tooltip"
									data-placement="bottom" title="<co:localization key='buttonExcluir' />"
									 data-ng-click="excluirBilheteGrid()">
									<i class="fa fa-times fa-lg"></i>
								</button>
							</div>
		
							<div id="gridOptionsBilhete" ui-grid="gridOptionsBilhete" data-ui-grid-resize-columns ui-grid-exporter ui-grid-selection class="grid pull-left"></div>
						</fieldset>
					</div>
					
			</div>
			
			<div class="modal-footer">										
				<button type="button" ng-click="alterarProdutoBilhete()" class="btn btn-primary" >
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default" ng-click="togglePopup('#popupAlterarProduto')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>					
			</div>
			
		</div>
	</div>
</div>