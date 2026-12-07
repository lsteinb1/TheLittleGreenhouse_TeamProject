package greenhouseManager;

import edu.princeton.cs.algs4.SymbolDigraph;

/**
 * An item that can be planted and grows into a Plant.
 * 
 * @author Lydia
 */
public class Seed extends Item implements Cloneable {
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
	
	@Override
	protected Seed clone() {
		return new Seed(this.getName(), this.getSellPrice(), this.getPlant());
	}

	/**
	 * Checks if the two Plants are instances of the same Plant
	 * 
	 * @param plant
	 * @return
	 */
	public boolean equals(Seed seed) {
		if (this.getClass() == seed.getClass()) {
			if(this.getPlant() == seed.getPlant()) {
				return true;
			}
			else {
				return false;
			}
		}
		else {
			return false;
		}
	}

	@Override
	public int hashCode() {
		return super.hashCode();
	}
}