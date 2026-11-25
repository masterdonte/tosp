<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDClasseCarga"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoTaraTolerancia"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoTaraToleranciaDTO"%>
<%@page import="tosp.plugin.hardware.kernel.produtodiversos.model.ProdutoDiversos"%>
<%@page import="tosp.plugin.hardware.kernel.produtodiversos.model.ProdutoDiversosDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversosDTO"%>
<%@page import="tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversos"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.visitante.model.VisitanteMovimento"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.visitante.model.VisitanteMovimentoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<!-- Janela Modal-->
<script type="text/javascript">

KDLink.kdBuscarTransporte 		  = "<c:url value='/Transporte/buscar' />";
KDLink.kdBuscarPesagemDiversos    = "<c:url value='/ManutenirPesagemDiversos/filtrar' />";
KDLink.kdIncluirPesagemDiversos   = "<c:url value='/ManutenirPesagemDiversos/incluir' />";
KDLink.kdAlterarPesagemDiversos   = "<c:url value='/ManutenirPesagemDiversos/alterar' />";
KDLink.kdBuscarUltimaPesagem      = "<c:url value='/ManutenirPesagemDiversos/ultimaPesagem' />";
KDLink.kdBuscarCliente 	          = "<c:url value='/ManutenirCliente/filtrar' />";
KDLink.kdBuscarProduto      	  = "<c:url value='/ManutenirProdutoDiversos/filtrar' />";
KDLink.kdBuscarEixoTolerancia  	  = "<c:url value='/ManutenirVeiculoTaraTolerancia/filtrar' />";

KDEntity.kdSimpleNameProduto 	  = "<%=ProdutoDiversosDTO.class.getSimpleName()%>";
KDEntity.kdSimpleNameCliente 	  = "<%=ClienteDTO.class.getSimpleName()%>";
KDEntity.kdSimpleNameTransporte   = "<%=TransporteDTO.class.getSimpleName()%>";
KDEntity.kdNamePesagemDiversos    = "<%=PesagemDiversosDTO.class.getName()%>";
KDEntity.kdNameEixoTolerancia     = "<%=VeiculoTaraToleranciaDTO.class.getName()%>";

KDView.kdFilterTransporte 		  = "<%=Transporte.class.getSimpleName()%>";
KDView.kdFilterPesagemDiversos    = "<%=PesagemDiversos.class.getSimpleName()%>";
KDView.kdFilterCliente            = "<%=Cliente.class.getSimpleName()%>";
KDView.kdFilterProduto            = "<%=ProdutoDiversos.class.getSimpleName()%>";
KDView.kdFilterEixoTolerancia     = "<%=VeiculoTaraTolerancia.class.getSimpleName()%>";

var KDFilterParamsTransporte 	  = {"identificador" : "", "modal" : "<%= KDModal.kdRodoviario.ordinal() %>"};
var KDFilterParamsPesagemDiversos = {"ativo" : true, "veiculoId" : "", "cancelado" : false};
var KDFilterParamsCliente    	  = {"nome" : ""};
var KDFilterParamsProduto    	  = {"descricao" : ""};

