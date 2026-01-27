package com.missionmanager.System.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.missionmanager.System.entity.AgentEntity;
import com.missionmanager.System.model.Agent;
import com.missionmanager.System.repository.AgentRepository;

@Service
public class AgentServiceImpl  implements AgentService{

	@Autowired
	private AgentRepository agentRepository;
	@Override
	public List<Agent> getAgents(String type) {
		List<Agent> agentsDestination = new ArrayList<Agent>();
		List<AgentEntity> agents = agentRepository.findAll();
		
		for(AgentEntity a : agents) {
			
			Agent t= new Agent();
			
			BeanUtils.copyProperties(a, t);
			agentsDestination.add(t);
		}
		return agentsDestination;
	}

}
