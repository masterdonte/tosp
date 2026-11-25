<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var PreCondicaoJanela = function(data) {
		var errors = [];
		
 		if (data.atracadoPorto === undefined || data.atracadoPorto === "") {
 			errors.push("<co:localization key='erroatracadoPorto' />");
 		}
 		
 		if (data.fundeado === undefined || data.fundeado === "") {
 			errors.push("<co:localization key='erroatracadoPorto' />");
 		}
		
 		console.log("asquisa")
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}	
		
		return true;
	}
	
	function validaHora(val){
		return /^(\d{2,3})?\:(\d{2})$/gm.test(val);
	}

</script>
<!-- Janela Modal-->
<div class="modal fade" id="manutenirCadastro" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal"
					ng-click="lForm.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					Cadastrar Serviço de bordo
				</h4>
			</div>
			<div class="modal-body clearfix">
				<div class="apl-tbl-S">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' />:</label> 
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidade.id" readonly="readonly"/>					
						</div>											
					</div>
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelAtracado' />:</label> 
							<select
								ng-disabled="isDisabled" 
								ng-model="entidade.atracadoPorto" class="form-control"
								ng-options="o.value as o.name for o in optionsSimOuNao">
							</select>					
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelFundeado' />:</label> 
							<select
								ng-disabled="isDisabled" 
								ng-model="entidade.fundeado" class="form-control"
								ng-options="o.value as o.name for o in optionsSimOuNao">
							</select>					
						</div>						
					</div>					
					<div class="row">
						<div class="col-xs-6" ng-show="perfis.includes('cco') ||  perfis.includes('admin')">
							<label><co:localization key='labelStatus' />:</label> 
							<select ng-disabled="isDisabled" 
								ng-model="entidade.estado" class="form-control"
								ng-options="enum.key as enum.value for enum in listaEstados">
							</select>		
						</div>
						<div class="col-xs-6" ng-show="entidade.atracadoPorto == 0">
							<label><co:localization key='labelNavio' />:</label> 
							<angucomplete id="edxNavioCad"
								placeholder="<co:localization key='labelBuscarNavio'/>" 
								selectedobject = "navioSelectedDto"             
								selectedattribute="entidade.navioId"										
								autocomplete="autocompleteNavio"
								clearfn="setClearNavioFunc(theClearFunc)"
								setfn="setTextNavioFunc(theSetFunc)" 
								ng-disabled="isDisabled"/>		
						</div>
						<div class="col-xs-6" ng-show="entidade.atracadoPorto == 1">
							<label><co:localization key='labelPedidoAtracacao' />*:</label>
							<angucomplete id="edxPedidoAtracacaoCad" 
								placeholder="<co:localization key='labelBuscarNavio'/>"  									            
							  	selectedattribute="entidade.pedidoAtracacaoId"
                                   autocomplete="autocompletePedidoAtracacaoCadastro"
                                   clearfn="setClearPedidoAtracacaoIdFuncCad(theClearFunc)"
                                   setfn="setTextPedidoAtracacaoIdFuncCad(theSetFunc)" 
                                   ng-disabled="isDisabled"/>	
						</div>					
					</div>
				
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelModalidade' />:</label> 
							<select ng-disabled="isDisabled" 
								ng-model="entidade.modalidade" class="form-control"
								ng-options="enum.key as enum.value for enum in modalidades">
							</select>	
						</div>
						<div class="col-xs-6">
							<label>Tipo Fornecimento:</label> 
							<select ng-disabled="isDisabled" 
								ng-model="entidade.tipoFornecimento" class="form-control"
								ng-options="enum.key as enum.value for enum in tiposFornecimento">								
							</select>	
						</div>							
					</div>
					<div class="row" ng-show="entidade.fundeado == 0">
						<div class="col-xs-12">
							<label><co:localization key='labelClienteFat' />:</label>
							<angucomplete id="edxClienteFaturamento"
								placeholder="<co:localization key='placeHolderClienteFaturamento'/>"
								selectedattribute="entidade.clienteFinId"
								autocomplete="autocompleteClienteFin"
								clearfn="setClearClienteFin(theClearFunc)"
								setfn="setTextClienteFin(theSetFunc)"
								ng-disabled="isDisabled" />		                    
						</div>							
					</div>
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelEmpresaExecutante' />:</label>
							<angucomplete id="edxEmpresaExecuntante"
								placeholder="<co:localization key='labelEmpresaExecutante'/>"
								selectedattribute="entidade.empresaExecutanteId"
								autocomplete="autocompleteClienteExecutante"
								clearfn="setClearClienteExecutante(theClearFunc)"
								setfn="setTextClienteExecutante(theSetFunc)"
								ng-disabled="isDisabled" />			                 
						</div>							
					</div>
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelAtividadeServicobordo' />:</label> 
							<select class="form-control" ng-model="entidade.tipoAtividade" 
								ng-options="o.id as o.nome for o in atividades" ng-disabled="isDisabled">
							</select>								                 
						</div>							
					</div>
					<div class="row">
						<div class="col-xs-6">
							<label>Peso (TON):</label>
		                    <input type="number" class="form-control" ng-model="entidade.peso" maxlength="30" ng-disabled="isDisabled" >
		                    <label style="color:red; font-size: 10px">Ponto p/ casas decimais. Ex: 0.12 ou 1.20</label>														                
						</div>
						<div class="col-xs-6">
							<label>Data</label>
		                    <input type="text" class="form-control" ng-model="entidade.data" maxlength="140" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" />														                
						</div>						
					</div>					
					<div class="row" ng-show="perfis.includes('cco') ||  perfis.includes('admin')">
						<div class="col-xs-12">
							<label><co:localization key='labelObservacao' />:</label>
							<textarea class="form-control" ng-model="entidade.observacao" maxlength="255" rows="4" ng-disabled="isDisabled"></textarea>														                
						</div>							
					</div>
				</div>
											
				<div class="modal-footer">
					<button type="button" ng-click="lForm.ok()" class="btn btn-primary" ng-disabled="isDisable">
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