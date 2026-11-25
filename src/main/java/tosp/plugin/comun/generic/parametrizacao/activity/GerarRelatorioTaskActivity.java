package tosp.plugin.comun.generic.parametrizacao.activity;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;

import org.apache.commons.io.FileUtils;
import java.util.Base64;
import org.hibernate.Session;
import org.hibernate.jdbc.Work;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRCsvExporter;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimplePdfExporterConfiguration;
import net.sf.jasperreports.export.SimpleWriterExporterOutput;
import tosp.common.aft.kernel.arquivo.activity.DownloadArquivoTaskActivity;
import tosp.common.exd.cohesivemechanism.constant.ConstantEXD;
import tosp.common.exd.generic.relatorio.model.Relatorio;
import tosp.common.exd.generic.relatorio.model.RelatorioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.generic.parametrizacao.model.ReportEmap;
import tosp.plugin.comun.generic.parametrizacao.model.UserEmapSpecification;

public class GerarRelatorioTaskActivity extends CoTaskActivity {

	private Map<String, Object> aParametros = new HashMap<String, Object>();
	private RelatorioSpecification aRelatorioSpecification = null;
	private UserEmapSpecification aSpecification = null;
	private CoQueryObjectDynamic aCoQueryObjectDynamic;
	private ReportEmap aReport = new ReportEmap();
	private InputStream aInputStream;

	public GerarRelatorioTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);		
		aRelatorioSpecification = new RelatorioSpecification(prCoContextExecution, prTransactionName);
		aSpecification = new UserEmapSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		if(this.aCoQueryObjectDynamic == null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
			return false;
		}

		for (Entry<String, HashMap<String, Object>> lEntryFilter : this.aCoQueryObjectDynamic.entrySet()) {
			for (Entry<String, Object> lEntry : this.aCoQueryObjectDynamic.get(lEntryFilter.getKey()).entrySet()) {
				if (lEntry.getKey().equals(ConstantEmap.FILE_NAME)) {
					aReport.setFileName(lEntry.getValue().toString());
					continue;
				}		
				if (lEntry.getKey().equals(ConstantEXD.FONTEDADOID)) {
					aReport.setFonteDadoId(Long.parseLong(lEntry.getValue().toString()));
                    continue;
                }
				aParametros.put(lEntry.getKey(), lEntry.getValue().toString());
			}
		}

		carregarInputStreamArquivo();

		return !withError();
	}

	@Override
	protected boolean semantic() {
		executarRelatorioPdf();
		return !withError();
	}

	@SuppressWarnings("unused")
	private void executarRelatorioCsv() {
		Session session = aSpecification.getSession();
		session.doWork(new Work() {
			@Override
			public void execute(Connection connection) throws SQLException {
				try {
					Random lRandom = new Random();
					String lJRPrintPath = ConstantEXD.REPORTS_PATH + aReport.getFileName() + lRandom.nextInt(1000);					
					JasperReport jasperReport = JasperCompileManager.compileReport(aInputStream);

					JasperFillManager.fillReportToFile(jasperReport, lJRPrintPath, aParametros, connection);
					JasperPrint lJasperPrint = (JasperPrint) JRLoader.loadObject(new File(lJRPrintPath));
					ByteArrayOutputStream os = new ByteArrayOutputStream();			
					
					JRCsvExporter exporter = new JRCsvExporter();					
					File destFile = new File(lJRPrintPath);					
					FileUtils.copyInputStreamToFile(aInputStream, destFile);				
					exporter.setExporterInput(new SimpleExporterInput(lJasperPrint));
					exporter.setExporterOutput(new SimpleWriterExporterOutput(destFile));				
					exporter.exportReport();
					//aReport.setFile(Base64.encode(os.toByteArray()).toString());
					aReport.setFile(Base64.getEncoder().encodeToString(os.toByteArray()));
				} catch (Exception e) {
					aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Ocorreu um erro ao gerar o relatório."));
					aCoTrace.trace(e);
				}
			}
		});
	}
	
	private void executarRelatorioPdf() {
		Session session = aSpecification.getSession();
		session.doWork(new Work() {
			@Override
			public void execute(Connection connection) throws SQLException {					
				try {
					JasperReport jasperReport = JasperCompileManager.compileReport(aInputStream);
					JasperPrint lJasperPrint = JasperFillManager.fillReport(jasperReport, aParametros, connection);
					ByteArrayOutputStream os = new ByteArrayOutputStream();

					JRPdfExporter exporter = new JRPdfExporter();
					exporter.setExporterInput(new SimpleExporterInput(lJasperPrint));
					exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(os));
					SimplePdfExporterConfiguration configuration = new SimplePdfExporterConfiguration();
					configuration.setTagged(true);
					exporter.setConfiguration(configuration);
					exporter.exportReport();

					aReport.setFile(Base64.getEncoder().encodeToString(os.toByteArray()));
				} catch (Exception e) {
					aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Ocorreu um erro ao gerar o relatório."));
					aCoTrace.trace(e);
				}
			}
		});
	}

	private void carregarInputStreamArquivo() {
		if(aReport.getFonteDadoId() == null && aReport.getFileName() == null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "O nome ou fontedado id do relátorio é obrigatório."));
			return;
		}
		
		Relatorio lRelatorio = (aReport.getFonteDadoId() != null)? aRelatorioSpecification.findByUniqueField("fonteDadoId", aReport.getFonteDadoId())
				: aRelatorioSpecification.findByUniqueField("nome", aReport.getFileName());
		if(lRelatorio == null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Relatório não encontrado."));
			return;
		}

		if(lRelatorio.getRelatorioTemplateId() == null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Arquivo do relatório sem upload."));
			return;
		}
		
		aReport.setFileName(lRelatorio.getNome());

		DownloadArquivoTaskActivity lTemplate = new DownloadArquivoTaskActivity(aCoContextExecution, aTransactionName);
		lTemplate.DoString(lRelatorio.getRelatorioTemplateId());
		this.aInputStream = lTemplate.getInputStream();         
		aCoMessageList.addAll(lTemplate.aCoMessageList);
	}

	@Override
	public String getResult() {
		String lResult = super.getResult();
		if (!this.aCoMessageList.withError()) {                           		
			lResult = aReport.toString();
		}
		return lResult;
	}

	public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		aCoQueryObjectDynamic = prCoQueryObjectDynamic;
		return action(aTransactionName);
	}

}
