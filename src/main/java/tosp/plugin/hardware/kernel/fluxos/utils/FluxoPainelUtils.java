package tosp.plugin.hardware.kernel.fluxos.utils;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.apache.commons.lang.StringUtils;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.joda.time.DateTime;
import org.json.JSONArray;
import org.json.JSONObject;

import tosp.common.aam.kernel.ativacao.model.AtivacaoDV;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.cohesivemechanism.coutil.CoUtil;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelDTO;
import tosp.plugin.hardware.kernel.fluxos.model.transformer.AtivacaoDisFis;
import tosp.product.alm.operating.iot.abstraction.conector.model.Balanca;
import tosp.product.alm.operating.iot.abstraction.conector.model.Biometria;
import tosp.product.alm.operating.iot.abstraction.conector.model.OCR;
import tosp.product.alm.operating.iot.abstraction.conector.model.Plate;

@SuppressWarnings("unchecked")
public class FluxoPainelUtils {
	
	public static void processarMensagemPlaca(FluxoPainelDTO prPainel, String mensagem, AtivacaoDisFis lAtivacaoDF) {
		OCR lOCR = getInstanceOCR(mensagem);
		if (lOCR != null) {        	
			if(lOCR.getPlates() != null && lOCR.getPlates().size() > 0) {        	
				Plate plate = lOCR.getPlates().get(0);
				prPainel.setPlaca(plate.getPlateNumber());
				if (lAtivacaoDF != null && plate.getImages() != null && plate.getImages().size() > 0)
					prPainel.setUrlPlaca(plate.getImages().get(0));
			}
			if(lOCR.getContainers() != null && lOCR.getContainers().size() > 0) {
				prPainel.setContainer1(lOCR.getContainers().get(0).getNumber());	
				if(lOCR.getContainers().size()>1) {
					prPainel.setContainer2(lOCR.getContainers().get(1).getNumber());	
				}
			}
		}
		if (lAtivacaoDF != null) {
			String message = prPainel.getPlaca() + " ";
			if (StringUtils.isNotBlank(lAtivacaoDF.getErro())) {
				message += lAtivacaoDF.getErro();
				prPainel.adicionaErro(lAtivacaoDF.getErro());
			}
			prPainel.preparaMensagemDFOCR(message, lAtivacaoDF.getEstado());
		}
	}

	public static void processarMensagemPeso(FluxoPainelDTO prPainel, String mensagem, AtivacaoDisFis lAtivacaoDF) {
		Balanca lBal = getInstanceBalanca(mensagem);
		if (lBal != null) {
			prPainel.setPeso(lBal.getWeight());
		}
		if (lAtivacaoDF != null) {
			String message = lBal.getWeight() + " ";
			if (StringUtils.isNotBlank(lAtivacaoDF.getErro())) {
				message += lAtivacaoDF.getErro();
				prPainel.adicionaErro(lAtivacaoDF.getErro());
			}
			prPainel.preparaMensagemDFBalanca(message, lAtivacaoDF.getEstado());
		}
	}

	public static String processaMensagemErro(String erro, Integer prEstado, Long prUserIdCre) {
		if (AtivacaoDV.KDEstado.kdProcessamentoOk.ordinal() == prEstado.intValue()) {
			return isProcAuto(prUserIdCre) ? ConstantEmap.MSG_SUCCESS_AUT: ConstantEmap.MSG_SUCCESS_MAN;
		}
		return erro;
	}

	public static OCR getInstanceOCR(String prJSON) {
		List<OCR> lList = CoJSON.fromJSON(prJSON, OCR.class, false);
		OCR lEntidade = (lList.size() > 0) ? lList.get(0) : null;
		return lEntidade;
	}

	public static Biometria getInstanceBio(String prJSON) {
		List<Biometria> lList = CoJSON.fromJSON(prJSON, Biometria.class, false);
		Biometria lEntidade = (lList.size() > 0) ? lList.get(0) : null;
		return lEntidade;
	}
	//FIXME remover a utilização desse metodo
	public static Balanca getInstanceBalanca(String prJSON) {
		List<Balanca> lList = CoJSON.fromJSON(prJSON, Balanca.class, false);
		Balanca lEntidade = (lList.size() > 0) ? lList.get(0) : null;
		return lEntidade;
	}

	public static boolean isPlacaValida(String placa) {
		return placa != null && placa.matches("[A-Z]{3}[0-9]{1}[A-Z0-9]{1}\\d{2}");
	}

	public static boolean isCpfValido(String cpf) {
		return cpf != null && CoUtil.isCPF(cpf);
	}

	public static boolean isPesoValido(String peso) {
		try {
			int p = Integer.parseInt(peso);
			return p > 0;
		} catch (Exception e) {
			return false;
		}
	}
	
	public static String getBalancaJson(String prDevice, String prPeso, String prData) {
		JSONObject json = new JSONObject();
	    json.put("UniversalId", UUID.randomUUID().toString());
	    json.put("MachineId", prDevice);
	    json.put("TosId", prDevice);
	    json.put("type", 0);
	    json.put("occurrence", prData);
	    json.put("weight", prPeso);
	    return json.toString();
	}
	
	public static String getOcrJson(String prDevice, String prPlaca, String prUrl, String prData) {
	    JSONObject json = new JSONObject();
	    json.put("UniversalId", UUID.randomUUID().toString());
	    json.put("MachineId", prDevice);
	    json.put("TosId", prDevice);
	    json.put("type", 0);
	    json.put("occurrence", prData);
	    JSONObject plateObj = new JSONObject();
	    plateObj.put("plate", prPlaca);
	    plateObj.put("image", new JSONArray().put(prUrl));
	    json.put("plates", new JSONArray().put(plateObj));
	    return json.toString();
	}
		
	public static boolean notificarPost(String url, String body) {
		boolean lSuccess = false;
		try (CloseableHttpClient httpClient = buildHttpClient()) {
			HttpPost post = new HttpPost(url);
			StringEntity postingString = new StringEntity(body, "UTF-8");
			post.setEntity(postingString);
			post.setHeader("Content-type", "application/json");
			try (CloseableHttpResponse response = httpClient.execute(post)) {
				int statusCode = response.getStatusLine().getStatusCode();
				String lResult = EntityUtils.toString(response.getEntity());
				if (!(statusCode >= 200 && statusCode <= 299)) throw new Exception(lResult);
				lSuccess = true;
			}
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
		return lSuccess;
	}

	private static CloseableHttpClient buildHttpClient() {
		RequestConfig requestConfig = RequestConfig.custom().setConnectTimeout(5 * 1000).build();
		return HttpClientBuilder.create().setDefaultRequestConfig(requestConfig).build();
	}
	
	public static boolean isProcAuto(Long prUserId){ // O processamento foi feito de forma automática
		return prUserId.intValue() == ConstantEmap.INTEGRADOR_ID;
	}
	
	public static Date getDataReferencia() {
		return DateTime.now().minusSeconds(ConstantEmap.ATIVACAO_SEC_AGO).toDate();
	}

}
