package com.missionmanager.System.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Data
@Table(name = "agent")
public class AgentEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private Integer matricule;
	private String nom;
	private String prenom;
	private String fonction;
	private Integer categorie;
	private Integer echelon;
	private String ur_description;
	private Integer ur_id;
	private Integer barem;
	private String banque;
	private String num_compte;
	private String type;
	private String num_identite;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public Integer getMatricule() {
		return matricule;
	}
	public void setMatricule(Integer matricule) {
		this.matricule = matricule;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getFonction() {
		return fonction;
	}
	public void setFonction(String fonction) {
		this.fonction = fonction;
	}
	public Integer getCategorie() {
		return categorie;
	}
	public void setCategorie(Integer categorie) {
		this.categorie = categorie;
	}
	public Integer getEchelon() {
		return echelon;
	}
	public void setEchelon(Integer echelon) {
		this.echelon = echelon;
	}
	public String getUr_description() {
		return ur_description;
	}
	public void setUr_description(String ur_description) {
		this.ur_description = ur_description;
	}
	public Integer getUr_id() {
		return ur_id;
	}
	public void setUr_id(Integer ur_id) {
		this.ur_id = ur_id;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getNum_identite() {
		return num_identite;
	}
	public void setNum_identite(String num_identite) {
		this.num_identite = num_identite;
	}
	
	public String getNum_compte() {
        return num_compte;
    }
    public void setNum_compte(String num_compte) {
        this.num_compte = num_compte;
    }

	
}
