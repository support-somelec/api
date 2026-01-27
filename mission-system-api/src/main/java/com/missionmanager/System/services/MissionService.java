package com.missionmanager.System.services;

import java.util.List;

import com.missionmanager.System.entity.EventEntity;
import com.missionmanager.System.entity.User;
import com.missionmanager.System.model.Mission;
import com.missionmanager.System.model.MissionViewer;

public interface MissionService {

	boolean createMission(User user, Mission mission);
	
	
	MissionViewer getMissionById(Long id, User user);

	List<Mission> getAllMission(User user);


	Mission updateMission(Long id, Mission mission, List<Integer> vehicules, User user);

	Mission cancelMission(Long id, Mission mission, List<Integer> vehicules, User user);

	List<EventEntity> getMissionEvents(Mission mission);
	
	List <MissionViewer> getAllValidated() ;
	
	void sendnotif(int status);
}
