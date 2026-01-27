package com.missionmanager.System.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

import com.missionmanager.System.model.AgentMissionId;

import lombok.Data;

@Entity
@Data
@Table(name = "agent_mission")
@IdClass(AgentMissionId.class)
public class AgentMissionEntity {

	@Id
	private long idmission;
	@Id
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
