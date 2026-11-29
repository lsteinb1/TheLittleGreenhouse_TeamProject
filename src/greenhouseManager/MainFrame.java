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

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;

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
        "/greenhouseManager/Resources/PrototypeAssets/plots.png",
        "/greenhouseManager/Resources/PrototypeAssets/seeds.png",
        "/greenhouseManager/Resources/PrototypeAssets/chest.png",
        "/greenhouseManager/Resources/PrototypeAssets/largePlotWatered.png"
    };

    // Current scene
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

    // Player inventory
    private final Map<String, Integer> inventory = new LinkedHashMap<>();

    // Plant selling prices
    private final Map<String, Integer> plantPrices = new LinkedHashMap<>();

    // Plant icon locations
    private final Map<String, String> plantIcons = new LinkedHashMap<>();


    // Constructor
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


    // Launch GUI
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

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


    // Initialize sample inventory and prices
    private void initializeInventory() {

        inventory.put("Tomato", 3);
        inventory.put("Basil", 2);
        inventory.put("Strawberry", 1);

        plantPrices.put("Tomato", 15);
        plantPrices.put("Basil", 10);
        plantPrices.put("Strawberry", 25);

        plantIcons.put("Tomato","/greenhouseManager/Resources/PrototypeAssets/items/tomato.png");

        plantIcons.put("Basil", "/greenhouseManager/Resources/PrototypeAssets/items/basil.png");

        plantIcons.put("Strawberry","/greenhouseManager/Resources/PrototypeAssets/items/strawberry.png");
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

        // Invisible selling drop zone
        chestButton = new JButton();

        chestButton.setOpaque(false);

        chestButton.setContentAreaFilled(false);

        chestButton.setBorderPainted(false);

        chestButton.setFocusPainted(false);

        chestButton.setToolTipText("Drag here to sell plants");

        // Handle dropped inventory items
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

                    String plantName = (String)
                       transferable.getTransferData(DataFlavor.stringFlavor);

                    System.out.println("Attempting to sell: " + plantName);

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

        // Transparent buttons
        leftButton.setContentAreaFilled(false);
        rightButton.setContentAreaFilled(false);

        leftButton.setBorderPainted(false);
        rightButton.setBorderPainted(false);

        leftButton.setFocusPainted(false);
        rightButton.setFocusPainted(false);

        leftButton.setForeground(Color.WHITE);
        rightButton.setForeground(Color.WHITE);

        // Navigation actions
        leftButton.addActionListener(e -> changeScene(-1));

        rightButton.addActionListener(e -> changeScene(1));

        sceneImage.add(leftButton);
        sceneImage.add(rightButton);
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

        // Nine inventory slots
        for (int slot = 0; slot < 9; slot++) {

            JButton itemButton = new JButton();

            itemButton.setPreferredSize(new Dimension(55, 55));

            itemButton.setBackground(new Color(145, 125, 90));

            itemButton.setBorder(BorderFactory.createLineBorder(new Color(75, 60, 40), 2));

            itemButton.setFocusPainted(false);

            // Get plant names in inventory order
            String[] plants = inventory.keySet().toArray(new String[0]);

            if (slot < plants.length) {

                String plant = plants[slot];

                int quantity = inventory.get(plant);

                if (quantity > 0) {

                    // Load plant icon
                    String iconPath = plantIcons.get(plant);

                    loadPlantIcon(itemButton, iconPath);

                    // Hover information
                    itemButton.setToolTipText("<html><b>" + plant +"</b><br>Quantity: " + quantity +"</html>");

                    // Enable dragging
                    itemButton.setTransferHandler(new PlantTransferHandler(plant));

                    // Start drag when mouse moves
                    itemButton.addMouseMotionListener(
                        new MouseAdapter() {

                            private boolean dragStarted = false;

                            @Override
                            public void mouseDragged(MouseEvent e) {

                                if (!dragStarted) {

                                    dragStarted = true;

                                    itemButton.getTransferHandler().exportAsDrag(itemButton,e,TransferHandler.COPY);
                                }
                            }
                        }
                    );

                    itemButton.addMouseListener(
                        new MouseAdapter() {

                            @Override
                            public void mouseReleased(MouseEvent e) {
                                // Reset drag state for next attempt
                            }
                        }
                    );
                }
            }

            inventoryPanel.add(itemButton);
        }

        inventoryPanel.revalidate();

        inventoryPanel.repaint();
    }


    // Load and scale plant icon
    private void loadPlantIcon(JButton button,String iconPath) {

        try {

            URL imageURL = MainFrame.class.getResource(iconPath);

            if (imageURL == null) {
                System.out.println("Missing icon: " + iconPath);

                return;
            }

            BufferedImage iconImage = ImageIO.read(imageURL);

            Image scaledImage = iconImage.getScaledInstance(36,36,Image.SCALE_SMOOTH);

            button.setIcon(new ImageIcon(scaledImage));

        } catch (IOException e) {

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

        // Update interface
        moneyLabel.setText("$" + money);

        updateInventory();

        // Sale notification
        JOptionPane.showMessageDialog(this,"SOLD!\n\n" +"Item: " + plantName + "\n" +"Quantity: 1\n" +"Sale price: +$" + price + "\n\n" +"Wallet: $" + money, "Greenhouse Market",JOptionPane.INFORMATION_MESSAGE);

        System.out.println("Successfully sold " + plantName);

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


    // Update scene information
    private void updateScene() {

        sceneTitle.setText(scenes[currentScene]);

        sceneImage.loadImage(imagePaths[currentScene]);

        leftButton.setEnabled(currentScene > 0);

        rightButton.setEnabled(currentScene < scenes.length - 1);

        // Only show selling zone on Back Wall
        chestButton.setVisible(currentScene == BACK_WALL);

        moneyLabel.setText("$" + money);

        sceneImage.revalidate();

        sceneImage.repaint();
    }


    // Scene background panel
    private class SceneImage extends JPanel {

        private BufferedImage image;

        public SceneImage() {

            setLayout(null);

            setBackground(new Color(45, 65, 45));
        }


        // Load scene image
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


        // Position scene controls
        @Override
        public void doLayout() {

            int width = getWidth();

            int height = getHeight();

            // Left arrow
            leftButton.setBounds(10,height / 2 - 35,65,70);

            // Right arrow
            rightButton.setBounds(width - 75,height / 2 - 35,65,70);

            // Inventory bar
            inventoryPanel.setBounds(10,height - 85,width - 20,75);

            // Invisible selling drop zone
            chestButton.setBounds((int)(width * 0.72),(int)(height * 0.30),(int)(width * 0.25),(int)(height * 0.45));
        }


        // Draw scene background
        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            if (image != null) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_BILINEAR);

                g2.drawImage(image,0,0,getWidth(),getHeight(),this);

                g2.dispose();

            } else {

                g.setColor(Color.WHITE);

                g.drawString("Scene image not found",20,30);
            }
        }
    }
}
