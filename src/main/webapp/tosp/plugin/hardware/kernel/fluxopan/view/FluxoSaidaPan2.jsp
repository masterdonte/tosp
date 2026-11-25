<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var KDFilterParamsDevice = {"codigo" : "VSV60907"};
	var KDFilterParams = {
			"dispositivoId": "",
			"tipoES":  1,
			"fluxoId": 606,
			"codigoOcr": "HOC0915",
			"codigoBio": "HBI0911",
			"codigoPmv": "HCS0957",//"HCS0803",
			"codigoCan": "HAN0917"
	};
	
</script>

<div class="container-fluid conteudo">
		<div class="row-fluid">
			<div class="apl-bg-forms">
				<header class="clearfix">
					<h4 id="pageTitle"><co:localization key='titleFluxoGateSaidaPan2' /></h4>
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