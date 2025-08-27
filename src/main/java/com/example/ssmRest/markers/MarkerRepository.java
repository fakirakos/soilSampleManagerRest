package com.example.ssmRest.markers;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface MarkerRepository extends JpaRepository<MarkerModel, Long>{
	List<MarkerModel> findByMapId(Long MapId);
	
	
}
