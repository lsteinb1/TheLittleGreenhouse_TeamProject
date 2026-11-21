/**
 * 
 */
package greenhouseManager;

import edu.princeton.cs.algs4.SymbolDigraph;

/**
 * TODO
 */
public class Vegetable extends Plant {
	private GrowthStageVegetable growthStage;
	
	/**
	 * Initializes a vegetable.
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
	public Vegetable(String name, String color, int sellPrice, double soilWater, SymbolDigraph plantingReqGraph,
			SymbolDigraph growingRedGraph, WateringReqs wateringReqs, SunReceived sunReqs, Size size) {
		super(name, color, sellPrice, soilWater, plantingReqGraph, growingRedGraph, wateringReqs, sunReqs, size);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void advanceGrowth() {
		// TODO Auto-generated method stub

	}

	@Override
	public boolean isMature() {
		// TODO Auto-generated method stub
		return false;
	}

	/**
	 * @return the growthStage
	 */
	public GrowthStageVegetable getGrowthStage() {
		return growthStage;
	}

}
