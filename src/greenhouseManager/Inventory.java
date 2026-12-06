
package greenhouseManager;

import edu.princeton.cs.algs4.RedBlackBST;

/**
 * Manages the player's inventory.
 * Stores items and their quantities.
 * Items of the same type stack together.
 */
public class Inventory {

    private RedBlackBST<Item, Integer> items;

    /**
     * Creates an empty inventory.
     */
    public Inventory() {
        items = new RedBlackBST<Item, Integer>();
    }

    /**
     * Creates an inventory with an existing item table.
     *
     * @param items the existing item table
     */
    public Inventory(RedBlackBST<Item, Integer> items) {
        if (items == null) {
            this.items = new RedBlackBST<Item, Integer>();
        } else {
            this.items = items;
        }
    }

    /**
     * Adds an item to the inventory.
     * If the item already exists, its quantity increases.
     *
     * @param item the item to add
     * @param amount the amount to add
     */
    public void addItem(Item item, int amount) {

        if (item == null || amount <= 0) {
            return;
        }

        int currentAmount = getItemCount(item);

        items.put(item, currentAmount + amount);
    }

    /**
     * Removes an item from the inventory.
     * If the quantity reaches zero, the item is deleted.
     *
     * @param item the item to remove
     * @param amount the amount to remove
     * @return true if the item was successfully removed
     */
    public boolean removeItem(Item item, int amount) {

        if (item == null || amount <= 0) {
            return false;
        }

        if (!items.contains(item)) {
            return false;
        }

        int currentAmount = items.get(item);

        if (currentAmount < amount) {
            return false;
        }

        int remainingAmount = currentAmount - amount;

        if (remainingAmount == 0) {
            items.delete(item);
        } else {
            items.put(item, remainingAmount);
        }

        return true;
    }

    /**
     * Returns the quantity of an item.
     *
     * @param countItem the item to check
     * @return the quantity, or zero if it is not present
     */
    public int getItemCount(Item countItem) {

        if (countItem == null || !items.contains(countItem)) {
            return 0;
        }

        return items.get(countItem);
    }

    /**
     * Checks whether an item exists in the inventory.
     *
     * @param item the item to check
     * @return true if the inventory contains the item
     */
    public boolean containsItem(Item item) {

        return item != null && items.contains(item);
    }

    /**
     * Returns whether the inventory is empty.
     *
     * @return true if no items are stored
     */
    public boolean isEmpty() {

        return items.isEmpty();
    }

    /**
     * Returns the number of different item types.
     *
     * @return the number of item types
     */
    public int getUniqueItemCount() {

        return items.size();
    }

    /**
     * Removes every item from the inventory.
     */
    public void clear() {

        items = new RedBlackBST<Item, Integer>();
    }

    /**
     * Returns the inventory's item table.
     *
     * @return the item table
     */
    public RedBlackBST<Item, Integer> getItems() {

        return items;
    }
}
