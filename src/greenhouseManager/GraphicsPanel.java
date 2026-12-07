package greenhouseManager;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.TransferHandler;

import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.LinearProbingHashST;

/**
 * Sets up and draws all the graphics for the game.
 * 
 * @author Lydia + Rowan
 */
@SuppressWarnings("serial")
public class GraphicsPanel extends JPanel {

	protected MouseEvent mouseEvent;
	private Graphics2D graphics; // for use with draw() method, for drawing an image from a file
	private JLabel dayCounter = new JLabel("Day: " + MainFrame.getGreenhouse().getCurrentDay());
	
	// plots in Box Garden room
	private Plot plot1 = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("Plot1");
	private Plot plot2 = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("Plot2");
	private Plot plot3 = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("Plot3");
	private Plot plot4 = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("Plot4");
	private Plot floorPot = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("FloorPot");
	
	// bounds/hitboxes for each of the four plots, fitted to the plot
	private Rectangle plot1Bounds = new Rectangle(plot1.getX() + 120, plot1.getY() + 120, 400, 300);
	private Rectangle plot2Bounds = new Rectangle(plot2.getX() + 180, plot2.getY() + 120, 320, 300);
	private Rectangle plot3Bounds = new Rectangle(plot3.getX() + 200, plot3.getY() + 120, 290, 280);
	private Rectangle plot4Bounds = new Rectangle(plot4.getX() + 200, plot4.getY() + 140, 290, 220);
	private Rectangle potPlotBounds = new Rectangle(floorPot.getX() + 210, floorPot.getY() + 200, 200, 50);
	
	// plots in Shelves room
		private Plot purplePot1 = MainFrame.getGreenhouse().getGardens().get("ShelvesGarden").getPlots().get("PurplePot1");
		private Plot brownPot1 = MainFrame.getGreenhouse().getGardens().get("ShelvesGarden").getPlots().get("BrownPot1");
		private Plot brownPot2 = MainFrame.getGreenhouse().getGardens().get("ShelvesGarden").getPlots().get("BrownPot2");
		private Plot purplePot2 = MainFrame.getGreenhouse().getGardens().get("ShelvesGarden").getPlots().get("PurplePot2");
		private Plot floorPlot1 = MainFrame.getGreenhouse().getGardens().get("ShelvesGarden").getPlots().get("FloorPlot1");
		private Plot floorPlot2 = MainFrame.getGreenhouse().getGardens().get("ShelvesGarden").getPlots().get("FloorPlot2");
		
		// bounds/hitboxes for each of the four plots, fitted to the plot
		private Rectangle purplePot1Bounds = new Rectangle(purplePot1.getX() + 100, purplePot1.getY() + 100, 400, 300);
		private Rectangle brownPot1Bounds = new Rectangle(brownPot1.getX() + 180, brownPot1.getY() + 120, 320, 300);
		private Rectangle brownPot2Bounds = new Rectangle(brownPot2.getX() + 200, brownPot2.getY() + 120, 290, 280);
		private Rectangle purplePot2Bounds = new Rectangle(purplePot2.getX() + 200, purplePot2.getY() + 140, 290, 220);
		private Rectangle floorPlot1Bounds = new Rectangle(floorPlot1.getX() + 100, floorPlot1.getY() + 100, 400, 300);
		private Rectangle floorPlot2Bounds = new Rectangle(floorPlot2.getX() + 200, floorPot.getY() + 100, 400, 300);
		
