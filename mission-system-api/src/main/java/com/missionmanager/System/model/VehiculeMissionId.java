package com.missionmanager.System.model;

import java.io.Serializable;

public class VehiculeMissionId  implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private long idmission;
	
	private Integer idvehicule;

	public long getIdmission() {
		return idmission;
	}

	public void setIdmission(long idmission) {
		this.idmission = idmission;
	}

	public Integer getIdvehicule() {
		return idvehicule;
	}

	public void setIdvehicule(Integer idvehicule) {
		this.idvehicule = idvehicule;
	}

	
	
}
