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
	private int dayPlanted;
	private Plot plot;
	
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
	 * Advances the growth stage of the plant.
	 */
	public abstract void advanceGrowth();
	
	/**
	 * Returns whether the plant is mature and ready for harvesting.
	 * @return isMature
	 */
	public abstract boolean isMature();

	/**
	 * @return the name
	 */
	public String getName() {
		return super.getName();
	}

	/**
	 * @return the sellPrice
	 */
	public int getSellPrice() {
		return super.getSellPrice();
	}

	/**
	 * @return the growingRedGraph
	 */
	public SymbolDigraph getGrowingRedGraph() {
		return growingReqGraph;
	}

	/**
	 * Returns the plant's watering requirements.
	 * @return the wateringReqs enum value
	 */
	public WateringReqs getWateringReqs() {
		return wateringReqs;
	}
	
	/**
	 * @return the required amount of soil water for the plant to grow
	 */
	public double getSoilWaterReq() {
		double soilWaterReq;
		
		switch(wateringReqs) {
			case WateringReqs.HIGH_WATER_NEED:
				soilWaterReq = 0.75;
				break;
			case WateringReqs.MED_WATER_NEED:
				soilWaterReq = 0.50;
				break;
			case WateringReqs.LOW_WATER_NEED:
				soilWaterReq = 0.25;
				break;
			default:
				soilWaterReq = 0.25;
				break;
		}
		
		return soilWaterReq;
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

	/**
	 * @return the dayPlanted
	 */
	public int getDayPlanted() {
		return dayPlanted;
	}

	/**
	 * @param dayPlanted the dayPlanted to set
	 */
	public void setDayPlanted(int dayPlanted) {
		this.dayPlanted = dayPlanted;
	}

	/**
	 * @return the plot
	 */
	public Plot getPlot() {
		return plot;
	}

	/**
	 * @param plot the plot to set
	 */
	public void setPlot(Plot plot) {
		this.plot = plot;
	}
}
