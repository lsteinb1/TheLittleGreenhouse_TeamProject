package greenhouseManager;

import edu.princeton.cs.algs4.SymbolDigraph;

/**
 * TODO
 */
public abstract class Plant extends Item {
	private double soilWater;
	private SymbolDigraph growingReqGraph;
	private WateringReqs wateringReqs;
	private SunReceived sunReqs;
	private Size size;
	private GrowthStage growthStage;
	
	/**
	 * Initializes parameters for classes inheriting Plant.
	 * 
	 * @param soilWater - The amount of water in the soil of the plant.
	 * @param plantingReqGraph - A graph outlining the requirements for planting.
	 * @param growingRedGraph - A graph outlining the requirements for growing.
	 * @param wateringReqs
	 * @param sunReqs
	 * @param size
	 */
	public Plant(double soilWater,
			WateringReqs wateringReqs, SunReceived sunReqs, Size size, GrowthStage growthStage) {
		super();
		this.soilWater = soilWater;
		this.wateringReqs = wateringReqs;
		this.sunReqs = sunReqs;
		this.size = size;
		this.growthStage = growthStage;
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
	 * @return the growingRedGraph
	 */
	public SymbolDigraph getGrowingRedGraph() {
		return growingReqGraph;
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
