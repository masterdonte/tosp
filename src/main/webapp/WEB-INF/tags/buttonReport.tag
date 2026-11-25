<%@ attribute name="identificacaoRecurso" required="false" %>
<%@ taglib uri="http://tosp/core" prefix="co" %>

<div class="btn-group dropdown">
	<button class="btn btn-danger dropdown-toggle" type="button" data-toggle="dropdown" data-report aria-expanded="true" 
  				data-placement="bottom" title="<co:localization key='buttonRelatorio' />">
  		<i class="fa fa-file-pdf-o"></i>
  	</button>
  	<ul class="dropdown-menu dropdown-menu-right" style="width: 350px;" aria-labelledby="dropdownMenu1">
		<li><center><i><label class='dropdown-header label label-default'><co:localization key='titleExtracaoDado' /></label></i></center></li>
		<li class="dropdown-divider"></li>
		<co:report identificacaoRecurso="${identificacaoRecurso}"  controller="/ExtracaoDado/report" />
	</ul>
</div>
<script>
 
$('[data-toggle="dropdown"]').tooltip(); 
$('[data-report]').click(function(){
	$('.tooltip').remove();
});

</script>