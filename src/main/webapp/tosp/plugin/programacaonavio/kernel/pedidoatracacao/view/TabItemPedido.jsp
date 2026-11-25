<%@page language="java" contentType="text/html; charset=ISO8859-1"
	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">
	var PreCondicaoJanelaItemPedido = function(data) {
		var errors = [];

		if(isNaN(parseInt(data.tipo))){
			errors.push("Você deve informar o tipo da operação.");
		}

		if([3,7].includes(data.tipo) && (!data.navioIdOri || !data.navioIdDes)){
			errors.push("Voce deve informar os navios de origem e destino.");
		}

		if(isNaN(parseInt(data.atracacao))){
			errors.push("Você deve informar a qual atracação este item pertence.");
		}

		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}
		
		return true;
	}	
</script>

<!-- CONTEUDO DA TAB-->
<div ng-switch-default>

	<div style="padding-top: 12px;">

		<div class="apl-bt-grd-tbs pull-right">
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"				
				data-ng-click="lPainelItemPedido.ativar('incluir', preparaInclusaoItem())"
				title="<co:localization key='buttonIncluir' />" ng-show="usuario.interno || usuario.perfilAgencia">
				<i class="fa fa-plus-circle fa-lg"></i>
			</button>
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"
				data-ng-click="lPainelItemPedido.ativar('alterar')" data-ng-disabled="notOnlyOneItemSel"
				title="<co:localization key='buttonAlterar' />" ng-show="usuario.interno || usuario.perfilAgencia">
				<i class="fa fa-pencil-square-o fa-lg"></i>
			</button>
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"				
				data-ng-click="lPainelItemPedido.ativar('excluir')" data-ng-disabled="notOnlyOneItemSel"
				title="<co:localization key='buttonExcluir' />" ng-show="usuario.interno || usuario.perfilAgencia">
				<i class="fa fa-times fa-lg"></i>
			</button>
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"	data-ng-click="prepareProntidao(kdProntidao.doc)"
				title="Informar prontidão cliente" ng-show="usuario.interno || usuario.perfilAgencia || usuario.perfilOperador">
				<i class="fa fa-check-square fa-lg"></i>
			</button>
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"	data-ng-click="prepareProntidao(kdProntidao.oper)"
				title="Informar prontidão operacional" ng-show="usuario.interno || usuario.perfilOperador">
				<i class="fa fa-check-square-o fa-lg"></i>
			</button>
			<button type="button" class="btn" data-toggle="tooltip"
				data-placement="bottom"
				title="Carregar itens do pedido de atracação"
				data-ng-click="lPainelItemPedido.ativar('carregar')">
				<i class="fa fa-spinner fa-lg"></i>
			</button>
		</div>
	</div>
	<div id="gridItemPedido" data-ui-grid="gridOptionsItemPedido"
		data-ui-grid-exporter data-ui-grid-auto-resize data-ui-grid-selection
		data-ui-grid-resize-columns data-ui-grid-move-columns
		class="grid pull-left"></div>

	<footer class="apl-f-gdr pull-left">
		<button data-ng-disabled="lFiltroItemPedido.page() == 0"
			data-ng-click="filtrarItemPedido(false)" type="button"
			class="btn btn-primary btn-xs">
			<span aria-hidden="true">&larr;</span>
			<co:localization key="labelAnterior" />
		</button>
		<label>{{lFiltroItemPedido.page() + 1}}</label>
		<button data-ng-disabled="gridOptionsItemPedido.data.length < 20"
			data-ng-click="filtrarItemPedido(true)" type="button"
			class="btn btn-primary btn-xs">
			<co:localization key="labelProximo" />
			<span aria-hidden="true">&rarr;</span>
		</button>
		<div class="apl-tf-grd pull-right">
			<co:localization key="labelNroRegistros" />
			: <span>{{gridOptionsItemPedido.data.length}}</span>
		</div>
	</footer>
</div>



<!-- CONTEUDO Do POPUP DE CADASTRO-->

