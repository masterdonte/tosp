<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoJanelaBloqueio = function(data) {
		var errors = [];
		
		if (data.observacao === undefined || data.observacao === "") {
			errors.push("<co:localization key='erroObservacaoNaoDefinido' />");
		}

		if (data.clienteId === undefined || data.clienteId === "") {
			errors.push("<co:localization key='errorClienteObrigatorio' />");
		}
		
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}

		return true;
	}
	
	var PreCondicaoJanelaDesbloqueio = function(data) {
		var errors = [];

		if (data.obsDesbloqueio === undefined || data.obsDesbloqueio === "") {
			errors.push("<co:localization key='erroObservacaoNaoDefinido' />");
		}

		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}

		return true;
	}
</script>

<!-- CONTEUDO DA TAB-->
<div ng-switch-when="bloqueio">	
	
	<div style="padding-top: 12px;">
		
		<div class="apl-bt-grd-tbs pull-right">
		
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"
				title="<co:localization key='bloquearButton' />" ng-show="usuario.interno"
				data-ng-click="lPainelBloqueio.ativar('incluir', prepareBloqueio())">						
				<i class="fa fa-lock fa-lg"></i>
			</button>
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"
				title="<co:localization key='desbloquearButton' />" ng-show="usuario.interno"
				data-ng-click="lPainelBloqueio.ativar('alterar', prepareDesbloqueio())">
				<i class="fa fa-unlock fa-lg"></i>
			</button>
			<button type="button" class="btn" data-toggle="tooltip"
				data-placement="bottom"
				title="Carregar bloqueios do pedido"
				data-ng-click="lPainelBloqueio.ativar('carregarBloqueiosPedido')">
				<i class="fa fa-spinner fa-lg"></i>
			</button>
		</div>
	</div>
	<div id="gridBloqueio" data-ui-grid="gridOptionsBloqueio"
		data-ui-grid-exporter data-ui-grid-auto-resize data-ui-grid-selection
		data-ui-grid-resize-columns data-ui-grid-move-columns
		class="grid pull-left"></div>
	
	<footer class="apl-f-gdr pull-left">
		<button data-ng-disabled="lFiltroBloqueio.page() == 0"
			data-ng-click="filtrarBloqueio(false)" type="button"
			class="btn btn-primary btn-xs">
			<span aria-hidden="true">&larr;</span>
			<co:localization key="labelAnterior" />
		</button>
		<label>{{lFiltroBloqueio.page() + 1}}</label>
		<button data-ng-disabled="gridOptionsBloqueio.data.length < 20"
			data-ng-click="filtrarBloqueio(true)" type="button"
			class="btn btn-primary btn-xs">
			<co:localization key="labelProximo" />
			<span aria-hidden="true">&rarr;</span>
		</button>
		<div class="apl-tf-grd pull-right">
			<co:localization key="labelNroRegistros" />
			: <span>{{gridOptionsBloqueio.data.length}}</span>
		</div>
	</footer>	
</div>	

<div class="modal fade" id="manutenirCadastroBloqueioPedido" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" ng-click="lFormBloqueio.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='titleIncluirBloqueioPedido' />
				</h4>
			</div>
			<div class="modal-body clearfix">					
				<div class="apl-tbl-M">
				
					<div class="row">
						<div class="col-xs-10 col-xs-offset-1">
								<label><co:localization key='labelCliente' />:</label> 					
								<angucomplete 
									id="edxClienteBloqCad"
									placeholder="<co:localization key='labelBuscarCliente'/>"              
									selectedattribute="entidadeBloqueio.clienteId"							
									autocomplete="autocompleteClienteItens"
									clearfn="setClearClienteItemCadFunc(theClearFunc)"
									setfn="setTextClienteItemCadFunc(theSetFunc)"
									ng-disabled="isDisabled"/>
						</div>
					</div>
							
	                <div class="row">			                	                   			
                        <div class="col-xs-10 col-xs-offset-1">									
							<label><co:localization key='labelObservacao' />:</label>												
							<textarea rows="4" ng-model="entidadeBloqueio.observacao" class="form-control" ng-disabled="isDisabled" maxlength="512"></textarea>
						</div>				           
			      	</div>
			    </div>				   			   	    
			</div>					
				<!--Grid fora das tabs-->				         
			<div class="modal-footer">
				<button type="button" ng-click="lFormBloqueio.ok()" class="btn btn-primary" ng-disabled="isDisable">
<!-- 				ng-click="bloquearPedido()"  ng-click="lFormBloqueio.ok()" -->
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default" ng-click="lFormBloqueio.cancelar()" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>
						
			</div>
		</div>
	</div>
	
<div class="modal fade" id="manutenirDesbloqueioPedido" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" ng-click="lFormBloqueio.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='titleIncluirBloqueioPedido' />
				</h4>
			</div>
			<div class="modal-body clearfix">					
				<div class="apl-tbl-M">							
	                <div class="row">			                	                   			
                        <div class="col-xs-10 col-xs-offset-1">									
							<label><co:localization key='labelObservacao' />:</label>												
							<textarea rows="4" ng-model="entidadeBloqueio.obsDesbloqueio" class="form-control" ng-disabled="isDisabled" maxlength="512"></textarea>
						</div>				           
			      	</div>
			    </div>				   			   	    
			</div>					
				<!--Grid fora das tabs-->				         
			<div class="modal-footer">
				<button type="button" ng-click="lFormDesbloqueio.ok()" class="btn btn-primary" ng-disabled="isDisable">
<!-- 				ng-click="bloquearPedido()"  ng-click="lFormBloqueio.ok()" -->
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default" ng-click="lFormDesbloqueio.cancelar()" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>
						
			</div>
		</div>
	</div>         	