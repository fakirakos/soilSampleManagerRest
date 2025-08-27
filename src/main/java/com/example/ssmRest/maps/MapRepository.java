package com.example.ssmRest.maps;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MapRepository extends JpaRepository<MapModel, Long>{
	
	List<MapModel> findByUserId(Long userId);

	boolean existsByUniqueMapId(String uniqueMapId);

	MapModel findByUniqueMapId(String uniqueMapId);
	

}
