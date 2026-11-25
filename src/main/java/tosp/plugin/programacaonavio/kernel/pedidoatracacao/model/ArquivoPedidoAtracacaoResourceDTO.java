package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import tosp.common.aft.kernel.arquivo.model.Arquivo;
import tosp.common.aft.kernel.arquivo.model.ArquivoSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;

public class ArquivoPedidoAtracacaoResourceDTO extends CoResourceDTO {

    private ArquivoSpecification aArquivoSpecification = null;

	public ArquivoPedidoAtracacaoResourceDTO(ArquivoPedidoAtracacaoDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aArquivoSpecification  = new ArquivoSpecification(prCoContextExecution, prTransactionName);
    }
    
    @Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {    	
    	super.updateDTO(prCoEntityDTO, prView);
    	
		ArquivoPedidoAtracacaoDTO lDTO = (ArquivoPedidoAtracacaoDTO) prCoEntityDTO;	
		
		lDTO.setViewtipo(lDTO.getTipo() != null ? lDTO.getTipo().toString().toUpperCase() : null);
		lDTO.setViewsigilo(lDTO.getSigilo() != null ? lDTO.getSigilo().toString().toUpperCase() : null);
		Arquivo lArquivo = aArquivoSpecification.findById(lDTO.getArquivoId());
		lDTO.setView(lArquivo.getNome());
    }
}
