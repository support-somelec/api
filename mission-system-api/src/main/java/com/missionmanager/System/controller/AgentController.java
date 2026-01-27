package com.missionmanager.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.missionmanager.System.model.Agent;
import com.missionmanager.System.services.AgentService;

import io.swagger.v3.oas.annotations.Hidden;
@Hidden
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/v1/")
public class AgentController {
	
	@Autowired
	final private AgentService agentService ;

	
	public AgentController( AgentService agentService) {
		
		this.agentService=agentService;
	}
	
	@RequestMapping("/agents")
	public List<Agent> getAllAgents() {
		
		return agentService.getAgents(null);
	}
}
