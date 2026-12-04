package greenhouseManager;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.io.File;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import edu.princeton.cs.algs4.LinearProbingHashST;

/**
 * Initializes and adds all JPanels and objects to be used in the game.
 * 
 * @author Lydia
 */
@SuppressWarnings("serial")
public class MainFrame extends JFrame {
	private static Greenhouse greenhouse = new Greenhouse(0, new LinearProbingHashST<String, Garden>());
	
	private Dimension smallSize = new Dimension(1000, 700);
	private Dimension largeSize = new Dimension(1920, 1080);
	
	/**
	 * Initializes the main JFrame.
	 */
	public MainFrame() {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(smallSize); // prototype graphics size: 800, 600. BoxGarden and Table screen sizes: 1920, 1080.
        setLayout(new BorderLayout());
        this.setTitle("The Little Greenhouse");
        setLocationRelativeTo(null);
        this.setMinimumSize(smallSize);
        this.setMaximumSize(largeSize);
        this.setPreferredSize(largeSize);
        //setResizable(false);
        
        int width = this.getWidth();
        int height = this.getHeight();
        
        // Box garden
     	
        
        Plot boxPlot1 = new Plot(new int[] {width / 5, (int)(height * 0.36)}, 0, SunReceived.FULL_SUN,
 				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\Plot1.png"), Size.LARGE); // was (200, 250), then width / 5, height * 0.36
 		Plot boxPlot2 = new Plot(new int[] {(int)(width * 0.55), (int)(height * 0.27)}, 0, SunReceived.FULL_SUN,
 				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\Plot2.png"), Size.LARGE); // was (550, 190), then width * 0.55, height * 0.27
 		Plot boxPlot3 = new Plot(new int[] {(int)(width * 0.85), (int)(height * 0.2)}, 0, SunReceived.FULL_SUN,
 				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\Plot3.png"), Size.LARGE); // was (880, 140), then width * 0.85, height * 0.2
 		Plot boxPlot4 = new Plot(new int[] {(int)(width * 1.1), height / 7}, 0, SunReceived.FULL_SUN,
 				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\Plot4.png"), Size.LARGE); // was (1200, 100), then width * 1.2, height / 7
 		Plot floorPot = new Plot(new int[] {-175, 465}, 0, SunReceived.FULL_SUN,
 				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\floorPotPlot.png"), Size.SMALL); // was (-175, 465)
 				
        /*
        Plot boxPlot1 = new Plot(new int[] {200, 250}, 0, SunReceived.FULL_SUN,
 				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\Plot1.png"), Size.LARGE); // was (200, 250), then width / 5, height * 0.36
 		Plot boxPlot2 = new Plot(new int[] {550, 190}, 0, SunReceived.FULL_SUN,
 				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\Plot2.png"), Size.LARGE); // was (550, 190), then width * 0.55, height * 0.27
 		Plot boxPlot3 = new Plot(new int[] {880, 140}, 0, SunReceived.FULL_SUN,
 				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\Plot3.png"), Size.LARGE); // was (880, 140), then width * 0.85, height * 0.2
 		Plot boxPlot4 = new Plot(new int[] {1200, 100}, 0, SunReceived.FULL_SUN,
 				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\Plot4.png"), Size.LARGE); // was (1200, 100), then width * 1.2, height / 7
 		Plot floorPot = new Plot(new int[] {-175, 465}, 0, SunReceived.FULL_SUN,
 				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\floorPotPlot.png"), Size.SMALL); // was (-175, 465)
 		*/
 		Garden boxGarden = new Garden(new LinearProbingHashST<String, Plot>());
 		boxGarden.getPlots().put("Plot1", boxPlot1);
 		boxGarden.getPlots().put("Plot2", boxPlot2);
 		boxGarden.getPlots().put("Plot3", boxPlot3);
 		boxGarden.getPlots().put("Plot4", boxPlot4);
 		boxGarden.getPlots().put("FloorPot", floorPot);
 		greenhouse.getGardens().put("BoxGarden", boxGarden);
        
        GraphicsPanel graphicsPanel = new GraphicsPanel();
        this.add(graphicsPanel);
        
        SwingUtilities.invokeLater(() -> {
            this.setVisible(true);
        });
        
	}

	/**
	 * @return the greenhouse
	 */
	public static Greenhouse getGreenhouse() {
		return greenhouse;
	}

	public static void main(String[] args) {
		new MainFrame();
		
		/*
		// Prototype garden
		Plot potPlot = new Plot(new int[] {145, 296}, 0, SunReceived.FULL_SUN,
				new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\potPlot.png"), Size.SMALL);
		Plot largePlot = new Plot(new int[] {475, 320},  0, SunReceived.FULL_SUN,
				new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\largePlot.png"), Size.LARGE);
		Garden prototypeGarden = new Garden(new LinearProbingHashST<String, Plot>());
		prototypeGarden.getPlots().put("TablePot", potPlot);
		prototypeGarden.getPlots().put("LargePlot", largePlot);
		greenhouse.getGardens().put("PrototypeGarden", prototypeGarden);
		*/
	}

}



