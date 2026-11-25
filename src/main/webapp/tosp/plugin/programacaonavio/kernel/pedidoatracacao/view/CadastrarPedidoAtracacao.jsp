<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoJanela = function(data) {
		var errors = [];
		
		if(isNaN(parseInt(data.abastecimento))){
			errors.push("Você deve informar se o navio abastecerá ou não.");
		}

		if(isNaN(parseInt(data.atracacaoParcial))){
			errors.push("Você deve informar se a atracação será parcial ou não.");
		}

		if(isNaN(parseInt(data.bordoPreferencial))){
			errors.push("Você deve informar o bordo preferêncial.");
		}

		if(isNaN(parseInt(data.atracacoes))){
			errors.push("Você deve informar a quantidade de atracações que o navio irá realizar.");
		}

		if(verificaInputs(data, "kdB") == 0){
			errors.push("Você deve informar pelo menos um berço para atracação.");
		}
		
		if(isNaN(Number(data.caladoIn))){
			errors.push("Valor inválido para o calado de entrada (<b>" + data.caladoIn + "</b>)");
		}
		
		if(isNaN(Number(data.caladoOut))){
			errors.push("Valor inválido para o calado de saída (<b>" + data.caladoOut + "</b>)");
		}
		
		if(isNaN(parseInt(data.shipType))){
			errors.push("Você deve informar a ShipType.");
		}

		/*if(verificaInputs(data, "kdEquip") == 0){
			errors.push("Você deve informar pelo menos um equipamento para a atracação.");
		}*/
		/*if(isNaN(parseInt(data.tipoEquipamento))){
			errors.push("Você deve informar o tipo de equipamento.");
		}*/

		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}	
		
		return true;
	}

	function verificaInputs(data, tipo) {
		var inputs = document.getElementsByTagName("input");
		var i = 0;
		var cont = 0;
		for (i = 0 ; i < inputs.length ; i++) {
			if(inputs[i].type == "checkbox" && inputs[i].name.startsWith(tipo) ) {
				if(data[inputs[i].name]) cont ++
			}
		}
		return cont;
	}
		
	
