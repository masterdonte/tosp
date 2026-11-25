package tosp.plugin.celulose.kernel.vinculonotanavio.activity;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.beanio.stream.csv.CsvReader;
import org.springframework.web.multipart.MultipartFile;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.celulose.kernel.vinculonotanavio.model.VinculoNotaNavioDTO;
import tosp.plugin.celulose.kernel.vinculonotanavio.model.VinculoNotaNavioSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimentoSpecification;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.activity.ManutenirNotaFiscalTaskActivity;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscal;

@SuppressWarnings("rawtypes")
public class ProcessarVinculoNotasTaskActivity  extends CoTaskActivity {

	private ManutenirVinculoNotaNavioTaskActivity aVinculoNotaNavioTaskActivity;
	private ManutenirNotaFiscalTaskActivity aManutenirNotaFiscalTaskActivity;
	private VinculoNotaNavioSpecification aVinculoNotaNavioSpecification;	
	private NavioMovimentoSpecification aNavioMovimentoSpecification;
	private CoQueryObject aCoQueryObject;
	private VinculoNotaNavioDTO aVinculoNotaNavioDTO;
	private MultipartFile aArquivoCsv;
	private List<String> aListaNotas;

	public ProcessarVinculoNotasTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aVinculoNotaNavioTaskActivity = new ManutenirVinculoNotaNavioTaskActivity(prCoContextExecution, prTransactionName);
		aManutenirNotaFiscalTaskActivity = new ManutenirNotaFiscalTaskActivity(prCoContextExecution, prTransactionName);		
		aVinculoNotaNavioSpecification = new VinculoNotaNavioSpecification(prCoContextExecution, prTransactionName);	
		aNavioMovimentoSpecification= new NavioMovimentoSpecification(prCoContextExecution, prTransactionName);
		aListaNotas = new ArrayList<String>();
	}

	@Override
	protected boolean preConditional() {
		List<VinculoNotaNavioDTO> lColVinculoNotasDTO = aCoQueryObject.fromType(VinculoNotaNavioDTO.class);		
		if(lColVinculoNotasDTO.isEmpty())
			aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		
		if(withError()) return false;		
		aVinculoNotaNavioDTO = lColVinculoNotasDTO.get(0);		
		processarArquivo();	
		return !withError();
	}
	
	@Override
	protected boolean semantic() {
		
		Long lPortoIdDestino=null;
		Long lPortoIdOrigem=null;
		NavioMovimento lNavioMovimento =aNavioMovimentoSpecification.findById(aVinculoNotaNavioDTO.getNavioMovimentoId());
		if (lNavioMovimento !=null) {
			lPortoIdDestino = lNavioMovimento.getPortoIdPro();
			lPortoIdOrigem = 3311L; //Porto do Itaqui
		}
		for(int i = 1 ; i < aListaNotas.size() ; i ++) {
			List<NotaFiscal> lColNotas = aVinculoNotaNavioSpecification.findNotaComEntrada(aListaNotas.get(i));
			
			if(lColNotas.isEmpty()) {
				aCoMessageList.add(aCoLocalization.getMessage("erroNotaFiscalNaoEncontradaArquivo", KDType.kdError, aListaNotas.get(i), String.valueOf(i+1) ));
				return false;
			}
						
			for(NotaFiscal nota : lColNotas) {													
				salvarRegistroVinculoNota(nota);				
				if(withError()) break;			
				atualizarNotaFiscal(nota,lPortoIdOrigem, lPortoIdDestino);				
				if(withError()) break;
			}
			
			if(withError()){
				aCoMessageList.add(aCoLocalization.getMessage("ErroProcessamentoArquivoLinha", KDType.kdError, String.valueOf(i+1)));
				return false;
			}			
		}
		return !withError();
	}
	
	private void salvarRegistroVinculoNota(NotaFiscal prNota) {
		aVinculoNotaNavioDTO.setNotaFiscalId(prNota.getId());
		aVinculoNotaNavioDTO.setNroNotaFiscal(prNota.getNroGrupo());
		aVinculoNotaNavioDTO.setTransporteMovimentoId(prNota.getTransporteMovimentoId());
		aVinculoNotaNavioDTO.setOcorrencia(CoDateUtils.toDateTimeString(new Date(), getLocale()));
        if (!aVinculoNotaNavioTaskActivity.Do(aVinculoNotaNavioDTO, KDPersistence.kdInsert))
            this.aCoMessageList.addList(aVinculoNotaNavioTaskActivity.aCoMessageList);
	}
	
	private void atualizarNotaFiscal(NotaFiscal prNotaFiscal, Long pPortoIdOrigem, Long pPortoIdDestino) {
		prNotaFiscal.setTransporteMovimentoId(aVinculoNotaNavioDTO.getNavioMovimentoId());
		prNotaFiscal.setPortoIddfi(pPortoIdDestino);
		prNotaFiscal.setPortoId(pPortoIdOrigem);
		
        if (!aManutenirNotaFiscalTaskActivity.Do(prNotaFiscal, KDPersistence.kdUpdate))
            this.aCoMessageList.addList(aManutenirNotaFiscalTaskActivity.aCoMessageList);
    }
	
	private void processarArquivo() {
		String[] read;
		int linha = 1;
		try {			
			InputStream lInputStream = aArquivoCsv.getInputStream();
			CsvReader lCsvReader = new CsvReader(new InputStreamReader(lInputStream));			
			while ((read = lCsvReader.read()) != null) {
				aListaNotas.add(read[0]);
				linha ++;
			}
		} catch (IOException e) {
			aCoMessageList.add(aCoLocalization.getMessage("ErroProcessamentoArquivoLinha", KDType.kdError, String.valueOf(linha)));
			e.printStackTrace();
		}
	}

	public void Do(MultipartFile prArquivoCsv ,CoQueryObject prCoQueryObjectDynamic){
		aArquivoCsv = prArquivoCsv;
		aCoQueryObject = prCoQueryObjectDynamic;
		action(aTransactionName);
	}
	
}