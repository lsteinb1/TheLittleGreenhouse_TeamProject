package greenhouseManager;

import edu.princeton.cs.algs4.LinearProbingHashST;


/**
 * A Plant classified as a vegetable.
 * 
 * @author Lydia
 * 
 */
public class Vegetable extends Plant {
	// I feel like the growth stages could use fewer variables? But I'm not sure how
	LinearProbingHashST<Integer, GrowthStage> growthPattern = new LinearProbingHashST<>();
	GrowthStage[] growthStages = {GrowthStage.UNPLANTED, GrowthStage.SEED, GrowthStage.SEEDLING,
			GrowthStage.SPROUT, GrowthStage.SMALL_PLANT, GrowthStage.PLANT, GrowthStage.FLOWERING, GrowthStage.PRODUCING};
	GrowthStage growthStage;
	int growthStageNum;
	/**
	 *
	 * @param soilWater - The amount of water in the soil of the plant.
	 * @param growingReqGraph
	 * @param wateringReqs
	 * @param sunReqs
	 * @param size
	 * @param growthStage
	 */
	public Vegetable(String name, int sellPrice,
			WateringReqs wateringReqs, SunReceived sunReqs, Size size) {
		super(name, sellPrice, wateringReqs, sunReqs, size);
		growthStage = GrowthStage.UNPLANTED;
		growthStageNum = 0;
		
		int i = 0;
		for (GrowthStage stage : growthStages) {
			growthPattern.put(i, stage);
		}
	}

	@Override
	public void advanceGrowth() {
		growthStage = growthPattern.get(growthStageNum++);
	}

	@Override
	public boolean isMature() {
		return growthStage == growthPattern.get(growthPattern.size() - 1); // if at last stage
	}
}
