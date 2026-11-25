package tosp.plugin.celulose.kernel.viagemtrem.activity;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

import org.apache.commons.lang3.math.NumberUtils;
import org.beanio.stream.csv.CsvParserConfiguration;
import org.beanio.stream.csv.CsvReader;
import org.springframework.web.multipart.MultipartFile;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.product.alm.nucleus.generic.transportes.composicao.activity.ManutenirComposicaoTransporteTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.Composicao;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoSpecification;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporte;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporteDTO;
import tosp.product.alm.nucleus.generic.transportes.trem.activity.ManutenirTremTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.trem.model.Trem;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimento;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimentoSpecification;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremSpecification;

@SuppressWarnings("rawtypes")
public class ProcessarComposicaoTaskActivity extends CoTaskActivity {

	private Trem aTrem;
	private Composicao aComposicao;
	private TremMovimento aTremMovimento;
	private MultipartFile aArquivoCsv;
	private CoQueryObject aCoQueryObject;
	private TremSpecification aTremSpecification;
	private ComposicaoSpecification aComposicaoSpecification;
	private ManutenirTremTaskActivity aManutenirTremTaskActivity;
	private TremMovimentoSpecification aTremMovimentoSpecification;
	private ManutenirComposicaoTransporteTaskActivity aComposicaoTransporteTaskActivity;

	public ProcessarComposicaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aTremSpecification = new TremSpecification(prCoContextExecution, prTransactionName);
		aComposicaoSpecification = new ComposicaoSpecification(prCoContextExecution, prTransactionName);
		aManutenirTremTaskActivity = new  ManutenirTremTaskActivity(prCoContextExecution, prTransactionName);
		aTremMovimentoSpecification = new  TremMovimentoSpecification(prCoContextExecution, prTransactionName);
		aComposicaoTransporteTaskActivity = new  ManutenirComposicaoTransporteTaskActivity(prCoContextExecution, prTransactionName);
	}

	public void Do(MultipartFile prArquivo, CoQueryObject prCoQueryObject) {
		aArquivoCsv = prArquivo;
		aCoQueryObject = prCoQueryObject;
		action(aTransactionName);		
	}

	@Override
	protected boolean preConditional() {
		List<ComposicaoTransporteDTO> lColDTO = aCoQueryObject.fromType(ComposicaoTransporteDTO.class);		
		if (aArquivoCsv == null || lColDTO.isEmpty()) {
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
			return !withError();
		} 
		ComposicaoTransporteDTO lComposicaoTransporteDTO = lColDTO.get(0);       
		aComposicao = aComposicaoSpecification.findById(lComposicaoTransporteDTO.getComposicaoId());
		aTremMovimento = aTremMovimentoSpecification.findById(aComposicao.getTransporteMovimentoId());
		aTrem = aTremSpecification.findById(aTremMovimento.getTransporteId());        
		return super.preConditional();
	}

	@Override
	protected boolean semantic() {
		processarArquivo();		
		return !withError();
	}

	private void processarArquivo() {
		String[] read;
		int linha = 0;
		try {			
			InputStream lInputStream = aArquivoCsv.getInputStream();

			CsvParserConfiguration csvConfig = new CsvParserConfiguration();
			csvConfig.setDelimiter(';');

			CsvReader lCsvReader = new CsvReader(new InputStreamReader(lInputStream), csvConfig);

			while ((read = lCsvReader.read()) != null) {
				if(++linha == 1) continue;//pulando o cabeçalho
				salvarComposicaoTransporte(read);				
				if(withError()) throw new Exception();
			}
		} catch (Exception e) {
			aCoMessageList.add(aCoLocalization.getMessage("ErroProcessamentoArquivoLinha", KDType.kdError, String.valueOf(linha)));
			e.printStackTrace();
		}
	}

	private void salvarComposicaoTransporte(String[] prArray) {		
		String lSequencia     = prArray[0];		
		String lIdentificador = prArray[1];

		if (!NumberUtils.isNumber(lSequencia) || lIdentificador == null) {             
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Dados obrigatórios não definidos na linha"));
			return;             
		}

		Trem lVagao = aTremSpecification.findByUniqueField("identificador", lIdentificador);

		if (lVagao == null) {
			lVagao = new Trem();
			lVagao.setClasse(aTrem.getClasse());
			lVagao.setClasseCarga(aTrem.getClasseCarga());
			lVagao.setNome(lIdentificador);
			lVagao.setIdentificador(lIdentificador);
			lVagao.setPaisId(aTrem.getPaisId());
			lVagao.setTipo(Trem.KDTipo.kdVagao);
			if (!aManutenirTremTaskActivity.Do(lVagao, KDPersistence.kdInsert)) {
				this.aCoMessageList.addAll(aManutenirTremTaskActivity.aCoMessageList);
				return;
			}
		}

		ComposicaoTransporte lComposicaoTransporte = new ComposicaoTransporte();
		lComposicaoTransporte.setComposicaoId(aComposicao.getId());
		lComposicaoTransporte.setTransporteId(lVagao.getId());
		if (!aComposicaoTransporteTaskActivity.Do(lComposicaoTransporte, KDPersistence.kdInsert))
			this.aCoMessageList.addAll(aComposicaoTransporteTaskActivity.aCoMessageList);
	}		
}