package com.missionmanager.System.services;

import java.util.List;

import com.missionmanager.System.model.Agent;

public interface AgentService {

	
	List<Agent> getAgents(String type);

	
}
