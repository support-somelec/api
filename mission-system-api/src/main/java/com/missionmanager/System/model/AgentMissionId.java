package com.missionmanager.System.model;

import java.io.Serializable;

public class AgentMissionId  implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private long idmission;
 
	private Integer idagent;

	public long getIdmission() {
		return idmission;
	}

	public void setIdmission(long idmission) {
		this.idmission = idmission;
	}

	public Integer getIdagent() {
		return idagent;
	}

	public void setIdagent(Integer idagent) {
		this.idagent = idagent;
	}
}
