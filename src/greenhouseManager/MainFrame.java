<<<<<<< Updated upstream
=======

package greenhouseManager;
>>>>>>> Stashed changes

package greenhouseManager;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.TransferHandler;

import javax.imageio.ImageIO;

<<<<<<< Updated upstream
=======
import edu.princeton.cs.algs4.DijkstraSP;
>>>>>>> Stashed changes
import edu.princeton.cs.algs4.LinearProbingHashST;
import edu.princeton.cs.algs4.StdRandom;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;

import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import java.awt.image.BufferedImage;

import java.io.IOException;
import java.net.URL;

import java.util.LinkedHashMap;
import java.util.Map;


<<<<<<< Updated upstream
@SuppressWarnings("serial")
public class MainFrame extends JPanel {

    private static Greenhouse greenhouse;
    private BufferedImage plotImage;

    // Scene indexes
    private static final int LEFT_SIDE = 1;
    private static final int RIGHT_SIDE = 2;
    private static final int BACK_WALL = 3;

    // Available greenhouse perspectives
    private final String[] scenes = {
        "Entrance",
        "Left Side",
        "Right Side",
        "Back Wall",
        "Workbench"
    };

    // Scene image locations
    private final String[] imagePaths = {
        "/greenhouseManager/Resources/PrototypeAssets/background.png",
        "/greenhouseManager/Resources/PrototypeAssets/plots.png",
        "/greenhouseManager/Resources/PrototypeAssets/seeds.png",
        "/greenhouseManager/Resources/PrototypeAssets/chest.png"
    };

    // Current scene
    private int currentScene = 0;

    // GUI components
    private JButton leftButton;
    private JButton rightButton;
    private JButton chestButton;
    private JButton nextDayButton;

    private JButton[] seedButtons = new JButton[4];

    private JLabel sceneTitle;
    private JLabel moneyLabel;

    private SceneImage sceneImage;
    private JPanel inventoryPanel;

    // Player money
    private int money = 50;

    // Player inventory
    private final Map<String, Integer> inventory = new LinkedHashMap<>();

    // Seed packet prices
    private final Map<String, Integer> seedPrices = new LinkedHashMap<>();

    // Seed packet to plant mapping
    private final Map<String, String> seedToPlant = new LinkedHashMap<>();

    // Vegetable selling prices
    private final Map<String, Integer> plantPrices = new LinkedHashMap<>();

    // Plant icon locations
    private final Map<String, String> plantIcons = new LinkedHashMap<>();

    // Selected seed packet
    private String selectedSeed = null;

    // Garden plots
    private final Plot[] plots = new Plot[4];

    // Box Garden images
    private BufferedImage boxGardenBackground;
    private BufferedImage boxGardenForeground;

    // Cache loaded images
    private final Map<String, BufferedImage> imageCache = new LinkedHashMap<>();

    // Plot display dimensions
    private static final int PLOT_WIDTH = 110;
    private static final int PLOT_HEIGHT = 65;


    // Constructor
    public MainFrame() {

        setLayout(new BorderLayout(5, 5));
        setBackground(new Color(230, 235, 220));

        initializeInventory();
        initializePlots();

        createHeader();
        createScene();
        createNavigation();
        createSeedShop();
        createNextDayButton();
        createInventory();

        updateScene();
    }


    // Launch GUI
=======
/**
 * Initializes and manages the main game window.
 * Creates the greenhouse, gardens, plots, and graphics panel.
 *
 * @author Lydia
 */
@SuppressWarnings("serial")
public class MainFrame extends JFrame {

    private static MainFrame mainFrame;

    private static Greenhouse greenhouse =
            new Greenhouse(0, new LinearProbingHashST<String, Garden>());

    private final Dimension smallSize = new Dimension(1000, 700);
    private final Dimension largeSize = new Dimension(1920, 1080);

    private GraphicsPanel graphicsPanel;

    private EdgeWeightedSymbolDigraph seedUnlockDigraph;
    private Topological seedUnlockOrder;
    private DijkstraSP seedUnlockPaths;

    /**
     * Initializes the main JFrame and game environment.
     */
    public MainFrame() {

        mainFrame = this;

        // Configure JFrame
        setTitle("The Little Greenhouse");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        setSize(smallSize);
        setMinimumSize(smallSize);
        setMaximumSize(largeSize);
        setPreferredSize(largeSize);

        setLocationRelativeTo(null);
        setResizable(true);

        // Initialize game objects
        initializeGardens();

        // Initialize seed unlock graph
        initializeSeedUnlockGraph();

        // Initialize graphics panel
        initializeGraphicsPanel();
    }

