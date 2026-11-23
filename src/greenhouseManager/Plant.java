package greenhouseManager;

import edu.princeton.cs.algs4.SymbolDigraph;

/**
 * TODO
 */
public abstract class Plant {
	private String name;
	private String color;
	private int sellPrice;
	private double soilWater;
	private SymbolDigraph plantingReqGraph;
	private SymbolDigraph growingRedGraph;
	private WateringReqs wateringReqs;
	private SunReceived sunReqs;
	private Size size;
	
	/**
	 * Initializes parameters for classes inheriting Plant.
	 * 
	 * @param name
	 * @param color
	 * @param sellPrice
	 * @param soilWater
	 * @param plantingReqGraph
	 * @param growingRedGraph
	 * @param wateringReqs
	 * @param sunReqs
	 * @param size
	 */
	public Plant(String name, String color, int sellPrice, double soilWater, SymbolDigraph plantingReqGraph,
			SymbolDigraph growingRedGraph, WateringReqs wateringReqs, SunReceived sunReqs, Size size) {
		this.name = name;
		this.color = color;
		this.sellPrice = sellPrice;
		this.soilWater = soilWater;
		this.plantingReqGraph = plantingReqGraph;
		this.growingRedGraph = growingRedGraph;
		this.wateringReqs = wateringReqs;
		this.sunReqs = sunReqs;
		this.size = size;
	}

	/**
	 * TODO
	 */
	public abstract void advanceGrowth();
	
	/**
	 * TODO
	 * @return
	 */
	public abstract boolean isMature();

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @return the color
	 */
	public String getColor() {
		return color;
	}

	/**
	 * @return the sellPrice
	 */
	public int getSellPrice() {
		return sellPrice;
	}

	/**
	 * @return the soilWater
	 */
	public double getSoilWater() {
		return soilWater;
	}

	/**
	 * @return the plantingReqGraph
	 */
	public SymbolDigraph getPlantingReqGraph() {
		return plantingReqGraph;
	}

	/**
	 * @return the growingRedGraph
	 */
	public SymbolDigraph getGrowingRedGraph() {
		return growingRedGraph;
	}

	/**
	 * @return the wateringReqs
	 */
	public WateringReqs getWateringReqs() {
		return wateringReqs;
	}

	/**
	 * @return the sunReqs
	 */
	public SunReceived getSunReqs() {
		return sunReqs;
	}

	/**
	 * @return the size
	 */
	public Size getSize() {
		return size;
	}

	/**
	 * @return the growthStage
	 */
	public GrowthStage getGrowthStage() {
		return growthStage;
	}
}
