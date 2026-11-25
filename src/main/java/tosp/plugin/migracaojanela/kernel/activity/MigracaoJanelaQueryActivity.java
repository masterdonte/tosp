package tosp.plugin.migracaojanela.kernel.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoQueryActivity;
import tosp.foundation.core.kernel.coaggregate.CoAggregate;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.migracaojanela.kernel.model.MigracaoJanela;
import tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaDTO;
import tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaResourceDTO;
import tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaSpecification;
import tosp.product.alm.management.age.kernel.transportebuffer.model.TransporteBuffer;
import tosp.product.alm.management.age.kernel.transportebuffer.model.TransporteBufferDTO;
import tosp.product.alm.management.age.kernel.transportebuffer.model.TransporteBufferResourceDTO;

public class MigracaoJanelaQueryActivity extends CoQueryActivity<MigracaoJanela, MigracaoJanelaDTO, MigracaoJanelaSpecification, MigracaoJanelaResourceDTO> {

		private KDQuery aQuery;
		private List<?> aResultList;

		public enum KDQuery {
			findVeiculosJanela
		}

		public MigracaoJanelaQueryActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
			super(prCoContextExecution, prTransactionName, MigracaoJanela.class, MigracaoJanelaDTO.class, MigracaoJanelaSpecification.class, MigracaoJanelaResourceDTO.class);
		}
		
		@Override
		protected boolean preConditional() {
			return super.preConditional();
		}

		protected boolean semantic() {
			if (aQuery.equals(KDQuery.findVeiculosJanela)) {
				aResultList = aSpecification.findVeiculosByJanela(aCoQueryObjectDynamic);				
			}
			return !aCoMessageList.withError();
		}

		public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic, KDQuery prKDQuery) {
			this.aCoQueryObjectDynamic = prCoQueryObjectDynamic;
			this.aQuery = prKDQuery;
			return action(aTransactionName);
		}

		/* this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		 * Dá null pointer exception ao utilizar o aCoLocalization na query... 
		 * Tem que instanciar para utilizar... estranho, ja que nas tasks nao eh preciso
		 */		
		
		@Override
		public String getResult() {		
			String lResult = CoJSON.toJSON(this.aCoMessageList);			
			if (!this.aCoMessageList.withError()) {
				if(aQuery.equals(KDQuery.findVeiculosJanela)){					
					lResult = getResultTransporteMovimento();
				}			
			}		
			return lResult;			
		}

		@SuppressWarnings({"unchecked"})
		private String getResultTransporteMovimento() {
			List<TransporteBuffer> list = (List<TransporteBuffer>) aResultList;
			CoAggregate<TransporteBuffer> lCoAggregate = new CoAggregate<TransporteBuffer>(list);
			TransporteBufferResourceDTO lCoResourceDTO = new TransporteBufferResourceDTO(new TransporteBufferDTO(), aCoContextExecution, aTransactionName);
			return lCoResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
		}		
}
