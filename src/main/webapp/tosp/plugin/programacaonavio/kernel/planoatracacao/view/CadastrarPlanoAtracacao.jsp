<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var PreCondicaoJanela = function(data) {
		var errors = [];
		
 		if (!data.pedidoAtracacaoId) {
 			errors.push("<co:localization key='erroPedidoAtracacaoNaoDefinido' />");
 		}
 		
 		if (!data.fluxoGrupoPrevId) {
			errors.push("<co:localization key='erroFluxoGrupoDestinoNaoDefinido' />");
		} 	
 		
 		if (!data.prancha) {
 			errors.push("<co:localization key='pranchaid.notnull' />");
 		}
 
 		if (!data.etb) {
 			errors.push("<co:localization key='etb.notnull' />"); 			
		}
 		
 		if (!data.ets) {
 			errors.push("<co:localization key='ets.notnull' />"); 			
		}

 		if (!data.prontidao) {
 			errors.push("<co:localization key='prontidao.notnull' />"); 			
		}
 		
 		if (!data.nor) {
 			errors.push("O NOR deve ser informado"); 			
		}
 		
 		if (!data.viewHorasPlan || !validaHora(data.viewHorasPlan)) {
 			errors.push("Horas planejadas esta vazio ou com formato inválido"); 			
		}
 		
 		if (data.viewHorasExcl && !validaHora(data.viewHorasExcl)) {
 			errors.push("Horas excludentes com formato invalido"); 			
		}
 	 	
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
				<button type="button" class="close" data-dismiss="modal" ng-click="lForm.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">Cadastrar Plano Atracação</h4>
			</div>
				
			<div class="modal-body clearfix">
				<div class="apl-tbl-S">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' />:</label> 
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="entidade.id" readonly/>
						</div>						
						<div class="col-xs-3 col-xs-offset-6">
							<label><co:localization key='labelAtracacao' />:</label> <!-- ng-click="teste()"  -->
							<select class="form-control" ng-model="entidade.nroAtracacao" 
								ng-options="o.value as o.text for o in totalAtracacoes"
								ng-disabled="isDisabled || !entidade.pedidoAtracacaoId">
							</select>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelPedidoAtracacao' />:</label>
							<angucomplete id="edxPedidoAtracacaoCad" placeholder="<co:localization key='labelBuscarNavio'/>"
								selectedobject = "pedidoSelected"							            
							  	selectedattribute="entidade.pedidoAtracacaoId"
                                autocomplete="autocompletePedidoAtracacao"
                                clearfn="setClearPedidoAtracacaoCad(theClearFunc)"
                                setfn="setTextPedidoAtracacaoCad(theSetFunc)" ng-disabled="isDisabled"/>	   
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelFluxoGrupo' />*:</label>
							<angucomplete id="edxFluxoGrupoCad" placeholder="<co:localization key='labelBuscarFluxoGrupo'/>"  									            
							  	selectedattribute="entidade.fluxoGrupoPrevId"
                                autocomplete="autocompleteFluxoGrupo"
                                clearfn="setClearFluxoGrupoPrev(theClearFunc)"
                                setfn="setTextFluxoGrupoPrev(theSetFunc)" ng-disabled="isDisabled"/>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12">
							<label><co:localization key='labelOperacaoModal' />:</label>
							<angucomplete id="edxOperacaoModalCad" placeholder="<co:localization key='labelBuscarOperacao'/>"  									            
							  	selectedattribute="entidade.operacaoModalId"
                                autocomplete="autocompleteOperacaoModal"
                                clearfn="setClearOperacaoModalCad(theClearFunc)"
                                setfn="setTextOperacaoModalCad(theSetFunc)"                                    
                                ng-disabled="isDisabled || !entidade.pedidoAtracacaoId" />	   
						</div>
					</div>
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='kdFila' />:</label>
							<select class="form-control" ng-model="entidade.filaId" 
								ng-options="o.id as o.nome for o in filas" ng-disabled="isDisabled">
							</select>	   
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelNor' />:</label>
		                    <input type="text" class="form-control" ng-model="entidade.nor" maxlength="30" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" >	   
						</div>
					</div>
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelETB' />:</label>
		                    <input type="text" class="form-control" ng-model="entidade.etb" maxlength="30" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" >	   
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelETS' />:</label>
		                    <input type="text" class="form-control" ng-model="entidade.ets" maxlength="30" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" >
						</div>
					</div>
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelProntidao' />:</label>
		                    <input type="text" class="form-control" ng-model="entidade.prontidao" maxlength="30" ng-disabled="isDisabled" data-datetime placeholder="<co:localization key='formatDateTime' />" >	   
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelPrancha' />(t/h):</label>
		                    <input class="form-control" ng-model="entidade.prancha" maxlength="30" ng-disabled="isDisabled" oninput="this.value = this.value.replace(/[^0-9.]/g, '');"  placeholder="0.00">
						</div>
					</div>
					<div class="row">
						<div class="col-xs-6">
							<label><co:localization key='labelHorasPlan' />:</label>
		                    <input class="form-control" id="horasPlan" ng-model="entidade.viewHorasPlan"  maxlength="6" ng-disabled="isDisabled">	   
						</div>
						<div class="col-xs-6">
							<label><co:localization key='labelHorasExcludentes' />:</label>
							<input class="form-control" id="horasExcl" ng-model="entidade.viewHorasExcl" maxlength="6" ng-disabled="isDisabled">
						</div>
					</div>		                     
				</div>					
			</div>
			
			<div class="modal-footer">
				<button type="button" ng-click="okPlano()" class="btn btn-primary" ng-disabled="isDisable">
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