<div class="modal fade" id="manutenirCadastroItemPedido" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lFormItemPedido.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='cadastrarItemPedidoAtracacao' />
				</h4>
			</div>
			
			<div class="modal-body clearfix">
				<div class="apl-tbl-M"><!-- class="apl-tbl-M  -->
					
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' />:</label>
							<input type="text" data-ng-model="entidadeItemPedido.id" class="form-control apl-rdlblue-inp" readonly>
						</div>
						
						<div class="col-xs-3 col-xs-offset-3" style="margin-top:20px">
							<label for="shiptoship"><span>ship-to-ship</span></label>
							<input id="shiptoship" ng-disabled="isDisabled" ng-model="entidadeItemPedido.shipToShip" type="checkbox">
						</div>
						
						<div class="col-xs-3"> <!-- "col-xs-offset-1"  -->
							<label><co:localization key='labelAtracacao' /> :</label> 
							<select  class="form-control" ng-model="entidadeItemPedido.atracacao"
									ng-options="o.value as o.text for o in nroAtracacoesPedido"
									ng-disabled="isDisabled">
									<option value=""></option>
							</select>
						</div>
					</div>
					
					<div class="row">
						
						<div class="col-xs-6">
							<label><co:localization key='labelCarga' />:</label> 
							<select  class="form-control"
									ng-model="entidadeItemPedido.carga" 
									ng-options="enum.key as enum.value for enum in cargas"
									ng-disabled="isDisabled" >
							</select>
						</div>
						
						<div class="col-xs-6">
							<label><co:localization key='labelTipo' />:</label> 
							<select  class="form-control" ng-change="updateFields()"
									ng-model="entidadeItemPedido.tipo" 
									ng-options="enum.key as enum.value for enum in tiposItemPA"
									ng-disabled="isDisabled" >
									<option value=""></option>
							</select>
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelNCM' />:</label> 
							<angucomplete
								id="edxNCMItemCad"
								placeholder="<co:localization key='labelBuscarNCM'/>"								
								selectedattribute="entidadeItemPedido.ncmId"
								autocomplete="autocompleteNCM"
								clearfn="setClearNCMItemCadFunc(theClearFunc)"
								setfn="setTextNCMItemCadFunc(theSetFunc)"
								ng-disabled="isDisabled"/>
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-5">
							<label><co:localization key='labelMarca' /> :</label> 
							<input type="text" class="form-control" ng-model="entidadeItemPedido.marca" ng-disabled="isDisabled" maxlength="50" />
						</div>
						
						<div class="col-xs-3">
							<label><co:localization key='labelQtd' /> :</label> 
							<input type="text" class="form-control" ng-model="entidadeItemPedido.qtd" ng-disabled="isDisabled" oninput="this.value = this.value.replace(/[^0-9]/g, '');" maxlength="10" />
						</div>
						
						<div class="col-xs-4">
							<label><co:localization key='labelPeso' /> (Kg):</label>
							<input id="edPesoItem" type="text" class="form-control money2" ng-model="entidadeItemPedido.peso" ng-disabled="isDisabled" maxlength="15" />
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelCliente' />:</label> 					
							<angucomplete 
								id="edxOOCliId"
								placeholder="<co:localization key='labelBuscarCliente'/>"              
								selectedattribute="entidadeItemPedido.objetoClienteId"							
								autocomplete="autocompleteObjetoCliente"
								clearfn="setClearObjetoClientesCadFunc(theClearFunc)"
								setfn="setTextObjetoClientesCadFunc(theSetFunc)"
								ng-disabled="isDisabled"/>
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelOperador' />:</label>
							<angucomplete id="edxOperadorItemCad"
								placeholder="<co:localization key='labelBuscarOperadorModal'/>"
								selectedattribute="entidadeItemPedido.operadorModalId"
								autocomplete="autocompleteOperador"
								clearfn="setClearOperadorItemCadFunc(theClearFunc)"
								setfn="setTextOperadorItemCadFunc(theSetFunc)"
								ng-disabled="isDisabled" />
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelOrigemCarga' />:</label>
							<angucomplete id="edxItemOriCarga"
								placeholder="<co:localization key='labelBuscarOrigemCarga'/>"
								selectedattribute="entidadeItemPedido.portoItemIdOri"
								autocomplete="autocompleteCargaPorto"
								clearfn="setClearPortoItemOriCad(theClearFunc)"
								setfn="setTextPortoItemOriCad(theSetFunc)"
								ng-disabled="entidadeItemPedido.tipo != null && entidadeItemPedido.tipo >= 4"/>
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelDestinoCarga' />:</label>
							<angucomplete id="edxItemDesCarga"
								placeholder="<co:localization key='labelBuscarDestinoCarga'/>"
								selectedattribute="entidadeItemPedido.portoItemIdDes"
								autocomplete="autocompleteCargaPorto"
								clearfn="setClearPortoItemDesCad(theClearFunc)"
								setfn="setTextPortoItemDesCad(theSetFunc)"
								ng-disabled="entidadeItemPedido.tipo != null && entidadeItemPedido.tipo < 4"/>
						</div>
					</div>
					
					<div class="row" ng-show="[3,7].includes(entidadeItemPedido.tipo)">
						<div class="col-xs-6">
							<label><co:localization key='labelNavio' /> Origem:</label> 
							<angucomplete id="edxItemNavioOri"
								placeholder="<co:localization key='labelBuscarNavio'/>" 
								selectedattribute="entidadeItemPedido.navioIdOri"										
								autocomplete="autocompleteNavio"
								clearfn="setClearNavioOriFuncCad(theClearFunc)"
								setfn="setTextNavioOriFuncCad(theSetFunc)" 
								ng-disabled="entidadeItemPedido.tipo == 3" />
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelNavio' /> Destino:</label> 
							<angucomplete id="edxItemNavioDes"
								placeholder="<co:localization key='labelBuscarNavio'/>" 
								selectedattribute="entidadeItemPedido.navioIdDes"										
								autocomplete="autocompleteNavio"
								clearfn="setClearNavioDesFuncCad(theClearFunc)"
								setfn="setTextNavioDesFuncCad(theSetFunc)" 
								ng-disabled="entidadeItemPedido.tipo == 7" />
						</div>
					</div>
					
				</div> <!-- fim apl-tbl-M -->
			</div> <!-- fim modal-body clearfix -->
			
			<div class="modal-footer">
				<button type="button" ng-click="okItemPedido()"
					class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default"
					ng-click="lFormItemPedido.cancelar()" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>
			
		</div>
	</div>
</div>
