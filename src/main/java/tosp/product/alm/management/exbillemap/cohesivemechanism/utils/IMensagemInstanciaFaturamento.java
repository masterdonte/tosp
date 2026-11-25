package tosp.product.alm.management.exbillemap.cohesivemechanism.utils;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import tosp.foundation.aut.generic.usuario.model.Usuario;

public interface IMensagemInstanciaFaturamento {
		
	public void enviarNotificacao() throws Exception;
	public void setDestinatarios(List<Usuario> prDestinatarios);
	public HashMap<String, String> getParametros() throws IOException;
}
