package com.missionmanager.System.services;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.missionmanager.System.entity.VehiculeEntity;
import com.missionmanager.System.model.Vehicule;
import com.missionmanager.System.repository.VehiculeRepository;

@Service
public class VehiculeServiceImpl implements VehiculeService {

	@Autowired
	VehiculeRepository vehiculeRepository ;
	private List<Vehicule> listVehicule;
	
	
	
	@Override
	public List<Vehicule> getVehicules() {
		listVehicule=new ArrayList<>();
		List<VehiculeEntity> vehiculeEntity= vehiculeRepository.findAll();
		
		for (Iterator iterator = vehiculeEntity.iterator(); iterator.hasNext();) {
			VehiculeEntity vehiculeEntity2 = (VehiculeEntity) iterator.next();
			
			
Vehicule vehicule = new  Vehicule();
			
			vehicule.setId(vehiculeEntity2.getId());
			vehicule.setMatricule(vehiculeEntity2.getMatricule());
			vehicule.setType(vehiculeEntity2.getType());
			vehicule.setModel(vehiculeEntity2.getModel());
			
			listVehicule.add(vehicule);
		}
		
		return listVehicule;
	}

}
