package com.example.ssmRest.markers;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.example.ssmRest.analysis.AnalysisModel;
import com.example.ssmRest.maps.MapModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="markers")
public class MarkerModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, nullable = false)
	private long id;
	@Column(name= "uniquemarkerid")
	private String uniqueMarkerId;
	@Column(name = "latitude", nullable = false)
	private double latitude;
	@Column(name = "longitude", nullable = false)
	private double longitude;
	@Transient
	private String uniqueAnalysisId;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "mapid", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JsonIgnore
	private MapModel map;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "analysisid", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JsonIgnore
	private AnalysisModel analysis;
	
	
	public MarkerModel() {
		
	}


	public MarkerModel(long id, String uniqueMarkerId, double latitude, double longitude, MapModel map,
			String uniqueAnalysisId, AnalysisModel analysis) {
		super();
		this.id = id;
		this.uniqueMarkerId = uniqueMarkerId;
		this.uniqueAnalysisId=uniqueAnalysisId;
		this.latitude = latitude;
		this.longitude = longitude;
		this.map = map;
		this.analysis = analysis;
	}


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}


	public String getUniqueMarkerId() {
		return uniqueMarkerId;
	}


	public void setUniqueMarkerId(String uniqueMarkerId) {
		this.uniqueMarkerId = uniqueMarkerId;
	}


	public double getLatitude() {
		return latitude;
	}


	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}


	public double getLongitude() {
		return longitude;
	}


	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}


	public MapModel getMap() {
		return map;
	}


	public void setMap(MapModel map) {
		this.map = map;
	}


	public AnalysisModel getAnalysis() {
		return analysis;
	}


	public void setAnalysis(AnalysisModel analysis) {
		this.analysis = analysis;
	}


	public String getUniqueAnalysisId() {
		return uniqueAnalysisId;
	}


	public void setUniqueAnalysisId(String uniqueAnalysisId) {
		this.uniqueAnalysisId = uniqueAnalysisId;
	}



	
	
}
