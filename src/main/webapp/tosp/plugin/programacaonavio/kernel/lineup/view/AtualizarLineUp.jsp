<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">
	var PreCondicaoJanela = function(data) {
		var errors = [];
		
		

		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}
		
		return true;
	}
</script>

<!-- Janela Modal-->
<div class="modal fade" id="manutenirCadastrar" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header apl-title-M">
        <button type="button" class="close" data-ng-click="lForm.cancelar()" data-dismiss="modal" aria-label="Close"><i class="fa fa-times"></i></button>
        <h4 class="modal-title" id="exampleModalLabel"><co:localization key='titleCadastroLineUp' /></h4>
      </div>
      <div class="modal-body clearfix">
      
        	<table class="apl-tbl-M">
                <tr class="form-group">
                	<td>
                        <div class="col-xs-12">
                            <label><co:localization key='labelPrevisaoAtracacao' />:</label>
                            <input id="previsaoAtracacao" placeholder="<co:localization key='formatDateTime' />" type="text" 
                            data-ng-model="entidade.previsaoAtracacao" class="form-control" ng-disabled="isDisabled" > 
                        </div>
                    </td>
                </tr>
                <tr class="form-group">
                	<td>
                        <div class="col-xs-12">
                            <label><co:localization key='labelPrevisaoSaida' />:</label>
                            <input id="previsaoSaida" placeholder="<co:localization key='formatDateTime' />" type="text" 
                            data-ng-model="entidade.previsaoSaida" class="form-control"  
                            ng-disabled="entidade.situacao != '0' && (entidade.previsaoAtracacao == null || entidade.previsaoAtracacao == '')"> 
                        </div>
                    </td>
                </tr>
                <tr class="form-group">
                	<td>
                    	<div class="col-xs-12">
                            <label><co:localization key='labelFluxoGrupo' />:</label>
										<angucomplete id="edxfluxogrupocad"
							              placeholder="<co:localization key='labelBuscarFluxoGrupo'/>"
							              selectedObject="fluxoGrupoSelecionado"						              
							              selectedattribute="entidade.fluxoGrupoIdMan"
							              autocomplete="autocompleteFluxoGrupo"
							              clearfn="setClearFluxoGrupoCad(theClearFunc)"
							              setfn="setTextFluxoGrupoCad(theSetFunc)" />
					    </div>
                    </td>
                </tr>
                <tr class="form-group">
                	<td>
                        <div class="col-xs-12">
                            <label><co:localization key='labelObservacao' /></label>
							<textarea rows="4" ng-model="entidade.observacao" class="form-control" ng-disabled="isDisabled" maxlength="512"></textarea>
                        </div>
                    </td>
                </tr>
                 <tr class="form-group">
                	<td>
                        <div class="col-xs-12">
                       		 <input id="calculoLineUp" name="guindaste1" ng-model="entidade.calculoLineUp" type="checkbox" checked="checked">
		                        		<label><co:localization key='labelCalculoLineUp' /></label>
                        </div>
                    </td>
                  </tr>
            </table>
            
				<div class="modal-footer">
					<button type="button" data-ng-click="atualizarOK()" class="btn btn-primary">
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default"
						data-ng-click="lForm.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
			</div>
		</div>
	</div>
</div>