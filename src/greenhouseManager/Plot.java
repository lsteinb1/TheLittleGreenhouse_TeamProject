package greenhouseManager;

import java.io.File;

/**
 * TODO
 */
public class Plot {
	private int[] location = new int[2];
	private Plant plant;
	private boolean isWatered;
	private int growthDays;
	private SunReceived sunPos;
	private File sprite;
	private Size size;
	
	/**
	 * @param location
	 * @param plant
	 * @param isWatered
	 * @param growthDays
	 */
	public Plot(int[] location, boolean isWatered, int growthDays, SunReceived sunPos, File sprite, Size size) {
		this.location = location;
		this.isWatered = isWatered;
		this.growthDays = growthDays;
		this.sunPos = sunPos;
		this.sprite = sprite;
		this.size = size;
	}
	
	/**
	 * 
	 * @param seed
	 */
	public void plantSeed(Seed seed) {
		plant = seed.getPlant();
	}
	
	/**
	 * 
	 */
	public void water() {
		// TODO
	}
	
	/**
	 * 
	 */
	public void grow() {
		// TODO
	}
	
	/**
	 * 
	 */
	public int harvest() {
		return 0;
		// TODO
	}
	
	/**
	 * 
	 */
	public boolean isEmpty() {
		return false;
		// TODO
	}

	/**
	 * @return the x value of location (the zeroth value)
	 */
	public int getX() {
		return location[0];
	}
	
	/**
	 * @return the y value of location (the first value)
	 */
	public int getY() {
		return location[1];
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

	/**
	 * @return the sunPos
	 */
	public SunReceived getSunPos() {
		return sunPos;
	}

	/**
	 * @return the sprite
	 */
	public File getSprite() {
		return sprite;
	}

	/**
	 * @return the size
	 */
	public Size getSize() {
		return size;
	}
}
