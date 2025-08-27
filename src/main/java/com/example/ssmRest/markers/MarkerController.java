package com.example.ssmRest.markers;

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

import com.example.ssmRest.analysis.AnalysisModel;
import com.example.ssmRest.analysis.AnalysisRepository;
import com.example.ssmRest.exception.ResourceNotFoundException;
import com.example.ssmRest.maps.MapModel;
import com.example.ssmRest.maps.MapRepository;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api")
public class MarkerController {

	@Autowired
	MarkerRepository markerRepository;
	@Autowired
	MapRepository mapRepository;
	@Autowired
	AnalysisRepository analysisRepository;
	
	
	@GetMapping("/markers")
	public List<MarkerModel> getAllMarkers(){
		return markerRepository.findAll();
	}
	
	@GetMapping("/markers/{id}")
	public ResponseEntity<MarkerModel> getMarkerById(
			@PathVariable(value="id") long markerId) throws ResourceNotFoundException{
		MarkerModel marker= markerRepository.findById(markerId)
				.orElseThrow(() -> new ResourceNotFoundException("Not found Marker with id = " + markerId));
		return new ResponseEntity<>(marker,HttpStatus.OK);
	}
	
	@GetMapping("/maps/{uniqueMapId}/markers")
	public ResponseEntity<List<MarkerModel>> getAllMarkersByUniqueMapId(
		@PathVariable(value = "uniqueMapId") String uniqueMapId) throws ResourceNotFoundException{
		if (!mapRepository.existsByUniqueMapId(uniqueMapId)) {
			throw new ResourceNotFoundException("Not found Map with uuid = " + uniqueMapId);
		}
		MapModel retrievedMap=mapRepository.findByUniqueMapId(uniqueMapId);
		long mapId=retrievedMap.getId();
		List<MarkerModel> markers = markerRepository.findByMapId(mapId);
		for(MarkerModel marker:markers) {
			marker.setUniqueAnalysisId(marker.getAnalysis().getUniqueAnalysisId());
		}
			return new ResponseEntity<>(markers, HttpStatus.OK);
	}
	
	@PostMapping("/markers")
	public List<MarkerModel> addMarkers(@RequestBody List<MarkerModel> newMarkers){
		for(MarkerModel marker:newMarkers) {
		AnalysisModel markerDetailsAnalysis=analysisRepository.findByUniqueAnalysisId(marker.getUniqueAnalysisId());
		marker.setAnalysis(markerDetailsAnalysis);
		}
		return markerRepository.saveAll(newMarkers);
	}
	
	@PostMapping("/maps/{uniqueMapId}/addmarkers")
	public List<MarkerModel> addMarkersByUniqueMapId(
			@PathVariable (name="uniqueMapId") String uniqueMapId, @RequestBody List<MarkerModel> newMarkers) throws ResourceNotFoundException{
		if (!mapRepository.existsByUniqueMapId(uniqueMapId)) {
			throw new ResourceNotFoundException("Not found Map with uuid = " + uniqueMapId);
		}
		MapModel tempMap=mapRepository.findByUniqueMapId(uniqueMapId);
		for(MarkerModel marker:newMarkers) {
			AnalysisModel markerDetailsAnalysis=analysisRepository.findByUniqueAnalysisId(marker.getUniqueAnalysisId());
			marker.setAnalysis(markerDetailsAnalysis);
			}
		newMarkers.forEach(item -> item.setMap(tempMap));
		return markerRepository.saveAll(newMarkers);
	}
	
	@PutMapping("/markers")
	public ResponseEntity<MarkerModel> updateMarker(
			@PathVariable(value = "id") Long markerId,
			@RequestBody MarkerModel markerDetails) throws ResourceNotFoundException{
		MarkerModel marker= markerRepository.findById(markerId)
				.orElseThrow(() -> new ResourceNotFoundException("Not found User with id = " + markerId));
		marker.setUniqueMarkerId(markerDetails.getUniqueMarkerId());
		marker.setLatitude(markerDetails.getLatitude());
		marker.setLongitude(markerDetails.getLongitude());
		AnalysisModel markerDetailsAnalysis=analysisRepository.findByUniqueAnalysisId(markerDetails.getUniqueAnalysisId());
		marker.setAnalysis(markerDetailsAnalysis);
		final MarkerModel updatedMarker= markerRepository.save(marker);
		return ResponseEntity.ok(updatedMarker);
	}
	
	@DeleteMapping("/markers/{id}")
	public Map<String, Boolean> deleteMarker(
			@PathVariable(value = "id") Long markerId) throws ResourceNotFoundException {
		MarkerModel marker = markerRepository.findById(markerId)
		        .orElseThrow(() -> new ResourceNotFoundException("User not found :: " + markerId));

		markerRepository.delete(marker);
		Map<String, Boolean> response = new HashMap<>();
		response.put("deleted", Boolean.TRUE);
		return response;
	}
	
	
}
