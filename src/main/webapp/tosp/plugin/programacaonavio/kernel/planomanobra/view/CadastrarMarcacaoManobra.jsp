<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var PreCondicaoJanela = function(data) {
		var errors = [];
		var manobra = data.tipoManobra;
				
 		if (isNaN(parseInt(data.pedidoAtracacaoId)))
 			errors.push("<co:localization key='erroPedidoAtracacaoNaoDefinido' />");
 		
 		if (isNaN(parseInt(data.bordo)))
 			errors.push("<co:localization key='erroBordoNaoDefinido' />"); 			
 		
 		if (isNaN(parseInt(manobra))) {
			errors.push("<co:localization key='erroTipoManobraNaoDefinido' />");
 		} else{
			if((manobra == "0" || manobra == "2") && isNaN(parseFloat(data.caladoEntrada)))
				errors.push("<co:localization key='errorCaladoEntradaVazio' />");

			if((manobra == "1" || manobra == "2") && isNaN(parseFloat(data.caladoSaida)))
				errors.push("<co:localization key='errorCaladoSaidaVazio' />");
			
			if (manobra == "2" && isNaN(parseInt(data.fluxoGrupoDestinoId)))
				errors.push("<co:localization key='erroFluxoGrupoDestinoNaoDefinido' />");
		}

 		if (!data.previsaoPOB)
			errors.push("Previão prático a bordo é obrigatório");
 		
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}
		return true;
	}

