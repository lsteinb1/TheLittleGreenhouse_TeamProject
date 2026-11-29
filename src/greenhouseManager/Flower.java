package greenhouseManager;

/**
 * A plant classified as a Flower. Has a flowering growth stage that also serves as its harvestable growth stage.
 * 
 * @author Lydia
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
	public Flower(String name, int sellPrice, WateringReqs wateringReqs, SunReceived sunReqs,
			Size size) {
		super(name, sellPrice, wateringReqs, sunReqs, size);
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
