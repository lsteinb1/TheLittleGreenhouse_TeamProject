package greenhouseManager;

import edu.princeton.cs.algs4.SymbolDigraph;

/**
 * An item that can be planted and grows into a Plant.
 * 
 * @author Lydia
 */
public class Seed extends Item {
	private Plant plant;
	private SymbolDigraph plantingReqGraph;
	
	/**
	 * @param plant
	 * @param plantingReqGraph
	 */
	public Seed(String name, int sellPrice, Plant plant) {
		super(name, sellPrice);
		this.plant = plant;
	}

	public static boolean canBePlanted(Plot plot) {
		return false;
		// TODO
	}

	/**
	 * @return the plant
	 */
	public Plant getPlant() {
		return plant;
	}

	/**
	 * @return the plantingReqGraph
	 */
	public SymbolDigraph getPlantingReqGraph() {
		return plantingReqGraph;
	}
}