	public GraphicsPanel() {
		setLayout(new BorderLayout(5, 5));
        setBackground(new Color(230, 235, 220));

        initializeInventory();
        createHeader();
        createScene();
        createNavigation();
        //createInventory();

        initializeSeedPrices();

        createInventoryBar();
        createSeedShop();

        updateScene();
        
		this.addMouseListener(new MouseListener() {
	        @Override
            public void mouseClicked(MouseEvent e){
	        	Seed currentSeed;
	        	if (selectedSeed != null) {
	        		currentSeed = Greenhouse.getPlantTypes().get(selectedSeed.split(" ")[0]).getSeed();
	        	}
	        	else {
	        		currentSeed = null;
	        	}
				
            	Point clicked = e.getPoint();
    			
            	// on left click
            	if(e.getButton() == MouseEvent.BUTTON1) {
            		// if the mouse is left clicked within the bounds of the plot's location and a rectangle starting from it
            		if (currentScene == 1) {
            			if (plot1Bounds.contains(clicked)) {
            				plot1.water();
            				repaint();
            			}
            			else if (plot2Bounds.contains(clicked)) {
            				plot2.water();
            				repaint();
            			}
            			else if (plot3Bounds.contains(clicked)) {
            				plot3.water();
            				repaint();
            			}
            			else if (plot4Bounds.contains(clicked)) {
            				plot4.water();
            				repaint();
            			}
            			else if (potPlotBounds.contains(clicked)) {
            				floorPot.water();
            				repaint();
            			}
            		}
            		else if (currentScene == 2) {
            			if (purplePot1Bounds.contains(clicked)) {
            				purplePot1.water();
            				repaint();
            			}
            			else if (purplePot2Bounds.contains(clicked)) {
            				purplePot2.water();
            				repaint();
            			}
            			else if (brownPot1Bounds.contains(clicked)) {
            				brownPot1.water();
            				repaint();
            			}
            			else if (brownPot2Bounds.contains(clicked)) {
            				brownPot2.water();
            				repaint();
            			}
            			else if (floorPlot1Bounds.contains(clicked)) {
            				floorPlot1.water();
            				repaint();
            			}
            			else if (floorPlot2Bounds.contains(clicked)) {
            				floorPlot2.water();
            				repaint();
            			}
            		}
        			
            	}
            	else if (e.getButton() == MouseEvent.BUTTON3) { // on right click
            		if (currentScene == 1) {
            			if (plot1Bounds.contains(clicked)) {
                			plantOrHarvest(plot1, currentSeed);
            				repaint();
            			}
            			else if (plot2Bounds.contains(clicked)) {
            				plantOrHarvest(plot2, currentSeed);
            				repaint();
            			}
            			else if (plot3Bounds.contains(clicked)) {
            				plantOrHarvest(plot3, currentSeed);
            				repaint();
            			}
            			else if (plot4Bounds.contains(clicked)) {
            				plantOrHarvest(plot4, currentSeed);
            				repaint();
            			}
            			else if (potPlotBounds.contains(clicked)) {
            				plantOrHarvest(floorPot, currentSeed);
            				repaint();
            			}
            		}
            		else if (currentScene == 2) {
            			if (purplePot1Bounds.contains(clicked)) {
            				plantOrHarvest(purplePot1, currentSeed);
            				repaint();
            			}
            			else if (brownPot1Bounds.contains(clicked)) {
            				plantOrHarvest(brownPot1, currentSeed);
            				repaint();
            			}
            			else if (purplePot2Bounds.contains(clicked)) {
            				plantOrHarvest(purplePot2, currentSeed);
            				repaint();
            			}
            			else if (brownPot2Bounds.contains(clicked)) {
            				plantOrHarvest(brownPot2, currentSeed);
            				repaint();
            			}
            			else if (floorPlot1Bounds.contains(clicked)) {
            				plantOrHarvest(floorPlot1, currentSeed);
            				repaint();
            			}
            			else if (floorPlot2Bounds.contains(clicked)) {
            				plantOrHarvest(floorPlot2, currentSeed);
            				repaint();
            			}
            		}
            	}
            }
			
            public void mouseEntered(MouseEvent e){
                
            }
            public void mouseExited(MouseEvent e){
                
            }
            public void mousePressed(MouseEvent e){
                
            }
            public void mouseReleased(MouseEvent e){
                
            }
          
        });
	}

	public GraphicsPanel(LayoutManager layout) {
		super(layout);
		// TODO Auto-generated constructor stub
	}

