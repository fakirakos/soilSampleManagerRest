package com.example.ssmRest.maps;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.example.ssmRest.users.UserModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="maps")
public class MapModel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, nullable = false)
	private long id;
	@Column(name= "uniquemapid")
	private String uniqueMapId;
	@Column(name= "mapname")
	private String mapName;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "userid", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JsonIgnore
	private UserModel user;  
	
	
	public MapModel() {
		
	}
	
	public MapModel(int id, String uniqueMapId, String mapName, UserModel user) {
		super();
		this.id=id;
		this.uniqueMapId=uniqueMapId;
		this.mapName=mapName;
		this.user=user;
				
	}

	public long getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getUniqueMapId() {
		return uniqueMapId;
	}

	public void setUniqueMapId(String uniqueMapId) {
		this.uniqueMapId = uniqueMapId;
	}

	public UserModel getUser() {
		return user;
	}

	public void setUser(UserModel user) {
		this.user = user;
	}

	public String getMapName() {
		return mapName;
	}

	public void setMapName(String mapName) {
		this.mapName = mapName;
	}

	public void setId(long id) {
		this.id = id;
	}
	
	
	
	
}
