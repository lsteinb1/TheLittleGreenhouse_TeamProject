package greenhouseManager;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.TransferHandler;

@SuppressWarnings("serial")
public class MainFrame extends JPanel {

    // Scene constants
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
    	    "/greenhouseManager/Resources/PrototypeAssets/dirt.png",
    	    "/greenhouseManager/Resources/PrototypeAssets/foreground.png",
    	    "/greenhouseManager/Resources/PrototypeAssets/largePlot.png",
    	    "/greenhouseManager/Resources/PrototypeAssets/largePlotWatered.png"
    	};

    private int currentScene = 0;

    // GUI components
    private JButton leftButton;
    private JButton rightButton;
    private JButton chestButton;

    private JLabel sceneTitle;
    private JLabel moneyLabel;

    private SceneImage sceneImage;
    private JPanel inventoryPanel;

    // Player money
    private int money = 50;

    // Temporary inventory data
    private final Map<String, Integer> inventory = new LinkedHashMap<>();

    // Plant selling prices
    private final Map<String, Integer> plantPrices = new LinkedHashMap<>();

    public MainFrame() {

        setLayout(new BorderLayout(5, 5));
        setBackground(new Color(230, 235, 220));

        initializeInventory();
        createHeader();
        createScene();
        createNavigation();
        createInventory();

        updateScene();
    }

    // Initialize sample inventory and prices

private final Map<String, String> plantIcons = new LinkedHashMap<>();

private void initializeInventory() {

    inventory.put("Tomato", 3);
    inventory.put("Basil", 2);
    inventory.put("Strawberry", 1);

    plantPrices.put("Tomato", 15);
    plantPrices.put("Basil", 10);
    plantPrices.put("Strawberry", 25);

    plantIcons.put("Tomato","/greenhouseManager/Resources/PrototypeAssets/items/tomato.png");

    plantIcons.put("Basil","/greenhouseManager/Resources/PrototypeAssets/items/basil.png");

    plantIcons.put("Strawberry","/greenhouseManager/Resources/PrototypeAssets/items/strawberry.png");
}


    // Top section: title and player money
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

    // Main scene and chest hotspot
    private void createScene() {

        sceneImage = new SceneImage();

        chestButton = new JButton("SELL CHEST");

        chestButton.setFont(new Font("Arial", Font.BOLD, 14));

        chestButton.setBackground(new Color(120, 75, 35));

        chestButton.setForeground(Color.WHITE);
        chestButton.setToolTipText("Drag plants here to sell them");

        // Accept dragged inventory items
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

                        Transferable transferable =
                            support.getTransferable();

                        String plantName = (String)
                            transferable.getTransferData(DataFlavor.stringFlavor);

                        return sellPlant(plantName);

                    } catch (Exception e) {
                        e.printStackTrace();
                        return false;
                    }
                }
            }
        );

        sceneImage.add(chestButton);

        add(sceneImage, BorderLayout.CENTER);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("The Little Greenhouse");

            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setSize(1000, 700);
            window.setLocationRelativeTo(null);

            MainFrame game = new MainFrame();
            window.add(game);

            window.setVisible(true);
        });
    }

    // Left and right scene navigation

private void createNavigation() {

    leftButton = new JButton("‹");
    rightButton = new JButton("›");

    leftButton.setFont(new Font("Dialog", Font.BOLD, 48));
    rightButton.setFont(new Font("Dialog", Font.BOLD, 48));

    // Make buttons transparent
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

    // Add arrows directly to the scene
    sceneImage.add(leftButton);
    sceneImage.add(rightButton);
}


    // Bottom inventory bar


private void createInventory() {

    inventoryPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));

    inventoryPanel.setBackground(new Color(70, 65, 48, 220));

    inventoryPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

    sceneImage.add(inventoryPanel);

    updateInventory();
}



    // Refresh inventory buttons

