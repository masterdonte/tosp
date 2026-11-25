<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

//var habilitarcampos = habilitarmanobra();
</script>
<div class="modal fade" id="efetivarManobraPopup" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="abrirFecharPopup('#efetivarManobraPopup')" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='manutenirMarcacaoManobra' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
				
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId'/>:</label>
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="marcacaoaux.id" readonly="readonly"/>					
						</div>											
						<div class="col-xs-6 col-xs-offset-3">
							<label><co:localization key='labelFluxoGrupo'/>:</label>
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="marcacaoaux.viewfluxoGrupoId" readonly="readonly"/>	
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelPratico' />*:</label>											
								<angucomplete id="edxPratico" 
								  	 placeholder="<co:localization key='labelPratico'/>"               
								  	 selectedattribute="marcacaoaux.praticoId"
								  	 autocomplete="autocompletePratico"
                                     clearfn="setClearPraticoFunc(theClearFunc)"
                                     setfn="setTextPraticoFunc(theSetFunc)" />				
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelEfetivacao' />*:</label>
		                    <input type="text" class="form-control" ng-model="marcacaoaux.efetivacaoManobra" maxlength="30"  data-datetime placeholder="<co:localization key='formatDateTime' />">	
						</div>												
					</div>
					
					<div class="row">
						<div class="col-xs-4">
							<label><co:localization key='labelTipoCabo' />:</label>
		                        <input type="text" class="form-control" ng-model="marcacaoaux.tipoAmarracao" maxlength="30" ng-disabled="isDisabled">					
						</div>
						<div class="col-xs-4">
							<label><co:localization key='labelCaladoIn' />*:</label>
		                    <input class="form-control" ng-model="marcacaoaux.caladoEntrada" maxlength="30"  oninput="this.value = this.value.replace(/[^0-9.]/g, '');"  placeholder="0.00" ng-disabled="isDisabled" />					
						</div>											
						<div class="col-xs-4">
							<label><co:localization key='labelCaladoOut' />*:</label>
		                    <input class="form-control" ng-model="marcacaoaux.caladoSaida" maxlength="30"  oninput="this.value = this.value.replace(/[^0-9.]/g, '');"  placeholder="0.00">	
						</div>						
					</div>
				
					<fieldset class="apl-fldset-flt clearfix" style="width:49%; float:left">			
						<legend><co:localization key='labelAmarracaoProa' /></legend>	
							
						<div class="row">
							<div class="col-xs-6">
								<label><co:localization key='labelCabecoLancante' />*:</label>
								<select ng-model="marcacaoaux.cabecoProaIdLan" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>						
							</div>
							<div class="col-xs-6">
								<label><co:localization key='labelQtdCabecos' />*:</label>	
								<input type="text" class="form-control" ng-model="marcacaoaux.cabecoProaQtdLan" ng-disabled="isDisabled"/>	
							</div>
						</div>
					
						<div class="row">					
							<div class="col-xs-6">
								<label><co:localization key='labelCabecoTraveses' />*:</label>
								<select ng-model="marcacaoaux.cabecoProaIdTra" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>						
							</div>											
							<div class="col-xs-6">
								<label><co:localization key='labelQtdCabecos' />*:</label>	
								<input type="text" class="form-control" ng-model="marcacaoaux.cabecoProaQtdTra" ng-disabled="isDisabled"/>	
							</div>
						</div>
					
						<div class="row">					
							<div class="col-xs-6">
								<label><co:localization key='labelCabecoEspringues' />*:</label>
								<select ng-model="marcacaoaux.cabecoProaIdEsp" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>						
							</div>											
							<div class="col-xs-6">
								<label><co:localization key='labelQtdCabecos' />*:</label>		
								<input type="text" class="form-control" ng-model="marcacaoaux.cabecoProaQtdEsp" ng-disabled="isDisabled"/>	
							</div>
						</div>
					</fieldset>				
						
					<fieldset class="apl-fldset-flt clearfix" style="width:49%; float:right">			
						<legend><co:localization key='labelAmarracaoPopa'/></legend>		
					
						<div class="row">
							<div class="col-xs-6">
								<label><co:localization key='labelCabecoLancante' />*:</label>
								<select ng-model="marcacaoaux.cabecoPopaIdLan" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>					
							</div>											
							<div class="col-xs-6">
								<label><co:localization key='labelQtdCabecos' />*:</label>	
								<input type="text" class="form-control" ng-model="marcacaoaux.cabecoPopaQtdLan" ng-disabled="isDisabled"/>	
							</div>
						</div>
					
						<div class="row">						
							<div class="col-xs-6">
								<label><co:localization key='labelCabecoTraveses' />*:</label>
								<select ng-model="marcacaoaux.cabecoPopaIdTra" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>					
							</div>											
							<div class="col-xs-6">
								<label><co:localization key='labelQtdCabecos' />*:</label>	
								<input type="text" class="form-control" ng-model="marcacaoaux.cabecoPopaQtdTra" ng-disabled="isDisabled"/>	
							</div>
						</div>
					
						<div class="row">
							<div class="col-xs-6">
								<label><co:localization key='labelCabecoEspringues' />*:</label>
								<select ng-model="marcacaoaux.cabecoPopaIdEsp" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>					
							</div>											
							<div class="col-xs-6">
								<label><co:localization key='labelQtdCabecos' />*:</label>	
								<input type="text" class="form-control" ng-model="marcacaoaux.cabecoPopaQtdEsp" ng-disabled="isDisabled"/>	
							</div>					
						</div>
					</fieldset>	
									
					<fieldset class="apl-fldset-flt clearfix" style="width:100%">
						<legend><co:localization key='labelPosicaoProa' /></legend>
						<div class="row">																
							<div class="col-xs-4">
								<label><co:localization key='labelDirecao' />*:</label>
								<select ng-model="marcacaoaux.posicaoDirecaoProa" class="form-control" ng-options="enum.key as enum.value for enum in direcoes" ng-disabled="isDisabled"></select>		                    
							</div>
							<div class="col-xs-4">
								<label><co:localization key='labelDistancia' />*:</label>
								<input class="form-control" ng-model="marcacaoaux.posicaoDistanciaProa" maxlength="10"  oninput="this.value = this.value.replace(/[^0-9.]/g, '');"  placeholder="0.00" ng-disabled="isDisabled" />	
							</div>
							<div class="col-xs-4">
								<label><co:localization key='labelCabeco' />*:</label>
			                    <select ng-model="marcacaoaux.posicaoCabecoIdProa" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>				
							</div>	
						</div>	
					</fieldset>	
					
					<fieldset class="apl-fldset-flt clearfix" style="width:100%">
						<legend><co:localization key='labelPosicaoPopa' /></legend>
						<div class="row">																	
							<div class="col-xs-4">
								<label><co:localization key='labelDirecao' />*:</label>
								<select ng-model="marcacaoaux.posicaoDirecaoPopa" class="form-control" ng-options="enum.key as enum.value for enum in direcoes" ng-disabled="isDisabled"></select>		                    
							</div>
							<div class="col-xs-4">
								<label><co:localization key='labelDistancia' />*:</label>
								<input class="form-control" ng-model="marcacaoaux.posicaoDistanciaPopa" maxlength="10"  oninput="this.value = this.value.replace(/[^0-9.]/g, '');"  placeholder="0.00" ng-disabled="isDisabled" />	
							</div>
							<div class="col-xs-4">
								<label><co:localization key='labelCabeco' />*:</label>
			                    <select ng-model="marcacaoaux.posicaoCabecoIdPopa" class="form-control" ng-options="obj.id as obj.numero for obj in cabecos" ng-disabled="isDisabled"></select>				
							</div>
						</div>
					</fieldset>
					
					<fieldset class="apl-fldset-flt clearfix" style="width:100%" ng-show="isDesatracacao">
						<legend>Justificativa Desatracação</legend>
						<div class="row">
							<div class="col-xs-8">
								<label><co:localization key='labelMotivo' />:</label>
			                    <select ng-model="marcacaoaux.motivoDesatracacao" class="form-control" ng-options="enum.key as enum.value for enum in motivosDesatracacao"></select>					
							</div>
							<div class="col-xs-4">
								<label>&nbsp;</label>
								<div style="margin-top:5px" class="form-group">
								    <label for="inputPassword3" class="col-sm-9 control-label">Improdutividade</label>
								    <div class="col-sm-3">								      
								      <input id="improdutivo" class="form-control" style="margin-top:-3px" type="checkbox" ng-model="marcacaoaux.flagImprodutivo">
								    </div>
								</div>								  
							</div>											
						</div>	
					</fieldset>	
				</form>
			</div>
			<div class="modal-footer">										
				<button type="button" ng-click="efetivarManobra()" class="btn btn-primary" >
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default"
					ng-click="togglePopup('#efetivarManobraPopup')" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>					
			</div>
		</div>
	</div>
</div>