</script>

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
					<co:localization key='cadastrarPedidoAtracacao' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<div class="apl-tbl-M">
				
					<div class="row">
						<div class="col-xs-2">
							<label><co:localization key='labelId' />:</label>
							<input type="text" data-ng-model="entidade.id" class="form-control apl-rdlblue-inp" readonly>
						</div>
						<div class="col-xs-2">		                    				                        
							<label><co:localization key='titleNavioMovimento' />:</label> 
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidade.navioMovimentoId" readonly="readonly"/>
						</div>
						<div class="col-xs-3" ng-show="!usuario.interno">								
							<label><co:localization key='labelAgencia' />:</label> 
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.viewagenciaId" readonly="readonly"/>						
						</div>	
						
						<div class="col-xs-3" ng-show="usuario.interno">								
							<label><co:localization key='labelAgencia' />:</label> 					
							<angucomplete 
								id="edxAgenciaCad"
								placeholder="<co:localization key='labelBuscarAgencia'/>"              
								selectedattribute="entidade.agenciaId"							
								autocomplete="autocompleteAgencia"
								clearfn="setClearAgenciaCadFunc(theClearFunc)"
								setfn="setTextAgenciaCadFunc(theSetFunc)"
								ng-disabled="isDisabled" />			
						</div>
						<div class="col-xs-3">
							<label>Agência (Protetora):</label> 					
							<angucomplete 
								id="edxAgenciaCad"
								placeholder="<co:localization key='labelBuscarAgencia'/>"              
								selectedattribute="entidade.agenciaProtId"							
								autocomplete="autocompleteAgencia"
								clearfn="setClearAgenciaProtCadFunc(theClearFunc)"
								setfn="setTextAgenciaProtCadFunc(theSetFunc)"
								ng-disabled="isDisabled" />
						</div>				
						<div class="col-xs-2">								
							<label><co:localization key='labelQtd' /> Atracações:</label> 
							<select class="form-control" ng-model="entidade.atracacoes" 
								ng-options="o.value as o.text for o in listAtracacoes"
								ng-disabled="isDisabled" >
							</select>
						</div>
					</div>
				
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelCategoria' />:</label> 
							<select  class="form-control"
									ng-model="entidade.categoria" 
									ng-options="enum.key as enum.value for enum in categorias"
									ng-disabled="isDisabled">
									<option value=""></option>
							</select>
						</div>
						<div class="col-xs-3">
							<label><co:localization key='labelModalidade' />:</label> 
							<select  class="form-control"
									ng-model="entidade.modalidade" 
									ng-options="enum.key as enum.value for enum in modalidades"
									ng-disabled="isDisabled">
									<option value=""></option>
							</select>
						</div>
						<div class="col-xs-3">								
							<label><co:localization key='labelAbastecimento' />:</label> 
							<select  class="form-control" ng-model="entidade.abastecimento" 
									ng-options="o.value as o.text for o in yesNoOptions"
									ng-disabled="isDisabled">
									<option value=""></option>
							</select>						
						</div>	
						
						<div class="col-xs-3">								
							<label><co:localization key='labelLinhaServico' />:</label> 
							<select  class="form-control"
									ng-model="entidade.linhaServicoId" 
									ng-options="linha.id as linha.nome for linha in linhaServico"
									ng-disabled="isDisabled">
							</select>	
						</div>
					</div>
							
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelAtracacao' /> <co:localization key='kdParcial' />:</label> 
							<select  class="form-control" ng-model="entidade.atracacaoParcial" 
									ng-options="o.value as o.text for o in yesNoOptions"
									ng-disabled="entidade.id != null && entidade.atracacaoParcial != null">
									<option value=""></option>
							</select>
						</div>
								
						<div class="col-xs-3">
							<label><co:localization key='labelBordo' /> (Preferencial):</label> 
							<select  class="form-control"
									ng-model="entidade.bordoPreferencial" 
									ng-options="enum.key as enum.value for enum in bordosPref"
									ng-disabled="isDisabled">
									<option value=""></option>
							</select>
						</div>
						<div class="col-xs-3">								
							<label><co:localization key='labelObjetivoAtracacao' />:</label>
							<select  class="form-control"
								ng-model="entidade.objetivoAtracacao" 
								ng-options="enum.key as enum.value for enum in listarObjetivosAtracacao"										
								ng-disabled="isDisabled">
								<option value="0"></option>
							</select>					
						</div>	
						
						<div class="col-xs-3">								
							<label><co:localization key='labelNivelSeguranca' />(ISPS code):</label> 
							<select  class="form-control"
								ng-model="entidade.nivelSeguranca" 
								ng-options="enum.key as enum.value for enum in niveisSeguranca"
								ng-disabled="isDisabled">
							</select>	
						</div>
					</div>
				
					<div class="row">
						<div class="col-xs-3" style="padding-right:2px;">
							<label><co:localization key='labelNavio' />:</label> 
							<angucomplete 
								id="edxNavioCad"
								placeholder="<co:localization key='labelBuscarNavio'/>" 
								selectedobject = "navioSelected"             
								selectedattribute="entidade.navioId"										
								autocomplete="autocompleteNavio"
								clearfn="setClearNavioFuncCad(theClearFunc)"
								setfn="setTextNavioFuncCad(theSetFunc)" 
								ng-disabled="entidade.id != null" />
						</div>
						<div class="col-xs-1" style="padding-left:2px;">
							<label><span style="color: white"><co:localization key='labelDetalhar'/> </span></label> 									
							<button type="button" data-ng-click="detalharNavio()" class="btn btn-light" title="<co:localization key='buttonDetalhar'/>">
								&nbsp;<i class="fa fa-search"></i>
							</button>
						</div>
						
						<div class="col-xs-3">
							<label>Ship Type:</label> 
							<select  class="form-control"
									ng-model="entidade.shipType" ng-options="enum.key as enum.value for enum in listShipType" ng-disabled="isDisabled">
									<option value=""></option>
							</select>
						</div>
						
						<div class="col-xs-3">								
							<label>ETA:</label>
	                      		<input type="text" class="form-control" ng-model="entidade.eta" maxlength="140" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" />			
						</div>
						
						<div class="col-xs-2">								
							<label><co:localization key='labelBerco' />(s)*:</label>
							<button type="button" data-ng-click="openModalBercos()" class="btn btn-primary">
								<co:localization key='buttonCarga' />
							</button>
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-4">
							<label><co:localization key='labelArmador' />:</label> 
							<angucomplete 
								id="edxArmadorCad"
								placeholder="<co:localization key='labelBuscarArmador'/>"
								selectedattribute="entidade.armadorId"
								autocomplete="autocompleteCarrier"
								clearfn="setClearArmadorFuncCad(theClearFunc)"
								setfn="setTextArmadorFuncCad(theSetFunc)"
								ng-disabled="isDisabled"/>
						</div>
						<div class="col-xs-2">
							<label><co:localization key='labelSiscarga' />:</label> 
							<input type="text" class="form-control apl-rdlyellow-inp" value="{{entidade.viewsiscargaArmador}}" readonly/>
						</div>
						<div class="col-xs-3">
							<label><co:localization key='lblAfretador' />:</label> 
							<angucomplete 
								id="edxAfretador"
								placeholder="<co:localization key='labelBuscarAfretador'/>"              
								selectedattribute="entidade.afretadorId"
								autocomplete="autocompleteAfretador"
								clearfn="setClearAfretadorFunc(theClearFunc)"
								setfn="setTextAfretadorFunc(theSetFunc)"
								ng-disabled="isDisabled" />							
						</div>	
						
						<div class="col-xs-3">
							<label><co:localization key='labelPIClub' />:</label>
								<angucomplete 
									id="edxPIClub"
									placeholder="<co:localization key='labelBuscarPIClub'/>"              
									selectedattribute="entidade.piClubId"
									autocomplete="autocompletePIClub"
									clearfn="setClearPIClubFunc(theClearFunc)"
									setfn="setTextPIClubFunc(theSetFunc)"
									ng-disabled="isDisabled" />							
						</div>
					</div>
				
					<div class="row">
						<div class="col-xs-3">
							<label>Tipo Equipamento:</label>
							<select  class="form-control" ng-model="entidade.tipoEquipamento" 
								ng-options="enum.key as enum.value for enum in tiposEquipamento" ng-disabled="isDisabled">
								<option value=""></option>
							</select>
						</div>
						<div class="col-xs-2">
							<label><co:localization key='labelBordo' />:</label>
							<select class="form-control" ng-model="entidade.bordoEquip" 
								ng-options="enum.key as enum.value for enum in bordosEquip"
								ng-disabled="isDisabled" >
								<option value=""></option>
							</select>							
						</div>
						<div class="col-xs-2">
							<label><co:localization key='labelEquipamento' />*:</label>
							<button type="button" data-ng-click="openModalEquips()" class="btn btn-primary">
								<co:localization key='buttonCarga' />
							</button>
						</div>
						<div class="col-xs-2">
							<label><co:localization key='labelEscalaPA'/>:</label> 
							<input type="text" class="form-control" ng-model="entidade.escala" ng-disabled="isDisabled" />
						</div>
								
						<div class="col-xs-3">									
							<label><co:localization key='labelDUV'/>:</label> 
							<input type="text" class="form-control" ng-model="entidade.duv" ng-disabled="isDisabled"/>								
						</div>
						
					</div>
					
					<div class="row">
						<div class="col-xs-2">
							<label><co:localization key='labelCaladoIn' />:</label> 
							<input type="text" class="form-control" ng-model="entidade.caladoIn" ng-disabled="isDisabled" oninput="this.value = this.value.replace(/[^0-9.]/g, '');"  maxlength="5"/>
						</div>
						<div class="col-xs-2">
							<label><co:localization key='labelCaladoOut' />:</label>
							<input type="text" class="form-control" ng-model="entidade.caladoOut" ng-disabled="isDisabled" oninput="this.value = this.value.replace(/[^0-9.]/g, '');" maxlength="5"/>							
						</div>
						<div class="col-xs-2">
							<label><co:localization key='labelHoras' />(Prep):</label>
							<input type="text" class="form-control" ng-model="entidade.horasPreparativas" ng-disabled="isDisabled" oninput="this.value = this.value.replace(/[^0-9.]/g, '');" maxlength="3"/>
						</div>
						<div class="col-xs-3">
							<label><co:localization key='labelNroImportacao' />:</label> 
							<input type="text" class="form-control" ng-model="entidade.nroImportacao" ng-disabled="isDisabled" maxlength="30"/>
						</div>
						<div class="col-xs-3">									
							<label><co:localization key='labelNroExportacao' />:</label> 
							<input type="text" class="form-control" ng-model="entidade.nroExportacao" ng-disabled="isDisabled" maxlength="30"/>							
						</div>
						
					</div>
					
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelPortoOrigem'/>:</label> 
							<angucomplete 
								id="edxPortoOri"
								placeholder="<co:localization key='labelBuscarPortoOrigem'/>"              
								selectedattribute="entidade.portoIdOri"
								autocomplete="autocompletePorto"
								clearfn="setClearPortoOriCad(theClearFunc)"
								setfn="setTextPortoOriCad(theSetFunc)"
								ng-disabled="isDisabled" />
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelPortoProximo'/>:</label> 
							<angucomplete 
								id="edxPortoPro"
								placeholder="<co:localization key='labelBuscarPortoProximo'/>"              
								selectedattribute="entidade.portoIdPro"
								autocomplete="autocompletePorto"
								clearfn="setClearPortoProCad(theClearFunc)"
								setfn="setTextPortoProCad(theSetFunc)"
								ng-disabled="isDisabled" />
						</div>
						
					</div>
					
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelObservacao' />:</label>												
							<textarea rows="2" ng-model="entidade.observacao" class="form-control" ng-disabled="isDisabled || habilitarmanobra" maxlength="512"></textarea>
						</div>
					</div>
					
					<div class="row" ng-show="entidade.cancelado">
						<div class="col-xs-12">
							<label><co:localization key='labelCancelamento' />:</label>												
							<textarea rows="2" ng-model="entidade.cancelamento" class="form-control" ng-disabled="isDisabled || habilitarmanobra" maxlength="512"></textarea>
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-4">
							<label><co:localization key='labelFluxoGrupo'/>:</label> 
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.viewfluxoGrupoId" readonly="readonly"/>
						</div>						
						<div class="col-xs-4">
							<label><co:localization key='labelETB'/>:</label> 
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.previsaoAtracacao" readonly="readonly"/>
						</div>						
						<div class="col-xs-4">
							<label><co:localization key='labelETS'/>:</label> 
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.previsaoSaida" readonly="readonly"/>
						</div>
					</div>
				
				</div>
			</div> <!-- modal clearfix -->
			
			<div class="modal-footer">
				<button type="button" ng-click="lForm.ok()" class="btn btn-primary"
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
	