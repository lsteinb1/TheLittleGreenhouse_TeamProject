package greenhouseManager;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

/**
 * Displays the greenhouse, seed shop, and player inventory.
 */
@SuppressWarnings("serial")
public class GraphicsPanel extends JPanel {

    // Player information
    private int money = 50;

    // Plot information
    private boolean watered = false;

    private final Point plot1Pos = new Point(475, 320);

    private final Rectangle plot1Bounds =
            new Rectangle(475, 320, 500, 500);

    // Image resources
    private BufferedImage background;
    private BufferedImage foreground;
    private BufferedImage dirt;
    private BufferedImage plotImage;
    private BufferedImage plotWateredImage;

    // GUI components
    private JPanel inventoryPanel;
    private JPanel seedShopPanel;

    private JLabel moneyLabel;

    // Seed prices
    private final Map<String, Integer> seedPrices =
            new LinkedHashMap<String, Integer>();

    /**
     * Creates the greenhouse interface.
     */
    public GraphicsPanel() {

        setLayout(new BorderLayout());

        setBackground(Color.WHITE);

        initializeSeedPrices();

        loadImages();

        createInventoryBar();

        createSeedShop();

        // Handle plot clicking
        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                Point clicked = e.getPoint();

                if (plot1Bounds.contains(clicked)) {

                    watered = true;

                    repaint();
                }
            }
        });

        updateInventory();
    }

    /**
     * Initializes the prices of all seeds.
     */
    private void initializeSeedPrices() {

        seedPrices.put("Tomato", 10);
        seedPrices.put("Basil", 8);
        seedPrices.put("Strawberry", 20);
        seedPrices.put("Hydrangea", 15);
        seedPrices.put("Blackberry", 20);
        seedPrices.put("Carrot", 8);
        seedPrices.put("Mint", 8);
        seedPrices.put("Sunflower", 18);
    }

    /**
     * Loads the greenhouse images.
     */
    private void loadImages() {

        background = loadImage("PrototypeAssets/background.png");

        foreground = loadImage("PrototypeAssets/foreground.png");

        dirt = loadImage("PrototypeAssets/dirt.png");

        plotImage = loadImage("PrototypeAssets/largePlot.png");

        plotWateredImage =
                loadImage("PrototypeAssets/largePlotWatered.png");
    }

    /**
     * Loads an image from the Resources directory.
     *
     * @param imagePath the image path relative to Resources
     * @return the loaded image, or null if unavailable
     */
    private BufferedImage loadImage(String imagePath) {

        String resourcePath = "/greenhouseManager/Resources/" + imagePath;

        try {

            URL resource = getClass().getResource(resourcePath);

            if (resource != null) {
                return ImageIO.read(resource);
            }

            File file = new File("src/greenhouseManager/Resources/" + imagePath);

            if (file.exists()) {
                return ImageIO.read(file);
            }

            file = new File("greenhouseManager/Resources/" + imagePath);

            if (file.exists()) {
                return ImageIO.read(file);
            }

            System.out.println("Image not found: " + imagePath);

        } catch (IOException e) {

            System.out.println("Could not load image: " + imagePath);

            e.printStackTrace();
        }

        return null;
    }

    /**
     * Creates the inventory bar at the bottom of the screen.
     */
    private void createInventoryBar() {

        inventoryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

        inventoryPanel.setBackground(new Color(70, 55, 40));

        inventoryPanel.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(Color.WHITE),
                        "Inventory",
                        0,
                        0,
                        new Font("Arial", Font.BOLD, 14),
                        Color.WHITE));

        inventoryPanel.setOpaque(true);

        add(inventoryPanel, BorderLayout.SOUTH);
    }

    /**
     * Creates the seed shop and its purchase buttons.
     */
    private void createSeedShop() {

        seedShopPanel = new JPanel(new GridLayout(0, 1, 5, 5));

        seedShopPanel.setBorder(
                BorderFactory.createTitledBorder("Seed Shop"));

        seedShopPanel.setBackground(new Color(230, 220, 190));

        for (String plantName : seedPrices.keySet()) {

            int price = seedPrices.get(plantName);

            JButton seedButton = new JButton(
                    plantName + " Seeds - $" + price);

            seedButton.addActionListener(e -> buySeed(plantName));

            seedShopPanel.add(seedButton);
        }

        JScrollPane scrollPane = new JScrollPane(seedShopPanel);

        scrollPane.setPreferredSize(new java.awt.Dimension(210, 400));

        add(scrollPane, BorderLayout.EAST);
    }

    /**
     * Purchases seeds and adds them to the player's inventory.
     *
     * @param plantName the name of the plant
     */
    private void buySeed(String plantName) {

        Integer price = seedPrices.get(plantName);

        if (price == null) {
            return;
        }

        if (money < price) {

            JOptionPane.showMessageDialog(
                    this,
                    "You don't have enough money!",
                    "Insufficient Funds",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        Greenhouse greenhouse = MainFrame.getGreenhouse();

        Plant plant = greenhouse.getPlantTypes().get(plantName);

        if (plant == null || plant.getSeed() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "This seed is currently unavailable!",
                    "Purchase Error",
                    JOptionPane.ERROR_MESSAGE);

            return;
        }

        Seed seed = plant.getSeed();

        // Deduct the purchase price
        money -= price;

        // Add the purchased seed to inventory
        greenhouse.getInventory().addItem(seed, 1);

        // Refresh the interface
        updateInventory();

        repaint();

        JOptionPane.showMessageDialog(
                this,
                "Successfully purchased " + plantName + " Seeds!\n\n"
                + "Price: $" + price + "\n"
                + "Remaining Money: $" + money,
                "Purchase Successful",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Refreshes the inventory bar using the greenhouse inventory.
     */
    public void updateInventory() {

        if (inventoryPanel == null) {
            return;
        }

        inventoryPanel.removeAll();

        Greenhouse greenhouse = MainFrame.getGreenhouse();

        if (greenhouse == null) {
            return;
        }

        Inventory inventory = greenhouse.getInventory();

        // Display every item currently in inventory
        for (Item item : inventory.getItems().keys()) {

            int quantity = inventory.getItemCount(item);

            // Ignore items with zero quantity
            if (quantity <= 0) {
                continue;
            }

            JButton itemButton = new JButton(
                    item.getName() + " x" + quantity);

            itemButton.setToolTipText(
                    item.getName() + " - Quantity: " + quantity);

            itemButton.setFocusable(false);

            inventoryPanel.add(itemButton);
        }

        // Display money
        moneyLabel = new JLabel("Money: $" + money);

        moneyLabel.setForeground(Color.WHITE);

        moneyLabel.setFont(
                new Font("Arial", Font.BOLD, 14));

        inventoryPanel.add(moneyLabel);

        inventoryPanel.revalidate();

        inventoryPanel.repaint();
    }

    /**
     * Returns the player's current money.
     *
     * @return the player's money
     */
    public int getMoney() {
        return money;
    }

    /**
     * Sets the player's money.
     *
     * @param money the new money amount
     */
    public void setMoney(int money) {

        this.money = Math.max(0, money);

        updateInventory();

        repaint();
    }

    /**
     * Paints the greenhouse scene.
     *
     * @param g the graphics context
     */
    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw background layers
        if (background != null) {
            g2.drawImage(background, 0, 0, this);
        }

        if (foreground != null) {
            g2.drawImage(foreground, 0, 0, this);
        }

        if (dirt != null) {
            g2.drawImage(dirt, 0, 0, this);
        }

        // Draw plot in its current state
        BufferedImage currentPlot =
                watered ? plotWateredImage : plotImage;

        if (currentPlot != null) {

            g2.drawImage(
                    currentPlot,
                    plot1Pos.x,
                    plot1Pos.y,
                    this);
        }

        g2.dispose();
    }
}
