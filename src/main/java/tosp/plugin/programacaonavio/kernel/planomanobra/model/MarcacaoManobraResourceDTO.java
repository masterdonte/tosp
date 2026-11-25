package tosp.plugin.programacaonavio.kernel.planomanobra.model;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.plugin.comun.generic.empresa.model.Empresa;
import tosp.plugin.comun.generic.empresa.model.EmpresaObjeto;
import tosp.plugin.comun.generic.empresa.model.EmpresaObjetoSpecification;
import tosp.plugin.comun.generic.empresa.model.EmpresaSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

public class MarcacaoManobraResourceDTO extends CoResourceDTO {

    private EmpresaObjetoSpecification aEmpresaObjetoSpecification = null;
    private EmpresaSpecification aEmpresaSpecification = null;
    private PedidoAtracacaoSpecification aPedidoAtracacaoSpecification = null;
    private OperacaoModalSpecification aOperacaoModalSpecification = null;
    private NavioSpecification aNavioSpecification = null;
    private FluxoGrupoSpecification aFluxoGrupoSpecification = null;
    private CoLocalizationManager aCoLocalization = null;
    
   

    public MarcacaoManobraResourceDTO(MarcacaoManobraDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aEmpresaObjetoSpecification = new EmpresaObjetoSpecification(prCoContextExecution, prTransactionName);
        aEmpresaSpecification = new EmpresaSpecification(prCoContextExecution, prTransactionName);
        aPedidoAtracacaoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
        aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
        aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
        aFluxoGrupoSpecification = new FluxoGrupoSpecification(prCoContextExecution, prTransactionName);
        aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
    }

    @Override
    public void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        MarcacaoManobraDTO lDTO = (MarcacaoManobraDTO) prCoEntityDTO;

        EmpresaObjeto lPratico = aEmpresaObjetoSpecification.findById(lDTO.getPraticoId());
        PedidoAtracacao lPedidoAtracacao = aPedidoAtracacaoSpecification.findById(lDTO.getPedidoAtracacaoId());
        Navio lNavio = aNavioSpecification.findById(lPedidoAtracacao.getNavioId());
        
        lDTO.setViewestado(aCoLocalization.getMessage(lDTO.getEstado().name()).astMessage.toUpperCase());
        lDTO.setViewtipoManobra(aCoLocalization.getMessage(lDTO.getTipoManobra().name()).astMessage.toUpperCase());
        lDTO.setViewpraticoId(lPratico != null ? lPratico.getNome() : "");
        lDTO.setViewpedidoAtracacaoId(CoDateUtils.toDateString(lPedidoAtracacao.getEta(), getLocale()) + " - " + lNavio.getNome());
        
        lDTO.setViewfluxoGrupoId("---");
        if(lDTO.getOperacaoNavioId() != null) { //Se tiver operacaomodal melhor atribuir o fluxogrupo daqui uma vez que pode ter existido realocação de fluxo
        	OperacaoModal lOperacao = aOperacaoModalSpecification.findById(lDTO.getOperacaoNavioId());
        	FluxoGrupo lFluxoGrupo = aFluxoGrupoSpecification.findById(lOperacao.getFluxoGrupoId());
            lDTO.setViewfluxoGrupoId(lFluxoGrupo.getNome());
        }

        if (lDTO.getFluxoGrupoDestinoId() != null) {
            FluxoGrupo lFluxoGrupo = aFluxoGrupoSpecification.findById(lDTO.getFluxoGrupoDestinoId());
            lDTO.setViewfluxoGrupoDestinoId(lFluxoGrupo != null ? lFluxoGrupo.getNome() : "");
        }
        
        if(lDTO.getTipoCancelamento() != null) {        
        	MarcacaoManobraSpecification lSpec = new MarcacaoManobraSpecification(aCoContextExecution, aTransactionName);
			List<TipoCancelamento> tipos = lSpec.findTipoCancelamento(lDTO.getTipoCancelamento());
			
        	lDTO.setViewtipoCancelamento(tipos.get(0).getNome());
        }
        
        if(lDTO.getPosicaoDirecaoProa() != null){
        	 lDTO.setViewposicaoDirecaoProa(aCoLocalization.getMessage(lDTO.getPosicaoDirecaoProa().name()).astMessage.toUpperCase());
        }
                
        if(lDTO.getPosicaoDirecaoPopa() != null){
        	lDTO.setViewposicaoDirecaoPopa(aCoLocalization.getMessage(lDTO.getPosicaoDirecaoPopa().name()).astMessage.toUpperCase());
        } 
        
        Empresa lEmpresa = aEmpresaSpecification.findById(lDTO.getEmpresaAmarracaoId());
        
        if (lEmpresa != null) {
        	lDTO.setViewempresaAmarracaoId(lEmpresa.getNome());
        }
    }

}