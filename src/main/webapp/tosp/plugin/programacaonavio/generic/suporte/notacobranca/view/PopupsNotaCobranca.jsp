<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript"></script>

<div class="modal fade" id="gerarApontamentosPop" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog">
	<div class="modal-dialog modal-md">
		<div class="modal-content">
		
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title">Gerar Apontamentos</h4>
			</div>

			<div class="modal-body">
				<div class="row">
		            <div class="col-xs-10 col-xs-offset-1">
	            		<label><co:localization key='labelOperacao' />:</label> 					
						<angucomplete id="edxOperacaoModal"
							placeholder="<co:localization key='labelBuscarOperacao'/>"              
							selectedattribute="notacobranca.operacaoId"							
							autocomplete="autocompleteOperacaoModal"
							clearfn="setClearOperacaoCad(theClearFunc)"
							setfn="setTextOperacaoCad(theSetFunc)" />	
	            	</div>
            	</div>
				
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<fieldset class="apl-fldset-flt clearfix" style="width: 100% !important">
							<legend>Tabelas Financeiras</legend>
							<div class="row">
								<div class="col-xs-4">
									<input id="tabela01" ng-model="notacobranca.tabela01" type="checkbox" checked="checked">
									<label for="tabela01"><span>Tabela I</span></label>
								</div>
								<div class="col-xs-4">
									<input id="tabela02" ng-model="notacobranca.tabela02" type="checkbox">
									<label for="tabela02"><span>Tabela II</span></label>
								</div>
								<div class="col-xs-4">
									<input id="tabela03" ng-model="notacobranca.tabela03" type="checkbox">
									<label for="tabela03"><span>Tabela III</span></label>
								</div>
							</div>
							
							<div class="row">
								<div class="col-xs-4">
									<input id="tabela7p" ng-model="notacobranca.tabela7p" type="checkbox">
									<label for="tabela7p"><span>Tabela VII - Psg.</span></label>
								</div>
								<div class="col-xs-4">
									<input id="tabela7a" ng-model="notacobranca.tabela7a" type="checkbox">
									<label for="tabela7a"><span>Tabela VII - Amr.</span></label>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<label><co:localization key='labelObservacao' />:</label>
						<textarea rows="4" ng-model="notacobranca.observacao" class="form-control" maxlength="255"></textarea>
					</div>
				</div>
				
			</div>
			
			<div class="modal-footer">
				<button type="button" ng-click="gerarApontamentos()" class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default"
					ng-click="togglePopup('#gerarApontamentosPop')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>

		</div>
	</div>
</div>

<div class="modal fade" id="desfazerIntegracaoPop" role="dialog">
	<div class="modal-dialog modal-md">
		<div class="modal-content">
		
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title">Desfazer Integração</h4>
			</div>

			<div class="modal-body">
				<div class="row">
		            <div class="col-xs-4 col-xs-offset-1">
	            		<label><co:localization key='labelNotaCobrancaId' />:</label>
	            		<input ng-model="notacobranca.id" type="number" class="form-control" />
	            	</div>
            	</div>
				
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<label><co:localization key='labelObservacao' />:</label>
						<textarea rows="4" ng-model="notacobranca.observacao" class="form-control" maxlength="255"></textarea>
					</div>
				</div>
			</div>

			<div class="modal-footer">
				<button type="button" ng-click="desfazerIntegracao()" class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default"
					ng-click="togglePopup('#desfazerIntegracaoPop')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>

		</div>
	</div>
</div>

<div class="modal fade" id="cancelarNotaPop" role="dialog">
	<div class="modal-dialog modal-md">
		<div class="modal-content">
		
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title">Cancelar Nota</h4>
			</div>

			<div class="modal-body">
				<div class="row">
		            <div class="col-xs-4 col-xs-offset-1">
	            		<label><co:localization key='labelNotaCobrancaId' />:</label>
	            		<input ng-model="notacobranca.id" type="number" class="form-control" />
	            	</div>
            	</div>
				
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<label><co:localization key='labelObservacao' />:</label>
						<textarea rows="4" ng-model="notacobranca.observacao" class="form-control" maxlength="255"></textarea>
					</div>
				</div>
			</div>

			<div class="modal-footer">
				<button type="button" ng-click="cancelarNota()" class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default"
					ng-click="togglePopup('#cancelarNotaPop')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>

		</div>
	</div>
</div>

<div class="modal fade" id="integrarNotaPop" role="dialog">
	<div class="modal-dialog modal-md">
		<div class="modal-content">
		
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title">Integrar Nota</h4>
			</div>

			<div class="modal-body">
				<div class="row">
		            <div class="col-xs-4 col-xs-offset-1">
	            		<label><co:localization key='labelNotaCobrancaId' />:</label>
	            		<input ng-model="notacobranca.id" type="number" class="form-control" />
	            	</div>
            	</div>
				
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<label><co:localization key='labelObservacao' />:</label>
						<textarea rows="4" ng-model="notacobranca.observacao" class="form-control" maxlength="255"></textarea>
					</div>
				</div>
			</div>

			<div class="modal-footer">
				<button type="button" ng-click="integrarNota()" class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default"
					ng-click="togglePopup('#integrarNotaPop')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>

		</div>
	</div>
</div>

<div class="modal fade" id="faturarContainerPop" role="dialog">
	<div class="modal-dialog modal-md">
		<div class="modal-content">
		
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title">Faturar Container</h4>
			</div>

			<div class="modal-body">
				<div class="row">
		            <div class="col-xs-4 col-xs-offset-1">
	            		<label><co:localization key='labelFaturamento' />:</label>
	            		<input ng-model="notacobranca.referencia" type="text" class="form-control" data-dateonly placeholder="<co:localization key='formatDate' />" />
	            	</div>
            	</div>
				
				<div class="row">
					<div class="col-xs-10 col-xs-offset-1">
						<label><co:localization key='labelObservacao' />:</label>
						<textarea rows="4" ng-model="notacobranca.observacao" class="form-control" maxlength="255"></textarea>
					</div>
				</div>
			</div>

			<div class="modal-footer">
				<button type="button" ng-click="faturarContainer()" class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default"
					ng-click="togglePopup('#faturarContainerPop')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>

		</div>
	</div>
</div>


