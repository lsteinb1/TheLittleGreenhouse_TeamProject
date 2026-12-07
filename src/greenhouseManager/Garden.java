package greenhouseManager;

import edu.princeton.cs.algs4.LinearProbingHashST;

/**
 * A container for Plots.
 * 
 * @author Lydia
 */
public class Garden {
	private LinearProbingHashST<String, Plot> plots;
	private int plantCount;

	/**
	 * @param plots
	 */
	public Garden(LinearProbingHashST<String, Plot> plots) {
		this.plots = plots;
	}

	/**
	 * @return the plots
	 */
	public LinearProbingHashST<String, Plot> getPlots() {
		return plots;
	}

	/**
	 * @return the plantCount
	 */
	public int getPlantCount() {
		return plantCount;
	}

	/**
	 * @param plantCount the plantCount to set
	 */
	public void setPlantCount(int plantCount) {
		this.plantCount = plantCount;
	}
}