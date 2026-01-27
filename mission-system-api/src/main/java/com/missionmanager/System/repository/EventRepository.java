package com.missionmanager.System.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.missionmanager.System.entity.EventEntity;


@Repository
public interface EventRepository extends JpaRepository<EventEntity, Long> {

	
	List<EventEntity> findByIdmission(Long idMission);
}
