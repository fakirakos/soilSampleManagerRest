package com.example.ssmRest.maps;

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
import com.example.ssmRest.users.UserModel;
import com.example.ssmRest.users.UserRepository;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api")
public class MapController {
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	MapRepository mapRepository;
	
	@GetMapping("/maps")
	public List<MapModel> getAllMaps() {
		return mapRepository.findAll();
	}
	
	@GetMapping("/maps/{id}")
	public ResponseEntity<MapModel> getMapById(
			@PathVariable(value="id") long mapId) throws ResourceNotFoundException{
		MapModel map= mapRepository.findById(mapId)
				.orElseThrow(() -> new ResourceNotFoundException("Not found Map with id = " + mapId));
		return new ResponseEntity<>(map,HttpStatus.OK);
	}
	
	@GetMapping("/users/{uuid}/maps")
	  public ResponseEntity<List<MapModel>> getAllMapsByUserId(@PathVariable(value = "uuid") String uuid) throws ResourceNotFoundException {
	    if (!userRepository.existsByUuid(uuid)) {
	      throw new ResourceNotFoundException("Not found Map for User with uuid = " + uuid);
	    }
	    UserModel temp=userRepository.findByUuid(uuid);
	    List<MapModel> maps = mapRepository.findByUserId(temp.getId());
	    return new ResponseEntity<>(maps, HttpStatus.OK);
	  }
	
	@PostMapping("/maps")
	public MapModel addMap(@RequestBody MapModel newmap) {
		return mapRepository.save(newmap);
	}
	
	@PostMapping("/users/{uuid}/addmap")
	public MapModel addMapByUserUuid(@PathVariable (value= "uuid") String uuid, @RequestBody MapModel mapDetails) throws ResourceNotFoundException {
		if(mapRepository.existsByUniqueMapId(mapDetails.getUniqueMapId())) {
			throw new ResourceNotFoundException("Map with uuid" + mapDetails.getUniqueMapId() + "already exists");
		}
		UserModel user= userRepository.findUserByUuid(uuid)
				.orElseThrow(() -> new ResourceNotFoundException("Not found User with id = " + uuid));
		mapDetails.setUser(user);
		return mapRepository.save(mapDetails);
//		return userRepository.findUserByUuid(uuid).map(user-> {
//		mapDetails.setUser(user);
//		return mapRepository.save(mapDetails);
//		}).orElseThrow(() -> new ResourceNotFoundException("Uuid " + uuid + " not found"));
	}
	
	
	@PutMapping("/maps")
	public ResponseEntity<MapModel> updateMap(
			@PathVariable(value = "id") Long mapId,
			@RequestBody MapModel mapDetails) throws ResourceNotFoundException{
		MapModel map= mapRepository.findById(mapId)
				.orElseThrow(() -> new ResourceNotFoundException("Not found User with id = " + mapId));
		
		map.setUniqueMapId(mapDetails.getUniqueMapId());
		map.setMapName(mapDetails.getMapName());
		final MapModel updatedMap = mapRepository.save(map);
		return ResponseEntity.ok(updatedMap);
	}
	
	
	@DeleteMapping("/maps/{id}")
	public Map<String, Boolean> deleteMap(
			@PathVariable(value = "id") Long mapId) throws ResourceNotFoundException {
		MapModel map = mapRepository.findById(mapId)
		        .orElseThrow(() -> new ResourceNotFoundException("User not found :: " + mapId));

		mapRepository.delete(map);
		Map<String, Boolean> response = new HashMap<>();
		response.put("deleted", Boolean.TRUE);
		return response;
	}
}
