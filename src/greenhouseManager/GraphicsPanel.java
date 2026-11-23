package greenhouseManager;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * TODO
 */
@SuppressWarnings("serial")
public class GraphicsPanel extends JPanel {

	protected MouseEvent mouseEvent;
	boolean watered = false;
	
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
	


	@Override
	protected void paintComponent(Graphics g) { // some code modified from https://www.javaspring.net/blog/graphics-java/ and http://docs.oracle.com/javase/tutorial/2d/images/loadimage.html
	    super.paintComponent(g);
	    Graphics2D g2 = (Graphics2D) g;
	    
	    // Prefer quality over speed for this drawing
	    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
	                        RenderingHints.VALUE_ANTIALIAS_ON);
	    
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
	    
	    // the Point that marks the top left corner of plot1, where it gets placed
	    Point plot1Pos = new Point(475, 320);
	    
	    // draws plot1
	    g2.drawImage(plot1, null, plot1Pos.x, plot1Pos.y);
	    
	    if (watered) {
	    	g2.drawImage(plot1Watered, null, plot1Pos.x, plot1Pos.y);
	    }
	    
	    this.addMouseListener(new MouseListener() {
	    	// if the mouse is clicked within the bounds of the plot1Pos Point and a 500x500 rectangle starting from it
	        @Override
            public void mouseClicked(MouseEvent e){
            	Point clicked = e.getPoint();
    			Rectangle bounds = new Rectangle(plot1Pos.x, plot1Pos.y, 500, 500);
    			
    			if (bounds.contains(clicked)) {
    				watered = true;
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
