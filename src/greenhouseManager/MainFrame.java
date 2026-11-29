package greenhouseManager;

import java.awt.BorderLayout;
import java.io.File;

import javax.swing.JFrame;

import edu.princeton.cs.algs4.LinearProbingHashST;

/**
 * TODO
 */
@SuppressWarnings("serial")
public class MainFrame extends JFrame {
	private static Greenhouse greenhouse = new Greenhouse(0, new LinearProbingHashST<String, Garden>());;
	
	/**
	 * 
	 */
	public MainFrame() {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1920, 1060); // prototype graphics size: 800, 600
        setLayout(new BorderLayout());
        
        GraphicsPanel graphicsPanel = new GraphicsPanel();
        this.add(graphicsPanel);
	}

	/**
	 * @return the greenhouse
	 */
	public static Greenhouse getGreenhouse() {
		return greenhouse;
	}

	public static void main(String[] args) {
		new MainFrame().setVisible(true);
		
		// Prototype garden
		Plot potPlot = new Plot(new int[] {145, 296}, 0, SunReceived.FULL_SUN,
				new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\potPlot.png"), Size.SMALL);
		Plot largePlot = new Plot(new int[] {475, 320},  0, SunReceived.FULL_SUN,
				new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\largePlot.png"), Size.LARGE);
		Garden prototypeGarden = new Garden(new LinearProbingHashST<String, Plot>());
		prototypeGarden.getPlots().put("TablePot", potPlot);
		prototypeGarden.getPlots().put("LargePlot", largePlot);
		greenhouse.getGardens().put("PrototypeGarden", prototypeGarden);
		
		// Box garden
		Plot boxPlot1 = new Plot(new int[] {200, 250}, 0, SunReceived.FULL_SUN,
				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\Plot1.png"), Size.LARGE);
		Plot boxPlot2 = new Plot(new int[] {550, 190}, 0, SunReceived.FULL_SUN,
				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\Plot2.png"), Size.LARGE);
		Plot boxPlot3 = new Plot(new int[] {880, 140}, 0, SunReceived.FULL_SUN,
				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\Plot3.png"), Size.LARGE);
		Plot boxPlot4 = new Plot(new int[] {1200, 100}, 0, SunReceived.FULL_SUN,
				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\Plot4.png"), Size.LARGE);
		Plot floorPot = new Plot(new int[] {-175, 465}, 0, SunReceived.FULL_SUN,
				new File("src\\greenhouseManager\\Resources\\BoxGardenScreen\\floorPotPlot.png"), Size.SMALL);
		Garden boxGarden = new Garden(new LinearProbingHashST<String, Plot>());
		boxGarden.getPlots().put("Plot1", boxPlot1);
		boxGarden.getPlots().put("Plot2", boxPlot2);
		boxGarden.getPlots().put("Plot3", boxPlot3);
		boxGarden.getPlots().put("Plot4", boxPlot4);
		boxGarden.getPlots().put("FloorPot", floorPot);
		greenhouse.getGardens().put("BoxGarden", boxGarden);
	}

}