</script>
<!-- Janela Modal-->
<div class="modal fade" id="manutenirCadastro" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lForm.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='manutenirMarcacaoManobra' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<div class="apl-tbl-S">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId'/>:</label>
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidade.id" readonly="readonly"/>					
						</div>
						<div class="col-xs-4 col-xs-offset-5">
							<label><co:localization key='labelPedidoAtracacao' />*:</label>
							<angucomplete id="edxPedidoAtracacaoCad" 
								placeholder="<co:localization key='labelBuscarNavio'/>"  									            
							  	selectedattribute="entidade.pedidoAtracacaoId"
                                autocomplete="autocompletePedidoAtracacaoCad"
                                clearfn="setClearPedidoAtracacaoFuncCad(theClearFunc)"
                                setfn="setTextPedidoAtracacaoFuncCad(theSetFunc)" 
                                ng-disabled="entidade.id != null" />							
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelFluxoGrupo' />*:</label>
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.viewfluxoGrupoId" readonly="readonly"/>
						</div>
						<div class="col-xs-3">
							<label><co:localization key='labelPrevisaoPOB' />*:</label>
		                    <input type="text" class="form-control" ng-model="entidade.previsaoPOB" maxlength="30" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" >				
						</div>
						<div class="col-xs-3">				
							<label><co:localization key='labelBordo' />*:</label>
							<select ng-model="entidade.bordo" class="form-control"
								ng-options="enum.key as enum.value for enum in bordos"
								ng-disabled="isDisabled || isAbordo || (!hasPerm && isEfetivado)">
							</select>					
						</div>
						<div class="col-xs-3">
							<label><co:localization key='labelTipoManobra' />*:</label>
							<select ng-model="entidade.tipoManobra" class="form-control"
								ng-options="enum.key as enum.value for enum in manobras"
								ng-disabled="isDisabled || entidade.estado >= 4">
							</select>					
						</div>
					</div>
					
					<div class="row">						
						<div class="col-xs-4">
							<label><co:localization key='labelFluxoGrupoDestino' />:</label>
							<angucomplete id="edxFluxoGrupoCad" 
							  placeholder="<co:localization key='labelBuscarFluxo'/>"               
							  selectedattribute="entidade.fluxoGrupoDestinoId"
                              autocomplete="autocompleteFluxoGrupo"
                              clearfn="setClearFluxoGrupoDestino(theClearFunc)"
                              setfn="setTextFluxoGrupoDestino(theSetFunc)" 
                              ng-disabled="isDisabled || entidade.tipoManobra != 2 || entidade.estado == 5"/>					
						</div>
						<div class="col-xs-4">
							<label><co:localization key='labelEmpresaAmarracao' />*:</label>
							<select ng-model="entidade.empresaAmarracaoId" class="form-control" ng-options="obj.id as obj.nome for obj in empresasAmarracao" ng-disabled="isDisabled"></select>					
						</div>
						
						<div class="col-xs-2">
							<label><co:localization key='labelCaladoIn' />:</label>
		                    <input class="form-control" ng-model="entidade.caladoEntrada" maxlength="30"  oninput="this.value = this.value.replace(/[^0-9.]/g, '');"  placeholder="0.00" ng-disabled="isDisabled">
						</div>
						
						<div class="col-xs-2">
							<label><co:localization key='labelCaladoOut' />:</label>
		                    <input class="form-control" ng-model="entidade.caladoSaida" maxlength="30"  oninput="this.value = this.value.replace(/[^0-9.]/g, '');"  placeholder="0.00" ng-disabled="isDisabled">
						</div>					
					</div>
					
					<div class="row">				
						
					</div>
					
				<section ng-show="isDisabled || (isEfetivado && hasPerm)">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelPratico' />:</label>											
							<angucomplete id="edxPratico" 
							  	 placeholder="<co:localization key='labelPratico'/>"               
							  	 selectedattribute="entidade.praticoId"
							  	 autocomplete="autocompletePratico"
	                             clearfn="setClearPraticoFunc(theClearFunc)"
	                             setfn="setTextPraticoFunc(theSetFunc)" ng-disabled="isDisabled"/>
						</div>
						
						<div class="col-xs-3">
							<label><co:localization key='labelABordoPOB' />:</label>
		                    <input type="text" class="form-control" ng-model="entidade.abordoPOB" maxlength="30" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" >
						</div>
						
						<div class="col-xs-3">
							<label><co:localization key='labelEfetivacao' />:</label>
		                   	<input type="text" class="form-control" ng-model="entidade.efetivacaoManobra" maxlength="30" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" >
						</div>
						<div class="col-xs-3">
							<label><co:localization key='labelTipoCabo' />:</label>
		                    <input type="text" class="form-control" ng-model="entidade.tipoAmarracao" maxlength="30" ng-disabled="isDisabled">					
						</div>
					</div>
					
					<fieldset class="apl-fldset-flt clearfix" style="width:49%; float:left">			
						<legend><co:localization key='labelAmarracaoProa' /></legend>	
							
						<div class="row">
							<div class="col-xs-4">
								<label><co:localization key='labelCabecoLancante' />:</label>
								<select ng-model="entidade.cabecoProaIdLan" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>						
							</div>
							<div class="col-xs-4">
								<label><co:localization key='labelQtdCabecos' />:</label>	
								<input type="text" class="form-control" ng-model="entidade.cabecoProaQtdLan" ng-disabled="isDisabled"/>	
							</div>
							<div class="col-xs-4">
								<label><co:localization key='labelDirecao' />:</label>
								<select ng-model="entidade.posicaoDirecaoProa" class="form-control" ng-options="enum.key as enum.value for enum in direcoes" ng-disabled="isDisabled"></select>		                    
							</div>
						</div>
						
						<div class="row">					
							<div class="col-xs-4">
								<label><co:localization key='labelCabecoTraveses' />:</label>
								<select ng-model="entidade.cabecoProaIdTra" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>						
							</div>											
							<div class="col-xs-4">
								<label><co:localization key='labelQtdCabecos' />:</label>	
								<input type="text" class="form-control" ng-model="entidade.cabecoProaQtdTra" ng-disabled="isDisabled"/>	
							</div>
							<div class="col-xs-4">
								<label><co:localization key='labelDistancia' />:</label>
								<input class="form-control" ng-model="entidade.posicaoDistanciaProa" maxlength="10"  oninput="this.value = this.value.replace(/[^0-9.]/g, '');"  placeholder="0.00" ng-disabled="isDisabled" />	
							</div>
						</div>
					
						<div class="row">					
							<div class="col-xs-4">
								<label><co:localization key='labelCabecoEspringues' />:</label>
								<select ng-model="entidade.cabecoProaIdEsp" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>						
							</div>											
							<div class="col-xs-4">
								<label><co:localization key='labelQtdCabecos' />:</label>		
								<input type="text" class="form-control" ng-model="entidade.cabecoProaQtdEsp" ng-disabled="isDisabled"/>	
							</div>
							<div class="col-xs-4">
								<label><co:localization key='labelCabeco' />:</label>
			                    <select ng-model="entidade.posicaoCabecoIdProa" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>				
							</div>
						</div>
					</fieldset>
						
					<fieldset class="apl-fldset-flt clearfix" style="width:49%; float:right">			
						<legend><co:localization key='labelAmarracaoPopa'/></legend>		
					
						<div class="row">
							<div class="col-xs-4">
								<label><co:localization key='labelCabecoLancante' />*:</label>
								<select ng-model="entidade.cabecoPopaIdLan" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>					
							</div>											
							<div class="col-xs-4">
								<label><co:localization key='labelQtdCabecos' />*:</label>	
								<input type="text" class="form-control" ng-model="entidade.cabecoPopaQtdLan" ng-disabled="isDisabled"/>	
							</div>
							<div class="col-xs-4">
								<label><co:localization key='labelDirecao' />:</label>
								<select ng-model="entidade.posicaoDirecaoPopa" class="form-control" ng-options="enum.key as enum.value for enum in direcoes" ng-disabled="isDisabled"></select>		                    
							</div>
						</div>
					
						<div class="row">						
							<div class="col-xs-4">
								<label><co:localization key='labelCabecoTraveses' />:</label>
								<select ng-model="entidade.cabecoPopaIdTra" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>					
							</div>											
							<div class="col-xs-4">
								<label><co:localization key='labelQtdCabecos' />:</label>	
								<input type="text" class="form-control" ng-model="entidade.cabecoPopaQtdTra" ng-disabled="isDisabled"/>	
							</div>
							<div class="col-xs-4">
								<label><co:localization key='labelDistancia' />:</label>
								<input class="form-control" ng-model="entidade.posicaoDistanciaPopa" maxlength="10"  oninput="this.value = this.value.replace(/[^0-9.]/g, '');"  placeholder="0.00" ng-disabled="isDisabled" />	
							</div>
						</div>
					
						<div class="row">
							<div class="col-xs-4">
								<label><co:localization key='labelCabecoEspringues' />:</label>
								<select ng-model="entidade.cabecoPopaIdEsp" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>					
							</div>											
							<div class="col-xs-4">
								<label><co:localization key='labelQtdCabecos' />:</label>	
								<input type="text" class="form-control" ng-model="entidade.cabecoPopaQtdEsp" ng-disabled="isDisabled"/>	
							</div>							
							<div class="col-xs-4">
								<label><co:localization key='labelCabeco' /> Popa:</label>
			                    <select ng-model="entidade.posicaoCabecoIdPopa" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>				
							</div>			
						</div>
					</fieldset>
					
					<div class="row" ng-show="isDisabled || (isEfetivado && isDesatracacao && hasPerm)">
						<div class="col-xs-9">
							<label><co:localization key='labelMotivo' /> Desatracação:</label>
		                    <select ng-model="entidade.motivoDesatracacao" class="form-control" 
		                    	ng-options="enum.key as enum.value for enum in motivosDesatracacao" ng-disabled="isDisabled">
		                    </select>					
						</div>
						<div class="col-xs-3">
							<label>&nbsp;</label>
							<div style="margin-top:5px" class="form-group">
							    <label for="inputPassword3" class="col-sm-9 control-label">Improdutividade</label>
							    <div class="col-sm-2">								      
							      <input id="improdutivo" class="form-control" style="margin-top:-3px" type="checkbox" ng-model="entidade.improdutivo" ng-disabled="isDisabled">
							    </div>
							</div>								  
						</div>											
					</div>
					
				</section>
					
					<div class="row" ng-show="isDisabled || (hasPerm && isCancelado)">
						<div class="col-md-6">
                    		<label><co:localization key='labelTipoCancelamento' />:</label>												
							<select ng-model="entidade.tipoCancelamento" class="form-control" ng-options="tipos.id as tipos.nome for tipos in motivosCancelamento" ng-disabled="isDisabled"></select>		 
                        </div>
					    <div class="col-md-6">
                    		<label><co:localization key='labelCancelamento' />:</label>												
							<textarea rows="1" ng-model="entidade.motivo" class="form-control" ng-disabled="isDisabled"></textarea>
                        </div>					
					</div>
					
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelObservacao' />:</label>												
							<textarea rows="2" ng-model="entidade.observacao" class="form-control" ng-disabled="isDisabled" maxlength="512"></textarea>
						</div>
					</div>
					
				</div>
			
				<div class="modal-footer">
					<button type="button" ng-click="lForm.ok()" class="btn btn-primary" ng-disabled="isDisable">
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