	public GraphicsPanel(boolean isDoubleBuffered) {
		super(isDoubleBuffered);
		// TODO Auto-generated constructor stub
	}

	public GraphicsPanel(LayoutManager layout, boolean isDoubleBuffered) {
		super(layout, isDoubleBuffered);
		// TODO Auto-generated constructor stub
	}

	/**
	 * @return the graphics
	 */
	public Graphics2D getGraphicsObj() {
		return graphics;
	}

	@Override
	protected void paintComponent(Graphics g) { // some code modified from https://www.javaspring.net/blog/graphics-java/ and http://docs.oracle.com/javase/tutorial/2d/images/loadimage.html
	    super.paintComponent(g);
	    Graphics2D g2 = (Graphics2D) g;
	    graphics = g2;
	    int width = this.getWidth();
	    int height = this.getHeight();
	    
	    // Prefer quality over speed for this drawing
	    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
	                        RenderingHints.VALUE_ANTIALIAS_ON);
	    
	    // Box Garden Screen
	    if (currentScene == 1) {
	    	
	    	
	    	// (Graphics2D g2, Plot plot, String scene, String plotName, int seedXOffset, int seedYOffset, int sunflowerXOffset, int sunflowerYOffset)
    		
	    	BufferedImage background = imgFromFile(new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\background.png"));
	    	g2.drawImage(background.getScaledInstance(width, height, Image.SCALE_SMOOTH), 0, 0, this);
	    	BufferedImage foreground = imgFromFile(new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\foreground.png"));
	    	g2.drawImage(foreground.getScaledInstance(width, height, Image.SCALE_SMOOTH), 0, 0, this);
	    	
	    	drawPlot(g2, plot1, "BoxGardenScreen", "Plot1", -40, -80, -20, -250);
	    	drawPlot(g2, plot2, "BoxGardenScreen", "Plot2", -40, -80, -20, -260);
	    	drawPlot(g2, plot3, "BoxGardenScreen", "Plot3", -40, -80, -20, -270);
	    	drawPlot(g2, plot4, "BoxGardenScreen", "Plot2", -40, -80, -20, -280);
	    	drawPlot(g2, floorPot, "BoxGardenScreen", "PotPlot", 100, -80, -25, -290);
	    }
	   // Shelves Screen
	    else if (currentScene == 2) {
	    	BufferedImage background = imgFromFile(new File("src\\greenhouseManager\\Resources\\ShelvesScreen\\background.png"));
	    	g2.drawImage(background.getScaledInstance(width, height, Image.SCALE_SMOOTH), 0, 0, this);
	    	BufferedImage foreground = imgFromFile(new File("src\\greenhouseManager\\Resources\\ShelvesScreen\\foreground.png"));
	    	g2.drawImage(foreground.getScaledInstance(width, height, Image.SCALE_SMOOTH), 0, 0, this);
	    	
    		// for showing hitboxes
	    	g2.drawRect(purplePot1Bounds.x, purplePot1Bounds.y, purplePot1Bounds.width, purplePot1Bounds.height);
			g2.drawRect(brownPot1Bounds.x, brownPot1Bounds.y, brownPot1Bounds.width, brownPot1Bounds.height);
			g2.drawRect(brownPot2Bounds.x, brownPot2Bounds.y, brownPot2Bounds.width, brownPot2Bounds.height);
			g2.drawRect(purplePot2Bounds.x, purplePot2Bounds.y, purplePot2Bounds.width, purplePot2Bounds.height);
			g2.drawRect(floorPlot1Bounds.x, floorPlot1Bounds.y, floorPlot1Bounds.width, floorPlot1Bounds.height);
			g2.drawRect(floorPlot2Bounds.x, floorPlot2Bounds.y, floorPlot2Bounds.width, floorPlot2Bounds.height);
			
	    	
	    	drawPlot(g2, purplePot1, "ShelvesScreen", "PurplePotPlot", -20, -80, -20, -250);
	    	drawPlot(g2, brownPot1, "ShelvesScreen", "BrownPotPlot", -20, -85, -20, -250);
	    	drawPlot(g2, purplePot2, "ShelvesScreen", "PurplePotPlot", -20, -85, -20, -250);
	    	drawPlot(g2, brownPot2, "ShelvesScreen", "BrownPotPlot", -20, -85, -20, -250);
	    	drawPlot(g2, floorPlot1, "ShelvesScreen", "FloorPlot1", -20, -85, -20, -250);
	    	drawPlot(g2, floorPlot2, "ShelvesScreen", "FloorPlot2", -20, -85, -20, -250);
	    }
	    // Table Screen
	    else if (currentScene == 3) {
	    	BufferedImage background = imgFromFile(new File("src\\greenhouseManager\\Resources\\TableScreen\\background.png"));
	    	g2.drawImage(background.getScaledInstance(width, height, Image.SCALE_SMOOTH), 0, 0, this);
	    	BufferedImage foreground = imgFromFile(new File("src\\greenhouseManager\\Resources\\TableScreen\\foreground.png"));
	    	g2.drawImage(foreground.getScaledInstance(width, height, Image.SCALE_SMOOTH), 0, 0, this);
	    }
	}

	/**
	 * 
	 * @param g2
	 * @param plot
	 * @param scene
	 * @param plotName
	 * @param seedXOffset
	 * @param seedYOffset
	 * @param sunflowerXOffset
	 * @param sunflowerYOffset
	 */
	private void drawPlot(Graphics2D g2, Plot plot, String scene, String plotName, int seedXOffset, int seedYOffset, int sunflowerXOffset, int sunflowerYOffset) {
		String filenamePlot = waterSaturatedSprite(plot.getSoilWater(), scene, plotName);
		BufferedImage plotImg = imgFromFile(new File(filenamePlot));
		g2.drawImage(plotImg.getScaledInstance(this.getWidth()/3, this.getHeight()/2, Image.SCALE_AREA_AVERAGING), plot.getX(), plot.getY(), this);
		if (plot.getPlant() != null) {
			String plotPlantFilename = checkForGrowth(plot);
			if (plotPlantFilename != null) {
				if (plot.getPlant().equals(Greenhouse.getPlantTypes().get("Sunflower"))) {
					g2.drawImage(imgFromFile(new File(plotPlantFilename)), plot.getX() + sunflowerXOffset, plot.getY() + sunflowerYOffset, this);
				}
				else {
					g2.drawImage(imgFromFile(new File(plotPlantFilename)), plot.getX() + seedXOffset, plot.getY() + seedYOffset, this);
				}
			}
		}
	}
	
	/**
	 * Checks which sprite is appropriate for a plant's growth stage and returns the filename.
	 * @param plot
	 */
	private String checkForGrowth(Plot plot) {
		if (plot.getPlant() != null) {
			String filename;
			switch(plot.getPlant().getGrowthStage()) {
				case GrowthStage.UNPLANTED:
					filename = "src\\greenhouseManager\\Resources\\Plants\\" + plot.getPlant().getName() + "\\seedMound.png";
					plot.getPlant().advanceGrowth();
					break;
				case GrowthStage.SEED:
					filename = "src\\greenhouseManager\\Resources\\Plants\\" + plot.getPlant().getName() + "\\seedMound.png";
					break;
				case GrowthStage.SEEDLING:
					filename = "src\\greenhouseManager\\Resources\\Plants\\" + plot.getPlant().getName() + "\\seedling.png";
					break;
				case GrowthStage.SPROUT:
					filename = "src\\greenhouseManager\\Resources\\Plants\\" + plot.getPlant().getName() + "\\sprout.png";
					break;
				case GrowthStage.SMALL_PLANT:
					filename = "src\\greenhouseManager\\Resources\\Plants\\" + plot.getPlant().getName() + "\\smallPlant.png";
					break;
				case GrowthStage.PLANT:
					filename = "src\\greenhouseManager\\Resources\\Plants\\" + plot.getPlant().getName() + "\\plant.png";
					break;
				case GrowthStage.PRODUCING:
					filename = "src\\greenhouseManager\\Resources\\Plants\\" + plot.getPlant().getName() + "\\producing.png";
					break;
				case GrowthStage.FLOWERING:
					filename = "src\\greenhouseManager\\Resources\\Plants\\" + plot.getPlant().getName() + "\\flowering.png";
					break;
				default:
					filename = null;
					break;
			}
			return filename;
		}
		else {
			return null;
		}
	}

	/**
	 * 
	 * @param soilWater
	 * @param screenFolder
	 * @param plotName
	 * @return
	 */
	private String waterSaturatedSprite(double soilWater, String screenFolder, String plotName) {
		String filename;
		if (soilWater > 0.0) {
			if(soilWater <= 0.25) {
				filename = "src\\greenhouseManager\\Resources\\" + screenFolder + "\\" + plotName + "\\" + plotName + "At25%.png";
			}
			else if (soilWater <= 0.50) {
				filename = "src\\greenhouseManager\\Resources\\" + screenFolder + "\\" + plotName + "\\" + plotName + "At50%.png";
			}
			else if (soilWater <= 0.75) {
				filename = "src\\greenhouseManager\\Resources\\" + screenFolder + "\\" + plotName + "\\" + plotName + "At75%.png";
			}
			else if (soilWater > 0.75) {
				filename = "src\\greenhouseManager\\Resources\\" + screenFolder + "\\" + plotName + "\\" + plotName + "At100%.png";
			}
			else {
				filename = "src\\greenhouseManager\\Resources\\" + screenFolder + "\\" + plotName + ".png";
			}
		}
		else {
			filename = "src\\greenhouseManager\\Resources\\" + screenFolder + "\\" + plotName + ".png";
		}
		
		return filename;
	}
	
	/**
	 * 
	 * @param plot
	 * @param currentSeed
	 */
	private void plantOrHarvest(Plot plot, Seed currentSeed) {
		if (currentSeed == null) {
			return;
		}
		if(plot.getPlant() == null) {
			boolean planted = plot.plantSeed(currentSeed);
			if (planted) {
				MainFrame.getGreenhouse().addPlant(plot.getPlant(), plot);
				plot.getPlant().setDayPlanted(MainFrame.getGreenhouse().getCurrentDay());
			}
		}
		else if (plot.getPlant().isMature()) {
			plot.harvest(MainFrame.getGreenhouse().getInventory(), 3);
			updateInventory();
			// code being saved for eventually implementing plants that continue to produce versus one-time harvests
			/*
			plot.getPlant().setGrowthStage(GrowthStage.PLANT);
			if (plot.getPlant().getClass() == Produce.class) {
				((Produce) plot.getPlant()).setGrowthStageNum(((Produce) plot.getPlant()).getGrowthStageNum() - 1);
			}
			else if (plot.getPlant().getClass() == Flower.class) {
				((Flower) plot.getPlant()).setGrowthStageNum(((Flower) plot.getPlant()).getGrowthStageNum() - 1);
			}
			*/
			plot.removePlant();
			repaint();
		}
	}
	
	/**
	 * Returns a BufferedImage from a File.
	 * 
	 * @param file
	 * @param x
	 * @param y
	 * @return
	 */
	public BufferedImage imgFromFile(File file) {
		BufferedImage img = null;
	    try {
	        img = ImageIO.read(file);
	    	} catch (IOException e) {
	    }
	    
	    return img;
	}
	
    /**
	 * @return the dayCounter
	 */
	public JLabel getDayCounter() {
		return dayCounter;
	}
	
	
	/*
	 *
	 * From Rowan's MainFrame 
	 * 
	 */


	// Scene constants
    private static final int BACK_WALL = 3;

    // Available greenhouse perspectives
    private final String[] scenes = {
        "Entrance",
        "Left Side - Box Garden",
        "Right Side - Shelf Garden",
        "Back Wall"
    };

    // Scene image locations
    private final String[] imagePaths = {
    	    "/greenhouseManager/Resources/entrance.png",
    	    "/greenhouseManager/Resources/PrototypeAssets/blankTemplate.png",
    	    "/greenhouseManager/Resources/PrototypeAssets/blankTemplate.png",
    	    "/greenhouseManager/Resources/PrototypeAssets/blankTemplate.png",
    	    "/greenhouseManager/Resources/PrototypeAssets/blankTemplate.png",
    	};

    private int currentScene = 0;

    // GUI components
    private JButton leftButton;
    private JButton rightButton;
    private JButton chestButton;

    private JLabel sceneTitle;
    private JLabel moneyLabel;

    private SceneImage sceneImage;
    // GUI components
    private JPanel inventoryPanel;
    private JPanel seedShopPanel;

    // Player money
    private int money = 50;

    // Player inventory
    private final Inventory inventory = MainFrame.getGreenhouse().getInventory();

    // Seed packet prices
    private final Map<String, Integer> seedPrices = new LinkedHashMap<>();

    // Seed packet to plant mapping
    //private final Map<String, String> seedToPlant = new LinkedHashMap<>();

    // Vegetable selling prices
    private final Map<String, Integer> plantPrices = new LinkedHashMap<>();

    // Plant icon locations
    private final Map<String, String> plantIcons = new LinkedHashMap<>();

    // Selected seed packet
    private String selectedSeed = null;
    
    LinearProbingHashST<String, JButton> seedButtons = new LinearProbingHashST<>();

private void initializeInventory() {
	
	inventory.addItem(Greenhouse.getPlantTypes().get("Tomato").getSeed(), 3);

	/*
    inventory.addItem(Greenhouse.getPlantTypes().get("Tomato").clone(), 3);
    inventory.addItem(Greenhouse.getPlantTypes().get("Basil").clone(), 2);
    inventory.addItem(Greenhouse.getPlantTypes().get("Strawberry").clone(), 1);
    
    inventory.addItem(Greenhouse.getPlantTypes().get("Mint").getSeed(), 2);
    */
    
    /*
    inventory.addItem(Greenhouse.getPlantTypes().get("Basil").getSeed(), 2);
    inventory.addItem(Greenhouse.getPlantTypes().get("Hydrangea").getSeed().clone(), 2);
    inventory.addItem(Greenhouse.getPlantTypes().get("Strawberry").getSeed().clone(), 2);
    inventory.addItem(Greenhouse.getPlantTypes().get("Blackberry").getSeed().clone(), 2);
    inventory.addItem(Greenhouse.getPlantTypes().get("Carrot").getSeed().clone(), 2);
    
    inventory.addItem(Greenhouse.getPlantTypes().get("Sunflower").getSeed().clone(), 2);
    */
    

    plantPrices.put("Tomato", 15);
    plantPrices.put("Basil", 10);
    plantPrices.put("Strawberry", 25);
    plantPrices.put("Hydrangea", 18);
    plantPrices.put("Blackberry", 25);
    plantPrices.put("Carrot", 13);
    plantPrices.put("Mint", 10);
    plantPrices.put("Sunflower", 20);
    
    /*
    seedPrices.put("Tomato Seed", 10);
    seedPrices.put("Basil Seed", 8);
    seedPrices.put("Strawberry Seed", 20);
    seedPrices.put("Hydrangea Seed", 15);
    seedPrices.put("Blackberry Seed", 20);
    seedPrices.put("Carrot Seed", 8);
    seedPrices.put("Mint Seed", 8);
    seedPrices.put("Sunflower Seed", 18);
    */

    plantIcons.put("Tomato","/greenhouseManager/Resources/items/tomato.png");
    plantIcons.put("Basil","/greenhouseManager/Resources/items/basil.png");
    plantIcons.put("Strawberry","/greenhouseManager/Resources/items/strawberry.png");
    plantIcons.put("Hydrangea", "/greenhouseManager/Resources/items/hydrangea.png");
    plantIcons.put("Blackberry", "/greenhouseManager/Resources/items/blackberry.png");
    plantIcons.put("Carrot", "/greenhouseManager/Resources/items/carrot.png");
    plantIcons.put("Mint", "/greenhouseManager/Resources/items/mint.png");
    plantIcons.put("Sunflower", "/greenhouseManager/Resources/items/sunflower.png");
    
    plantIcons.put("Tomato Seed", "/greenhouseManager/Resources/items/SeedPackets/tomatoSeed.png");
    plantIcons.put("Basil Seed", "/greenhouseManager/Resources/items/SeedPackets/basilSeed.png");
    plantIcons.put("Blackberry Seed", "/greenhouseManager/Resources/items/SeedPackets/blackberrySeed.png");
    plantIcons.put("Carrot Seed", "/greenhouseManager/Resources/items/SeedPackets/carrotSeed.png");
    plantIcons.put("Hydrangea Seed", "/greenhouseManager/Resources/items/SeedPackets/hydrangeaSeed.png");
    plantIcons.put("Mint Seed", "/greenhouseManager/Resources/items/SeedPackets/mintSeed.png");
    plantIcons.put("Strawberry Seed", "/greenhouseManager/Resources/items/SeedPackets/strawberrySeed.png");
    plantIcons.put("Sunflower Seed", "/greenhouseManager/Resources/items/SeedPackets/sunflowerSeed.png");
}

	/**
	 * Initializes the prices of all seeds.
	 */
	private void initializeSeedPrices() {
	
	    seedPrices.put("Tomato Seed", 10);
	    seedPrices.put("Basil Seed", 8);
	    seedPrices.put("Strawberry Seed", 20);
	    seedPrices.put("Hydrangea Seed", 15);
	    seedPrices.put("Blackberry Seed", 20);
	    seedPrices.put("Carrot Seed", 8);
	    seedPrices.put("Mint Seed", 8);
	    seedPrices.put("Sunflower Seed", 18);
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
        
        
        dayCounter.setSize(100,100);
        header.add(dayCounter, BorderLayout.WEST);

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

                        return sellPlant(Greenhouse.getPlantTypes().get(plantName));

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

    // Left and right scene navigation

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
        
        updateInventory();
    }
    
    /**
     * Activates the seed buy buttons that correspond to seeds that are unlocked. 
     * @param activeSeedSelling
     * @param seedButtons
     */
	private void activateBuyableSeeds(LinearProbingHashST<String, Boolean> activeSeedSelling,
			LinearProbingHashST<String, JButton> seedButtons) {
		for (String plantName : seedButtons.keys()) {
			JButton seedButton = seedButtons.get(plantName);
		    if ((activeSeedSelling.get(plantName.split(" ")[0]) != null) && (activeSeedSelling.get(plantName.split(" ")[0]) == false)) {
		    	seedButton.setEnabled(false);
		    }
		    else if ((activeSeedSelling.get(plantName.split(" ")[0]) != null)) {
		    	seedButton.setEnabled(true);
		    }
		    else {
		    	if (plantName == "Tomato" || plantName == "Tomato Seed") {
		    		seedButton.setEnabled(true);
		    	}
		    	else {
		    		seedButton.setEnabled(false);
		    	}
		    }
		}
	}

    /**
     * Checks which seeds are buyable and returns a LinearProbingHashST of plant names
     * and a boolean representing whether that plant's seed can be purchased.
     * @return activeSeedSelling specifying which seeds can be bought
     */
	public LinearProbingHashST<String, Boolean> checkBuyableSeeds() {
		LinearProbingHashST<String, Boolean> activeSeedSelling = new LinearProbingHashST<>();
        EdgeWeightedSymbolDigraph symGraph = MainFrame.getMainFrame().getSeedUnlockDigraph();
        
        for (String plantName : Greenhouse.getPlantTypes().keys()) {
        	DirectedEdge unlockedPlantEdge = symGraph.singleAdj(symGraph.indexOf(plantName)); // the edge that connects to the single seed this plant unlocks
            if ((unlockedPlantEdge != null) && (MainFrame.getGreenhouse().getPlantCounts().get(plantName) >= unlockedPlantEdge.weight())) {
            	activeSeedSelling.put(symGraph.nameOf(unlockedPlantEdge.to()), true);
            }
            else {
            	if (plantName == "Tomato") { // special case for starting seed
            		activeSeedSelling.put(plantName, true);
            	}
            	else if (unlockedPlantEdge != null) {
            		activeSeedSelling.put(symGraph.nameOf(unlockedPlantEdge.to()), false);
            	}

            }
        }
        
        activateBuyableSeeds(activeSeedSelling, seedButtons);
        
		return activeSeedSelling;
	}
    
    /**
     * Creates the seed shop and its purchase buttons.
     */
    private void createSeedShop() {

        seedShopPanel = new JPanel(new GridLayout(0, 1, 5, 5));

        seedShopPanel.setBorder(
                BorderFactory.createTitledBorder("Seed Shop"));

        seedShopPanel.setBackground(new Color(230, 220, 190));
        
        LinearProbingHashST<String, Boolean> activeSeedSelling = checkBuyableSeeds();

        for (String seedName : seedPrices.keySet()) {
        	
            int price = seedPrices.get(seedName);

            JButton seedButton = new JButton(
                    seedName + "s - $" + price);

            seedButton.addActionListener(e -> buySeed(seedName));

            seedShopPanel.add(seedButton);
            seedButtons.put(seedName, seedButton);
            
            activateBuyableSeeds(activeSeedSelling, seedButtons);
        }

        JScrollPane scrollPane = new JScrollPane(seedShopPanel);

        scrollPane.setPreferredSize(new java.awt.Dimension(210, 400));

        add(scrollPane, BorderLayout.EAST);
    }

    /**
     * Purchases seeds and adds them to the player's inventory.
     *
     * @param seedName the name of the seed
     */
    @SuppressWarnings("static-access")
	private void buySeed(String seedName) {

        Integer price = seedPrices.get(seedName);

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

        Plant plant = greenhouse.getPlantTypes().get(seedName.split(" ")[0]);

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
                "Successfully purchased " + seedName + "s!\n\n"
                + "Price: $" + price + "\n"
                + "Remaining Money: $" + money,
                "Purchase Successful",
                JOptionPane.INFORMATION_MESSAGE);
    }


