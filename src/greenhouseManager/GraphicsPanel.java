package greenhouseManager;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import edu.princeton.cs.algs4.SymbolDigraph;

/**
 * TODO
 */
@SuppressWarnings("serial")
public class GraphicsPanel extends JPanel {

	protected MouseEvent mouseEvent;
	private Graphics2D graphics; // for use with draw() method, for drawing an image from a file
	private String[] screens = {"BoxGardenScreen", "TableScreen"};
	private String currentScreen = "BoxGardenScreen";
	
	public GraphicsPanel() {
		this.addMouseListener(new MouseListener() {
	        @Override
            public void mouseClicked(MouseEvent e){
	        	Plot plot1 = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("Plot1");
		    	Plot plot2 = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("Plot2");
		    	Plot plot3 = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("Plot3");
		    	Plot plot4 = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("Plot4");
		    	
		    	// bounds/hitboxes for each plot, fitted to the plot
		    	Rectangle plot1Bounds = new Rectangle(plot1.getX() + 120, plot1.getY() + 120, 400, 300);
				Rectangle plot2Bounds = new Rectangle(plot2.getX() + 180, plot2.getY() + 120, 320, 350);
				Rectangle plot3Bounds = new Rectangle(plot3.getX() + 200, plot3.getY() + 120, 300, 280);
				Rectangle plot4Bounds = new Rectangle(plot4.getX() + 200, plot4.getY() + 140, 300, 220);
				
				Seed currentSeed = Greenhouse.getPlantTypes().get("Tomato").getSeed();
				
            	Point clicked = e.getPoint();
    			
            	// on left click
            	if(e.getButton() == MouseEvent.BUTTON1) {
            		// if the mouse is clicked within the bounds of the plot's location and a rectangle starting from it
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
            	}
            	else if (e.getButton() == MouseEvent.BUTTON3) { // on right click
            		if (plot1Bounds.contains(clicked)) {
        				plot1.plantSeed(currentSeed);
        				repaint();
        			}
        			else if (plot2Bounds.contains(clicked)) {
        				plot2.plantSeed(currentSeed);
        				repaint();
        			}
        			else if (plot3Bounds.contains(clicked)) {
        				plot3.plantSeed(currentSeed);
        				repaint();
        			}
        			else if (plot4Bounds.contains(clicked)) {
        				plot4.plantSeed(currentSeed);
        				repaint();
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
	    
	    // Prefer quality over speed for this drawing
	    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
	                        RenderingHints.VALUE_ANTIALIAS_ON);
	    
	    // Box Garden Screen
	    if (currentScreen == "BoxGardenScreen") {
	    	Plot plot1 = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("Plot1");
	    	Plot plot2 = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("Plot2");
	    	Plot plot3 = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("Plot3");
	    	Plot plot4 = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("Plot4");
	    	Plot floorPot = MainFrame.getGreenhouse().getGardens().get("BoxGarden").getPlots().get("FloorPot");
	    	
	    	draw(new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\background.png"), 0, 0);
	    	draw(new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\foreground.png"), 0, 0);
	    	
	    	String filenamePlot1 = waterSaturatedSprite(plot1.getSoilWater(), "BoxGardenScreen", "Plot1");
    		draw(new File(filenamePlot1), plot1.getX(), plot1.getY());
	    	
    		String filenamePlot2 = waterSaturatedSprite(plot2.getSoilWater(), "BoxGardenScreen", "Plot2");
    		draw(new File(filenamePlot2), plot2.getX(), plot2.getY());
	    	
    		String filenamePlot3 = waterSaturatedSprite(plot3.getSoilWater(), "BoxGardenScreen", "Plot3");
    		draw(new File(filenamePlot3), plot3.getX(), plot3.getY());
	    	
    		String filenamePlot4 = waterSaturatedSprite(plot4.getSoilWater(), "BoxGardenScreen", "Plot4");
    		draw(new File(filenamePlot4), plot4.getX(), plot4.getY());
    		
    		if (plot1.getPlant() != null) {
    			draw(new File(checkForPlanting(plot1)), plot1.getX() + 300, plot1.getY() + 200);
    		}
    		if (plot2.getPlant() != null) {
    			draw(new File(checkForPlanting(plot2)), plot2.getX() + 280, plot2.getY() + 180);
    		}
    		if (plot3.getPlant() != null) {
    			draw(new File(checkForPlanting(plot3)), plot3.getX() + 280, plot3.getY() + 180);
    		}
    		if (plot4.getPlant() != null) {
    			draw(new File(checkForPlanting(plot4)), plot4.getX() + 280, plot4.getY() + 180);
    		}
    		
    		draw(floorPot.getSprite(), floorPot.getX(), floorPot.getY());
	    	
	    }
	    // Table Screen
	    else if (currentScreen == "TableScreen") {
	    	draw(new File("src\\greenhouseManager\\Resources\\TableScreen\\background.png"), 0, 0);
	    	draw(new File("src\\greenhouseManager\\Resources\\TableScreen\\foreground.png"), 0, 0);
	    }
	    // Prototype Room Screen
	    else {
		    draw(new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\background.png"), 0, 0);
		    draw(new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\foreground.png"), 0, 0);
		    draw(new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\dirt.png"), 0, 0);
			
		    // add images for the test Plot plot1 with a regular and watered version
		    BufferedImage plot1Watered = null;
		    try {
		        plot1Watered = ImageIO.read(new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\largePlotWatered.png"));
		    	} catch (IOException e) {
		    }
		    
		    Plot largePlot = MainFrame.getGreenhouse().getGardens().get("PrototypeGarden").getPlots().get("LargePlot");
		    draw(largePlot.getSprite(), largePlot.getX(), largePlot.getY());
		    
		    Plot potPlot = MainFrame.getGreenhouse().getGardens().get("PrototypeGarden").getPlots().get("TablePot");
		    draw(potPlot.getSprite(), potPlot.getX(), potPlot.getY());
		    
		    if (largePlot.isWatered()) {
		    	g.drawImage(plot1Watered, largePlot.getX(), largePlot.getY(), null);
		    }
		    if (potPlot.getPlant() != null) {
		    	String filename = "src\\greenhouseManager\\Resources\\PrototypeAssets\\seedMound.png";
		    	switch(potPlot.getPlant().getSeed().name) {
		    		case "Tomato":
		    			filename = "src\\greenhouseManager\\Resources\\PrototypeAssets\\seedMound.png";
		    	}
		    	draw(new File(filename), potPlot.getX(), potPlot.getY());
		    }
		    
		    this.addMouseListener(new MouseListener() {
		        @Override
	            public void mouseClicked(MouseEvent e){
	            	Point clicked = e.getPoint();
	    			Rectangle largePlotBounds = new Rectangle(largePlot.getX(), largePlot.getY(), 500, 500);
	    			Rectangle potPlotBounds = new Rectangle(potPlot.getX(), potPlot.getY(), 100, 100);
	    			
	    			// if the mouse is clicked within the bounds of the largePlot's location and a 500x500 rectangle starting from it
	    			if (largePlotBounds.contains(clicked)) {
	    				largePlot.water();
	    				repaint();
	    			}
	    			if (potPlotBounds.contains(clicked)) {
	    				potPlot.plantSeed(Greenhouse.getPlantTypes().get("Tomato").getSeed());
	    				repaint();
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
	}

	/**
	 * 
	 * @param plot
	 */
	private String checkForPlanting(Plot plot) {
		if (plot.getPlant() != null && (plot.getPlant().getGrowthStage() == GrowthStage.UNPLANTED)) {
			String filename;
			switch(plot.getPlant().getSeed().name) {
				case "Tomato":
					filename = "src\\greenhouseManager\\Resources\\PrototypeAssets\\seedMound.png";
					plot.getPlant().advanceGrowth();
					break;
				default:
					filename = "src\\greenhouseManager\\Resources\\PrototypeAssets\\seedMound.png";
					break;
			}
			return filename;
		}
		else {
			return null;
		}
	}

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
				filename = "src\\greenhouseManager\\Resources\\" + screenFolder + "\\" + plotName;
			}
		}
		else {
			filename = "src\\greenhouseManager\\Resources\\" + screenFolder + "\\" + plotName + ".png";
		}
		
		return filename;
	}
	
	/**
	 * Draws a BufferedImage from a File.
	 * 
	 * @param file
	 * @param x
	 * @param y
	 * @return
	 */
	public BufferedImage draw(File file, int x, int y) {
		BufferedImage img = null;
	    try {
	        img = ImageIO.read(file);
	    	} catch (IOException e) {
	    }
	    
	    graphics.drawImage(img, null, x, y);
	    
	    return img;
	}
}
