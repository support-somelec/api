package com.missionmanager.System.model;

import java.util.Date;
import java.util.List;

import lombok.Data;

@Data
public class Mission {

	private long id;
	private String titre_mission;
	private String direction;
	private int priorite;
	private Date date_debut;
	private Date date_fin;
	private String expression_besoin;
	private String plan_action;
	private String trajet;
	private int nb_vehicule;
	private int user_creation;
	private Date date_creation;
	private int status;
	private Date date_maj;
	private List<Integer> list_agent;
	private String ur ;
	private boolean validation ;
	private boolean annulation;
	private String lib_status;
	private String motif;
	private int user_maj;
	private List<Integer> list_vehicule;
	private String fichebudget;
	
	

	public String getUser() {
		return user;
	}
	public void setUser(String user) {
		this.user = user;
	}
	private String user;
	
	public String getFichebudget() {
		return fichebudget;
	}
	public void setFichebudget(String fichebudget) {
		this.fichebudget = fichebudget;
	}
	public boolean isValidation() {
		return validation;
	}
	public void setValidation(boolean validation) {
		this.validation = validation;
	}
	public List<Integer> getList_agent() {
		return list_agent;
	}
	public void setList_agent(List<Integer> list_agent) {
		this.list_agent = list_agent;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getTitre_mission() {
		return titre_mission;
	}
	public void setTitre_mission(String titre_mission) {
		this.titre_mission = titre_mission;
	}
	public String getDirection() {
		return direction;
	}
	public void setDirection(String direction) {
		this.direction = direction;
	}
	public int getPriorite() {
		return priorite;
	}
	public void setPriorite(int priorite) {
		this.priorite = priorite;
	}
	public Date getDate_debut() {
		return date_debut;
	}
	public void setDate_debut(Date date_debut) {
		this.date_debut = date_debut;
	}
	public Date getDate_fin() {
		return date_fin;
	}
	public void setDate_fin(Date date_fin) {
		this.date_fin = date_fin;
	}
	public String getExpression_besoin() {
		return expression_besoin;
	}
	public void setExpression_besoin(String expression_besoin) {
		this.expression_besoin = expression_besoin;
	}
	public String getPlan_action() {
		return plan_action;
	}
	public void setPlan_action(String plan_action) {
		this.plan_action = plan_action;
	}
	public String getTrajet() {
		return trajet;
	}
	public void setTrajet(String trajet) {
		this.trajet = trajet;
	}
	public int getNb_vehicule() {
		return nb_vehicule;
	}
	public void setNb_vehicule(int nb_vehicule) {
		this.nb_vehicule = nb_vehicule;
	}
	public int getUser_creation() {
		return user_creation;
	}
	public void setUser_creation(int user_creation) {
		this.user_creation = user_creation;
	}
	public Date getDate_creation() {
		return date_creation;
	}
	public void setDate_creation(Date date_creation) {
		this.date_creation = date_creation;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public Date getDate_maj() {
		return date_maj;
	}
	public void setDate_maj(Date date_maj) {
		this.date_maj = date_maj;
	}
	public String getUr() {
		return ur;
	}
	public void setUr(String ur) {
		this.ur = ur;
	}
	public boolean getAnnulation() {
		return annulation;
	}
	public void setAnnulation(boolean annulation) {
		this.annulation = annulation;
	}
	public String getMotif() {
		return motif;
	}
	public void setMotif(String motif) {
		this.motif = motif;
	}
	
	
	
}