    // Update inventory hotbar
    private void updateInventory() {

        inventoryPanel.removeAll();

        int slot = 0;

        for (Item item : inventory.getItems().keys()) { //String itemName : inventory.keySet()
        	String itemName = item.getName();
        	
            if (slot >= 15) {
                break;
            }

            int quantity = inventory.getItemCount(item);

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

                    if (inventory.getItemCount(item) > 0) {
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
        while (slot < 16) {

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
    private boolean sellPlant(Plant plant) {
    	String plantName = plant.getName();
    	
        if (seedPrices.containsKey(plantName)) {
            return false;
        }

        Integer quantity = inventory.getItemCount(plant);
        Integer price = plantPrices.get(plantName);

        if (quantity == null || quantity <= 0 || price == null) {
            return false;
        }

        inventory.addItem(plant, quantity - 1);

        money += price;

        moneyLabel.setText("$" + money);

        updateInventory();

        JOptionPane.showMessageDialog(this, "SOLD!\n\n" + "Item: " + plantName + "\n" + "Quantity: 1\n" + "Sale price: +$" + price + "\n\n" + "Wallet: $" + money, "Greenhouse Market", JOptionPane.INFORMATION_MESSAGE);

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
        seedShopPanel.setVisible(currentScene == BACK_WALL);

        chestButton.setText("SELL CHEST");

        moneyLabel.setText("$" + money);
    }

    // Background image panel
    private class SceneImage extends JPanel {

        private BufferedImage image;

        public SceneImage() {

            setLayout(null);

            //setBackground(new Color(45, 65, 45));
            setOpaque(false);
        }

        // Load scene background
        public void loadImage(String path) {

            try {

                URL imageURL = GraphicsPanel.class.getResource(path);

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
