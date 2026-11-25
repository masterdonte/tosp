<%@page language="java" contentType="text/html; charset=ISO8859-1"
	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<!-- Janela Modal-->
<script type="text/javascript">

			
</script>

<!-- CONTEUDO DA TAB-->
<div ng-switch-default>

	<div style="padding-top: 25px;">

		<div>
			<div class="apl-panel-btns pull-right">
				<button type="button" class="btn" data-toggle="tooltip"
					ng-click="lPainelDocumentoServicoBordo.ativar('carregar')"
					data-placement="bottom" title="" data-original-title="Carregar">
					<i class="fa fa-spinner fa-lg"></i>
				</button>

				<button 
					ng-show="perfis.includes('admin') ||perfis.includes('cco') || perfis.includes('agencia') "
					type="button" class="btn" data-toggle="tooltip"
					data-whatever="@twbootstrap"
					ng-click="lPainelDocumentoServicoBordo.ativar('incluir', prepararDocumentoServicoBordo());"
					title="<co:localization key='buttonUpload' />">
					<i class="fa fa-upload fa-lg"></i>
				</button>
				
				<button 
					ng-show="perfis.includes('admin')  || perfis.includes('cco')  || perfis.includes('agencia') "
					type="button" class="btn" data-toggle="tooltip"
					data-whatever="@twbootstrap"
					ng-click="download()"
					title="<co:localization key='buttonDownload' />">
					<i class="fa fa-download fa-lg"></i>
				</button>
				<button 
					ng-show="perfis.includes('admin')  || perfis.includes('cco') || perfis.includes('agencia') "
					type="button" class="btn" data-toggle="tooltip"
					data-placement="bottom"
					title="<co:localization key='buttonExcluir' />"
					ng-click="lPainelDocumentoServicoBordo.ativar('excluir');">
					<i class="fa fa-times fa-lg"></i>
				</button>
			</div>

			<div id="gridOptionsDocumentoServicoBordo"
				data-ui-grid="gridOptionsDocumentoServicoBordo"
				data-ui-grid-exporter data-ui-grid-selection
				data-ui-grid-resize-columns data-ui-grid-move-columns
				class="grid pull-left"></div>
			<footer class="apl-f-gdr pull-left">
				<button data-ng-disabled="lFiltroDocumentoServicoBordo.page() == 0"
					data-ng-click="lFiltroDocumentoServicoBordo.filtrar(false)"
					type="button" class="btn btn-primary btn-xs">
					<span aria-hidden="true">&larr;</span>
					<co:localization key="labelAnterior" />
				</button>
				<label>{{lFiltroDocumentoServicoBordo.page() + 1}}</label>
				<button
					data-ng-disabled="gridOptionsDocumentoServicoBordo.data.length < 20"
					data-ng-click="lFiltroDocumentoServicoBordo.filtrar(true)" type="button"
					class="btn btn-primary btn-xs">
					<co:localization key="labelProximo" />
					<span aria-hidden="true">&rarr;</span>
				</button>
				<div class="apl-tf-grd pull-right">
					<co:localization key="labelNroRegistros" />
					: <span>{{gridOptionsDocumentoServicoBordo.data.length}}</span>
				</div>
			</footer>
		</div>

	</div>
</div>