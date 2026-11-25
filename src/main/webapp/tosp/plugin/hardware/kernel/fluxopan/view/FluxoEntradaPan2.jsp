<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var KDFilterParamsDevice = {"codigo" : "VSV50905"};
	var KDFilterParams = {
			"dispositivoId": "",
			"tipoES"   : 0,
			"fluxoId"  : 605,
			"codigoOcr": "HOC0913",
			"codigoBio": "HBI0909",
			"codigoPmv": "HCS0960",//"HCS0805",
			"codigoCan": "HAN0919"			
		};
</script>

<div class="container-fluid conteudo">
		<div class="row-fluid">
			<div class="apl-bg-forms">
				<header class="clearfix">
					<h4 id="pageTitle"><co:localization key='titleFluxoGateEntradaPan2' /></h4>
					<button type="button" class="apl-ad-fav pull-right"
						data-toggle="tooltip" data-placement="bottom"
						title="Adicionar favorito">
						<i class="fa fa-star fa-lg"></i>
					</button>
				</header>
					
				<%@include file="GatePanModelo.jsp" %>
	
			</div>
		</div>				
</div>

