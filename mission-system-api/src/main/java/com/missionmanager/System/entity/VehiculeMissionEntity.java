package com.missionmanager.System.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

import com.missionmanager.System.model.VehiculeMissionId;

import lombok.Data;

@Entity
@Data
@Table(name = "vehicule_mission")
@IdClass(VehiculeMissionId.class)
public class VehiculeMissionEntity {
	
	@Id
	private long idmission;
	@Id
	private Integer idvehicule;
	
	

}
