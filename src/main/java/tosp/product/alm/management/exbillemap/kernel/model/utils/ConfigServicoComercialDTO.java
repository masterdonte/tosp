package tosp.product.alm.management.exbillemap.kernel.model.utils;

import java.math.BigDecimal;

public class ConfigServicoComercialDTO{

    private Long servicoComercialId;
    private Long servicoFinanceiroId;
    private String constante;

    public Long getServicoComercialId() {
        return servicoComercialId;
    }

    public void setServicoComercialId(BigDecimal servicoComercialId) {
        this.servicoComercialId = servicoComercialId.longValue();
    }

    public Long getServicoFinanceiroId() {
        return servicoFinanceiroId;
    }

    public void setServicoFinanceiroId(BigDecimal servicoFinanceiroId) {
        this.servicoFinanceiroId = servicoFinanceiroId.longValue();
    }

    public String getConstante() {
        return constante;
    }

    public void setConstante(String constante) {
        this.constante = constante;
    }
}