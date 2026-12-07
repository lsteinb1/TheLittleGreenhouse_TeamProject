package greenhouseManager;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import edu.princeton.cs.algs4.LinearProbingHashST;
import edu.princeton.cs.algs4.Queue;

/**
 * Handles the current day, types of plants, and counts of plants, as well as holding Gardens.
 * 
 * @author Lydia
 */
public class Greenhouse {
	private int currentDay = 1;
	private static LinearProbingHashST<String, Plant> plantTypes = new LinearProbingHashST<>();
	private LinearProbingHashST<String, Garden> gardens;
	private LinearProbingHashST<String, Integer> plantCounts = new LinearProbingHashST<>();
	private Queue<Plant> allPlants = new Queue<>();
	private Queue<Plot> allPlots = new Queue<>();
	private int delay = 0;
	private Timer dayTimer;
	private int milliseconds = 0;
	private int dayMilliseconds = 600;
	private Inventory inventory;
	
	/**
	 * @param currentDay
	 * @param plantTypes
	 * @param gardens
	 */
	public Greenhouse(LinearProbingHashST<String, Garden> gardens) {
		this.gardens = gardens;
		this.inventory = new Inventory();
		
		dayTimer = new Timer(delay, null);
		
		dayTimer.start();
		
		dayTimer.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				milliseconds++;
				if (milliseconds >= dayMilliseconds) {
					nextDay();
					milliseconds = 0;
				}
			}
		});
		
		// Instantiate all plants and their seeds
		plantTypes.put("Tomato", new Produce("Tomato", 15, WateringReqs.HIGH_WATER_NEED, SunReceived.FULL_SUN, Size.MEDIUM));
		plantTypes.get("Tomato").setSeed(new Seed("Tomato Seed", 10, Greenhouse.getPlantTypes().get("Tomato")));
		plantTypes.put("Basil", new Produce("Basil", 10, WateringReqs.MED_WATER_NEED, SunReceived.FULL_SUN, Size.SMALL));
		plantTypes.get("Basil").setSeed(new Seed("Basil Seed", 8, Greenhouse.getPlantTypes().get("Basil")));
		plantTypes.put("Strawberry", new Produce("Strawberry", 25, WateringReqs.HIGH_WATER_NEED, SunReceived.FULL_SUN, Size.MEDIUM));
		plantTypes.get("Strawberry").setSeed(new Seed("Strawberry Seed", 20, Greenhouse.getPlantTypes().get("Strawberry")));
		plantTypes.put("Hydrangea", new Flower("Hydrangea", 18, WateringReqs.MED_WATER_NEED, SunReceived.PARTIAL_SUN, Size.LARGE));
		plantTypes.get("Hydrangea").setSeed(new Seed("Hydrangea Seed", 15, Greenhouse.getPlantTypes().get("Hydrangea")));
		plantTypes.put("Blackberry", new Produce("Blackberry", 25, WateringReqs.MED_WATER_NEED, SunReceived.PARTIAL_SUN, Size.MEDIUM));
		plantTypes.get("Blackberry").setSeed(new Seed("Blackberry Seed", 20, Greenhouse.getPlantTypes().get("Blackberry")));
		plantTypes.put("Carrot", new Produce("Carrot", 13, WateringReqs.MED_WATER_NEED, SunReceived.PARTIAL_SUN, Size.SMALL));
		plantTypes.get("Carrot").setSeed(new Seed("Carrot Seed", 8, Greenhouse.getPlantTypes().get("Carrot")));
		plantTypes.put("Mint", new Produce("Mint", 10, WateringReqs.MED_WATER_NEED, SunReceived.PARTIAL_SUN, Size.SMALL));
		plantTypes.get("Mint").setSeed(new Seed("Mint Seed", 8, Greenhouse.getPlantTypes().get("Mint")));
		plantTypes.put("Sunflower", new Flower("Sunflower", 20, WateringReqs.MED_WATER_NEED, SunReceived.FULL_SUN, Size.LARGE));
		plantTypes.get("Sunflower").setSeed(new Seed("Sunflower Seed", 18, Greenhouse.getPlantTypes().get("Sunflower")));
		
		for (String plantName : plantTypes.keys()) {
			plantCounts.put(plantName, 0);
		}
	}

	/**
	 * TODO
	 */
	public void nextDay() {
		currentDay++;
		MainFrame.getGraphicsPanel().getDayCounter().setText("Day: " + currentDay);
		for (Plant plant : allPlants) {
			if (!plant.isMature() && plant.getPlot().getSoilWater() >= plant.getSoilWaterReq()) { // && plant.getPlot().getSunPos() == plant.getSunReqs()
				plant.advanceGrowth();
			}
		}
		for (Plot plot : allPlots) {
			plot.decreaseWater();
		}
		MainFrame.getGraphicsPanel().repaint();
	}

	/**
	 * @return the currentDay
	 */
	public int getCurrentDay() {
		return currentDay;
	}
	
	public void addPlant(Plant plant, Plot plot) {
		plantTypes.get(plant.getName()).setCount(plant.getCount() + 1);
		plot.getGarden().setPlantCount(plot.getGarden().getPlantCount() + 1);
		plant.setPlot(plot);
		allPlants.enqueue(plant);
		if (plantCounts.contains(plant.getName())) {
			plantCounts.put(plant.getName(), plantCounts.get(plant.getName()) + 1);
		}
		else {
			plantCounts.put(plant.getName(), 1);
		}
		MainFrame.getGraphicsPanel().checkBuyableSeeds();
	}

	/**
	 * @return the plantTypes
	 */
	public static LinearProbingHashST<String, Plant> getPlantTypes() {
		return plantTypes;
	}

	/**
	 * @return the allPlantsCount
	 */
	public Queue<Plant> getAllPlants() {
		return allPlants;
	}

	/**
	 * @return the allPlots
	 */
	public Queue<Plot> getAllPlots() {
		return allPlots;
	}

	/**
	 * @return the gardens
	 */
	public LinearProbingHashST<String, Garden> getGardens() {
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
	 * @return the plantCounts
	 */
	public LinearProbingHashST<String, Integer> getPlantCounts() {
		return plantCounts;
	}
}
