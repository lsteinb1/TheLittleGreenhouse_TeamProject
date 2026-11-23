package greenhouseManager;

/**
 * TODO
 */
public class Plot {
	private int[] location;
	private Plant plant;
	private boolean isWatered;
	private int growthDays;
	
	/**
	 * @param location
	 * @param plant
	 * @param isWatered
	 * @param growthDays
	 */
	public Plot(int[] location, Plant plant, boolean isWatered, int growthDays) {
		this.location = location;
		this.plant = plant;
		this.isWatered = isWatered;
		this.growthDays = growthDays;
	}

	/**
	 * @return the location
	 */
	public int[] getLocation() {
		return location;
	}

	/**
	 * @return the plant
	 */
	public Plant getPlant() {
		return plant;
	}

	/**
	 * @return the isWatered
	 */
	public boolean isWatered() {
		return isWatered;
	}

	/**
	 * @return the growthDays
	 */
	public int getGrowthDays() {
		return growthDays;
	}
}
