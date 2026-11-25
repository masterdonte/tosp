<%@page language="java" contentType="text/html; charset=ISO8859-1"
	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoJanela = function(data) {
		var errors = [];
	
		return true;
	}

	

</script>
<div class="modal fade" id="processarPlanoMovimentacao" tabindex="-1"
	data-backdrop="static" data-keyboard="false" role="dialog"
	aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lForm.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='processarPlanoMovimentacao' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
					<div class="apl-tbl-M">
						
						<div  class="row">
								<div class="col-xs-12">
									<label><co:localization key='labelPedidoAtracacao' />:</label>

									<angucomplete id="edxPedidoAtracacaoProcessar"
										placeholder="<co:localization key='labelBuscarNavio'/>"
										selectedattribute="processamentoplano.pedidoAtracacaoIdProcessamento"
										autocomplete="autocompletePedidoAtracacao"
										clearfn="setClearPedidoAtracacaoFuncProc(theClearFunc)"
										setfn="setTextPedidoAtracacaoProc(theSetFunc)" />
											


								</div>
						</div>
	
						<div  class="row">
								<div class="col-xs-12">
									<label><co:localization key='labelArea' />:</label>
									<select
										ng-model="processamentoplano.areaId" class="form-control"
										ng-options="item.id as item.nome for item in Areas"
										>
									</select>
								</div>
						</div>

						<div class="row">
								<div class="col-xs-6">
									<label><co:localization key='labelQtdPuxadaInicial' />:</label> 
									<input type="text" ng-model="processamentoplano.qtdPuxadaInicial"
									maxlength="25"
									class="form-control input-sm ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength">
								</div>
								<div class="col-xs-6">
									<label><co:localization key='labelQtdPuxadaBloqueio' />:</label> 
									 <input type="text" ng-model="processamentoplano.qtdPuxadaBloqueio"
										class="form-control input-sm ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength" />
								</div>
						</div>
					</div>
				</form>
				<div class="modal-footer">
					<button type="button" ng-click="lForm.processarPlano()" class="btn btn-primary"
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
</div>

