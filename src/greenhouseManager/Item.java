package greenhouseManager;

/**
 * An obtainable object in the game that can be kept in the Inventory.
 * 
 * @author Lydia + Rowan
 */
public abstract class Item implements Comparable<Item>, Cloneable {
	/**
	 * The name of the item.
	 */
	private String name;
	/**
	/**
	 * The sell price of the item, in gold.
	 */
	private int sellPrice;
	
	/**
	 * @param name
	 * @param sellPrice
	 */
	public Item(String name, int sellPrice) {
		this.name = name;
		this.sellPrice = sellPrice;
	}

	@Override
	public int compareTo(Item other) {
	    if (other == null) {
	        return 1;
	    }

	    int classComparison = this.getClass().getName()
	        .compareTo(other.getClass().getName());

	    if (classComparison != 0) {
	        return classComparison;
	    }

	    return this.getName().compareToIgnoreCase(other.getName());
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @return the sellPrice
	 */
	public int getSellPrice() {
		return sellPrice;
	}
	
	@Override
	protected abstract Item clone();
	
	/**
	 * Checks if the two Items are instances of the same Item
	 * 
	 * @param plant
	 * @return
	 */
	public boolean equals(Item item) {
		if (this.getClass() == item.getClass()) {
			if(this.getName() == item.getName()) {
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
