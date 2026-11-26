package greenhouseManager;

import edu.princeton.cs.algs4.LinearProbingHashST;
import edu.princeton.cs.algs4.SymbolDigraph;

/**
 * TODO
 */
public class Greenhouse {
	private int currentDay = 0;
	private static LinearProbingHashST<String, Plant> plantTypes = new LinearProbingHashST<>();
	public Garden[] gardens;
	
	/**
	 * @param currentDay
	 * @param plantTypes
	 * @param gardens
	 */
	public Greenhouse(int currentDay, Garden[] gardens) {
		this.currentDay = currentDay;
		this.gardens = gardens;
		plantTypes.put("Tomato", new Vegetable(0.0, WateringReqs.HIGH_WATER_NEED, SunReceived.FULL_SUN, Size.MEDIUM, GrowthStage.SEED));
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
	public static LinearProbingHashST<String, Plant> getPlantTypes() {
		return plantTypes;
	}
}
