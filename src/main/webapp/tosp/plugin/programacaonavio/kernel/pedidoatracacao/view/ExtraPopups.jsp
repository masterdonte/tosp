<!-- Janela Modal-->
<div class="modal fade" id="modalEquipamentos" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-ng-click="closeModalEquips()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title">
					<co:localization key='labelEquipamento' />(s)
				</h4>
			</div>

			<div class="modal-body">
				<div class="row">
					<div class="col-xs-4">
						<input id="kdEquipamento1" name="kdEquipamento1" ng-disabled="isDisabled" ng-model="entidadeEquip.kdEquipamento1" type="checkbox">
						<label for="kdEquipamento1"><span>1</span></label>
					</div>
					<div class="col-xs-4">
						<input id="kdEquipamento2" name="kdEquipamento2" ng-disabled="isDisabled" ng-model="entidadeEquip.kdEquipamento2" type="checkbox">
						<label for="kdEquipamento2"><span>2</span></label>
					</div>
					<div class="col-xs-4">
						<input id="kdEquipamento3" name="kdEquipamento3" ng-disabled="isDisabled" ng-model="entidadeEquip.kdEquipamento3" type="checkbox">
						<label for="kdEquipamento3"><span>3</span></label>
					</div>
				</div>
				<div class="row">
					<div class="col-xs-4">
						<input id="kdEquipamento4" name="kdEquipamento4" ng-disabled="isDisabled" ng-model="entidadeEquip.kdEquipamento4" type="checkbox">
						<label for="kdEquipamento4"><span>4</span></label>
					</div>
					<div class="col-xs-4">
						<input id="kdEquipamento5" name="kdEquipamento5" ng-disabled="isDisabled" ng-model="entidadeEquip.kdEquipamento5" type="checkbox">
						<label for="kdEquipamento5"><span>5</span></label>
					</div>
					<div class="col-xs-4">
						<input id="kdEquipamento6" name="kdEquipamento6" ng-disabled="isDisabled" ng-model="entidadeEquip.kdEquipamento6" type="checkbox">
						<label for="kdEquipamento6"><span>6</span></label>
					</div>
				</div>
			</div>
			
			<div class="modal-footer">
				<button type="button" ng-click="closeModalEquips()" class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
			</div>
			
		</div>
	</div>
</div>

<!-- Janela Modal-->
<div class="modal fade" id="modalBercos" tabindex="-2" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-ng-click="closeModalBercos()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title">
					<co:localization key='labelBerco' />(s)
				</h4>
			</div>

			<div class="modal-body">
				<div class="row">
					<div class="col-xs-3">
						<input id="kdB099A" name="kdB099A" ng-disabled="isDisabled" ng-model="entidadeBerco.kdB099A" type="checkbox">
						<label for="kdB099A"><span></span>B099</label>
					</div>
					<div class="col-xs-3">
						<input id="kdB100A" name="kdB100A" ng-disabled="isDisabled" ng-model="entidadeBerco.kdB100A" type="checkbox">
						<label for="kdB100A"><span></span>B100</label>
					</div>
					<div class="col-xs-3">
						<input id="kdB101A" name="kdB101A" ng-disabled="isDisabled" ng-model="entidadeBerco.kdB101A" type="checkbox">
						<label for="kdB101A"><span></span>B101</label>
					</div>
					<div class="col-xs-3">
						<input id="kdB102A" name="kdB102A" ng-disabled="isDisabled" ng-model="entidadeBerco.kdB102A" type="checkbox">
						<label for="kdB102A"><span></span>B102</label>
					</div>
				</div>
				<div class="row">
					<div class="col-xs-3">
						<input id="kdB103A" name="kdB103A" ng-disabled="isDisabled" ng-model="entidadeBerco.kdB103A" type="checkbox">
						<label for="kdB103A"><span></span>B103</label>
					</div>
					<div class="col-xs-3">
						<input id="kdB104A" name="kdB104A" ng-disabled="isDisabled" ng-model="entidadeBerco.kdB104A" type="checkbox">
						<label for="kdB104A"><span></span>B104</label>
					</div>
					<div class="col-xs-3">
						<input id="kdB105A" name="kdB105A" ng-disabled="isDisabled" ng-model="entidadeBerco.kdB105A" type="checkbox">
						<label for="kdB105A"><span></span>B105</label>
					</div>
					<div class="col-xs-3">
						<input id="kdB106A" name="kdB106A" ng-disabled="isDisabled" ng-model="entidadeBerco.kdB106A" type="checkbox">
						<label for="kdB106A"><span></span>B106</label>
					</div>
				</div>
				<div class="row">
					<div class="col-xs-6">
						<input id="kdB108A" name="kdB108A" ng-disabled="isDisabled" ng-model="entidadeBerco.kdB108A" type="checkbox">
						<label for="kdB108A"><span></span>B108</label>
					</div>
					<div class="col-xs-6">
						<input id="kdB106B" name="kdB106B" ng-disabled="isDisabled" ng-model="entidadeBerco.kdB106B" type="checkbox">
						<label for="kdB106B"><span></span>B106B</label>
					</div>
				</div>
			</div>
			
			<div class="modal-footer">
				<button type="button" ng-click="closeModalBercos()" class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
			</div>
			
		</div>
	</div>
</div>

	
<!-- Modal Detalhes-->
<div class="modal fade" id="detalharNavioModal" tabindex="-3" role="dialog">
    <div class="modal-dialog modal-sm">
      <div class="modal-content">
      
        <div class="modal-header apl-title-M">				         
          <h4 class="modal-title"><co:localization key='labelDetalhe' /></h4>
        </div>
        
        <div class="modal-body">
        	<table class="editorDemoTable">
        		<tr>
					<td><co:localization key='labelNavio'/>:</td>
					<td>{{navioSelected.nome}}</td>		
				</tr>
				<tr>
					<td><co:localization key='labelIMO'/>:</td>
					<td>{{navioSelected.identificador}}</td>		
				</tr>
				<tr>
					<td><co:localization key='menuPais'/>:</td>
					<td>{{navioSelected.viewpaisId}}</td>		
				</tr>
				<tr>
					<td><co:localization key='labelComprimento'/>:</td>
					<td>{{navioSelected.vpComprimento}}</td>		
				</tr>
				<tr>
					<td><co:localization key='labelBoca'/>:</td>
					<td>{{navioSelected.vpLargura}}</td>
				</tr>
				<tr>
					<td><co:localization key='labelAnoConstrucao'/>:</td>
					<td>{{navioSelected.vpAnoConstrucao}}</td>
				</tr>					
				<tr>
					<td><co:localization key='labelPorte'/>:</td>
					<td>{{navioSelected.vpPorte}}</td>
				</tr>
				<tr>
					<td><co:localization key='labelArqueacaoBruta'/>:</td>
					<td>{{navioSelected.vpArqueacaoBruta}}</td>
				</tr>					
				<tr>
					<td><co:localization key='labelArqueacaoLiquida'/>:</td>
					<td>{{navioSelected.vpArqueacaoLiquida}}</td>
				</tr>								
				<tr>
					<td><co:localization key='labelTipo'/>:</td>
					<td>{{navioSelected.objetivoAtracacao}}</td>
				</tr>																						
			</table>
        </div>				        
        
        <div class="modal-footer">				
			<button type="button" class="btn btn-default" ng-click="togglePopup('#detalharNavioModal')">
				<co:localization key='buttonFechar' />
			</button>
		 </div>		
        	       
      </div>
    </div>
</div>
<!-- Fim Modal Detalhes -->
