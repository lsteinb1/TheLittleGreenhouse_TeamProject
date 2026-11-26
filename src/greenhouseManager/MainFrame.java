package greenhouseManager;

import java.awt.BorderLayout;
import java.io.File;

import javax.swing.JFrame;

import edu.princeton.cs.algs4.Queue;

/**
 * TODO
 */
@SuppressWarnings("serial")
public class MainFrame extends JFrame {
	private static Greenhouse greenhouse = new Greenhouse(0, new Garden[3]);;
	
	/**
	 * 
	 */
	public MainFrame() {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600); // placeholder size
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
		
		Plot potPlot = new Plot(new int[] {145, 296}, false, 0, SunReceived.FULL_SUN, new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\potPlot.png"), Size.SMALL);
		Plot largePlot = new Plot(new int[] {475, 320}, false, 0, SunReceived.FULL_SUN, new File("src\\greenhouseManager\\Resources\\PrototypeAssets\\largePlot.png"), Size.LARGE);
		Garden mainRoomGarden = new Garden(new Plot[3]);
		mainRoomGarden.plots[0] = potPlot;
		mainRoomGarden.plots[1] = largePlot;
		greenhouse.gardens[0] = mainRoomGarden;
	}

}
