package com.missionmanager.System.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.missionmanager.System.entity.VehiculeMissionEntity;
import com.missionmanager.System.model.VehiculeMissionId;

public interface VehiculeMissionRepository extends JpaRepository<VehiculeMissionEntity, VehiculeMissionId>{

	List<VehiculeMissionEntity> findByIdmission(Long id_mission);
}
