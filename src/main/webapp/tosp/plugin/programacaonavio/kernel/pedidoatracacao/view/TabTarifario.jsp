<%@page language="java" contentType="text/html; charset=ISO8859-1"
	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">
	var PreCondicaoJanelaTarifario = function(data) {
		var errors = [];	

 		if (!data.clienteFaturamentoId) {
			errors.push("<co:localization key='erroClienteNaoDefinido' />");
		}

		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}	

		return true;
	}

</script>


<div ng-switch-when="tarifario">
	<div style="padding-top: 12px;">		
		<div class="apl-bt-grd-tbs pull-right">
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"
				data-ng-click="lPainelTarifario.ativar('alterar', prepareAlterarTarifario())"
				title="<co:localization key='buttonAlterar' />" ng-show="usuario.interno || usuario.perfilAgencia">
				<i class="fa fa-pencil-square-o fa-lg"></i>
			</button>
			
			<button type="button" class="btn" data-toggle="tooltip"
				data-placement="bottom" title="<co:localization key='buttonGerarTarifario' />"
				ng-click="lPainelTarifario.ativar('gerarTarifario');" ng-show="usuario.interno || usuario.perfilAgencia">
				<i class="fa fa-cog fa-lg"></i>
			</button>
			
			<button type="button" class="btn" data-toggle="tooltip"
				data-placement="bottom" title="Carregar dados do Pedido"
				data-ng-click="lPainelTarifario.ativar('carregarTarifarioPedido')">
				<i class="fa fa-spinner fa-lg"></i>
			</button>

		</div>
	</div>

	<div id="gridTarifario" data-ui-grid="gridOptionsTarifario"
		data-ui-grid-exporter data-ui-grid-auto-resize data-ui-grid-selection
		data-ui-grid-resize-columns data-ui-grid-move-columns
		class="grid pull-left"></div>
	<footer class="apl-f-gdr pull-left">
		<button data-ng-disabled="lFiltroTarifario.page() == 0"
			data-ng-click="lFiltroTarifario.filtrar(false)" type="button"
			class="btn btn-primary btn-xs">
			<span aria-hidden="true">&larr;</span>
			<co:localization key="labelAnterior" />
		</button>
		<label>{{lFiltroTarifario.page() + 1}}</label>
		<button data-ng-disabled="gridOptionsTarifario.data.length < 20"
			data-ng-click="lFiltroTarifario.filtrar(true)" type="button"
			class="btn btn-primary btn-xs">
			<co:localization key="labelProximo" />
			<span aria-hidden="true">&rarr;</span>
		</button>
		<div class="apl-tf-grd pull-right">
			<co:localization key="labelNroRegistros" />
			: <span>{{gridOptionsTarifario.data.length}}</span>
		</div>
	</footer>
</div>

<div class="modal fade" id="manutenirCadastroTarifario" tabindex="-1"
	data-backdrop="static" data-keyboard="false" role="dialog"
	aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lFormTarifario.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='titleCadastroDocumentoMovimento' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<div class="apl-tbl-M">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' /> :</label> 
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidadeTarifario.id" readonly="readonly" />
						</div>
						<div class="col-xs-8 col-md-offset-1">
							<label><co:localization key='labelTarifaPortuaria' /> :</label> 
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidadeTarifario.viewtarifaPortuariaId" readonly="readonly" />
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelCliente' /> :</label> 																						
							<input type="text" class="form-control  apl-rdlyellow-inp" ng-model="entidadeTarifario.viewclienteTarifaId" readonly="readonly" />
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelClienteFat' />:</label>
							<angucomplete id="edxClienteFaturamento"
								placeholder="<co:localization key='placeHolderClienteFaturamento'/>"
								selectedattribute="entidadeTarifario.clienteFaturamentoId"
								autocomplete="autocompleteClienteFaturamento"
								clearfn="setClearClienteFaturamento(theClearFunc)"
								setfn="setTextClienteFaturamento(theSetFunc)"
								ng-disabled="isDisabled" />
						</div>
					</div>

					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelObservacao' />:</label>												
							<textarea rows="4" ng-model="entidadeTarifario.observacao" class="form-control" ng-disabled="isDisabled" maxlength="400"></textarea>
						</div>
					</div>

				</div>
			</div>

			<div class="modal-footer">
				<button type="button" ng-click="lFormTarifario.ok()"
					class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default"
					ng-click="lFormTarifario.cancelar()" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>
		</div>
	</div>
</div>
