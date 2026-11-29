package greenhouseManager;

/**
 * A plant classified as an Herb.
 * 
 * @author Lydia
 */
public class Herb extends Plant {

	/**
	 * 
	 * @param soilWater
	 * @param growingReqGraph
	 * @param wateringReqs
	 * @param sunReqs
	 * @param size
	 * @param growthStage
	 */
	public Herb(String name, int sellPrice, WateringReqs wateringReqs, SunReceived sunReqs,
			Size size) {
		super(name, sellPrice, wateringReqs, sunReqs, size);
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
