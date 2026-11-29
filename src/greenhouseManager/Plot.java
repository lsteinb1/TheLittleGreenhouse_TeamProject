package greenhouseManager;

/**
 * Represents an individual garden plot.
 */
public class Plot {

    private int[] location;
    private Plant plant;
    private double waterLevel;
    private int growthDays;

    public Plot(int[] location, Plant plant, boolean isWatered, int growthDays) {
        this.location = location.clone();
        this.plant = plant;
        this.waterLevel = isWatered ? 100.0 : 0.0;
        this.growthDays = growthDays;

        if (plant != null) {
            plant.setSoilWater(this.waterLevel);
        }
    }

    // Water the plot completely
    public void water() {
        setWaterLevel(100.0);
    }

    // Set the plot's water level between 0 and 100
    public void setWaterLevel(double waterLevel) {
        this.waterLevel = Math.max(0.0, Math.min(100.0, waterLevel));

        if (plant != null) {
            plant.setSoilWater(this.waterLevel);
        }
    }

    // Get the plot's current water level
    public double getWaterLevel() {
        return waterLevel;
    }

    // Compatibility with code that uses getSoilWater()
    public double getSoilWater() {
        return waterLevel;
    }

    // Check whether the plot has any water
    public boolean isWatered() {
        return waterLevel > 0.0;
    }

    // Get the plot's grid location
    public int[] getLocation() {
        return location.clone();
    }

    // Get the plant currently growing in the plot
    public Plant getPlant() {
        return plant;
    }

    // Add a plant if the plot is empty
    public void plant(Plant plant) {
        if (this.plant == null && plant != null) {
            this.plant = plant;
            growthDays = 0;
            plant.setSoilWater(waterLevel);
        }
    }

    // Remove the current plant
    public void removePlant() {
        plant = null;
        growthDays = 0;
    }

    // Check whether the plot contains a plant
    public boolean hasPlant() {
        return plant != null;
    }

    // Get the number of days the plant has grown
    public int getGrowthDays() {
        return growthDays;
    }

    // Advance the plant by one day if the plot is watered
    public void advanceDay() {
        if (plant != null && isWatered()) {
            growthDays++;
            plant.advanceGrowth();
            setWaterLevel(0.0);
        }
    }

    // Check whether the plant is mature enough to harvest
    public boolean isReadyToHarvest() {
        return plant != null && plant.isMature();
    }
    
    public int getX() {
        return location[0];
    }

    public int getY() {
        return location[1];
    }
}
