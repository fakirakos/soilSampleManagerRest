package com.example.ssmRest.analysis;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AnalysisRepository extends JpaRepository<AnalysisModel,Long>{
	List<AnalysisModel> findByMapId(Long mapId);
	
	AnalysisModel findByUniqueAnalysisId(String uniqueAnalysisId);
}
