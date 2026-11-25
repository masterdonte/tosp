package tosp.plugin.programacaonavio.kernel.planoatracacao.activity;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.beanio.stream.csv.CsvReader;
import org.springframework.web.multipart.MultipartFile;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.PlanoAtracacao;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.PlanoAtracacaoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;

public class ProcessarCsvAtualizacaoTaskActivity extends CoTaskActivity {

	private MultipartFile aCsvAtualizacao;
	private ManutenirPlanoAtracacaoTaskActivity aPlanoAtracacaoTaskActivity;
	private PlanoAtracacaoSpecification aPlanoAtracacaoSpecification;
	private FluxoGrupoSpecification aFluxoGrupoSpecification;

	public ProcessarCsvAtualizacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aPlanoAtracacaoTaskActivity = new ManutenirPlanoAtracacaoTaskActivity(prCoContextExecution, prTransactionName);
		aPlanoAtracacaoSpecification = new PlanoAtracacaoSpecification(prCoContextExecution, prTransactionName);
		aFluxoGrupoSpecification = new FluxoGrupoSpecification(prCoContextExecution, prTransactionName);
	}

	public void Do(MultipartFile prCsvAtualizacao) {
		aCsvAtualizacao = prCsvAtualizacao;
		action(aTransactionName);		
	}
	
	@Override
	protected boolean preConditional() {
		if(aCsvAtualizacao == null)
			aCoMessageList.add(aCoLocalization.getMessage("ArquivoNaoEncontrado", KDType.kdError));		
		return super.preConditional();
	}
	
	@Override
	protected boolean semantic() {
		processarArquivo();
		//aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Erro generico"));
		return super.semantic();
	}
	
	private void processarArquivo() {
		String[] read;
		int linha = 0;
		try {			
			InputStream lInputStream = aCsvAtualizacao.getInputStream();
			CsvReader lCsvReader = new CsvReader(new InputStreamReader(lInputStream));			
			while ((read = lCsvReader.read()) != null) {
				if(++linha == 1) continue;//pulando o cabeçalho
				atualizarPlanoAtracacao(read);
				if(withError()) break;
			}
		} catch (Exception e) {
			aCoMessageList.add(aCoLocalization.getMessage("ErroProcessamentoArquivoLinha", KDType.kdError, String.valueOf(linha)));
			e.printStackTrace();
		}
	}

	private void atualizarPlanoAtracacao(String[] prArray) throws ParseException  {		
		SimpleDateFormat lFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		
		long lPlanoId = Long.parseLong(prArray[0]);
		Date lNor = lFormat.parse(prArray[1]);
		Date lProntidao = lFormat.parse(prArray[2]);
		Date lETB = lFormat.parse(prArray[3]);
		Date lETS = lFormat.parse(prArray[4]);
		String lStrFluxoGrupo = "B" + prArray[5];

		PlanoAtracacao lPlano = aPlanoAtracacaoSpecification.findById(lPlanoId);
		FluxoGrupo lFluxoGrupo = aFluxoGrupoSpecification.findByUniqueField("nome", lStrFluxoGrupo );
		
		if(lFluxoGrupo == null) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Fluxo Grupo " + lStrFluxoGrupo + " inválido."));
			return;
		}
		
		lPlano.setNor(lNor);
		lPlano.setProntidao(lProntidao);
		lPlano.setEtb(lETB);
		lPlano.setEts(lETS);
		lPlano.setFluxoGrupoPrevId(lFluxoGrupo.getId());

		aCoContextExecution.put(ConstantEmap.TASK_PLANO_ATRACACAO_AUTO, true); //NAO GERAR EMAIL QUANDO O PLANO FOR GERADO AUTOMATICAMENTE
		
		if (!aPlanoAtracacaoTaskActivity.Do(lPlano, KDPersistence.kdUpdate)) {
			this.aCoMessageList.addList(aPlanoAtracacaoTaskActivity.aCoMessageList);		
			return;
		}
	}

}