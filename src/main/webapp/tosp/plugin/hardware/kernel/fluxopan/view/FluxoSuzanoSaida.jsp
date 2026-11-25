<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var KDFilterParamsDevice = {"codigo" : "VSV60843"};
	var KDFilterParams = {
			"dispositivoId": "",
			"tipoES":  1,
			"fluxoId": 525,
			"codigoOcr": "HOC0847",
			"codigoBio": "HBI0845",
			"codigoPmv": "",
			"codigoCan": ""
	};
	
</script>

<div class="container-fluid conteudo">
		<div class="row-fluid">
			<div class="apl-bg-forms">
				<header class="clearfix">
					<h4 id="pageTitle">Fluxo Suzano Saída</h4>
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