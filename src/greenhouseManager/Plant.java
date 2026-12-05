package greenhouseManager;

import edu.princeton.cs.algs4.SymbolDigraph;

/**
 * An item that can be watered, grown, and harvested.
 * 
 * @author Lydia
 */
public abstract class Plant extends Item implements Cloneable {
	private SymbolDigraph growingReqGraph;
	private WateringReqs wateringReqs;
	private SunReceived sunReqs;
	private Size size;
	private GrowthStage growthStage = GrowthStage.UNPLANTED;
	private Seed seed;
	private int count;
	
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
	public Plant(String name, int sellPrice, WateringReqs wateringReqs,
			SunReceived sunReqs, Size size) {
		super(name, sellPrice);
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
	 * @return the sellPrice
	 */
	public int getSellPrice() {
		return sellPrice;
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

	/**
	 * @return the seed
	 */
	public Seed getSeed() {
		return seed;
	}

	/**
	 * @param seed the seed to set
	 */
	public void setSeed(Seed seed) {
		this.seed = seed;
	}

	/**
	 * @return the count
	 */
	public int getCount() {
		return count;
	}

	/**
	 * @param count the count to set
	 */
	public void setCount(int count) {
		this.count = count;
	}

	/**
	 * @param growthStage the growthStage to set
	 */
	public void setGrowthStage(GrowthStage growthStage) {
		this.growthStage = growthStage;
	}

	@Override
	protected abstract Plant clone();

	/**
	 * Checks if the two Plants are instances of the same Plant
	 * 
	 * @param plant
	 * @return
	 */
	public boolean equals(Plant plant) {
		if (this.getClass() == plant.getClass()) {
			if(this.getName() == plant.getName()) {
				return true;
			}
			else {
				return false;
			}
		}
		else {
			return false;
		}
	}

	@Override
	public int hashCode() {
		return super.hashCode();
	}
}