private void updateInventory() {

    inventoryPanel.removeAll();

    for (String plant : inventory.keySet()) {

        int quantity = inventory.get(plant);

        if (quantity > 0) {

            JButton itemButton = new JButton();

            // Inventory slot size
            itemButton.setPreferredSize(new Dimension(55, 55));

            // Load item icon
            String iconPath = plantIcons.get(plant);

            try {
                URL imageURL = MainFrame.class.getResource(iconPath);

                if (imageURL != null) {
                    BufferedImage iconImage = ImageIO.read(imageURL);

                    Image scaledImage = iconImage.getScaledInstance(
                        36, 36, Image.SCALE_SMOOTH
                    );

                    itemButton.setIcon(new javax.swing.ImageIcon(scaledImage));
                } else {
                    itemButton.setText(plant.substring(0, 1));
                    System.out.println("Missing icon: " + iconPath);
                }

            } catch (IOException e) {
                e.printStackTrace();
            }

            // Show quantity when hovering
            itemButton.setToolTipText("<html><b>" + plant + "</b><br>Quantity: " + quantity + "</html>");

            // Drag and drop support
            itemButton.setTransferHandler(new PlantTransferHandler(plant));

            itemButton.addMouseMotionListener(new MouseAdapter() {
                @Override
                public void mouseDragged(MouseEvent e) {
                    itemButton.getTransferHandler().exportAsDrag(itemButton, e, TransferHandler.COPY);
                }
            });

            // Add slot to inventory
            inventoryPanel.add(itemButton);
        }
    }

    inventoryPanel.revalidate();
    inventoryPanel.repaint();
}


    // Handle inventory drag operations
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
    
    

    // Sell one plant
    private boolean sellPlant(String plantName) {

        Integer quantity = inventory.get(plantName);
        Integer price = plantPrices.get(plantName);

        if (quantity == null || quantity <= 0 || price == null) {
            return false;
        }

        // Remove one plant
        inventory.put(plantName, quantity - 1);

        // Add money
        money += price;

        // Refresh GUI
        moneyLabel.setText("$" + money);
        updateInventory();

        chestButton.setText("SOLD! +$" + price);

        System.out.println("Sold " + plantName + " for $" + price);

        return true;
    }

    // Change greenhouse perspective
    private void changeScene(int direction) {

        int nextScene = currentScene + direction;

        if (nextScene >= 0 && nextScene < scenes.length) {
            currentScene = nextScene;
            updateScene();
        }
    }

    // Update all scene-related components
    private void updateScene() {

        sceneTitle.setText(scenes[currentScene]);

        sceneImage.loadImage(imagePaths[currentScene]);

        leftButton.setEnabled(currentScene > 0);

        rightButton.setEnabled(currentScene < scenes.length - 1);

        // Chest only exists on the back wall
        chestButton.setVisible(currentScene == BACK_WALL);

        chestButton.setText("SELL CHEST");

        moneyLabel.setText("$" + money);
    }

    // Background image panel
    private class SceneImage extends JPanel {

        private BufferedImage image;

        public SceneImage() {

            setLayout(null);

            setBackground(new Color(45, 65, 45));
        }

        // Load scene background
        public void loadImage(String path) {

            try {

                URL imageURL = MainFrame.class.getResource(path);

                if (imageURL == null) {
                    throw new IOException("Resource not found: " + path);
                }

                image = ImageIO.read(imageURL);

            } catch (IOException e) {

                image = null;
                System.out.println(e.getMessage());
            }

            repaint();
        }

        // Position chest relative to the scene size
        @Override
        public void doLayout() {

            int width = getWidth();
            int height = getHeight();

            // Left navigation arrow
            leftButton.setBounds(10,height / 2 - 35,65,0);

            // Right navigation arrow
            rightButton.setBounds(width - 75,height / 2 - 35,65,70);

            // Inventory across the bottom of the image
            inventoryPanel.setBounds(10,height - 85,width - 20,75);

            // Selling chest position
            chestButton.setBounds((int)(width * 0.68),(int)(height * 0.60),35,55);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            if (image != null) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint( RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_BILINEAR);

                g2.drawImage(image,0,0,getWidth(),getHeight(),this);
                g2.dispose();

            } else {

                g.setColor(Color.WHITE);

                g.drawString("Scene image not found",20,30);
            }
        }
    }
}
