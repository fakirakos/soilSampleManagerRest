package com.example.ssmRest.analysis;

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

import com.example.ssmRest.maps.MapModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="analysis")
public class AnalysisModel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, nullable = false)
	private long id;
	@Column(name= "uniqueanalysisid")
	private String uniqueAnalysisId;
	@Column(name="analysisname")
	private String analysisName;
	@Column(name = "PH", nullable = false)
	private double pH;
	@Column(name = "EC", nullable = false)
	private double eC;
	@Column(name="CEC", nullable = false)
	private double cEC;
	@Column(name="percentbasesaturation", nullable = false)
	private double pbs;
	@Column(name = "nitrogen", nullable = false)
	private double nitrogen;
	@Column(name="organicmatter", nullable = false)
	private double organicMatter;
	@Column(name="iron", nullable = false)
	private double iron;
	@Column(name="zinc", nullable = false)
	private double zinc;
	@Column(name="manganese", nullable =false)
	private double manganese;
	@Column(name="copper", nullable =false)
	private double copper;
	@Column(name = "potassium", nullable = false)
	private double potassium;
	@Column(name = "phosphorus", nullable = false)
	private double phosphorus;
	@Column(name = "calcium", nullable = false)
	private double calcium;
	@Column(name = "magnesium", nullable = false)
	private double magnesium;
	@Column(name="sodium", nullable =false)
	private double sodium;
	@Column(name="sulfur", nullable =false)
	private double sulfur;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "mapid", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JsonIgnore
	private MapModel map;
	
	
	
	
	public AnalysisModel() {

	}


	public AnalysisModel(long id, String uniqueAnalysisId, String analysisName, double pH, double eC, double cEC,
			double pbs, double nitrogen, double organicMatter, double iron, double zinc, double manganese,
			double copper, double potassium, double phosphorus, double calcium, double magnesium, double sodium,
			double sulfur, MapModel map) {
		super();
		this.id = id;
		this.uniqueAnalysisId = uniqueAnalysisId;
		this.analysisName = analysisName;
		this.pH = pH;
		this.eC = eC;
		this.cEC = cEC;
		this.pbs = pbs;
		this.nitrogen = nitrogen;
		this.organicMatter = organicMatter;
		this.iron = iron;
		this.zinc = zinc;
		this.manganese = manganese;
		this.copper = copper;
		this.potassium = potassium;
		this.phosphorus = phosphorus;
		this.calcium = calcium;
		this.magnesium = magnesium;
		this.sodium = sodium;
		this.sulfur = sulfur;
		this.map = map;
	}


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}


	public String getUniqueAnalysisId() {
		return uniqueAnalysisId;
	}


	public void setUniqueAnalysisId(String uniqueAnalysisId) {
		this.uniqueAnalysisId = uniqueAnalysisId;
	}


	public String getAnalysisName() {
		return analysisName;
	}


	public void setAnalysisName(String analysisName) {
		this.analysisName = analysisName;
	}


	public double getpH() {
		return pH;
	}


	public void setpH(double pH) {
		this.pH = pH;
	}


	public double geteC() {
		return eC;
	}


	public void seteC(double eC) {
		this.eC = eC;
	}


	public double getcEC() {
		return cEC;
	}


	public void setcEC(double cEC) {
		this.cEC = cEC;
	}


	public double getPbs() {
		return pbs;
	}


	public void setPbs(double pbs) {
		this.pbs = pbs;
	}


	public double getNitrogen() {
		return nitrogen;
	}


	public void setNitrogen(double nitrogen) {
		this.nitrogen = nitrogen;
	}


	public double getOrganicMatter() {
		return organicMatter;
	}


	public void setOrganicMatter(double organicMatter) {
		this.organicMatter = organicMatter;
	}


	public double getIron() {
		return iron;
	}


	public void setIron(double iron) {
		this.iron = iron;
	}


	public double getZinc() {
		return zinc;
	}


	public void setZinc(double zinc) {
		this.zinc = zinc;
	}


	public double getManganese() {
		return manganese;
	}


	public void setManganese(double manganese) {
		this.manganese = manganese;
	}


	public double getCopper() {
		return copper;
	}


	public void setCopper(double copper) {
		this.copper = copper;
	}


	public double getPotassium() {
		return potassium;
	}


	public void setPotassium(double potassium) {
		this.potassium = potassium;
	}


	public double getPhosphorus() {
		return phosphorus;
	}


	public void setPhosphorus(double phosphorus) {
		this.phosphorus = phosphorus;
	}


	public double getCalcium() {
		return calcium;
	}


	public void setCalcium(double calcium) {
		this.calcium = calcium;
	}


	public double getMagnesium() {
		return magnesium;
	}


	public void setMagnesium(double magnesium) {
		this.magnesium = magnesium;
	}


	public double getSodium() {
		return sodium;
	}


	public void setSodium(double sodium) {
		this.sodium = sodium;
	}


	public double getSulfur() {
		return sulfur;
	}


	public void setSulfur(double sulfur) {
		this.sulfur = sulfur;
	}


	public MapModel getMap() {
		return map;
	}


	public void setMap(MapModel map) {
		this.map = map;
	}
	
	

	
	
}
