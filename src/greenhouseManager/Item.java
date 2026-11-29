package greenhouseManager;

/**
 * Abstract parent class for greenhouse items.
 */
public abstract class Item {

    protected String name;
    protected String color;
    protected int sellPrice;

    /**
     * Initializes an item.
     *
     * @param name the item name
     * @param color the item color
     * @param sellPrice the item selling price
     */
    public Item(String name, String color, int sellPrice) {
        this.name = name;
        this.color = color;
        this.sellPrice = sellPrice;
    }

    /**
     * Sells the item and returns its selling price.
     *
     * @return the amount of money earned
     */
    public int sell() {
        return sellPrice;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getSellPrice() {
        return sellPrice;
    }
}

