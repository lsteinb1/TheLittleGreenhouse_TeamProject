package greenhouseManager;

/**
 * TODO
 */
public abstract class Item implements Comparable<Item> {
	/**
	 * The name of the item.
	 */
	String name;
	/**
	/**
	 * The sell price of the item, in gold.
	 */
	int sellPrice;
	
	public static void sell() {
		// TODO
	}

	@Override
	public int compareTo(Item o) {
		// TODO Auto-generated method stub
		return 0;
	}
}
