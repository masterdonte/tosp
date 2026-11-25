package tosp.plugin.hardware.kernel.fluxos.utils;

import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import tosp.product.alm.operating.iot.abstraction.conector.model.Plate;

public class TemplateTos {

	@JsonProperty("UniversalId")
	private String universalId;

	@JsonProperty("MachineId")
	private String machineId;

	@JsonProperty("TosId")
	private String tosId;

	@JsonProperty("uniqueid")
	private String uniqueId;

	private String messageType;

	private String occurrence;

	private String parameters;

	private String weight;

	private int action;

	private int type;
	
	private boolean messageTypeGPS; 
	
	private HashMap<String, String> paramsMap;
	
	private List<Plate> plates = new ArrayList<Plate>();
	
	public TemplateTos() {}
	
	public TemplateTos(String tosId, String placa, String message, int status, String urlPlaca) {
		//this();
		this.setMachineId(tosId);
		this.setTosId(tosId);
		this.setUniversalId(UUID.randomUUID().toString());
		this.setUniqueId(placa);
		this.setOccurrence(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));	
		this.setParameters((status == 1) ? "AUTORIZADO" :  message);
		this.setAction(status);
		this.setType(0);
		
		Plate plate = new Plate();
		plate.setPlateNumber(placa);
        plate.getImages().add(urlPlaca);
        plates.add(plate);
	}
	
	private void processarParameters() {
		paramsMap = new HashMap<String, String>();
		
		if(parameters == null) return;
		
		String[] partials = this.parameters.split("\r\n");
		
		for(int i = 0 ; i < partials.length ; i ++) {
			String[] partial = partials[i].split("=");
			
			if(partial != null && partial.length > 1 )
				paramsMap.put(partial[0], partial[1]);
		}
	}

	public String getUniversalId() {
		return universalId;
	}

	public void setUniversalId(String universalId) {
		this.universalId = universalId;
	}

	public String getMachineId() {
		return machineId;
	}

	public void setMachineId(String machineId) {
		this.machineId = machineId;
	}

	public String getTosId() {
		return tosId;
	}

	public void setTosId(String tosId) {
		this.tosId = tosId;
	}

	public String getUniqueId() {
		return uniqueId;
	}

	public void setUniqueId(String uniqueId) {
		this.uniqueId = uniqueId;
	}

	public String getMessageType() {
		return messageType;
	}

	public void setMessageType(String messageType) {
		this.messageType = messageType;
	}

	public String getOccurrence() {
		return occurrence;
	}

	public void setOccurrence(String occurrence) {
		this.occurrence = occurrence;
	}

	public String getParameters() {
		return parameters;
	}

	public void setParameters(String parameters) {
		this.parameters = parameters;
		this.processarParameters();
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public int getAction() {
		return action;
	}

	public void setAction(int action) {
		this.action = action;
	}

	public int getType() {
		return type;
	}

	public boolean isMessageTypeGPS() {
		return messageTypeGPS;
	}

	public void setMessageTypeGPS(boolean messageTypeGPS) {
		this.messageTypeGPS = messageTypeGPS;
	}

	public void setType(int type) {
		this.type = type;
	}

	public Map<String, String> getParamsMap() {
		if(paramsMap == null) {
			paramsMap = new HashMap<String, String>();
		}
		return Collections.unmodifiableMap(paramsMap);
	}
	
	@Override
	public String toString() {
		return "TemplateTos [universalId=" + universalId + ", machineId=" + machineId + ", tosId=" + tosId
				+ ", uniqueId=" + uniqueId + ", messageType=" + messageType + ", occurrence=" + occurrence
				+ ", parameters=" + parameters + ", weight=" + weight + ", action=" + action + ", type=" + type
				+ ", messageTypeGPS=" + messageTypeGPS + ", paramsMap=" + paramsMap + ", plates=" + plates + "]";
	}

	public String toJson() {
		ObjectMapper mapper = new ObjectMapper();	    
		try {
			mapper.setSerializationInclusion(Include.NON_NULL);
		    return mapper.writeValueAsString(this);
		}catch (JsonProcessingException  e) {
		    e.printStackTrace();
		}
		return "";
	}
	
	public static TemplateTos fromEncodedUrl(String query) {
		TemplateTos modelo = null;
		try {
			modelo = new ObjectMapper().readValue(URLDecoder.decode(query, "UTF-8"), TemplateTos.class);
		} catch (Exception e) {
			modelo = new TemplateTos();
		}
		return modelo;
	}
}

/*

private List<Plate> plates = new ArrayList<Plate>(); private List<Container> containers = new ArrayList<Container>();
public class Container {

    @JsonProperty("number")
    private String number;

    @JsonProperty("image")
    private List<String> images = new ArrayList<String>();

    @JsonProperty("video")
    private List<String> videos = new ArrayList<String>();

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public List<String> getVideos() {
        return videos;
    }

    public void setVideos(List<String> videos) {
        this.videos = videos;
    }

}

public class Plate {

    @JsonProperty("plate")
    private String plateNumber;

    @JsonProperty("image")
    private List<String> images = new ArrayList<String>();

    @JsonProperty("video")
    private List<String> videos = new ArrayList<String>();

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public List<String> getVideos() {
        return videos;
    }

    public void setVideos(List<String> videos) {
        this.videos = videos;
    }

}

*/