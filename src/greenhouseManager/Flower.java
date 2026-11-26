package greenhouseManager;

import edu.princeton.cs.algs4.SymbolDigraph;

/**
 * 
 */
public class Flower extends Plant {

	/**
	 * 
	 * @param soilWater
	 * @param growingReqGraph
	 * @param wateringReqs
	 * @param sunReqs
	 * @param size
	 * @param growthStage
	 */
	public Flower(double soilWater, WateringReqs wateringReqs, SunReceived sunReqs,
			Size size, GrowthStage growthStage) {
		super(soilWater, wateringReqs, sunReqs, size, growthStage);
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
