<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">
	var KDFilterParamsDevice = {"codigo" : "VSV70061"};
	var KDFilterParams = {"dispositivoId":"","codigoOcr":"HOC0089","codigoBal":"HBR0075", "balanca":"B1"};
</script>

<div class="container-fluid conteudo">
		<div class="row-fluid">
			<div class="apl-bg-forms">
				<header class="clearfix">
					<h4 id="pageTitle"><co:localization key='titleFluxoGateBalancaPan1' /></h4>
					<button type="button" class="apl-ad-fav pull-right"
						data-toggle="tooltip" data-placement="bottom"
						title="Adicionar favorito">
						<i class="fa fa-star fa-lg"></i>
					</button>
				</header>
					
				<%@include file="BalancaPanModelo.jsp" %>
	
			</div>
		</div>				
</div>

<div>
	<%@include file="PesagemFluxo.jsp" %>
	<%@include file="PesagemAvulsaPan.jsp" %>
</div>