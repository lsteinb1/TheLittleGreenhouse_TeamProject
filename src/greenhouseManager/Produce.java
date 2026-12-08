package greenhouseManager;

import edu.princeton.cs.algs4.LinearProbingHashST;


/**
 * A Plant classified as a type of produce - fruit, vegetable, or herb.
 * 
 * @author Lydia
 * 
 */
public class Produce extends Plant implements Cloneable {
	// I feel like the growth stages could use fewer variables? But I'm not sure how
	private LinearProbingHashST<Integer, GrowthStage> growthPattern = new LinearProbingHashST<>();
	private GrowthStage[] growthStages = {GrowthStage.UNPLANTED, GrowthStage.SEED, GrowthStage.SEEDLING,
			GrowthStage.SPROUT, GrowthStage.SMALL_PLANT, GrowthStage.PLANT, GrowthStage.PRODUCING};
	private int growthStageNum;
	/**
	 *
	 * @param soilWater - The amount of water in the soil of the plant.
	 * @param growingReqGraph
	 * @param wateringReqs
	 * @param sunReqs
	 * @param size
	 * @param growthStage
	 */
	public Produce(String name, int sellPrice,
			WateringReqs wateringReqs, SunReceived sunReqs, Size size) {
		super(name, sellPrice, wateringReqs, sunReqs, size);
		growthStageNum = 0;
		
		int i = 0;
		for (GrowthStage stage : growthStages) {
			growthPattern.put(i, stage);
			i++;
		}
	}

	@Override
	public void advanceGrowth() {
		if (growthStageNum < growthPattern.size() - 1) {
			this.setGrowthStage(growthPattern.get(++growthStageNum));
		}
		else {
			// do nothing
		}
		
	}

	@Override
	public boolean isMature() {
		return this.getGrowthStage() == growthPattern.get(growthPattern.size() - 1); // if at last stage
	}

	/**
	 * @return the growthStages
	 */
	public GrowthStage[] getGrowthStages() {
		return growthStages;
	}

	/**
	 * @return the growthPattern
	 */
	public LinearProbingHashST<Integer, GrowthStage> getGrowthPattern() {
		return growthPattern;
	}

	/**
	 * @param growthStageNum the growthStageNum to set
	 */
	public void setGrowthStageNum(int growthStageNum) {
		this.growthStageNum = growthStageNum;
	}

	/**
	 * @return the growthStageNum
	 */
	public int getGrowthStageNum() {
		return growthStageNum;
	}
	
	@Override
	protected Plant clone() {
		return new Produce(this.getName(), this.getSellPrice(), this.getWateringReqs(), this.getSunReqs(), this.getSize());
	}
}
