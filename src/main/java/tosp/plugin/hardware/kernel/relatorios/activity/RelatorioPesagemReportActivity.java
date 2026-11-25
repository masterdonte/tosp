package tosp.plugin.hardware.kernel.relatorios.activity;

import java.util.List;

import tosp.common.exd.cohesivemechanism.constant.ConstantEXD;
import tosp.common.exd.generic.fontedado.model.FonteDado;
import tosp.common.exd.generic.fontedado.model.FonteDadoSpecification;
import tosp.common.exd.generic.relatorio.model.Relatorio;
import tosp.common.exd.generic.relatorio.model.RelatorioSpecification;
import tosp.common.exd.kernel.extracaodado.activity.ExtrairDadoDASTaskActivity;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coutil.CoUtil;
import tosp.plugin.hardware.kernel.fluxos.model.BilhetePesagem;

public class RelatorioPesagemReportActivity extends ExtrairDadoDASTaskActivity {
	
	private String relatorio;
	private String caminhoArquivo;
	
	public RelatorioPesagemReportActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
	}

    @Override
    protected boolean prepareTask() {
        FonteDadoSpecification lFonteDadoSpecification = new FonteDadoSpecification(aCoContextExecution, aTransactionName);
        this.aHashMap.clear();
        
        this.relatorio = this.aCoQueryObjectDynamic.getAsString(BilhetePesagem.class.getSimpleName(), "relatorio");
        this.caminhoArquivo = this.aCoQueryObjectDynamic.getAsString(BilhetePesagem.class.getSimpleName(), "caminhoArquivo");
        this.aHashMap.put("nome", this.relatorio);

        List<FonteDado> lFonteDadoList = lFonteDadoSpecification.findByFilter(this.aHashMap);
        if (!lFonteDadoList.isEmpty()) {
            FonteDado lFonteDado = lFonteDadoList.get(0);
            this.aCoQueryObjectDynamic.addFilterField(BilhetePesagem.class.getSimpleName(), ConstantEXD.FONTEDADOID, lFonteDado.getId());
        }

        RelatorioSpecification lRelatorioSpecification = new RelatorioSpecification(aCoContextExecution, aTransactionName);
        List<Relatorio> lRelatorioList = lRelatorioSpecification.findByFilter(this.aHashMap);
        if (!lRelatorioList.isEmpty()) {
            Relatorio lRelatorio = lRelatorioList.get(0);
            this.aCoQueryObjectDynamic.addFilterField(BilhetePesagem.class.getSimpleName(), ConstantEXD.RELATORIOID, lRelatorio.getId());
        }

        return super.prepareTask();
    }

    @Override
    protected boolean semantic() {
        this.setTemplateName(this.caminhoArquivo);
        this.setInputStream(CoUtil.getArquivo(this.caminhoArquivo, aCoContextExecution));
        //this.setTemplateName("/tosp/plugin/hardware/kernel/relatorios/reports/relatorioPesagem.jrxml");
        //this.setInputStream(CoUtil.getArquivo("/tosp/plugin/hardware/kernel/relatorios/reports/relatorioPesagem.jrxml", aCoContextExecution));
        
        //labels
        String labelNavioMovimento = this.aCoQueryObjectDynamic.getAsString(BilhetePesagem.class.getSimpleName(), "labelNavioMovimento");
        String labelVeiculo = this.aCoQueryObjectDynamic.getAsString(BilhetePesagem.class.getSimpleName(), "labelVeiculo");
        String labelMotorista = this.aCoQueryObjectDynamic.getAsString(BilhetePesagem.class.getSimpleName(), "labelMotorista");
        String labelCliente = this.aCoQueryObjectDynamic.getAsString(BilhetePesagem.class.getSimpleName(), "labelCliente");
        String labelOperador = this.aCoQueryObjectDynamic.getAsString(BilhetePesagem.class.getSimpleName(), "labelOperador");
        String labelProduto = this.aCoQueryObjectDynamic.getAsString(BilhetePesagem.class.getSimpleName(), "labelProduto");
        String balanca = this.aCoQueryObjectDynamic.getAsString(BilhetePesagem.class.getSimpleName(), "balanca");
        String pesagemIni = this.aCoQueryObjectDynamic.getAsString(BilhetePesagem.class.getSimpleName(), "pesagemIni");
        String pesagemFim = this.aCoQueryObjectDynamic.getAsString(BilhetePesagem.class.getSimpleName(), "pesagemFim");

        
        this.aReportParameter.put("labelNavioMovimento", labelNavioMovimento != null ? labelNavioMovimento : "" );
        this.aReportParameter.put("labelVeiculo", labelVeiculo != null ? labelVeiculo : "");
        this.aReportParameter.put("labelMotorista", labelMotorista != null ? labelMotorista : "");
        this.aReportParameter.put("labelCliente", labelCliente != null ? labelCliente : "");
        this.aReportParameter.put("labelOperador", labelOperador != null ? labelOperador : "");
        this.aReportParameter.put("labelProduto", labelProduto != null ? labelProduto : "");
        this.aReportParameter.put("labelBalanca", balanca.equals("BX") ? "" : balanca);
        this.aReportParameter.put("DATAINICIO", pesagemIni != null ? pesagemIni : "");
        this.aReportParameter.put("DATAFIM", pesagemFim != null ? pesagemFim : "");

        return super.semantic();
    }
}
