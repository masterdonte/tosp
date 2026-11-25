<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">

	var PreCondicaoJanela = function(data) {

		var errors = [];
		if (!data.tremMovimentoId)
 			errors.push("<co:localization key='ErroLocomotivaNaoDefinida'/>");
 		
		if(!data.previsao)
			errors.push("<co:localization key='erroPrevisaoNaoDefinido'/>");
		else if(data.previsao.length < 16)
			errors.push("Previsão tem que conter data e hora");
	
		if (isNaN(data.tipo))
			errors.push("<co:localization key='erroTipoNaoDefinido'/>");
		
		if (!data.duracao)
			errors.push("<co:localization key='erroDuracaoNaoDefinido'/>");
		
		if (isNaN(data.qtdVagoes))
			errors.push("Campo 'Qtd. Vagão(ões)' não foi definido.");
		
		if (!data.numeroLocomotiva)
			errors.push("Campo 'Número Locomotiva' não foi definido.");
		
		if (isNaN(parseInt(data.interdicoes)))
			errors.push("<co:localization key='erroQtdeIndefinido'/>");
		
		if (isNaN(data.situacaoVagao))
			errors.push("<co:localization key='situacao.notnull'/>");
		
		if (isNaN(data.situacaoVagao))
			errors.push("<co:localization key='qtdVagoes.notnull'/>");
		
		var peso = parseInt(data.peso);
		if (isNaN(peso))
			errors.push("<co:localization key='errorPesoObrigatorio'/>");
		else if(peso == 0 && data.situacaoVagao == '1')
			errors.push("Peso deve ser maior que zero");
					
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}
		/*
		var infos = [];
		infos.push("Mensagem inicial")
		if (infos.length > 0) {
			mostrarMensagem(infos, "kdInformation");
		}*/
		
		return true;
	}

	var formatWithoutDecimalSeparator = (x) => {
		if (x === undefined || x === null) {
       		return '';
   		}
   	
   		var str = x.toString();
		var newItem = str.replace(/\./g, '');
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
				<h4 class="modal-title" id="exampleModalLabel"><co:localization key='titleCadastrarPN' /></h4>
			</div>
			
			<div class="modal-body clearfix">
				<div class="apl-tbl-M">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' />:</label>
							<input type="text" data-ng-model="entidade.id" class="form-control apl-rdlblue-inp" readonly>
						</div>					
					</div>
					<div class="row">
			            <div class="col-xs-12">
		            		<label><co:localization key='labelTrem' />:</label> 					
							<angucomplete id="edxTremMovimento"
								placeholder="<co:localization key='labelBuscarTremMovimento'/>"              
								selectedattribute="entidade.tremMovimentoId"							
								autocomplete="autocompleteTremMovimento"
								clearfn="setClearTremMovimentoFuncCad(theClearFunc)"
								setfn="setTextTremMovimentoFuncCad(theSetFunc)"
								ng-disabled="isDisabled" />	
		            	</div>
		            	
	            	</div>
	            	
	            	<div class="row">
	            		<div class="col-xs-4">
		            		<label><co:localization key='labelPrevisao' />:</label> 
							<input type="text" class="form-control" ng-model="entidade.previsao" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" />
		            	</div>
						<div class="col-xs-4">
							<label><co:localization key='labelTipo' />:</label>
							 <select ng-model="entidade.tipo" class="form-control" ng-disabled="isDisabled"
							 	ng-options="enum.key as enum.value for enum in tiposESM">				
							 </select>
						</div>						
						<div class="col-xs-4">
							<label><co:localization key='labelDuracao' /> total(min):</label>
						    <input type="text" class="form-control" ng-model="entidade.duracao"  ng-disabled="isDisabled" oninput="this.value = this.value.replace(/[^0-9]/g, '');" maxlength="7" />
						</div>
											
					</div>
					
					<div class="row">
	            		<div class="col-xs-4">
							<label><co:localization key='labelQtdInterdicoes' />: </label>
							<input type="text" class="form-control" ng-model="entidade.interdicoes" maxlength="9" ng-disabled="isDisabled" oninput="this.value = this.value.replace(/[^0-9.]/g, '');"/>
						</div>	
						
						<div class="col-xs-4">
							<label><co:localization key='labelSituacao' /></label> 
							<select ng-disabled="isDisabled"  ng-model="entidade.situacaoVagao" class="form-control"
								ng-options="enum.key as enum.value for enum in situacoesVagao" ng-change="updatePeso()">
							</select>
						</div>						
						<div class="col-xs-4">
							<label>Peso Liq. Carga(ton)</label>
						    <input type="text" class="form-control" ng-model="entidade.peso" oninput="this.value = formatWithoutDecimalSeparator(this.value)" maxlength="10" 
									 ng-disabled="isDisabled || !entidade.situacaoVagao"/>
						</div>
											
					</div>
					<div class="row">
						<div class="col-xs-6">
	            			<label><co:localization key='labelQtdVagao' />:</label> 					
						    <input type="text" class="form-control" ng-model="entidade.qtdVagoes"  ng-disabled="isDisabled" oninput="this.value = this.value.replace(/[^0-9]/g, '');" maxlength="7" />
						</div>	
						
						<div class="col-xs-6">
		            		<label>Nº <co:localization key='kdLocomotiva' />:</label>
							<input type="text" class="form-control" ng-model="entidade.numeroLocomotiva" ng-disabled="isDisabled" maxlength="20" />
		            	</div>
					</div>
					<div class="row">
	            		<div class="col-xs-12">
                    		<label><co:localization key='labelObservacao' />:</label>												
							<textarea rows="4" ng-model="entidade.observacao" class="form-control" ng-disabled="isDisabled" maxlength="500"></textarea>
		                </div>				
					</div>           		            			                                    
	            	     		            			                                    
				</div>
					
				<div class="modal-footer">
					<button type="button" ng-click="okICadastroPassagem()" ng-disabled="isDisabled"  class="btn btn-primary">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default" ng-click="lForm.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
					
			</div>
        </div>
    </div>
</div>