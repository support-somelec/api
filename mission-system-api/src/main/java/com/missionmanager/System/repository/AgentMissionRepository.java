package com.missionmanager.System.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.missionmanager.System.entity.AgentMissionEntity;
import com.missionmanager.System.model.AgentMissionId;

public interface AgentMissionRepository  extends JpaRepository<AgentMissionEntity, AgentMissionId>{

	List<AgentMissionEntity> findByIdmission(Long id_mission);
	List<AgentMissionEntity> findByIdagentIn(List<Integer> ids);
}
