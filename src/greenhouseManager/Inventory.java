package greenhouseManager;

import edu.princeton.cs.algs4.RedBlackBST;

/**
 * TODO
 */
public class Inventory {
	private RedBlackBST<Item, Integer> items;

	/**
	 * @param items
	 */
	public Inventory(RedBlackBST<Item, Integer> items) {
		this.items = items;
	}
	
	/**
	 * 
	 * @param item
	 * @param amount
	 */
	public void addItem(Item item, int amount) {
		// TODO
	}
	
	/**
	 * 
	 * @param item
	 * @param amount
	 * @return
	 */
	public boolean removeItem(Item item, int amount) {
		return false;
		// TODO
	}
	
	/**
	 * 
	 * @param countItem
	 * @return
	 */
	public int getItemCount(Item countItem) {
		return 0;
		// TODO
	}

	/**
	 * @return the items
	 */
	public RedBlackBST<Item, Integer> getItems() {
		return items;
	}
}
