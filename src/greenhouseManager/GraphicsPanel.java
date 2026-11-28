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
	boolean watered = false;
	boolean planted = false;
	private Graphics2D graphics;
	private String[] screens = {"BoxGardenScreen", "TableScreen"}; // we might want to make this a different data structure
	private String currentScreen = "BoxGardenScreen";
	
	public GraphicsPanel() {
		// TODO Auto-generated constructor stub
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
	    	
	    	draw(new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\background.png"), 0, 0);
	    	draw(new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\foreground.png"), 0, 0);
	    	
	    	String filename1 = waterSaturatedSprite(plot1.getSoilWater(), "Plot1");
    		draw(new File(filename1), plot1.getX(), plot1.getY());
	    	
    		String filename2 = waterSaturatedSprite(plot2.getSoilWater(), "Plot2");
    		draw(new File(filename2), plot2.getX(), plot2.getY());
	    	
    		String filename3 = waterSaturatedSprite(plot3.getSoilWater(), "Plot3");
    		draw(new File(filename3), plot3.getX(), plot3.getY());
	    	
    		String filename4 = waterSaturatedSprite(plot4.getSoilWater(), "Plot4");
    		draw(new File(filename4), plot4.getX(), plot4.getY());
	    	
	    	// bounds/hitboxes for each plot, fitted to the plot
	    	Rectangle plot1Bounds = new Rectangle(plot1.getX() + 120, plot1.getY() + 120, 400, 300);
			Rectangle plot2Bounds = new Rectangle(plot2.getX() + 180, plot2.getY() + 120, 320, 350);
			Rectangle plot3Bounds = new Rectangle(plot3.getX() + 200, plot3.getY() + 120, 300, 280);
			Rectangle plot4Bounds = new Rectangle(plot4.getX() + 200, plot4.getY() + 140, 300, 220);
			g.drawString("" + plot1.getSoilWater(), 50, 50);
			g.drawString("" + plot2.getSoilWater(), 100, 50);
			g.drawString("" + plot3.getSoilWater(), 150, 50);
			g.drawString("" + plot4.getSoilWater(), 200, 50);
	    	
	    	this.addMouseListener(new MouseListener() {
		        @Override
	            public void mouseClicked(MouseEvent e){
	            	Point clicked = e.getPoint();
	    			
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
	    // Table Screen
	    else if (currentScreen == "TableScreen") {
	    	
	    }
	    // Prototype Room Screen
	    else {
	    	// add background image
		    BufferedImage background = null;
		    try {
		        background = ImageIO.read(new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\background.png"));
		    	} catch (IOException e) {
		    }
		    
		    BufferedImage foreground = null;
		    try {
		        foreground = ImageIO.read(new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\foreground.png"));
		    	} catch (IOException e) {
		    }
		    
		    BufferedImage dirt = null;
		    try {
		        dirt = ImageIO.read(new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\dirt.png"));
		    	} catch (IOException e) {
		    }
		    
		    // draw the background, foreground, and dirt layers in that order
		    g2.drawImage(background, null, 0, 0);
		    g2.drawImage(foreground, null, 0, 0);
		    g2.drawImage(dirt, null, 0, 0);
			
		    // add images for the test Plot plot1 with a regular and watered version
			BufferedImage plot1 = null;
		    try {
		        plot1 = ImageIO.read(new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\largePlot.png"));
		    	} catch (IOException e) {
		    }
		    BufferedImage plot1Watered = null;
		    try {
		        plot1Watered = ImageIO.read(new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\largePlotWatered.png"));
		    	} catch (IOException e) {
		    }
		    
		    Plot largePlot = MainFrame.getGreenhouse().getGardens().get("PrototypeGarden").getPlots().get("LargePlot");
		    draw(largePlot.getSprite(), largePlot.getX(), largePlot.getY());
		    
		    Plot potPlot = MainFrame.getGreenhouse().getGardens().get("PrototypeGarden").getPlots().get("TablePot");
		    draw(potPlot.getSprite(), potPlot.getX(), potPlot.getY());
		    
		    if (watered) {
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
	    				watered = true;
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

	private String waterSaturatedSprite(double soilWater, String plotName) {
		String filename;
		if (soilWater > 0.0) {
			if(soilWater <= 0.25) {
				filename = "src\\greenhouseManager\\Resources\\BoxGardenScreen\\" + plotName + "\\" + plotName + "At25%.png";
			}
			else if (soilWater <= 0.50) {
				filename = "src\\greenhouseManager\\Resources\\BoxGardenScreen\\" + plotName + "\\" + plotName + "At50%.png";
			}
			else if (soilWater <= 0.75) {
				filename = "src\\greenhouseManager\\Resources\\BoxGardenScreen\\" + plotName + "\\" + plotName + "At75%.png";
			}
			else if (soilWater > 0.75) {
				filename = "src\\greenhouseManager\\Resources\\BoxGardenScreen\\" + plotName + "\\" + plotName + "At100%.png";
			}
			else {
				filename = "src\\greenhouseManager\\Resources\\BoxGardenScreen\\" + plotName;
			}
		}
		else {
			filename = "src\\greenhouseManager\\Resources\\BoxGardenScreen\\" + plotName + ".png";
		}
		
		return filename;
	}
	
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
