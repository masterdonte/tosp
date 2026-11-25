package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import tosp.common.aft.kernel.arquivo.activity.DownloadArquivoTaskActivity;
import tosp.common.aft.kernel.arquivo.activity.GravarArquivoTaskActivity;
import tosp.common.aft.kernel.arquivo.model.Arquivo;
import tosp.common.aft.kernel.arquivo.model.ArquivoDTO;
import tosp.common.aft.kernel.arquivo.model.ArquivoSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDAcaoArquivo;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ArquivoPedidoAtracacao.KDSigilo;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ArquivoPedidoAtracacaoDTO;

public class GravarArquivoPedidoTaskActivity extends CoTaskActivity {

    private ManutenirArquivoPedidoAtracacaoTaskActivity aArquivoPedidoTaskActivity;
    private DownloadArquivoTaskActivity aDownloadArquivoTaskActivity;
    private GravarArquivoTaskActivity aGravarArquivoTask;
    private CoQueryObject aCoQueryObject;
    private KDAcaoArquivo aAcaoArquivo;
    private MultipartFile aAnexo;
    private ArquivoPedidoAtracacaoDTO aArquivoPedidoAtracacaoDTO;
    private Arquivo aArquivo;
    private ArquivoSpecification aArquivoSpecification;

    public GravarArquivoPedidoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);
        this.aArquivoSpecification = new ArquivoSpecification(prCoContextExecution, prTransactionName);
        this.aArquivoPedidoTaskActivity = new ManutenirArquivoPedidoAtracacaoTaskActivity(prCoContextExecution, prTransactionName);
        this.aDownloadArquivoTaskActivity = new DownloadArquivoTaskActivity(prCoContextExecution, prTransactionName);
        this.aGravarArquivoTask = new GravarArquivoTaskActivity(prCoContextExecution, prTransactionName);
    }

    @Override
    protected boolean prepareTask() {

        if (KDAcaoArquivo.KdUpload.equals(aAcaoArquivo)) {
            List<ArquivoPedidoAtracacaoDTO> lArquivoPedidoAtracacaoDTO = aCoQueryObject.fromType(ArquivoPedidoAtracacaoDTO.class);
            aArquivoPedidoAtracacaoDTO = lArquivoPedidoAtracacaoDTO.get(0);
            if(aArquivoPedidoAtracacaoDTO.getSigilo() == null) {
            	aArquivoPedidoAtracacaoDTO.setSigilo(KDSigilo.kdPublico);
            }
        }

        if (KDAcaoArquivo.KdDownload.equals(aAcaoArquivo)) {
            List<ArquivoPedidoAtracacaoDTO> lListArquivoPedidoAtracacaoDTO = aCoQueryObject.fromType(ArquivoPedidoAtracacaoDTO.class);

            if (lListArquivoPedidoAtracacaoDTO.isEmpty()) {
                this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
            } else {
                ArquivoPedidoAtracacaoDTO lArquivoPedidoAtracacaoDTO = lListArquivoPedidoAtracacaoDTO.get(0);

            
                aArquivo = this.aArquivoSpecification.findById(lArquivoPedidoAtracacaoDTO.getArquivoId());
            }

            if (!withError() && aArquivo == null) {
                this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
            }
        }

        return !withError();
    }

    @Override
    protected boolean semantic() {

        if (KDAcaoArquivo.KdUpload.equals(aAcaoArquivo)) {
            // File fileCsv = this.gerarArquivoCsvTemporario(this.arquivo);

            InputStream inputStream = null;
            try {
                inputStream = this.aAnexo.getInputStream();
            } catch (IOException e) {
                e.printStackTrace();
            }

            ArquivoDTO lArquivoDTO = new ArquivoDTO();

            lArquivoDTO.setViewarquivoTipoId("ANEXOSPEDIDOATRACACAO");
            lArquivoDTO.setNome(this.aAnexo.getOriginalFilename());

            if (!aGravarArquivoTask.Do(inputStream, lArquivoDTO)) {
                this.aCoMessageList.addAll(aGravarArquivoTask.aCoMessageList);
            } else {
                Arquivo lArquivo = aGravarArquivoTask.getArquivo();
                aArquivoPedidoAtracacaoDTO.setArquivoId(lArquivo.getId());

                if (!aArquivoPedidoTaskActivity.Do(aArquivoPedidoAtracacaoDTO, KDPersistence.kdInsert)) {
                    this.aCoMessageList.addAll(aArquivoPedidoTaskActivity.aCoMessageList);
                }

            }
        }

        if (KDAcaoArquivo.KdDownload.equals(aAcaoArquivo)) {
            if (!aDownloadArquivoTaskActivity.Do(aArquivo)) {
                this.aCoMessageList.addAll(aDownloadArquivoTaskActivity.aCoMessageList);
            }

        }

        return super.semantic();
    }

    public boolean Do(MultipartFile prAnexo, KDAcaoArquivo prAcao, CoQueryObject aCoQueryObject) {
        this.aAcaoArquivo = prAcao;
        this.aAnexo = prAnexo;
        this.aCoQueryObject = aCoQueryObject;
        return action(aTransactionName);
    }

    @Override
    public String getResult() {
        String lResult = super.getResult();

        if (KDAcaoArquivo.KdUpload.equals(aAcaoArquivo) && !this.aCoMessageList.withError()) {
            lResult = aArquivoPedidoTaskActivity.getResult();
        }

        if (KDAcaoArquivo.KdDownload.equals(aAcaoArquivo) && !this.aCoMessageList.withError()) {
            lResult = aDownloadArquivoTaskActivity.getResult();
        }

        return lResult;
    }

}
