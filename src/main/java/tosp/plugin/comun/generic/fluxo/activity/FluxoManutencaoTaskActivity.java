package tosp.plugin.comun.generic.fluxo.activity;

import java.util.Date;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.fluxo.model.FluxoManutencao;
import tosp.plugin.comun.generic.fluxo.model.FluxoManutencaoDTO;
import tosp.plugin.comun.generic.fluxo.model.FluxoManutencaoResourceDTO;
import tosp.plugin.comun.generic.fluxo.model.FluxoManutencaoSpecification;

public class FluxoManutencaoTaskActivity extends
        CoMaintainTaskActivity<FluxoManutencao, FluxoManutencaoDTO, FluxoManutencaoSpecification, CoResource, FluxoManutencaoResourceDTO> {

    public FluxoManutencaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {

        super(prCoContextExecution, prTransactionName, FluxoManutencao.class, FluxoManutencaoDTO.class, FluxoManutencaoSpecification.class,
                CoResource.class, FluxoManutencaoResourceDTO.class);
    }

    @Override
    protected boolean preConditional() {
        Date lDataAtual = new Date();

        // Ao realizar o cadastro do fluxo de manutenção
        // a data inicial não pode ser menor que a data atual
        if (KDPersistence.kdInsert.equals(aKDPersistence)) {
            if (aEntity.getInicio().before(lDataAtual))
                aCoMessageList.add(aCoLocalization.getMessage("erroDataInicialAntesDaDataAtual", KDType.kdError));
        }

        // A data inicial não pode ser antes da data atual
        if ((KDPersistence.kdInsert.equals(aKDPersistence) || KDPersistence.kdUpdate.equals(aKDPersistence))) {

            // A data de termino não pode ser inferior a data atual
            if (aEntity.getTermino() != null)
                if (aEntity.getTermino().before(lDataAtual))
                    aCoMessageList.add(aCoLocalization.getMessage("erroDataTerminoAntesDaDataAtual", KDType.kdError));

            Date lTermino = (aEntity.getTermino() == null) ? aEntity.getTerminoPrevisto() : aEntity.getTermino();
            // Verificando se o terminoPrevisao/termino é depois do inicio
            if (aEntity.getInicio().after(lTermino)) {
                aCoMessageList.add(aCoLocalization.getMessage("erroPeriodoDeDatasInvalido", KDType.kdError));
            }

            List<FluxoManutencao> lcoFluxoManutencao = aSpecification.findByConflitoDatas(aEntity.getFluxoGrupoId(), aEntity.getInicio(),
                    lTermino);
            if (!lcoFluxoManutencao.isEmpty()) {
                if (KDPersistence.kdInsert.equals(aKDPersistence)
                        || (KDPersistence.kdUpdate.equals(aKDPersistence) && !lcoFluxoManutencao.get(0).getId().equals(aEntity.getId())))
                    aCoMessageList.add(aCoLocalization.getMessage("erroDatasConflitantes", KDType.kdError));
            }

            // Ao realizar um update
            if (KDPersistence.kdUpdate.equals(aKDPersistence)) {
                FluxoManutencao lFluxoManutencao = aSpecification.findById(aEntity.getId());

                if (!aEntity.getInicio().equals(lFluxoManutencao.getInicio()) && lFluxoManutencao.getInicio().before(lDataAtual))
                    aCoMessageList.add(aCoLocalization.getMessage("erroMudarDataInicio", KDType.kdError));

                // Aqui verifico se esta atualizando e terminando o fluxo de manutenção
                if (KDPersistence.kdUpdate.equals(aKDPersistence) && aEntity.getTermino() != null) {

                    // SE não começou não posso terminar
                    if (!aSpecification.findByJaComecou(aEntity.getId())) {

                        aCoMessageList.add(aCoLocalization.getMessage("erroFluxoManutencaoNaoComecou", KDType.kdError));

                    }

                    Date lterminoprevisto = aEntity.getTerminoPrevisto();

                    Date lAmanha = new Date(lterminoprevisto.getTime() + (1000 * 60 * 60 * 24));

                    // Só pode finalizar ate um dia depois da data de terminoPrevisao
                    if (!aEntity.getTermino().before(lAmanha)) {

                        aCoMessageList.add(aCoLocalization.getMessage("erroFinalizarFluxoComMaisDeUmDiaDoTerminoPrevisto", KDType.kdError));

                    }

                }
            }
        }

        // Não se pode exlcuir uma manutenção finalizada ou que já começou
        if (KDPersistence.kdDelete.equals(aKDPersistence)) {
            if ((aEntity.getTermino() != null || aEntity.getInicio().before(lDataAtual)))
                aCoMessageList.add(aCoLocalization.getMessage("erroExcluirFluxoManuFinalizado", KDType.kdError));
        }

        return !withError();
    }

    /*
     * do ponto de entrada
     * 
     * prepare prepara a entidade
     * 
     * precondicional - verifica se a entidade esta correta
     * 
     * semantic regras de negocios
     * 
     * pos conditional - quando chama tarefas de outra entidade
     * 
     * Observação se der erro o rollback vai ate aqui!
     * 
     * after task - é uma transação separada da transaçao que envolve os metodos do, prepare, precondicional,semantic e pos condicional.
     */

}
