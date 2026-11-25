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
<div class="modal fade" id="aprovarPlanoMovimentacao" tabindex="-1"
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
					<co:localization key='aprovarPlanoMovimentacao' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
					<table class="apl-tbl-M">
						
						<tr>
							<td colspan="2">
								<div>
									<label><co:localization key='labelPedidoAtracacao' />:</label>

																			
									<angucomplete id="edxPedidoAtracacaoAprovar"
										placeholder="<co:localization key='labelBuscarNavio'/>"
										selectedattribute="aprovacaoplano.pedidoAtracacaoIdAprovacao"
										autocomplete="autocompletePedidoAtracacao"
										clearfn="setClearPedidoAtracacaoFuncApv(theClearFunc)"
										setfn="setTextPedidoAtracacaoApv(theSetFunc)" />


								</div>
							</td>
						</tr>
	


					</table>
				</form>
				<div class="modal-footer">
					<button type="button" ng-click="lForm.aprovarPlano()" class="btn btn-primary"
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