</script>
<div class="modal fade" id="ticketAvulso" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header apl-title-M">
				<button type="button" class="close" data-dismiss="modal" ng-click="togglePopup('#ticketAvulso')" aria-label="Close">
					<i class="fa fa-times"></i>
				</button>
				<h4 class="modal-title" id="exampleModalLabel">
					<co:localization key='titlePesagemAvulsa' />
				</h4>
			</div>
			<div class="modal-body clearfix">
				<form name="dialogForm">
				
					<div class="row">
						<div class="col-xs-3">
							<label><co:localization key='labelId'/>:</label>
							<input type="text" class="form-control apl-rdlblue-inp" ng-model="avulso.id" readonly="readonly"/>					
						</div>
						
						<div class="col-xs-4 col-xs-offset-1">
							<label>TARA MANUAL:</label>
							<select ng-model="taraManual" class="form-control" ng-change="limparDadosAvulso(null)" ng-options="obj.key as obj.value for obj in tipotara"/>   
							<!-- <select ng-model="taraManual" class="form-control" ng-change="testar()">
								<option value="0" >NÃO</option>
								<option value="1" >SIM</option>
							</select>
							-->						
						</div>
	
						<div class="col-xs-4">
							<div class="form-group">
							   <label><co:localization key='kdBalanca' />:</label>
							   <div class="input-group">
									<input type="text" class="form-control apl-rdlyellow-inp" ng-model="pesoBalanca" readonly="readonly"/>
									<span class="input-group-btn">
										<button type="button" class="form-control btn btn-primary" data-toggle="tooltip" ng-click="capturarDadosAvulso()" title="Capturar">
											<i class="fa fa-refresh fa-lg"></i>
										</button>
									</span>
								</div>
							</div>
						</div>
									
					</div>									
					
					<div class="row">
						<div class="col-xs-4">	
							<label><co:localization key='labelVeiculo' />:</label>
							<angucomplete id="edxVeiculoAvulso"
										  placeholder="<co:localization key='labelPlacaMascara' />"
										  selectedobject = "veiculoSelectedDto"             
										  selectedattribute="veiculoAvulsoId"											
										  autocomplete="autocompleteTransporte"
										  clearfn="setClearTransporteFunc(theClearFunc)"
										  setfn="setTextTransporteFunc(theSetFunc)"/>																	
						</div>
						<div class="col-xs-4">
							<label><co:localization key='labelTara' />:</label>
		                    <input class="form-control" ng-change="calcPesoLiquido()" ng-model="avulso.pesoTara" maxlength="5" oninput="this.value = this.value.replace(/[^0-9]/g, '');" ng-disabled="taraManual == 0" />					
						</div>											
						<div class="col-xs-4">
							<label><co:localization key='labelData' />:</label>
		                    <input type="text" class="form-control" ng-model="avulso.dataTara" ng-disabled="true" />	
						</div>						
					</div>	

					<div class="row">
						<div class="col-xs-4">						
							<label><co:localization key='labelPesoBruto' />:</label>								
							<input type="text" class="form-control" ng-model="avulso.pesoBruto" ng-disabled="true" />		
						</div>
						<div class="col-xs-4">
							<label><co:localization key='labelPesoLiquido' />:</label>
		                    <input type="text" class="form-control" ng-model="avulso.pesoLiquido" ng-disabled="true" />						
						</div>											
						<div class="col-xs-4">
							<label><co:localization key='labelData' />:</label>
		                    <input type="text" class="form-control" ng-model="avulso.dataPeso" ng-disabled="true" />	
						</div>						
					</div>
					
					<div class="row">
						<div class="col-xs-12">						
							<label><co:localization key='labelCliente' />:</label>
							<angucomplete id="edxClienteAvulso"
								placeholder="<co:localization key='labelBuscarCliente'/>"
								selectedattribute="avulso.clienteId"
								autocomplete="autocompleteCliente"
								clearfn="setClearClienteFunc(theClearFunc)"
								setfn="setTextClienteFunc(theSetFunc)" ng-disabled="taraManual == 0 && !avulso.id" />		
						</div>																					
					</div>
					
					<div class="row">
						<div class="col-xs-12">						
							<label><co:localization key='labelPagador' />:</label>
							<angucomplete id="edxPagador"
								placeholder="BUSCAR PAGADOR"
								selectedattribute="avulso.pagadorId"
								autocomplete="autocompleteCliente"
								clearfn="setClearPagadorFunc(theClearFunc)"
								setfn="setTextPagadorFunc(theSetFunc)" ng-disabled="taraManual == 0 && !avulso.id" />		
						</div>																					
					</div>	
					
					<div class="row">
						<div class="col-xs-6">						
							<label><co:localization key='labelMercadoria' />:</label>
							<angucomplete id="edxProdutoAvulso"
								placeholder="<co:localization key='labelBuscarMercadoria'/>"
								selectedattribute="avulso.produtoId"
								autocomplete="autocompleteProduto"
								clearfn="setClearProdutoFunc(theClearFunc)"
								setfn="setTextProdutoFunc(theSetFunc)" ng-disabled="taraManual == 0 && !avulso.id" />			
						</div>	
						<div class="col-xs-6">
							<label><co:localization key='labelEixos' />:</label>									
							<select ng-model="avulso.eixosId" class="form-control" ng-disabled="taraManual == 0 && !avulso.id"
							ng-options="eixo.id as eixo.descricao for eixo in eixosTolerancia" />												
						</div>																					
					</div>
					
					<div class="row">					
						<div class="col-xs-12">
							<label><co:localization key='labelObservacao' />:</label>
							<textarea rows="4" ng-model="avulso.observacao" class="form-control text-uppercase" ng-disabled="taraManual == 0 && !avulso.id" maxlength="512"></textarea>																			
						</div>																					
					</div>							
				</form>
				
				<div class="modal-footer">										
					<button type="button" ng-click="salvarPesagemAvulsa()" class="btn btn-primary" >
						<co:localization key='buttonOk' />
					</button>
					<button type="button" class="btn btn-default" ng-click="togglePopup('#ticketAvulso')" data-dismiss="modal">
						<co:localization key='buttonCancelar' />
					</button>					
				</div>
			</div>
		</div>
	</div>
</div>