<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoJanelaArquivoPedidoAtracacao = function(data) {
		var errors = [];

		if (data.descricao === undefined || data.descricao === "") {
			errors.push("<co:localization key='erroDescricaoNaoDefinido' />");
		}

		if(isNaN(parseInt(data.tipo))){
			errors.push("Você deve informar o tipo do arquivo.");
		}

		/*if(isNaN(parseInt(data.sigilo))){
			errors.push("Você deve informar o nivel de sigilo do arquivo.");
		}*/

		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}

		return true;
	}
			
</script>

<style>
	/*
	input[type='file'] {
		  display: none
	}
	
	#newinput {
	  background-color: #3498db;
	  border-radius: 5px;
	  color: #fff;
	  cursor: pointer;
	  padding: 6px 20px
	}*/
	
</style>

<!-- CONTEUDO DA TAB-->
<div ng-switch-when="arquivo">	
	
<div style="padding-top: 12px;">

		<div class="apl-bt-grd-tbs pull-right">
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"
				data-ng-click="lPainelArquivoPedidoAtracacao.ativar('upload', preparaArquivoPedidoAtracacao())"
				title="<co:localization key='buttonUpload' />" ng-show="usuario.interno || usuario.perfilAgencia || usuario.perfilOperador">
				<i class="fa fa-plus-circle fa-lg"></i>
			</button>	
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" data-ng-click="lPainelArquivoPedidoAtracacao.ativar('alterar')"
				title="<co:localization key='buttonAlterar' />" ng-show="usuario.interno">
				<i class="fa fa-pencil-square-o fa-lg"></i>
			</button>
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" data-ng-click="lPainelArquivoPedidoAtracacao.ativar('excluir')"
				title="<co:localization key='buttonExcluir' />" ng-show="usuario.interno || usuario.perfilAgencia">
				<i class="fa fa-times fa-lg"></i>
			</button>
			<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" data-ng-click="download()"
				title="<co:localization key='buttonDownload' />"> <i class="fa fa-download fa-lg"></i>
			</button>
			<button id="carregar-arquivos-pedido-atracacao" type="button" class="btn" data-toggle="tooltip" data-placement="bottom"
				title="Carregar arquivos do pedido de atracação" data-ng-click="lPainelArquivoPedidoAtracacao.ativar('carregar')">
				<i class="fa fa-spinner fa-lg"></i>
			</button>
		</div>
	</div>
	<div id="gridArquivo" data-ui-grid="gridOptionsArquivoPedidoAtracacao"
		data-ui-grid-exporter data-ui-grid-auto-resize data-ui-grid-selection
		data-ui-grid-resize-columns data-ui-grid-move-columns
		class="grid pull-left"></div>
	
	<footer class="apl-f-gdr pull-left">
		<button data-ng-disabled="lFiltroArquivoPedidoAtracacao.page() == 0"
			data-ng-click="filtrarArquivo(false)" type="button"
			class="btn btn-primary btn-xs">
			<span aria-hidden="true">&larr;</span>
			<co:localization key="labelAnterior" />
		</button>
		<label>{{lFiltroArquivo.page() + 1}}</label>
		<button data-ng-disabled="gridOptionsArquivoPedidoAtracacao.data.length < 20"
			data-ng-click="filtrarArquivoPedidoAtracacao(true)" type="button"
			class="btn btn-primary btn-xs">
			<co:localization key="labelProximo" />
			<span aria-hidden="true">&rarr;</span>
		</button>
		<div class="apl-tf-grd pull-right">
			<co:localization key="labelNroRegistros" />
			: <span>{{gridOptionsArquivoPedidoAtracacao.data.length}}</span>
		</div>
	</footer>	
</div>	

<div class="modal fade" id="manutenirCadastroArquivoPedidoAtracacao" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" ng-click="lFormArquivoPedidoAtracacao.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='labelArquivo' />
				</h4>
			</div>
			<div class="modal-body clearfix">

				<div class="apl-tbl-M">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' />:</label>
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidadeArquivoPedidoAtracacao.id" readonly/>
						</div>
					</div>
					
					<div class="row">
						<div class="col-xs-12">
	                   		<label><co:localization key='labelDescricao' />*:</label>
	                    	<input type="text" class="form-control" ng-model="entidadeArquivoPedidoAtracacao.descricao" maxlength="60" ng-disabled="isDisabled" >
	                    </div>
					</div>
					
					<div class="row">
						<div class="col-xs-6">
	                    	<label><co:localization key='labelTipo' />*:</label>
	                        <select  class="form-control" ng-model="entidadeArquivoPedidoAtracacao.tipo" ng-disabled="isDisabled"
									ng-options="enum.key as enum.value for enum in tiposArquivo">
									<option value=""></option>
							</select>
						</div>
						<div class="col-xs-6" ng-show="usuario.interno">
	                    	<label><co:localization key='labelSigilo' />:</label>
	                        <select  class="form-control" ng-model="entidadeArquivoPedidoAtracacao.sigilo" ng-disabled="isDisabled"
									ng-options="o.value as o.text for o in sigilos">
									<option value=""></option>
							</select>
						</div>
					</div>
					
					<div class="row" ng-show="entidadeArquivoPedidoAtracacao.id != null">
						<div class="col-xs-12">
                    		<label><co:localization key='labelNome' />*:</label>
                        	<input type="text" class="form-control" ng-model="entidadeArquivoPedidoAtracacao.view" maxlength="60" ng-disabled="true">
                        </div>
					</div>
					
					<div class="row" ng-show="entidadeArquivoPedidoAtracacao.id == null">
						<div class="col-xs-12">
							<!-- <label id="newinput" for='inputfile'>Selecionar um arquivo &#187;</label>  -->
                    		<input class="ng-pristine ng-valid ng-empty ng-touched" 
									   id="inputfile" 
									   style="width: 546.60px; height: 26.95px; padding-right: 1px;" 
									   data-ng-file-select type="file"
									   data-ng-model="inputfile"/>
                        </div>
					</div>
									            	              	           	            					   
				</div>
			
			</div>		
				<!--Grid fora das tabs-->				         
			<div class="modal-footer">
				<button type="button" ng-click="okArquivoPA()" class="btn btn-primary" ng-disabled="isDisable">
					<co:localization key='buttonOk' />
				</button>
				<button type="button" class="btn btn-default" ng-click="lFormArquivoPedidoAtracacao.cancelar()" data-dismiss="modal">
					<co:localization key='buttonCancelar' />
				</button>
			</div>
						
		</div>
	</div>
</div>  	