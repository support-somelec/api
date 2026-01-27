package com.missionmanager.System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.missionmanager.System.entity.TarifEntity;

@Repository
public interface TarifRepository extends JpaRepository<TarifEntity, Long>{

	TarifEntity findByBaremAndTarif(Long barem, Long tarif);
}
