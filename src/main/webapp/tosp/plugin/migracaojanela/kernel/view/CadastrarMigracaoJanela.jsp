<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var PreCondicaoJanela = function(data) {
		
		return true;
	}

</script>
<!-- Janela Modal-->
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
					<co:localization key='labelManutenirMigracaoJanela' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
					<table class="apl-tbl-M">
						<tr class="form-group">
							<td colspan="2" class="apl-rlt-lg">
								<div class="col-xs-2">
									<label><co:localization key='labelId' />:</label> 
									<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidade.id" readonly="readonly"/>
								</div>
							</td>
						</tr>

						<tr class="form-group">
		                    <td>	
		                    <label><co:localization key='labelTransporteMovimento' />*:</label>
											<angucomplete id="edxViagem"
											placeholder="<co:localization key='labelBuscarViagem'/>"
											selectedattribute="entidade.transporteMovimentoId"
											selectedobject = "viagemDto"
											autocomplete="autocompleteViagemCad"
											clearfn="setClearViagemFuncCad(theClearFunc)"
											field-required="true"
											setfn="setTextViagemFuncCad(theSetFunc)" ng-disabled="entidade.id != null" />	                  	                       
		                    </td>
		                   
						</tr>		
		                <tr class="form-group">		                    		                    
		                    <td>								
								<label><co:localization key='labelOperacaoJanelaOrigem' />*:</label>
							 	<select ng-model="entidade.operacaoJanelaOrigem" class="form-control"									
									ng-change="carregarGM(entidade.operacaoJanelaOrigem, 1)" ng-disabled="isDisabled" >
									<option ng-repeat="ojo in operacaoJanelaOrigemList" value="{{ojo}}">{{ojo.newView}}</option>									
								</select>	  								           	                    		                    
		                    </td>	 
		                      <td>		               
	                    		<label><co:localization key='labelOperacaoJanelaGMOrigem' />:</label>	                    		
	                    		<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.viewGrupoMercadoriaOrigemId" readonly="readonly"/>	                    		
		                    </td>	                  
		                 </tr>
		                 
		                  <tr class="form-group">		                    		                    
		                    <td>								
								<label><co:localization key='labelOperacaoJanelaDestino' />*:</label>
								<select ng-model="entidade.operacaoJanelaDestino" class="form-control"									
									ng-change="carregarGM(entidade.operacaoJanelaDestino,0)" ng-disabled="isDisabled" >
									<option ng-repeat="ojd in operacaoJanelaDestinoList" value="{{ojd}}">{{ojd.newView}}</option>									
								</select>										                     	                    		                    
		                    </td>	 
		                      <td>		               
	                    		<label><co:localization key='labelOperacaoJanelaGMDestino' />:</label>	                    		
	                    		<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.viewGrupoMercadoriaDestinoId" readonly="readonly"/>							                      
		                    </td>	                  
		                 </tr>
	
						<tr class="form-group">
							<td colspan="2">
		                    	<div class="col-md-12">
		                    		<label><co:localization key='labelObservacao' />:</label>												
									<textarea rows="4" ng-model="entidade.observacao" class="form-control"  maxlength="512"></textarea>
		                        </div>
		                    </td>		                    
						</tr>
					
					</table>
					
				</form>
				<div class="modal-footer">
					<button type="button" ng-click="lForm.ok()" class="btn btn-primary" ng-disabled="isDisable">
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
</div>