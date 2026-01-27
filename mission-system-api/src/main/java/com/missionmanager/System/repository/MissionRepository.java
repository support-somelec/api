package com.missionmanager.System.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.missionmanager.System.entity.MissionEntity;

@Repository
public interface MissionRepository extends JpaRepository<MissionEntity, Long> {
	
	List<MissionEntity> findAll(Sort sort);
	
	List<MissionEntity> findByUsercreation(Long usercreation);
	
	List<MissionEntity> findByUr(String ur);
	
	List<MissionEntity> findByStatus(int status);
	
	List<MissionEntity> findByStatus(int status, Sort sort);
	
	
	

}
