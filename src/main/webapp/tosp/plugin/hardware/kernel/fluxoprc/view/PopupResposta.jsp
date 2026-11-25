<div class="modal fade" id="painelResposta" tabindex="-1" data-backdrop="static" data-keyboard="false" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog modal-md">
		<div class="modal-content">

			<div class="modal-header apl-title-M">
				<!-- <button type="button" class="close" data-dismiss="modal" ng-click="togglePopup('#painelResposta')"> &times;</button>  -->
				<h4 class="modal-title">
					<co:localization key='titleMensagemProcessada' />
				</h4>
			</div>

			<div class="modal-body">
				<div class="row">
					<div class="col-xs-6">
						<label><co:localization key='labelPlaca' />:</label>
						<pre><code class="msg-dv-10">{{resposta.placa}}</code></pre>					
					</div>
					<div class="col-xs-6">
						<label><co:localization key='labelCpf' />:</label>
						<pre><code class="msg-dv-10">{{resposta.cpf}}</code></pre>
					</div>					
				</div>
				<div class="row">
					<div class="col-xs-12">
						<label><co:localization key='labelNome' />:</label>
						<pre><code class="msg-dv-10">{{resposta.msgCpf}}</code></pre>	
					</div>						
				</div>											
				<div class="row">					
					<div class="col-xs-12">
						<label><co:localization key='labelMensagem' />:</label>
						<pre><code class="{{resposta.classSistema}} text-uppercase">{{resposta.mensagem}}</code></pre>																															
					</div>																					
				</div>			
			</div>
	
			<div class="modal-footer">
				<button ng-click="togglePopup('#painelResposta')" ng-disabled="!resposta.mensagem" type="button" class="btn btn-primary">
					<co:localization key='buttonOk' />
				</button>				
			</div>

		</div>
	</div>
</div>