    /**
     * Creates the gardens and their plots.
     */
    private void initializeGardens() {

        int width = smallSize.width;
        int height = smallSize.height;

        // Create Box Garden plots
        Plot boxPlot1 = new Plot(
                new int[] {width / 5, (int) (height * 0.36)},
                0,
                SunReceived.FULL_SUN,
                new File("src/greenhouseManager/Resources/BoxGardenScreen/Plot1.png"),
                Size.LARGE);

        Plot boxPlot2 = new Plot(
                new int[] {(int) (width * 0.55), (int) (height * 0.27)},
                0,
                SunReceived.FULL_SUN,
                new File("src/greenhouseManager/Resources/BoxGardenScreen/Plot2.png"),
                Size.LARGE);

        Plot boxPlot3 = new Plot(
                new int[] {(int) (width * 0.85), (int) (height * 0.2)},
                0,
                SunReceived.FULL_SUN,
                new File("src/greenhouseManager/Resources/BoxGardenScreen/Plot3.png"),
                Size.LARGE);

        Plot boxPlot4 = new Plot(
                new int[] {(int) (width * 1.13), height / 7},
                0,
                SunReceived.FULL_SUN,
                new File("src/greenhouseManager/Resources/BoxGardenScreen/Plot4.png"),
                Size.LARGE);

        Plot floorPot = new Plot(
                new int[] {-155, 435},
                0,
                SunReceived.FULL_SUN,
                new File("src/greenhouseManager/Resources/BoxGardenScreen/floorPotPlot.png"),
                Size.SMALL);

        // Create Box Garden
        Garden boxGarden = new Garden(
                new LinearProbingHashST<String, Plot>());

        boxGarden.getPlots().put("Plot1", boxPlot1);
        boxGarden.getPlots().put("Plot2", boxPlot2);
        boxGarden.getPlots().put("Plot3", boxPlot3);
        boxGarden.getPlots().put("Plot4", boxPlot4);
        boxGarden.getPlots().put("FloorPot", floorPot);

        // Add garden to greenhouse
        greenhouse.getGardens().put("BoxGarden", boxGarden);
    }

    /**
     * Initializes the seed unlock graph and graph algorithms.
     */
    private void initializeSeedUnlockGraph() {

        seedUnlockDigraph = new EdgeWeightedSymbolDigraph(
                "greenhouseManager/Resources/SeedUnlockDigraph.txt",
                ",");

        seedUnlockOrder = new Topological(
                seedUnlockDigraph.digraph());

        seedUnlockPaths = new DijkstraSP(
                seedUnlockDigraph.digraph(), 0);
    }

    /**
     * Creates and adds the main graphics panel.
     */
    private void initializeGraphicsPanel() {

        graphicsPanel = new GraphicsPanel();

        add(graphicsPanel, BorderLayout.CENTER);
    }

    /**
     * Returns the greenhouse instance.
     *
     * @return the greenhouse
     */
    public static Greenhouse getGreenhouse() {
        return greenhouse;
    }

    /**
     * Returns the main frame instance.
     *
     * @return the main frame
     */
    public static MainFrame getMainFrame() {
        return mainFrame;
    }

    /**
     * Returns the graphics panel.
     *
     * @return the graphics panel
     */
    public GraphicsPanel getGraphicsPanel() {
        return graphicsPanel;
    }

    /**
     * Returns the seed unlock graph.
     *
     * @return the seed unlock graph
     */
    public EdgeWeightedSymbolDigraph getSeedUnlockDigraph() {
        return seedUnlockDigraph;
    }

    /**
     * Returns the topological ordering of seed unlocks.
     *
     * @return the topological ordering
     */
    public Topological getSeedUnlockOrder() {
        return seedUnlockOrder;
    }

    /**
     * Returns the shortest paths for seed unlocks.
     *
     * @return the shortest paths
     */
    public DijkstraSP getSeedUnlockPaths() {
        return seedUnlockPaths;
    }

    /**
     * Launches the game.
     *
     * @param args command-line arguments
     */
>>>>>>> Stashed changes
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

<<<<<<< Updated upstream
            JFrame window = new JFrame("The Little Greenhouse");

            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setSize(1000, 700);
            window.setMinimumSize(new Dimension(800, 600));
            window.setLocationRelativeTo(null);

