package greenhouseManager;

import edu.princeton.cs.algs4.SymbolDigraph;

/**
 * Represents a vegetable that can be grown in the greenhouse.
 */
public class Vegetable extends Plant {

    public Vegetable(String name, String color, int sellPrice, double soilWater, SymbolDigraph growingReqGraph, WateringReqs wateringReqs, SunReceived sunReqs, Size size, GrowthStage growthStage) {

        super(name, color, sellPrice, soilWater, growingReqGraph,
              wateringReqs, sunReqs, size, growthStage);
    }

    @Override
    public void advanceGrowth() {
        GrowthStage currentStage = getGrowthStage();

        // Stop if the vegetable is already producing.
        if (currentStage != GrowthStage.PRODUCING) {
            GrowthStage nextStage = GrowthStage.values()[currentStage.ordinal() + 1];

            setGrowthStage(nextStage);
        }
    }

    @Override
    public boolean isMature() {
        return getGrowthStage() == GrowthStage.PRODUCING;
    }
}
