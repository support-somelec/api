package com.missionmanager.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.missionmanager.System.model.Vehicule;
import com.missionmanager.System.services.VehiculeService;

import io.swagger.v3.oas.annotations.Hidden;
@Hidden
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/v1/")
public class VehiculeController {

	@Autowired 
	VehiculeService vehiculeService;
	
	
	public VehiculeController(VehiculeService vehiculeService) {
		super();
		this.vehiculeService = vehiculeService;
	}


	@RequestMapping("/vehicules")
	public List<Vehicule> getAllAgents() {
		
		return vehiculeService.getVehicules();
	}
}