            MainFrame game = new MainFrame();

            window.add(game);
            window.setVisible(true);
        });
    }


    // Initialize sample inventory, prices, and seed types
    private void initializeInventory() {

        seedPrices.put("Tomato Seeds", 5);
        seedPrices.put("Basil Seeds", 4);
        seedPrices.put("Strawberry Seeds", 8);
        seedPrices.put("Carrot Seeds", 6);

        seedToPlant.put("Tomato Seeds", "Tomato");
        seedToPlant.put("Basil Seeds", "Basil");
        seedToPlant.put("Strawberry Seeds", "Strawberry");
        seedToPlant.put("Carrot Seeds", "Carrot");

        for (String seed : seedPrices.keySet()) {
            inventory.put(seed, 0);
        }

        // Starting harvested produce
        inventory.put("Tomato", 3);
        inventory.put("Basil", 2);
        inventory.put("Strawberry", 1);
        inventory.put("Carrot", 0);

        // Selling prices
        plantPrices.put("Tomato", 15);
        plantPrices.put("Basil", 10);
        plantPrices.put("Strawberry", 25);
        plantPrices.put("Carrot", 12);

        // Plant icons
        plantIcons.put("Tomato", "/greenhouseManager/Resources/PrototypeAssets/items/tomato.png");
        plantIcons.put("Basil", "/greenhouseManager/Resources/PrototypeAssets/items/basil.png");
        plantIcons.put("Strawberry", "/greenhouseManager/Resources/PrototypeAssets/items/strawberry.png");
        plantIcons.put("Carrot", "/greenhouseManager/Resources/PrototypeAssets/items/carrot.png");
    }


    // Get the greenhouse
    public static Greenhouse getGreenhouse() {
        return greenhouse;
    }


    // Create the greenhouse and its garden plots
    private void initializePlots() {

        greenhouse = new Greenhouse(0, createPlantTypes());

        String[] plotNames = {"Plot1", "Plot2", "Plot3", "Plot4"};

        for (int i = 0; i < plots.length; i++) {

            plots[i] = new Plot(new int[] {i, 0}, null, false, 0);

            greenhouse.addPlot("BoxGarden", plotNames[i], plots[i]);
        }

        greenhouse.addPlot("BoxGarden", "FloorPot", new Plot(new int[] {0, 0}, null, false, 0));

        // Load the Box Garden background layers
        plotImage = loadImage("/greenhouseManager/Resources/PrototypeAssets/plots.png");
    }


    // Load an image from resources
    private BufferedImage loadImage(String path) {

        if (path == null) {
            return null;
        }

        if (imageCache.containsKey(path)) {
            return imageCache.get(path);
        }

        try {

            URL imageURL = MainFrame.class.getResource(path);

            if (imageURL == null) {
                System.out.println("Image not found: " + path);
                return null;
            }

            BufferedImage image = ImageIO.read(imageURL);

            if (image == null) {
                System.out.println("Unsupported image: " + path);
                return null;
            }

            imageCache.put(path, image);

            return image;

        } catch (IOException e) {

            System.out.println("Could not load image: " + path);
            e.printStackTrace();

            return null;
        }
    }


    // Create top header
    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(new Color(220, 230, 210));
        header.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        sceneTitle = new JLabel("", SwingConstants.CENTER);
        sceneTitle.setFont(new Font("Arial", Font.BOLD, 22));

        moneyLabel = new JLabel();
        moneyLabel.setFont(new Font("Arial", Font.BOLD, 16));

        header.add(sceneTitle, BorderLayout.CENTER);
        header.add(moneyLabel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
    }


    // Create main scene and selling drop zone
    private void createScene() {

        sceneImage = new SceneImage();

        chestButton = new JButton();

        chestButton.setOpaque(false);
        chestButton.setContentAreaFilled(false);
        chestButton.setBorderPainted(false);
        chestButton.setFocusPainted(false);
        chestButton.setToolTipText("Drag here to sell harvested vegetables");

        chestButton.setTransferHandler(new TransferHandler() {

            @Override
            public boolean canImport(TransferSupport support) {
                return currentScene == BACK_WALL && support.isDataFlavorSupported(DataFlavor.stringFlavor);
            }

            @Override
            public boolean importData(TransferSupport support) {

                if (!canImport(support)) {
                    return false;
                }

                try {

                    Transferable transferable = support.getTransferable();
                    String plantName = (String) transferable.getTransferData(DataFlavor.stringFlavor);

                    return sellPlant(plantName);

                } catch (Exception e) {

                    e.printStackTrace();
                    return false;
                }
            }
        });

        sceneImage.add(chestButton);

        add(sceneImage, BorderLayout.CENTER);
    }


    // Create navigation arrows
    private void createNavigation() {

        leftButton = new JButton("‹");
        rightButton = new JButton("›");

        leftButton.setFont(new Font("Dialog", Font.BOLD, 48));
        rightButton.setFont(new Font("Dialog", Font.BOLD, 48));

        leftButton.setContentAreaFilled(false);
        rightButton.setContentAreaFilled(false);

        leftButton.setBorderPainted(false);
        rightButton.setBorderPainted(false);

        leftButton.setFocusPainted(false);
        rightButton.setFocusPainted(false);

        leftButton.setForeground(Color.WHITE);
        rightButton.setForeground(Color.WHITE);

        leftButton.addActionListener(e -> changeScene(-1));
        rightButton.addActionListener(e -> changeScene(1));

        sceneImage.add(leftButton);
        sceneImage.add(rightButton);
    }


    // Create the four seed shop buttons
    private void createSeedShop() {

        int index = 0;

        for (String seedName : seedPrices.keySet()) {

            int price = seedPrices.get(seedName);

            JButton button = new JButton("<html><center><b>" + seedName + "</b><br>$" + price + "</center></html>");

            button.setFont(new Font("Arial", Font.BOLD, 13));
            button.setBackground(new Color(225, 210, 165));
            button.setForeground(new Color(55, 45, 30));
            button.setBorder(BorderFactory.createLineBorder(new Color(100, 75, 45), 2));
            button.setFocusPainted(false);
            button.setToolTipText("<html><b>" + seedName + "</b><br>Price: $" + price + "<br>Click to purchase one packet.</html>");

            button.addActionListener(e -> buySeeds(seedName));

            seedButtons[index] = button;
            sceneImage.add(button);

            index++;
        }
    }


    // Buy one packet of seeds
    private void buySeeds(String seedName) {

        int price = seedPrices.get(seedName);

        if (money < price) {
            JOptionPane.showMessageDialog(this, "You don't have enough money to buy " + seedName + ".", "Not Enough Money", JOptionPane.WARNING_MESSAGE);
            return;
        }

        money -= price;

        inventory.put(seedName, inventory.get(seedName) + 1);

        moneyLabel.setText("$" + money);

        updateInventory();

        JOptionPane.showMessageDialog(this, "Purchased " + seedName + "!\n\n" + "Price: $" + price + "\n" + "Remaining money: $" + money, "Seed Shop", JOptionPane.INFORMATION_MESSAGE);
    }


    // Create the next day button
    private void createNextDayButton() {

        nextDayButton = new JButton("Next Day");

        nextDayButton.setFont(new Font("Arial", Font.BOLD, 14));
        nextDayButton.setBackground(new Color(220, 195, 135));
        nextDayButton.setFocusPainted(false);

        nextDayButton.addActionListener(e -> advanceDay());

        sceneImage.add(nextDayButton);
    }


    // Advance the game by one day
    private void advanceDay() {

        greenhouse.nextDay();

        sceneImage.repaint();

        JOptionPane.showMessageDialog(this, "A new day has begun!\nWatered plants have grown.", "Greenhouse", JOptionPane.INFORMATION_MESSAGE);
    }


    // Create inventory hotbar
    private void createInventory() {

        inventoryPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));

        inventoryPanel.setBackground(new Color(70, 65, 48, 220));
        inventoryPanel.setBorder(BorderFactory.createLineBorder(new Color(190, 170, 120), 2));

        sceneImage.add(inventoryPanel);

        updateInventory();
    }


    // Update inventory hotbar
    private void updateInventory() {

        inventoryPanel.removeAll();

        int slot = 0;

        for (String itemName : inventory.keySet()) {

            if (slot >= 9) {
                break;
            }

            int quantity = inventory.get(itemName);

            JButton itemButton = new JButton();

            itemButton.setPreferredSize(new Dimension(55, 55));
            itemButton.setBackground(new Color(145, 125, 90));
            itemButton.setBorder(BorderFactory.createLineBorder(new Color(75, 60, 40), 2));
            itemButton.setFocusPainted(false);

            String iconPath = plantIcons.get(itemName);

            if (iconPath != null) {
                loadPlantIcon(itemButton, iconPath);
            } else {
                itemButton.setText("<html><center>" + itemName.replace(" ", "<br>") + "</center></html>");
            }

            // Hover information
            itemButton.setToolTipText("<html><b>" + itemName + "</b><br>Quantity: " + quantity + (seedPrices.containsKey(itemName) ? "<br>Click to select for planting." : "<br>Drag to the selling chest.") + "</html>");

            // Select seed packet
            if (seedPrices.containsKey(itemName)) {

                itemButton.addActionListener(e -> {

                    if (inventory.get(itemName) > 0) {
                        selectedSeed = itemName;
                        updateInventory();
                    }
                });

                if (itemName.equals(selectedSeed)) {
                    itemButton.setBorder(BorderFactory.createLineBorder(Color.YELLOW, 4));
                }
            }

            // Drag harvested vegetables to sell
            else if (quantity > 0) {

                itemButton.setTransferHandler(new PlantTransferHandler(itemName));

                itemButton.addMouseMotionListener(new MouseAdapter() {

                    private boolean dragStarted = false;

                    @Override
                    public void mouseDragged(MouseEvent e) {

                        if (!dragStarted) {
                            dragStarted = true;
                            itemButton.getTransferHandler().exportAsDrag(itemButton, e, TransferHandler.COPY);
                        }
                    }
                });
            }

            inventoryPanel.add(itemButton);

            slot++;
        }

        // Fill remaining slots
        while (slot < 9) {

            JButton emptySlot = new JButton();

            emptySlot.setPreferredSize(new Dimension(55, 55));
            emptySlot.setBackground(new Color(145, 125, 90));
            emptySlot.setBorder(BorderFactory.createLineBorder(new Color(75, 60, 40), 2));
            emptySlot.setFocusPainted(false);

            inventoryPanel.add(emptySlot);

            slot++;
        }

        inventoryPanel.revalidate();
        inventoryPanel.repaint();
    }


    // Load and scale plant icon
    private void loadPlantIcon(JButton button, String iconPath) {

        try {

            URL imageURL = MainFrame.class.getResource(iconPath);

            if (imageURL == null) {
                System.out.println("Plant icon not found: " + iconPath);
                return;
            }

            BufferedImage iconImage = ImageIO.read(imageURL);

            if (iconImage == null) {
                return;
            }

            Image scaledImage = iconImage.getScaledInstance(36, 36, Image.SCALE_SMOOTH);

            button.setIcon(new ImageIcon(scaledImage));

        } catch (IOException e) {

            System.out.println("Error loading icon: " + iconPath);
            e.printStackTrace();
        }
    }


    // TransferHandler for inventory items
    private class PlantTransferHandler extends TransferHandler {

        private final String plantName;

        public PlantTransferHandler(String plantName) {
            this.plantName = plantName;
        }

        @Override
        protected Transferable createTransferable(JComponent component) {
            return new StringSelection(plantName);
        }

        @Override
        public int getSourceActions(JComponent component) {
            return COPY;
        }
    }


    // Sell one harvested vegetable
    private boolean sellPlant(String plantName) {

        if (seedPrices.containsKey(plantName)) {
            return false;
        }

        Integer quantity = inventory.get(plantName);
        Integer price = plantPrices.get(plantName);

        if (quantity == null || quantity <= 0 || price == null) {
            return false;
        }

        inventory.put(plantName, quantity - 1);

        money += price;

        moneyLabel.setText("$" + money);

        updateInventory();

        JOptionPane.showMessageDialog(this, "SOLD!\n\n" + "Item: " + plantName + "\n" + "Quantity: 1\n" + "Sale price: +$" + price + "\n\n" + "Wallet: $" + money, "Greenhouse Market", JOptionPane.INFORMATION_MESSAGE);

        return true;
    }


    // Create a new vegetable for planting
    private Plant createPlant(String plantName) {

        return new Vegetable(plantName, "Green", plantPrices.get(plantName), 0.0, null, null, null, null, GrowthStage.SEED);
    }


    // Create the available plant types
    private LinearProbingHashST<String, Plant> createPlantTypes() {

        LinearProbingHashST<String, Plant> plantTypes = new LinearProbingHashST<String, Plant>();

        for (String plantName : plantPrices.keySet()) {
            plantTypes.put(plantName, createPlant(plantName));
        }

        return plantTypes;
    }


    // Handle clicking on a garden plot
    private void handlePlotClick(int index) {

        Plot plot = plots[index];

        // Harvest a mature plant
        if (plot.hasPlant() && plot.isReadyToHarvest()) {
            harvestPlot(index);
            return;
        }

        // Plant a seed if the plot is empty
        if (!plot.hasPlant()) {

            if (selectedSeed == null) {
                JOptionPane.showMessageDialog(this, "Select a seed packet from your inventory first.", "No Seed Selected", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int quantity = inventory.get(selectedSeed);

            if (quantity <= 0) {
                selectedSeed = null;
                updateInventory();
                return;
            }

            String plantName = seedToPlant.get(selectedSeed);

            Plant newPlant = createPlant(plantName);

            plot.plant(newPlant);

            inventory.put(selectedSeed, quantity - 1);

            selectedSeed = null;

            updateInventory();

            sceneImage.repaint();

            return;
        }

        // Water an existing plant
        if (!plot.isWatered()) {

            plot.water();

            sceneImage.repaint();

        } else {
            JOptionPane.showMessageDialog(this, "This plot has already been watered!", "Greenhouse", JOptionPane.INFORMATION_MESSAGE);
        }
    }


    // Harvest a mature vegetable

 // Harvest a mature vegetable
 private void harvestPlot(int index) {

     Plot plot = plots[index];

     Plant plant = plot.getPlant();

     if (plant == null || !plant.isMature()) {
         return;
     }

     String plantName = plant.getName();

     // Generate a random harvest amount (1-5)
     int harvestAmount = StdRandom.uniformInt(1, 6);

     // Add harvested vegetables to inventory
     int currentQuantity = inventory.getOrDefault(plantName, 0);

     inventory.put(plantName, currentQuantity + harvestAmount);

     // Remove the harvested plant from the plot
     plot.removePlant();

     // Refresh the inventory hotbar
     updateInventory();

     sceneImage.repaint();

     JOptionPane.showMessageDialog(
         this,
         "Harvest complete!\n\n"
         + "Vegetable: " + plantName + "\n"
         + "Harvested: " + harvestAmount + "\n"
         + "Total in inventory: " + inventory.get(plantName),
         "Harvest",
         JOptionPane.INFORMATION_MESSAGE);
 }



    // Change greenhouse perspective
    private void changeScene(int direction) {

        int nextScene = currentScene + direction;

        if (nextScene >= 0 && nextScene < scenes.length) {
            currentScene = nextScene;
            updateScene();
        }
    }


    // Update scene information
    private void updateScene() {

        sceneTitle.setText(scenes[currentScene]);

        // Only load a regular background when one exists
        if (currentScene < imagePaths.length && currentScene != LEFT_SIDE) {
            sceneImage.loadImage(imagePaths[currentScene]);
        } else {
            sceneImage.loadImage(null);
        }

        leftButton.setEnabled(currentScene > 0);
        rightButton.setEnabled(currentScene < scenes.length - 1);

        chestButton.setVisible(currentScene == BACK_WALL);

        for (JButton button : seedButtons) {
            button.setVisible(currentScene == RIGHT_SIDE);
        }

        nextDayButton.setVisible(currentScene == LEFT_SIDE);

        moneyLabel.setText("$" + money);

        sceneImage.revalidate();
        sceneImage.repaint();
    }


    // Draw the Box Garden scene
//    private void drawBoxGarden(Graphics2D g2) {
//        if (boxGardenBackground != null) {
//            g2.drawImage(boxGardenBackground, 0, 0, getWidth(), getHeight(), null);
//        }
//
//        drawPlot(g2, greenhouse.getPlot("BoxGarden", "Plot1"), 0);
//        drawPlot(g2, greenhouse.getPlot("BoxGarden", "Plot2"), 1);
//        drawPlot(g2, greenhouse.getPlot("BoxGarden", "Plot3"), 2);
//        drawPlot(g2, greenhouse.getPlot("BoxGarden", "Plot4"), 3);
//
//        if (boxGardenForeground != null) {
//            g2.drawImage(boxGardenForeground, 0, 0, getWidth(), getHeight(), null);
//        }
//    }


    // Select the dry or watered plot sprite
    private String waterSaturatedSprite(double waterLevel, String gardenName, String plotName) {

        String waterState = waterLevel > 0.0 ? "Watered" : "Dry";

        return "/greenhouseManager/Resources/" + gardenName + "/" + plotName + waterState + ".png";
    }


    // Draw an individual garden plot
	
//	  private void drawPlot(Graphics2D g2, Plot plot, int index) { if (plot == null
//	  || plotImage == null) { return; }
//	  
//	  Rectangle bounds = sceneImage.getPlotBounds(index);
//	  
//	  g2.drawImage(plotImage, bounds.x, bounds.y, bounds.width, bounds.height,
//	  null); }
	 


    // Scene background panel
    private class SceneImage extends JPanel {

        private BufferedImage image;

        // Constructor
        public SceneImage() {

            setLayout(null);
            setBackground(new Color(45, 65, 45));

            // Handle clicks on garden plots
            addMouseListener(new MouseAdapter() {

                @Override
                public void mouseClicked(MouseEvent e) {

                    if (currentScene != LEFT_SIDE) {
                        return;
                    }

                    for (int i = 0; i < plots.length; i++) {

                        Rectangle bounds = getPlotBounds(i);

                        if (bounds.contains(e.getPoint())) {
                            handlePlotClick(i);
                            return;
                        }
                    }
                }
            });
        }


        // Load scene image
        public void loadImage(String path) {

            image = loadImageResource(path);

            repaint();
        }


        // Load a scene image resource
        private BufferedImage loadImageResource(String path) {

            if (path == null) {
                return null;
            }

            try {

                URL imageURL = MainFrame.class.getResource(path);

                if (imageURL == null) {
                    System.out.println("Scene image not found: " + path);
                    return null;
                }

                BufferedImage loadedImage = ImageIO.read(imageURL);

                if (loadedImage == null) {
                    System.out.println("Unsupported scene image: " + path);
                }

                return loadedImage;

            } catch (IOException e) {

                System.out.println("Could not load scene image: " + path);
                e.printStackTrace();

                return null;
            }
        }


        // Get the screen position of a garden plot
//        private Rectangle getPlotBounds(int index) {
//
//            int width = getWidth();
//            int height = getHeight();
//
//            switch (index) {
//
//            case 0:
//                return new Rectangle((int) (width * 0.15), (int) (height * 0.60), PLOT_WIDTH, PLOT_HEIGHT);
//
//            case 1:
//                return new Rectangle((int) (width * 0.37), (int) (height * 0.60), PLOT_WIDTH, PLOT_HEIGHT);
//
//            case 2:
//                return new Rectangle((int) (width * 0.58), (int) (height * 0.60), PLOT_WIDTH, PLOT_HEIGHT);
//
//            case 3:
//                return new Rectangle((int) (width * 0.79), (int) (height * 0.60), PLOT_WIDTH, PLOT_HEIGHT);
//
//            default:
//                return new Rectangle();
//            }
//        }


        // Position scene controls
        @Override
        public void doLayout() {

            int width = getWidth();
            int height = getHeight();

            leftButton.setBounds(10, height / 2 - 35, 65, 70);
            rightButton.setBounds(width - 75, height / 2 - 35, 65, 70);

            inventoryPanel.setBounds(10, height - 85, width - 20, 75);

            chestButton.setBounds((int) (width * 0.72), (int) (height * 0.30), (int) (width * 0.25), (int) (height * 0.45));

            // Seed shop buttons
            int buttonWidth = 145;
            int buttonHeight = 75;
            int spacing = 12;

            int totalWidth = (buttonWidth * 4) + (spacing * 3);
            int startX = (width - totalWidth) / 2;

            for (int i = 0; i < seedButtons.length; i++) {
                seedButtons[i].setBounds(startX + i * (buttonWidth + spacing), (int) (height * 0.43), buttonWidth, buttonHeight);
            }

            // Next Day button
            nextDayButton.setBounds(width - 155, 15, 130, 40);
        }


        // Draw the current scene
        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            try {

                if (currentScene == LEFT_SIDE) {
                    drawBoxGarden(g2);
                } else if (image != null) {
                    g2.drawImage(image, 0, 0, getWidth(), getHeight(), this);
                }

            } finally {
                g2.dispose();
            }
        }
    }
=======
            MainFrame frame = new MainFrame();

            frame.setVisible(true);
        });
    }
>>>>>>> Stashed changes
}
