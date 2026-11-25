<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript"></script>

<script type="text/javascript">
	var PreCondicaoJanelaAcessoServicoBordo = function(data) {
		var errors = [];
		
		return true;
	}


</script>

<div class="modal fade" id="registrarEntradaModal" role="dialog">
	<div class="modal-dialog modal-md">
		<div class="modal-content">

			
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"				
					ng-click="abrirFecharPopup('#registrarEntradaModal')" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='titleConfirmarEntrada' />
				</h4>	
			</div>

			<div class="modal-body">
				<div class="row">
					<div class="col-xs-12">
                          <label><co:localization key='labelMotorista' />:</label>
                          <angucomplete id="edxoo"
			              placeholder="<co:localization key='labelBuscarMotorista'/>"
			              selectedattribute="entidadeAcessoServicoBordo.motoristaId"
			              autocomplete="autocompleteMotorista"
			              clearfn="setClearMotoristaFunc(theClearFunc)"
			              setfn="setTextMotoristaFunc(theSetFunc)" />	
					</div>					
				</div>
				<div class="row">
					<div class="col-xs-12">
						<label><co:localization key='labelVeiculo' />:</label>
						<angucomplete 
							id="edxNavio"
							placeholder="<co:localization key='labelBuscarTransporte'/>"              
							selectedattribute="entidadeAcessoServicoBordo.veiculoId"
							autocomplete="autocompleteTransporte"
							clearfn="setClearTransporteFunc(theClearFunc)"
							setfn="setTextTransporteFunc(theSetFunc)" />	
					</div>
				</div>			
			</div>

			<div class="modal-footer">
				<button type="button" ng-click="registrarEntrada()" class="btn btn-primary">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default"
					ng-click="lFormAcessoServicoBordo.cancelar()" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>

		</div>
	</div>
</div>