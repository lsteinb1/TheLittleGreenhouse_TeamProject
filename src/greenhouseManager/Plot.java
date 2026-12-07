package greenhouseManager;

import java.io.File;

/**
 * A single plot of soil that can be used to grow one Plant.
 * 
 * @author Lydia
 */
public class Plot {
	private int[] location = new int[2];
	private Plant plant;
	private boolean isWatered;
	private SunReceived sunPos;
	private File sprite;
	private Size size;
	private double soilWater;
	private Garden garden;
	
	/**
	 * @param location
	 * @param growthDays
	 * @param sunPos
	 * @param sprite
	 * @param size
	 * 
	 */
	public Plot(int[] location, SunReceived sunPos, File sprite, Size size, Garden garden) {
		this.location = location;
		this.sunPos = sunPos;
		this.sprite = sprite;
		this.size = size;
		this.soilWater = 0.0;
		this.isWatered = soilWater > 0.0;
		this.garden = garden;
	}
	
	/**
	 * Tries to plant a seed and associate the plot with its plant.
	 * @param seed
	 */
	public boolean plantSeed(Seed seed) {
		if (sunPos == seed.getPlant().getSunReqs()) {
			plant = seed.getPlant().clone();
			MainFrame.getGreenhouse().getInventory().removeItem(seed, 1);
			return true;
		}
		else {
			System.out.println("Can't plant the seed because it doesn't require the amount of sun received by this plot. This plant needs: " + seed.getPlant().getSunReqs().toString());
			return false;
		}
	}
	
	/**
	 * Removes the plant in the plot.
	 */
	public void removePlant() {
		plant = null;
	}
	
	/**
	 * Waters the soil in the plot, increasing its water saturation.
	 */
	public void water() {
		if (soilWater < 1) {
			soilWater += 0.25;
		}
	}
	
	/**
	 * Decreases the amount of water in the plot's soil.
	 */
	public void decreaseWater() {
		if (soilWater > 0.24) {
			soilWater -= 0.25;
		}
	}
	
	/**
	 * Harvests the plant in the plot and gives the player the corresponding item(s).
	 * @return amount
	 */
	public int harvest(Inventory inventory, int amount) {
		inventory.addItem(plant, amount);
		
		return amount;
	}
	
	/**
	 * Checks if the plot has a Plant.
	 */
	public boolean isEmpty() {
		return plant == null;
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
	public void setLocation(int x, int y) {
		this.location[0] = x;
		this.location[1] = y;
	}

	/**
	 * @return the garden
	 */
	public Garden getGarden() {
		return garden;
	}
}
