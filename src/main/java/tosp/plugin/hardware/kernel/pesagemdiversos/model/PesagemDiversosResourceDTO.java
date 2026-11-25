package tosp.plugin.hardware.kernel.pesagemdiversos.model;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.plugin.hardware.kernel.produtodiversos.model.ProdutoDiversos;
import tosp.plugin.hardware.kernel.produtodiversos.model.ProdutoDiversosSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoTaraTolerancia;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoTaraToleranciaSpecification;

public class PesagemDiversosResourceDTO extends CoResourceDTO {

    private OrganizacaoOperacionalSpecification aOOpecification = null;
    private ProdutoDiversosSpecification aProdutoSpecification = null;
    private UsuarioSpecification aUsuarioSpecification = null;
    private VeiculoTaraToleranciaSpecification aEixosSpecification = null;

    public PesagemDiversosResourceDTO(PesagemDiversosDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);      
        aOOpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
        aProdutoSpecification = new ProdutoDiversosSpecification(prCoContextExecution, prTransactionName);
        aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
        aEixosSpecification   = new VeiculoTaraToleranciaSpecification(prCoContextExecution, prTransactionName);       
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        PesagemDiversosDTO lDTO = (PesagemDiversosDTO) prCoEntityDTO;
        
        if(lDTO.getClienteId() != null) {
        	OrganizacaoOperacional lCliente = aOOpecification.findById(lDTO.getClienteId());
            lDTO.setViewclienteId(lCliente.getNome());
        }
        
        if(lDTO.getPagadorId() != null) {
        	OrganizacaoOperacional lPagador = aOOpecification.findById(lDTO.getPagadorId());
            lDTO.setViewpagadorId(lPagador.getNome());
        }
        
        if(lDTO.getProdutoId() != null) {        	
            ProdutoDiversos lProduto = aProdutoSpecification.findById(lDTO.getProdutoId());
            lDTO.setViewprodutoId(lProduto.getDescricao());
        }
        
        if(lDTO.getCouseridcre() != null && lDTO.getTaraManual() == 1) {        	
            Usuario lUsuario = aUsuarioSpecification.findById(lDTO.getCouseridcre());
            lDTO.setViewoperador(lUsuario.getLogin());
        }
        
        if(lDTO.getCouseridupd() != null && lDTO.getTaraManual() == 0) {        	
            Usuario lUsuario = aUsuarioSpecification.findById(lDTO.getCouseridupd());
            lDTO.setViewoperador(lUsuario.getLogin());
        }
        
        if(lDTO.getEixosId() != null) {        	            
            VeiculoTaraTolerancia lEixos = aEixosSpecification.findById(lDTO.getEixosId());
            lDTO.setVieweixosId(lEixos.getConjunto());            
        }
        
        lDTO.setViewveiculoId(lDTO.getPlaca());
        
    }

}
