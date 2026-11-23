package greenhouseManager;

import edu.princeton.cs.algs4.SymbolDigraph;

/**
 * TODO
 */
public class Seed extends Item {
	private Plant plant;
	private SymbolDigraph plantingReqGraph;
	
	/**
	 * 
	 */
	public Seed() {
		super();
		// TODO Auto-generated constructor stub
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