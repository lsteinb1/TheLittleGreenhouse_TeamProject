package greenhouseManager;

import edu.princeton.cs.algs4.LinearProbingHashST;

/**
 * Handles the current day, types of plants, and counts of plants, as well as holding Gardens.
 * 
 * @author Lydia
 */
public class Greenhouse {
	private int currentDay = 0;
	private static LinearProbingHashST<String, Plant> plantTypes = new LinearProbingHashST<>();
	private LinearProbingHashST<String, Garden> gardens;
	private int allPlantsCount;
	
	/**
	 * @param currentDay
	 * @param plantTypes
	 * @param gardens
	 */
	public Greenhouse(int currentDay, LinearProbingHashST<String, Garden> gardens) {
		this.currentDay = currentDay;
		this.gardens = gardens;
		plantTypes.put("Tomato", new Vegetable("Tomato", 20, WateringReqs.HIGH_WATER_NEED, SunReceived.FULL_SUN, Size.MEDIUM));
		plantTypes.get("Tomato").setSeed(new Seed("Tomato", 10, Greenhouse.getPlantTypes().get("Tomato")));
	}

	/**
	 * TODO
	 */
	public void nextDay() {
		currentDay++;
		
	}

	/**
	 * @return the currentDay
	 */
	public int getCurrentDay() {
		return currentDay;
	}
	
	public void addPlant(Plant plant, Garden garden) {
		plant.setCount(plant.getCount() + 1);
		garden.setPlantCount(garden.getPlantCount() + 1);
		allPlantsCount++;
	}

	/**
	 * @return the plantTypes
	 */
	public static LinearProbingHashST<String, Plant> getPlantTypes() {
		return plantTypes;
	}

	/**
	 * @return the allPlantsCount
	 */
	public int getAllPlantsCount() {
		return allPlantsCount;
	}

	/**
	 * @return the gardens
	 */
	public LinearProbingHashST<String, Garden> getGardens() {
		return gardens;
	}
}
