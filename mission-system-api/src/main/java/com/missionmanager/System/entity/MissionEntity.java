package com.missionmanager.System.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Data
@Table(name = "mission")

public class MissionEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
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
	private long usercreation;
	private Date date_creation;
	private int status;
	private Date date_maj;
	private String ur;
	private int user_maj;
	private String motif;
	private String fichebudget;
	 @ManyToOne(fetch = FetchType.LAZY)
	 @JoinColumn(name = "usercreation",  insertable = false, updatable = false)
	    private User user;
	
	 
	public String getFichebudget() {
		return fichebudget;
	}
	public void setFichebudget(String fichebudget) {
		this.fichebudget = fichebudget;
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
	
	public long getUsercreation() {
		return usercreation;
	}
	public void setUsercreation(long usercreation) {
		this.usercreation = usercreation;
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
	
	
	public String getMotif() {
		return motif;
	}
	public void setMotif(String motif) {
		this.motif = motif;
	}
	

}
