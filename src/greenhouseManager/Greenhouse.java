
package greenhouseManager;

import edu.princeton.cs.algs4.LinearProbingHashST;

/**
 * Manages greenhouse time, plant progression, and garden plots.
 */
public class Greenhouse {

    private int currentDay = 0;
    private LinearProbingHashST<String, Plant> plantTypes;
    private LinearProbingHashST<String, LinearProbingHashST<String, Plot>> gardens;

    public Greenhouse(int currentDay, LinearProbingHashST<String, Plant> plantTypes) {
        this.currentDay = currentDay;
        this.plantTypes = plantTypes;
        this.gardens = new LinearProbingHashST<String, LinearProbingHashST<String, Plot>>();
    }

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

    public int getCurrentDay() {
        return currentDay;
    }

    public LinearProbingHashST<String, Plant> getPlantTypes() {
        return plantTypes;
    }

    public LinearProbingHashST<String, LinearProbingHashST<String, Plot>> getGardens() {
        return gardens;
    }

    public void addGarden(String gardenName) {
        if (!gardens.contains(gardenName)) {
            gardens.put(gardenName, new LinearProbingHashST<String, Plot>());
        }
    }

    public void addPlot(String gardenName, String plotName, Plot plot) {
        addGarden(gardenName);
        gardens.get(gardenName).put(plotName, plot);
    }

    public Plot getPlot(String gardenName, String plotName) {
        if (!gardens.contains(gardenName)) {
            return null;
        }

        return gardens.get(gardenName).get(plotName);
    }
}
