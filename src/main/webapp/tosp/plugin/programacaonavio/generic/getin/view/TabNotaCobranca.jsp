<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">		
</script>

<!-- CONTEUDO DA TAB-->
<div ng-switch-when="billing">
		
		<div class="modal-body clearfix" style="margin-top:15px; width:60%">
		
			<form role="form">
				
				<fieldset class="row apl-fldset-flt" style="z-index: 1;margin-left:0px">
					<legend>Fechar Operação Modal</legend>
					<div class="row">						
						<div class="col-xs-3">
							<label>Operação ID:</label>
							<input ng-model="notacobranca.operacaoId" type="number" class="form-control" />
						</div>											
						<div class="col-xs-5">,
							<div class="form-inline" style="margin-top: 5px">
								<div class="checkbox">
								    <label> <input type="checkbox" ng-model="notacobranca.tabela01" > Tab1 </label>  &nbsp;
								    <label> <input type="checkbox" ng-model="notacobranca.tabela02" > Tab2 </label>  &nbsp;
								    <label> <input type="checkbox" ng-model="notacobranca.tabela03" > Tab3 </label>  &nbsp;		 						   
								    <label> <input type="checkbox" ng-model="notacobranca.tabela7p" > Tab7p </label> &nbsp;
								    <label> <input type="checkbox" ng-model="notacobranca.tabela7a" > Tab7a </label>								    
								</div>								
							</div>											
						</div>
						
						<div class="col-xs-3">
							<label> &nbsp;</label>
							<button type="button" ng-click="fecharOperacaoBilling()"ng-disabled="isDisable"
										style="text-transform: none" class="form-control btn btn-primary" 
										title="Chamando as classes de Apontamento definidas em TEBillEmapFecharOMTaskActivity" >
										Fechar
							</button>
						</div>		
					</div>								
				</fieldset>
				
				<fieldset class="row apl-fldset-flt" style="z-index: 1;margin-left:0px">
					<legend>Apagar Notas da Operação</legend>
					<div class="row">						
						<div class="col-xs-3">
							<label>Operação ID:</label>
							<input ng-model="notacobranca.operacaoId" type="number" class="form-control" />
						</div>						
						<div class="col-xs-3">
							<label> &nbsp;</label>
							<button type="button" ng-click="apagarNotas()"ng-disabled="isDisable"
										style="text-transform: none" class="form-control btn btn-primary" 
										title="Apagando as notas e os apontamentos da viagem-operacao" >
										Apagar Notas
							</button>
						</div>	
					</div>								
				</fieldset>
				
				<fieldset class="row apl-fldset-flt" style="z-index: 1;margin-left:0px">
					<legend>Desfazer Integração</legend>
					<div class="row">
						<div class="col-xs-3">
							<label>Nota ID:</label>
							<input ng-model="notacobranca.notaCobrancaId" type="number" class="form-control" />
						</div>						
						<div class="col-xs-3">
							<label> &nbsp;</label>
							<button type="button" ng-click="desfazerIntegracao()"ng-disabled="isDisable"
										style="text-transform: none" class="form-control btn btn-primary" 
										title="Colocando a nota em LIBERADA" >
										Desfazer
							</button>
						</div>	
					</div>					
				</fieldset>
				
				<fieldset class="row apl-fldset-flt" style="z-index: 1;margin-left:0px">
					<legend>Apagar apontametos</legend>
					<div class="row">							
						<div class="col-xs-3">
							<label>Apontamento ID:</label>
							<input ng-model="notacobranca.apontamentoId" type="number" class="form-control" />
						</div>						
						<div class="col-xs-3">
							<label> &nbsp;</label>
							<button type="button" ng-click="apagarApontamento()"ng-disabled="isDisable"
										style="text-transform: none" class="form-control btn btn-primary" 
										title="Apagando o apontamento e suas propriedades" >
										Apagar Apontamento
							</button>
						</div>	
					</div>								
				</fieldset>
				
				<fieldset class="row apl-fldset-flt" style="z-index: 1;margin-left:0px">
					<legend>Apagar Nota Única</legend>
					<div class="row">							
						<div class="col-xs-3">
							<label>Nota ID:</label>
							<input ng-model="notacobranca.notaCobrancaId" type="number" class="form-control" />
						</div>						
						<div class="col-xs-3">
							<label> &nbsp;</label>
							<button type="button" ng-click="apagarNotaUnica()"ng-disabled="isDisable"
										style="text-transform: none" class="form-control btn btn-primary" 
										title="Apagando uma única nota" >
										Apagar Nota
							</button>
						</div>	
					</div>								
				</fieldset>
				
				<fieldset class="row apl-fldset-flt" style="z-index: 1;margin-left:0px">
					<legend>Validar NF</legend>				
					<div class="row">							
						<div class="col-xs-3">
							<label>Nota Espelho ID:</label>
							<input ng-model="notacobranca.notaEspelhoId" type="number" class="form-control" />
						</div>								
						<div class="col-xs-3">
							<label>&nbsp;</label>
							<button type="button" ng-click="validarNotaBilling()" ng-disabled="isDisable"
										style="text-transform: none" class="form-control btn btn-primary" 
										title="Chamando as classes de Apontamento definidas em TEBillEmapFecharOMTaskActivity" >
										Validar
							</button>
						</div>						
					</div>	
				</fieldset>
				
				<fieldset class="row apl-fldset-flt" style="z-index: 1;margin-left:0px">
					<legend>Faturamento Container</legend>				
					<div class="row">							
						<div class="col-xs-3">
							<label>Data Faturamento</label>
							<input ng-model="notacobranca.dataFaturamento" type="date" class="form-control" />
						</div>						
						<div class="col-xs-3">
							<label>&nbsp;</label>
							<button type="button" ng-click="testarTabelaV()" ng-disabled="isDisable"
										style="text-transform: none" class="form-control btn btn-primary" 
										title="Tabela V" >
										Tabela V
							</button>
						</div>	
					</div>	
				</fieldset>
				
				<fieldset class="row apl-fldset-flt" style="z-index: 1;margin-left:0px">
					<legend>Cancelar Nota Cobranca</legend>				
					<div class="row">							
						<div class="col-xs-3">
							<label>Nota Cobranca ID:</label>
							<input ng-model="notacobranca.notaCobrancaId" type="number" class="form-control" />
						</div>
						<div class="col-xs-4">
							<label>Motivo Cancelamento:</label>
							<input ng-model="notacobranca.motivo" type="text" class="form-control" />
						</div>								
						<div class="col-xs-3">
							<label>&nbsp;</label>
							<button type="button" ng-click="cancelarNotaCobranca()" class="form-control btn btn-primary" title="Cancelar Nota Cobrança" >
								Cancelar
							</button>
						</div>					
					</div>	
				</fieldset>
				
			</form>
		</div>

	
</div>