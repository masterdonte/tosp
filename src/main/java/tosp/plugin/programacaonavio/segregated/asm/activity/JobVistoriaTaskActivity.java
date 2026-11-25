package tosp.plugin.programacaonavio.segregated.asm.activity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmapSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDEntidade;
import tosp.product.alm.nucleus.segregated.bloqueio.activity.ManutenirBloqueioTaskActivity;
import tosp.product.alm.nucleus.segregated.bloqueio.model.Bloqueio;
import tosp.product.alm.nucleus.segregated.bloqueio.model.Bloqueio.KDOrigem;
import tosp.product.alm.nucleus.segregated.bloqueio.model.BloqueioMotivo;

public class JobVistoriaTaskActivity extends CoTaskActivity {

    private VistoriaEmapSpecification aVistoriaEmapSpecification;
    private ManutenirBloqueioTaskActivity aManutenirBloqueioTaskActivity;
    private List<BigDecimal> alistaBloqueio;
    private List<BigDecimal> alistaDesbloqueio;
    private BloqueioMotivo aBloqueioMotivo;

    public JobVistoriaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);

        aManutenirBloqueioTaskActivity = new ManutenirBloqueioTaskActivity(prCoContextExecution, prTransactionName);
        aVistoriaEmapSpecification = new VistoriaEmapSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    protected boolean preConditional() {
    	aBloqueioMotivo = aVistoriaEmapSpecification.findBloqueioMotivo();
        alistaBloqueio = aVistoriaEmapSpecification.findByVeiculosParaBloqueio(aBloqueioMotivo.getId());
        alistaDesbloqueio = aVistoriaEmapSpecification.findByVeiculosParaDesbloqueio(aBloqueioMotivo.getId());  
        return !withError();
    }

    @Override
    protected boolean semantic() {

        for (int i = 0; i < alistaBloqueio.size() && i <= 50; i++) {

            Bloqueio lBloqueio = new Bloqueio();
            
            lBloqueio.setBloqueio(new java.util.Date());
            lBloqueio.setBloqueioMotivoId(aBloqueioMotivo.getId());
            lBloqueio.setBloqueioUsuarioId((long) 1);
            lBloqueio.setComentario("BLOQUEIO GERADO AUTOMATICAMENTE POR FALTA DE VISTORIA");
            lBloqueio.setEntidade(KDEntidade.kdTransporte);
            lBloqueio.setEntidadeId(alistaBloqueio.get(i).longValue());
            lBloqueio.setOrigem(KDOrigem.kdSystem);

            if (!aManutenirBloqueioTaskActivity.Do(lBloqueio, KDPersistence.kdInsert)) {
                this.aCoMessageList.addList(aManutenirBloqueioTaskActivity.aCoMessageList);               
                break;
            }
        }
        
        if(withError()) return false;

        for (int i = 0; i < alistaDesbloqueio.size() && i <= 50; i++) {
        	
        	Long lTranporteId = alistaDesbloqueio.get(i).longValue();
            Bloqueio lBloqueio = aVistoriaEmapSpecification.findBloqueioAtivoTransporte(lTranporteId, aBloqueioMotivo.getId());

            if (lBloqueio.isStable()) {

                lBloqueio.setDesbloqueio(new Date());
                lBloqueio.setDesbloqueioUsuarioId(1L);
                
                CoQueryObject lCoQuery = new CoQueryObject();
                lCoQuery.add(lBloqueio);

                if (!aManutenirBloqueioTaskActivity.Do(lCoQuery, KDPersistence.kdUpdate)) {
                    this.aCoMessageList.addList(aManutenirBloqueioTaskActivity.aCoMessageList);
                }
            }
        }

        return super.semantic();
    }

    public boolean Do() {
        return action(aTransactionName);
    }

}
