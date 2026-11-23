/**
 * 
 */
package greenhouseManager;

import edu.princeton.cs.algs4.SymbolDigraph;

/**
 * TODO
 */
public class Vegetable extends Plant {
	/**
	 * @param name
	 * @param color
	 * @param sellPrice
	 * @param soilWater
	 * @param growingReqGraph
	 * @param wateringReqs
	 * @param sunReqs
	 * @param size
	 * @param growthStage
	 */
	public Vegetable(String name, String color, int sellPrice, double soilWater, SymbolDigraph growingReqGraph,
			WateringReqs wateringReqs, SunReceived sunReqs, Size size, GrowthStage growthStage) {
		super(name, color, sellPrice, soilWater, growingReqGraph, wateringReqs, sunReqs, size, growthStage);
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
}
