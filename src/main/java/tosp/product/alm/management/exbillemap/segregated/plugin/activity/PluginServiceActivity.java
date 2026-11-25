package tosp.product.alm.management.exbillemap.segregated.plugin.activity;

import java.io.IOException;
import java.util.Properties;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;

public class PluginServiceActivity extends CoServiceActivity {

	public PluginServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution);
	}
	
	public String DoGetInfo() throws IOException{
		final Properties properties = new Properties();
		properties.load(this.getClass().getClassLoader().getResourceAsStream("project.properties"));
		return properties.getProperty("version");
	}
}
