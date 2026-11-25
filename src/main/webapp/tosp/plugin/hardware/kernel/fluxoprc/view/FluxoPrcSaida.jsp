<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var KDFilterParamsDevice = {"codigo" : "VSV60185"};
	var KDFilterParams = {
			"dispositivoId":"",
			"tipoES"   : 1,
			"codigoOcr":"HOC0208",
			"codigoBio":"HBI0199",
			"codigoPmv": "HCS0808",//"HCS0808",
			"codigoCan": "HAN0224"//"HAN0224"
		};
</script>

<div class="container-fluid conteudo">
		<div class="row-fluid">
			<div class="apl-bg-forms">
				<header class="clearfix">
					<h4 id="pageTitle"><co:localization key='titleFluxoGatePrcSaida' /></h4>
					<button type="button" class="apl-ad-fav pull-right"
						data-toggle="tooltip" data-placement="bottom"
						title="Adicionar favorito">
						<i class="fa fa-star fa-lg"></i>
					</button>
				</header>
					
				<%@include file="FluxoPrcModelo.jsp" %>
	
			</div>
		</div>				
</div>