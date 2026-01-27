package com.missionmanager.System.model;

import java.util.List;

import lombok.Data;

@Data
public class MissionViewer {

	private Mission mission ;
	private List<Agent> list_agent;
	private String lib_status;
	private String user;
	
	private String f_date_debut;
	
	private String f_date_fin;
	
	
	
	public String getF_date_debut() {
		return f_date_debut;
	}
	public void setF_date_debut(String f_date_debut) {
		this.f_date_debut = f_date_debut;
	}
	public String getF_date_fin() {
		return f_date_fin;
	}
	public void setF_date_fin(String f_date_fin) {
		this.f_date_fin = f_date_fin;
	}
	public String getLib_status() {
		return lib_status;
	}
	public void setLib_status(String lib_status) {
		this.lib_status = lib_status;
	}
	public String getUser() {
		return user;
	}
	public void setUser(String user) {
		this.user = user;
	}
	private Integer totalFrais;
	
	private List<Vehicule> list_vehicule;
	public Mission getMission() {
		return mission;
	}
	public void setMission(Mission mission) {
		this.mission = mission;
	}
	public List<Agent> getList_agent() {
		return list_agent;
	}
	public void setList_agent(List<Agent> list_agent) {
		this.list_agent = list_agent;
	}
	
	
	
}
