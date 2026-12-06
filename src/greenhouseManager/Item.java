package greenhouseManager;

/**
 * An obtainable object in the game that can be kept in the Inventory.
 * 
 * @author Lydia
 */
public abstract class Item implements Comparable<Item> {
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

	public static void sell() {
		// TODO
	}

	@Override
	public int compareTo(Item o) {
		// TODO Auto-generated method stub
		return 0;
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
}
