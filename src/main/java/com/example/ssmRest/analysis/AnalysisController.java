package com.example.ssmRest.analysis;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ssmRest.exception.ResourceNotFoundException;
import com.example.ssmRest.maps.MapModel;
import com.example.ssmRest.maps.MapRepository;


@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api")
public class AnalysisController {
	
	@Autowired
	AnalysisRepository analysisRepository;
	
	@Autowired
	MapRepository mapRepository;
	
	
	@GetMapping("/analysis")
	public List<AnalysisModel> getAllAnalysis(){
		return analysisRepository.findAll();
	}
	
	
	@GetMapping("/analysis/{id}")
	public ResponseEntity<AnalysisModel> getAnalysisById(
			@PathVariable(value="id") long analysisId) throws ResourceNotFoundException{
		AnalysisModel analysis=analysisRepository.findById(analysisId).
				orElseThrow(()->new ResourceNotFoundException("Not found Analysis with id = " + analysisId));
		return new ResponseEntity<>(analysis, HttpStatus.OK);
	}
	
	@GetMapping("/maps/{uniqueMapId}/analysis")
	public ResponseEntity<List<AnalysisModel>> getAllAnalysisByUniqueMapId(
			@PathVariable(value = "uniqueMapId") String uniqueMapId) throws ResourceNotFoundException{
			if (!mapRepository.existsByUniqueMapId(uniqueMapId)) {
				throw new ResourceNotFoundException("Not found Map with uuid = " + uniqueMapId);
			}
			MapModel retrievedMap=mapRepository.findByUniqueMapId(uniqueMapId);
			long mapId=retrievedMap.getId();
			List<AnalysisModel> analysis = analysisRepository.findByMapId(mapId);
				return new ResponseEntity<>(analysis, HttpStatus.OK);
		}
	
	@PostMapping("/analysis")
	public List<AnalysisModel> addAnalysis(@RequestBody List<AnalysisModel> newAnalysis){
		return analysisRepository.saveAll(newAnalysis);
	}
	
	@PostMapping("/maps/{uniqueMapId}/addanalysis")
	public List<AnalysisModel> addAnalysisByUniqueMapId(
			@PathVariable (name="uniqueMapId") String uniqueMapId, @RequestBody List<AnalysisModel> newAnalysis) throws ResourceNotFoundException{
		if (!mapRepository.existsByUniqueMapId(uniqueMapId)) {
			throw new ResourceNotFoundException("Not found Map with uuid = " + uniqueMapId);
		}
		MapModel tempMap=mapRepository.findByUniqueMapId(uniqueMapId);
		newAnalysis.forEach(item -> item.setMap(tempMap));
		return analysisRepository.saveAll(newAnalysis);
	}
		
	
	@PutMapping("/analysis")
	public ResponseEntity<AnalysisModel> updateAnalysis(
			@PathVariable(value = "id") Long analysisId,
			@RequestBody AnalysisModel analysisDetails) throws ResourceNotFoundException{
		AnalysisModel analysis= analysisRepository.findById(analysisId)
				.orElseThrow(() -> new ResourceNotFoundException("Not found Analysis with id = " + analysisId));
		analysis.setUniqueAnalysisId(analysisDetails.getUniqueAnalysisId());
		analysis.setAnalysisName(analysisDetails.getAnalysisName());
		analysis.setpH(analysisDetails.getpH());
		analysis.seteC(analysisDetails.geteC());
		analysis.setcEC(analysisDetails.getcEC());
		analysis.setPbs(analysisDetails.getPbs());
		analysis.setOrganicMatter(analysisDetails.getOrganicMatter());
		analysis.setManganese(analysisDetails.getManganese());
		analysis.setNitrogen(analysisDetails.getNitrogen());
		analysis.setPotassium(analysisDetails.getPotassium());
		analysis.setPhosphorus(analysisDetails.getPhosphorus());
		analysis.setCalcium(analysisDetails.getCalcium());
		analysis.setMagnesium(analysisDetails.getMagnesium());
		analysis.setCopper(analysisDetails.getCopper());
		analysis.setSodium(analysisDetails.getSodium());
		analysis.setZinc(analysisDetails.getZinc());
		analysis.setSulfur(analysisDetails.getSulfur());
		analysis.setIron(analysisDetails.getIron());
		final AnalysisModel updatedAnalysis= analysisRepository.save(analysis);
		return ResponseEntity.ok(updatedAnalysis);
	}
	
	@DeleteMapping("/analysis/{id}")
	public Map<String, Boolean> deleteAnalysis(
			@PathVariable(value = "id") Long analysisId) throws ResourceNotFoundException {
		AnalysisModel analysis = analysisRepository.findById(analysisId)
		        .orElseThrow(() -> new ResourceNotFoundException("Analysis not found :: " + analysisId));

		analysisRepository.delete(analysis);
		Map<String, Boolean> response = new HashMap<>();
		response.put("deleted", Boolean.TRUE);
		return response;
	}
}
