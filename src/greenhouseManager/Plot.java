package greenhouseManager;

import java.io.File;
import java.util.Map;

/**
 * A single plot of soil that can be used to grow one Plant.
 * 
 * @author Lydia
 */
public class Plot {
	private int[] location = new int[2];
	private Plant plant;
	private boolean isWatered;
	private int growthDays;
	private SunReceived sunPos;
	private File sprite;
	private Size size;
	private double soilWater;
	
	/**
	 * @param location
	 * @param growthDays
	 * @param sunPos
	 * @param sprite
	 * @param size
	 * 
	 */
	public Plot(int[] location, int growthDays, SunReceived sunPos, File sprite, Size size) {
		this.location = location;
		this.growthDays = growthDays;
		this.sunPos = sunPos;
		this.sprite = sprite;
		this.size = size;
		this.soilWater = 0.0;
		this.isWatered = soilWater > 0.0;
	}
	
	/**
	 * 
	 * @param seed
	 */
	public void plantSeed(Seed seed) {
		plant = seed.getPlant().clone();
	}
	
	/**
	 * 
	 */
	public void water() {
		if (soilWater < 1) {
			soilWater += 0.25;
		}
	}
	
	/**
	 * 
	 */
	public int harvest(Map<String, Integer> inventory, int amount) {
		inventory.put(plant.getName(), inventory.get(plant.getName()) + amount); // increments the count of plant by amount
		return amount;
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

	/**
	 * @return the soilWater
	 */
	public double getSoilWater() {
		return soilWater;
	}

	/**
	 * @param location the location to set
	 */
	public void setLocation(int[] location) {
		this.location = location;
	}
}
