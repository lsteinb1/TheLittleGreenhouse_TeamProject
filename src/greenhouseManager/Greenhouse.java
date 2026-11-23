package greenhouseManager;

import edu.princeton.cs.algs4.LinearProbingHashST;

/**
 * TODO
 */
public class Greenhouse {
	private int currentDay = 0;
	private LinearProbingHashST<String, Plant> plantTypes;
	
	/**
	 * @param currentDay
	 * @param plantTypes
	 */
	public Greenhouse(int currentDay, LinearProbingHashST<String, Plant> plantTypes) {
		this.currentDay = currentDay;
		this.plantTypes = plantTypes;
	}

	/**
	 * TODO
	 */
	public static void nextDay() {
		// TODO
	}

	/**
	 * @return the currentDay
	 */
	public int getCurrentDay() {
		return currentDay;
	}

	/**
	 * @return the plantTypes
	 */
	public LinearProbingHashST<String, Plant> getPlantTypes() {
		return plantTypes;
	}
}
