<%@page language="java" contentType="text/html; charset=ISO8859-1"
	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">


			
</script>

<!-- CONTEUDO DA TAB-->
<div ng-switch-when="tabAcessoServicoBordo">

	<div style="padding-top: 25px;">

		<div>
			<div class="apl-panel-btns pull-right">
				<button 
					type="button" class="btn" data-toggle="tooltip"
					ng-click="lPainelAcessoServicoBordo.ativar('carregar')"
					data-placement="bottom" title="" data-original-title="Carregar">
					<i class="fa fa-spinner fa-lg"></i>
				</button>
				
				<button
					ng-show="perfis.includes('admin') ||  perfis.includes('inspetoria') || perfis.includes('vigilante')"
					type="button" class="btn" data-toggle="tooltip"
					data-whatever="@twbootstrap" ng-click="prepararRegistrarEntrada()"
					title="<co:localization key='buttonRegistrarEntrada' />">
					<i class="fa fa-arrow-circle-down"></i>
				</button>
	
				<button
					ng-show="perfis.includes('admin') ||  perfis.includes('inspetoria') || perfis.includes('vigilante')"
					type="button" class="btn" data-toggle="tooltip"
					data-whatever="@twbootstrap" ng-click="registrarSaida()"
					title="<co:localization key='buttonRegistrarSaida' />">
					<i class="fa fa-arrow-circle-up"></i>
				</button>					
											
			</div>

			<div id="gridOptionsAcessoServicoBordo"
				data-ui-grid="gridOptionsAcessoServicoBordo"
				data-ui-grid-exporter data-ui-grid-selection
				data-ui-grid-resize-columns data-ui-grid-move-columns
				class="grid pull-left"></div>
			<footer class="apl-f-gdr pull-left">
				<button data-ng-disabled="lFiltroAcessoServicoBordo.page() == 0"
					data-ng-click="lFiltroAcessoServicoBordo.filtrar(false)"
					type="button" class="btn btn-primary btn-xs">
					<span aria-hidden="true">&larr;</span>
					<co:localization key="labelAnterior" />
				</button>
				<label>{{lFiltroAcessoServicoBordo.page() + 1}}</label>
				<button
					data-ng-disabled="gridOptionsAcessoServicoBordo.data.length < 20"
					data-ng-click="lFiltroAcessoServicoBordo.filtrar(true)" type="button"
					class="btn btn-primary btn-xs">
					<co:localization key="labelProximo" />
					<span aria-hidden="true">&rarr;</span>
				</button>
				<div class="apl-tf-grd pull-right">
					<co:localization key="labelNroRegistros" />
					: <span>{{gridOptionsAcessoServicoBordo.data.length}}</span>
				</div>
			</footer>
		</div>

	</div>
</div>