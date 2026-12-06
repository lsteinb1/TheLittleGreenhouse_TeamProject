package greenhouseManager;

import edu.princeton.cs.algs4.LinearProbingHashST;

/**
 * Manages greenhouse time, plant progression, inventory, and garden plots.
 */
public class Greenhouse {

    private int currentDay = 0;

    private LinearProbingHashST<String, Plant> plantTypes;

    private LinearProbingHashST<String, LinearProbingHashST<String, Plot>> gardens;

    private Inventory inventory;

    /**
     * Creates a greenhouse.
     *
     * @param currentDay the starting day
     * @param plantTypes the available plant types
     */
    public Greenhouse(int currentDay, LinearProbingHashST<String, Plant> plantTypes) {

        this.currentDay = currentDay;
        this.plantTypes = plantTypes;
        this.gardens = new LinearProbingHashST<String, LinearProbingHashST<String, Plot>>();
        this.inventory = new Inventory();
    }

    /**
     * Advances the greenhouse by one day.
     * Updates the growth of plants in all gardens.
     */
    public void nextDay() {

        currentDay++;

        for (String gardenName : gardens.keys()) {

            LinearProbingHashST<String, Plot> plots = gardens.get(gardenName);

            for (String plotName : plots.keys()) {

                Plot plot = plots.get(plotName);

                if (plot.hasPlant()) {
                    plot.advanceDay();
                }
            }
        }
    }

    /**
     * Returns the current day.
     *
     * @return the current day
     */
    public int getCurrentDay() {
        return currentDay;
    }

    /**
     * Returns the available plant types.
     *
     * @return the plant types
     */
    public LinearProbingHashST<String, Plant> getPlantTypes() {
        return plantTypes;
    }

    /**
     * Returns all greenhouse gardens.
     *
     * @return the gardens
     */
    public LinearProbingHashST<String, LinearProbingHashST<String, Plot>> getGardens() {
        return gardens;
    }

    /**
     * Returns the player's inventory.
     *
     * @return the greenhouse inventory
     */
    public Inventory getInventory() {
        return inventory;
    }

    /**
     * Adds a garden if it does not already exist.
     *
     * @param gardenName the garden name
     */
    public void addGarden(String gardenName) {

        if (!gardens.contains(gardenName)) {
            gardens.put(gardenName, new LinearProbingHashST<String, Plot>());
        }
    }

    /**
     * Adds a plot to a garden.
     *
     * @param gardenName the garden name
     * @param plotName the plot name
     * @param plot the plot to add
     */
    public void addPlot(String gardenName, String plotName, Plot plot) {

        addGarden(gardenName);

        gardens.get(gardenName).put(plotName, plot);
    }

    /**
     * Gets a plot from a garden.
     *
     * @param gardenName the garden name
     * @param plotName the plot name
     * @return the requested plot, or null if not found
     */
    public Plot getPlot(String gardenName, String plotName) {

        if (!gardens.contains(gardenName)) {
            return null;
        }

        return gardens.get(gardenName).get(plotName);
    }
}
