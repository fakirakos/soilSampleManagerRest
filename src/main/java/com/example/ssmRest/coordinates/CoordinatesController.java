package com.example.ssmRest.coordinates;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ssmRest.exception.ResourceNotFoundException;
import com.example.ssmRest.maps.MapModel;
import com.example.ssmRest.maps.MapRepository;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api")
public class CoordinatesController {
	
	@Autowired
	MapRepository mapRepository;
	
	@Autowired
	CoordinatesRepository coordinatesRepository;
	
	@GetMapping("/coordinates")
	public List<CoordinatesModel> getAllCoordinates(){
		return coordinatesRepository.findAll();		
	}
	
//	@GetMapping("/maps/{id}/coordinates")
//	public ResponseEntity<List<CoordinatesModel>> getAllCoordinatesByMapId(
//		@PathVariable(value = "id") Long mapId) throws ResourceNotFoundException{
//		if (!mapRepository.existsById(mapId)) {
//			throw new ResourceNotFoundException("Not found Map with id = " + mapId);
//		}
//		List<CoordinatesModel> coordinates = coordinatesRepository.findByMapId(mapId);
//			return new ResponseEntity<>(coordinates, HttpStatus.OK);
//		 
//	}
	
	@GetMapping("/maps/{uniqueMapId}/coordinates")
	public ResponseEntity<List<CoordinatesModel>> getAllCoordinatesByMapId(
		@PathVariable(value = "uniqueMapId") String uniqueMapId) throws ResourceNotFoundException{
		if (!mapRepository.existsByUniqueMapId(uniqueMapId)) {
			throw new ResourceNotFoundException("Not found Map with uuid = " + uniqueMapId);
		}
		MapModel outputMap=mapRepository.findByUniqueMapId(uniqueMapId);
		List<CoordinatesModel> coordinates = coordinatesRepository.findByMapId(outputMap.getId());
			return new ResponseEntity<>(coordinates, HttpStatus.OK);
		 
	}
	
	
	@PostMapping("/maps/{uniqueMapId}/addcoordinates")
	public List<CoordinatesModel> addCoordinatesByUniqueMapId(
			@PathVariable (name="uniqueMapId") String uniqueMapId, @RequestBody List<CoordinatesModel> newCoordinates) throws ResourceNotFoundException{
		if (!mapRepository.existsByUniqueMapId(uniqueMapId)) {
			throw new ResourceNotFoundException("Not found Map with uuid = " + uniqueMapId);
		}
		MapModel tempMap=mapRepository.findByUniqueMapId(uniqueMapId);
		newCoordinates.forEach(item -> item.setMap(tempMap));
		return coordinatesRepository.saveAll(newCoordinates);
	}
}
