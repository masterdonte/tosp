package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuaria;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuaria.KDParametroTarifa;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuariaSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ExGrupoTarifa;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.TarifaPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.TarifaPedidoAtracacaoSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte.KDClasse;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal.KDFinalidade;

public class GerarValidarTarifarioTaskActivity extends CoTaskActivity {

	private final static String aFilter = PedidoAtracacao.class.getSimpleName();

	private NavioSpecification aNavioSpec = null;
	private TarifaPortuariaSpecification aTarifaPortuariaSpec = null;
	private PedidoAtracacaoSpecification aPedidoAtracacaoSpec = null;
	private TarifaPedidoAtracacaoSpecification aTarifaPedidoAtracacaoSpec = null;
	private ManutenirTarifaPedidoAtracacaoTaskActivity aTarifaPedidoTaskActivity = null;

	private CoQueryObjectDynamic aCQOD;
	private PedidoAtracacao aPedidoAtracacao;
	private Set<ExGrupoTarifa> aColTarifasNew;
	private List<ItemPedidoAtracacao> aItensPedido;
	private List<TarifaPortuaria> aTarifasPortuarias;

	public GerarValidarTarifarioTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aNavioSpec = new NavioSpecification(prCoContextExecution, prTransactionName);
		aPedidoAtracacaoSpec = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
		aTarifaPortuariaSpec = new TarifaPortuariaSpecification(prCoContextExecution, prTransactionName);
		aTarifaPedidoAtracacaoSpec = new TarifaPedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
		aTarifaPedidoTaskActivity = new ManutenirTarifaPedidoAtracacaoTaskActivity(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		Long lPedidoAtracacaoId = aCQOD.getAsLong(aFilter, "pedidoAtracacaoId");
		if(lPedidoAtracacaoId == null || (aPedidoAtracacao = aPedidoAtracacaoSpec.findById(lPedidoAtracacaoId)) == null ) {
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		}
		return !withError();
	}

	@Override
	protected boolean preConditional() {
		Navio lNavio = aNavioSpec.findById(aPedidoAtracacao.getNavioId());
		aItensPedido = aPedidoAtracacaoSpec.findItensDoPedidoAtracacao(aPedidoAtracacao.getId(), null);
		KDFinalidade lObjetivo = aPedidoAtracacao.getObjetivoAtracacao();
		KDClasse lEmbarcacao = lNavio.getClasse();
		KDCarga lCarga = null;
		if(!aItensPedido.isEmpty()) {
			lCarga = aItensPedido.get(0).getCarga();
		}
		aTarifasPortuarias = aTarifaPortuariaSpec.findTarifasByItemParams(lEmbarcacao, lObjetivo, lCarga);
		return !withError();
	}

	@Override
	protected boolean semantic() {
		gerarTarifas();
		return !withError();
	}

	private void gerarTarifas() {
		List<TarifaPedidoAtracacao> lColTemp = aTarifaPedidoAtracacaoSpec.findByField("pedidoAtracacaoId", aPedidoAtracacao.getId());
		List<ExGrupoTarifa> lColTarifasOld = ExGrupoTarifa.getListFromTarifaPedido(lColTemp);
		aColTarifasNew = new HashSet<ExGrupoTarifa>();
		
		for (TarifaPortuaria tarifa : aTarifasPortuarias) {
			if(tarifa.getParametroTarifa().equals(KDParametroTarifa.kdNavio))
				processarTarifasNavio(tarifa);
			
			if(tarifa.getParametroTarifa().equals(KDParametroTarifa.kdCliente))
				processarTarifasCliente(tarifa);
			
			if(tarifa.getParametroTarifa().equals(KDParametroTarifa.kdMercadoria))
				processarTarifasMercadoria(tarifa);
		}
		
		Set<ExGrupoTarifa> lColExcluir = new HashSet<>(lColTarifasOld);
		Set<ExGrupoTarifa> lColInserir = new HashSet<>(aColTarifasNew);
		
		lColInserir.removeAll(lColTarifasOld);
		lColExcluir.removeAll(aColTarifasNew);
		
		for(ExGrupoTarifa gt : lColInserir) {
			TarifaPedidoAtracacao lNewTarifa = new TarifaPedidoAtracacao(gt.getTarifaId(), gt.getClienteId(), gt.getPedidoId(), gt.getItemPedidoId());
			if (!aTarifaPedidoTaskActivity.Do(lNewTarifa, KDPersistence.kdInsert)) {
	            this.aCoMessageList.addList(aTarifaPedidoTaskActivity.aCoMessageList);
			}
		}
		
		if(withError()) return;
		
		aTarifaPedidoAtracacaoSpec.deleteTarifasPedidoByIds(ExGrupoTarifa.getIdsFromList(lColExcluir));
	}

	private void processarTarifasMercadoria(TarifaPortuaria taf) {
		for(ItemPedidoAtracacao item : aItensPedido) {
			Long lResponsavelId = getResponsavelId(taf, item.getObjetoClienteId());
			aColTarifasNew.add(new ExGrupoTarifa(null, taf.getId(), aPedidoAtracacao.getId(), lResponsavelId, item.getId()));
		}
	}

	private void processarTarifasCliente(TarifaPortuaria taf) {
		List<OrganizacaoOperacional> lColClientes = aPedidoAtracacaoSpec.findClientesItemPedido(aCQOD);
		for(OrganizacaoOperacional lCliente : lColClientes) {
			Long responsavelId = getResponsavelId(taf, lCliente.getId());
			aColTarifasNew.add(new ExGrupoTarifa(null, taf.getId(), aPedidoAtracacao.getId(), responsavelId, null));
		}
	}

	private void processarTarifasNavio(TarifaPortuaria taf) {
		Long clienteId = getResponsavelId(taf, null);
		aColTarifasNew.add(new ExGrupoTarifa(null, taf.getId(), aPedidoAtracacao.getId(), clienteId, null));
	}

	private Long getResponsavelId(TarifaPortuaria prTarifa, Long prOOId) {
		Long lResponsavelId = null;
		switch(prTarifa.getResponsavelDefault()) {
			case AGENCIA:
				lResponsavelId = aPedidoAtracacao.getAgenciaId();
				break;
			case CARRIER:
				lResponsavelId = aPedidoAtracacao.getArmadorId();
				break;
			case CLIENTE:
			case OPERADORMODAL:
				lResponsavelId = prOOId;
				break;
			default: 
				lResponsavelId = prOOId;
				break;
		}
		return lResponsavelId;
	}

	public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		aCQOD = prCoQueryObjectDynamic;
		return action(aTransactionName);
	}

	public boolean Do(Long prPedidoAtracacaoId) {
		aCQOD = new CoQueryObjectDynamic();
		aCQOD.addFilterField(aFilter, "pedidoAtracacaoId", prPedidoAtracacaoId);
		return action(aTransactionName);
	}
}
