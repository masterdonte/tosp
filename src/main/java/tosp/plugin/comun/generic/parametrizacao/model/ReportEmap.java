package tosp.plugin.comun.generic.parametrizacao.model;

import java.lang.reflect.Modifier;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class ReportEmap {
	
	private String fileName;
	private String file;
	private String fileType;
	private transient Long fonteDadoId;
	//private transient String path;
	
	public ReportEmap() {
		this.fileType = "pdf";
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileType() {
		return fileType;
	}

	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

	public String getFile() {
		return file;
	}

	public void setFile(String file) {
		this.file = file;
	}
	
	public Long getFonteDadoId() {
		return fonteDadoId;
	}

	public void setFonteDadoId(Long fonteDadoId) {
		this.fonteDadoId = fonteDadoId;
	}

	/*public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}*/

	@Override
	public String toString() {
		Gson gson = new GsonBuilder().excludeFieldsWithModifiers(Modifier.TRANSIENT).create();
		return gson.toJson(this);
	}
	
}
