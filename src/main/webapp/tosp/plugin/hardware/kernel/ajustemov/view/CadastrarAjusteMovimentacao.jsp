<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

	var PreCondicaoJanela = function(data) {
		var errors = [];
		
		if (data.inactive && !data.senhaAprovador) {
 			errors.push("Senha obrigatória pra essa operação.");
 		}
		
		if (errors.length > 0) {
			mostrarMensagem(errors, "kdError");
			return false;
		}	
		
		return true;		
	}

</script>

<div class="modal fade" id="manutenirCadastro" tabindex="-1" data-backdrop="static" data-keyboard="false"
	role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" ng-click="lForm.cancelar()" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title"  style="text-transform: uppercase;">
					{{lPainel.acaoAtiva.nomeAcao}} Ajuste Movimentação
				</h4>
			</div>
			
			<div class="modal-body clearfix">
				<div class="apl-tbl-S">
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId' />:</label>
							<input type="text" data-ng-model="entidade.id" class="form-control apl-rdlblue-inp" readonly>
						</div>					
					</div>
					<div class="row">
			            <div class="col-xs-12">
		            		<label><co:localization key='labelViagem' />:</label>										
							<angucomplete id="edxViagemCad"
								placeholder="<co:localization key='labelBuscarViagem'/>"              
								selectedattribute="entidade.navioMovimentoId"									
								autocomplete="autocompleteViagem"
								clearfn="setClearViagemCad(theClearFunc)"
								setfn="setTextViagemCad(theSetFunc)" 
								ng-disabled="isDisabled || entidade.inactive"/>	
		            	</div>
	            	</div>
					<div class="row">
	            		<div class="col-xs-12">
                    		<label><co:localization key='labelFluxo' />:</label>
							<select id="selectFluxo" ng-model="entidade.fluxoMercadoriaEntradaId" class="form-control" ng-disabled="isDisabled || entidade.inactive" 
								ng-options="o.id as o.view for o in fluxos" ng-change="setValorAjustado()">
								<option></option>
							</select>
		                </div>				
					</div>
					
					<div class="row">
	            		<div class="col-xs-3">
                    		<label><co:localization key='labelTipo' />:</label>
							<select ng-model="entidade.tipoEstorno" ng-options="enum.key as enum.value for enum in tiposEstorno"
									class="form-control" ng-change="setValorAjustado()" ng-disabled="isDisabled || entidade.inactive">								
							</select>
		                </div>
		                <div class="col-xs-3">
                    		<label>Valor atual:</label>
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.qtdEntradaAnterior" readonly="readonly"/>
		                </div>
		                <div class="col-xs-3">
                    		<label><co:localization key='labelQtdeEstorno' />:</label>
							<input type="text" class="form-control" ng-model="entidade.qtdEstorno" maxlength="9" oninput="this.value = this.value.replace(/[^0-9.]/g, '');" ng-blur="setValorAjustado()" ng-disabled="isDisabled || entidade.inactive"/>	
		                </div>
		                <div class="col-xs-3">
                    		<label><co:localization key='labelValorAjustado' />:</label>
							<input type="text" class="form-control apl-rdlyellow-inp" ng-model="entidade.qtdEntradaAjustada" readonly/>
		                </div>		                
					</div>				
					
					<div class="row">
			            <div class="col-xs-11">
			                <label><co:localization key='labelMotivo' />:</label>
			                <select ng-model="entidade.motivoId" class="form-control" 
			                    ng-disabled="isDisabled || entidade.inactive" ng-options="o.id as o.categoria for o in motivos">
			                    <option></option>
			                </select>																	
			            </div>
			            <div class="col-xs-1" style="padding-left: 0;">
			                <label>&nbsp;</label> 									
			                <button type="button" class="btn btn-secondary" 
			                    style="height: 34px; width: 100%;"  
			                    data-toggle="tooltip" data-placement="bottom" 
			                    title="<co:localization key='buttonDetalhar'/>"	
			                    data-ng-click="showMotivoDetalhe()">
			                    <i class="fa fa-search"></i>
			                </button>
			            </div>						
			        </div>
					
			        <section ng-show="lPainel.acaoAtiva.nomeAcao == 'aprovar' ||( lPainel.acaoAtiva.nomeAcao == 'excluir' && entidade.estado == 1)">
				        <hr/>
				        <div class="row">
		            		<div class="col-xs-6">
	                    		<label><co:localization key='labelUsuarioAprovador' />:</label>
	                    		<input type="text" class="form-control  apl-rdlyellow-inp" ng-model="entidade.usuario" readonly/>								
			                </div>
			                <div class="col-xs-6">
								<label><co:localization key='labelSenha' />:</label>
								<input id="edUsuarioPass" type="password" class="form-control" ng-model="entidade.senhaAprovador"/>
			                </div>      
						</div>
					</section>           	     		            			                                    
				</div>
				
				<div class="modal-footer">
					<button type="button" class="btn btn-primary" ng-click="lForm.ok()" ng-if="lPainel.acaoAtiva.nomeAcao != 'aprovar'">
						<co:localization key='buttonOk' />
					</button>
					
					<button type="button" class="btn btn-primary" ng-click="aprovar()" ng-if="lPainel.acaoAtiva.nomeAcao == 'aprovar'">
						<co:localization key='buttonOk' />
					</button>										
					
					<button type="button" class="btn btn-default" ng-click="lForm.cancelar()" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>
				</div>
					
			</div>
        </div>
    </div>
</div>

<div class="modal fade" id="detalharMotivo" tabindex="-3" aria-labelledby="exampleModalLabel" aria-hidden="true">
  <div class="modal-dialog modal-sm">
    <div class="modal-content">
      <div class="modal-header apl-title-M">				         
          <h3 class="modal-title">Motivo detalhado</h3>
      </div>
      <div class="modal-body">
	       <h5><b>Categoria:</b></h5>
	       <h6>{{motivoSelected.categoria}}</h6>
	       <hr>
	       <h5><b>Descrição:</b> </h5>
	       <h6>{{motivoSelected.descricao}}</h6>
	       <hr>
	       <h5><b>Referência:</b> </h5>
	       <h6>{{motivoSelected.referencia}}</h6>
      </div>
      <div class="modal-footer">				
		<button type="button" class="btn btn-default" ng-click="togglePopup('#detalharMotivo')">
			<co:localization key='buttonFechar' />
		</button>
	 </div>
    </div>
  </div>
</div>
<!-- 
<pre>{{ lPainel | json }}</pre>
{{lPainel.acaoAtiva.nomeAcao}}
 -->