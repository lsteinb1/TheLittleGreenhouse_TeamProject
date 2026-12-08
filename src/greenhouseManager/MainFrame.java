
package greenhouseManager;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.io.File;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import edu.princeton.cs.algs4.DijkstraSP;
import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.LinearProbingHashST;
import edu.princeton.cs.algs4.Topological;

/**
 * Initializes and manages the main game window.
 * Creates the greenhouse, gardens, plots, and graphics panel.
 *
 * @author Lydia + Rowan
 */
@SuppressWarnings("serial")
public class MainFrame extends JFrame {

    private static MainFrame mainFrame;

    private static Greenhouse greenhouse =
            new Greenhouse(new LinearProbingHashST<String, Garden>());

    private final Dimension smallSize = new Dimension(1000, 700);
    private final Dimension largeSize = new Dimension(1920, 1080);

    private static GraphicsPanel graphicsPanel;

    private EdgeWeightedSymbolDigraph seedUnlockDigraph;
    private Topological seedUnlockOrder;
    private DijkstraSP seedUnlockPathsBasil;
    private DijkstraSP seedUnlockPathsTomato;
    private DijkstraSP seedUnlockPathsStrawberry;

    /**
     * Initializes the main JFrame and game environment.
     */
    public MainFrame() {

        mainFrame = this;

        // Configure JFrame
        setTitle("The Little Greenhouse");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        setSize(largeSize);
        setMinimumSize(smallSize);
        setMaximumSize(largeSize);
        setPreferredSize(largeSize);

        setLocationRelativeTo(null);
        setResizable(true);

        // Initialize game objects
        initializeGardens();

        // Initialize seed unlock graph
        initializeSeedUnlockGraph();

        // Initialize graphics panel
        initializeGraphicsPanel();
    }

    /**
     * Creates the gardens and their plots.
     */
    private void initializeGardens() {

        int width = smallSize.width;
        int height = smallSize.height;
        
     // Create Box Garden
        Garden boxGarden = new Garden(
                new LinearProbingHashST<String, Plot>());

        // Create Box Garden plots
        Plot boxPlot1 = new Plot(
                new int[] {width / 5, (int) (height * 0.36)},
                SunReceived.FULL_SUN,
                new File("src/greenhouseManager/Resources/BoxGardenScreen/Plot1.png"),
                Size.LARGE, boxGarden);

        Plot boxPlot2 = new Plot(
                new int[] {(int) (width * 0.55), (int) (height * 0.27)},
                SunReceived.FULL_SUN,
                new File("src/greenhouseManager/Resources/BoxGardenScreen/Plot2.png"),
                Size.LARGE, boxGarden);

        Plot boxPlot3 = new Plot(
                new int[] {(int) (width * 0.87), (int) (height * 0.2)},
                SunReceived.FULL_SUN,
                new File("src/greenhouseManager/Resources/BoxGardenScreen/Plot3.png"),
                Size.LARGE, boxGarden);

        Plot boxPlot4 = new Plot(
                new int[] {(int) (width * 1.20), height / 8},
                SunReceived.FULL_SUN,
                new File("src/greenhouseManager/Resources/BoxGardenScreen/Plot4.png"),
                Size.LARGE, boxGarden);

        Plot floorPot = new Plot(
                new int[] {-145, 432},
                SunReceived.FULL_SUN,
                new File("src/greenhouseManager/Resources/BoxGardenScreen/floorPotPlot.png"),
                Size.SMALL, boxGarden);

        boxGarden.getPlots().put("Plot1", boxPlot1);
        greenhouse.getAllPlots().enqueue(boxPlot1);
        boxGarden.getPlots().put("Plot2", boxPlot2);
        greenhouse.getAllPlots().enqueue(boxPlot2);
        boxGarden.getPlots().put("Plot3", boxPlot3);
        greenhouse.getAllPlots().enqueue(boxPlot3);
        boxGarden.getPlots().put("Plot4", boxPlot4);
        greenhouse.getAllPlots().enqueue(boxPlot4);
        boxGarden.getPlots().put("FloorPot", floorPot);
        greenhouse.getAllPlots().enqueue(floorPot);

        // Add garden to greenhouse
        greenhouse.getGardens().put("BoxGarden", boxGarden);
        
     // Create Shelves Garden
        Garden shelvesGarden = new Garden(
                new LinearProbingHashST<String, Plot>());
        
        Plot purplePot1 = new Plot(new int[] {(int) (width * 1.015), (int) (height * 0.074)},
        		SunReceived.PARTIAL_SUN,
        		new File("src/greenhouseManager/Resources/ShelvesScreen/PurplePotPlot.png"),
        		Size.MEDIUM, shelvesGarden);
        
        Plot brownPot1 = new Plot(new int[] {(int) (width * 1.319), (int) (height * 0.119)},
        		SunReceived.PARTIAL_SUN,
        		new File("src/greenhouseManager/Resources/ShelvesScreen/Plot2.png"),
        		Size.SMALL, shelvesGarden);
        
        Plot brownPot2 = new Plot(new int[] {(int) (width * 1.015), (int) (height * 0.635)},
        		SunReceived.PARTIAL_SUN,
        		new File("src/greenhouseManager/Resources/ShelvesScreen/Plot3.png"),
        		Size.SMALL, shelvesGarden);
        
        Plot purplePot2 = new Plot(new int[] {(int) (width * 1.284), (int) (height * 0.615)},
        		SunReceived.PARTIAL_SUN,
        		new File("src/greenhouseManager/Resources/ShelvesScreen/PurplePotPlot.png"),
        		Size.MEDIUM, shelvesGarden);
        
        Plot floorPlot1 = new Plot(new int[] {(int) (width * -0.05), (int) (height * 0.7)},
        		SunReceived.FULL_SUN,
        		new File("src/greenhouseManager/Resources/ShelvesScreen/FloorPlot1.png"),
        		Size.MEDIUM, shelvesGarden);
        
        Plot floorPlot2 = new Plot(new int[] {(int) (width * 0.25), (int) (height * 0.7)},
        		SunReceived.PARTIAL_SUN,
        		new File("src/greenhouseManager/Resources/ShelvesScreen/FloorPlot2.png"),
        		Size.MEDIUM, shelvesGarden);
        
        shelvesGarden.getPlots().put("PurplePot1", purplePot1);
        greenhouse.getAllPlots().enqueue(purplePot1);
        shelvesGarden.getPlots().put("BrownPot1", brownPot1);
        greenhouse.getAllPlots().enqueue(brownPot1);
        shelvesGarden.getPlots().put("PurplePot2", purplePot2);
        greenhouse.getAllPlots().enqueue(purplePot2);
        shelvesGarden.getPlots().put("BrownPot2", brownPot2);
        greenhouse.getAllPlots().enqueue(brownPot2);
        shelvesGarden.getPlots().put("FloorPlot1", floorPlot1);
        greenhouse.getAllPlots().enqueue(floorPlot1);
        shelvesGarden.getPlots().put("FloorPlot2", floorPlot2);
        greenhouse.getAllPlots().enqueue(floorPlot2);

        // Add garden to greenhouse
        greenhouse.getGardens().put("ShelvesGarden", shelvesGarden);
    }

    /**
     * Initializes the seed unlock graph and graph algorithms.
     */
    private void initializeSeedUnlockGraph() {

        seedUnlockDigraph = new EdgeWeightedSymbolDigraph(
                "src/greenhouseManager/Resources/SeedUnlockDigraph.txt",
                ",");

        seedUnlockOrder = new Topological(
                seedUnlockDigraph.digraph());
        	

        seedUnlockPathsBasil = new DijkstraSP(
                seedUnlockDigraph.digraph(), 0);
        
        seedUnlockPathsTomato = new DijkstraSP(
                seedUnlockDigraph.digraph(), 2);
        
        seedUnlockPathsStrawberry = new DijkstraSP(
                seedUnlockDigraph.digraph(), 5);
        
        System.out.print("Seed Unlock Order from Basil: ");
        for (DirectedEdge edge : seedUnlockPathsBasil.pathTo(7)) {
        	System.out.print(seedUnlockDigraph.nameOf(edge.to()) + " ");
        }
        
        System.out.print("\nSeed Unlock Order from Tomato: ");
        for (DirectedEdge edge : seedUnlockPathsTomato.pathTo(3)) {
        	System.out.print(seedUnlockDigraph.nameOf(edge.to()) + " ");
        }
        
        System.out.print("\nSeed Unlock Order from Strawberry: ");
        for (DirectedEdge edge : seedUnlockPathsStrawberry.pathTo(6)) {
        	System.out.print(seedUnlockDigraph.nameOf(edge.to()) + " ");
        }
    }

    /**
     * Creates and adds the main graphics panel.
     */
    private void initializeGraphicsPanel() {

        graphicsPanel = new GraphicsPanel();

        add(graphicsPanel, BorderLayout.CENTER);
    }

    /**
     * Returns the greenhouse instance.
     *
     * @return the greenhouse
     */
    public static Greenhouse getGreenhouse() {
        return greenhouse;
    }

    /**
     * Returns the main frame instance.
     *
     * @return the main frame
     */
    public static MainFrame getMainFrame() {
        return mainFrame;
    }

    /**
     * Returns the graphics panel.
     *
     * @return the graphics panel
     */
    public static GraphicsPanel getGraphicsPanel() {
        return graphicsPanel;
    }

    /**
     * Returns the seed unlock graph.
     *
     * @return the seed unlock graph
     */
    public EdgeWeightedSymbolDigraph getSeedUnlockDigraph() {
        return seedUnlockDigraph;
    }

    /**
     * Returns the topological ordering of seed unlocks.
     *
     * @return the topological ordering
     */
    public Topological getSeedUnlockOrder() {
        return seedUnlockOrder;
    }

    /**
     * Returns the shortest paths for seed unlocks, starting from Basil.
     *
     * @return the shortest paths
     */
    public DijkstraSP getSeedUnlockPathsBasil() {
        return seedUnlockPathsBasil;
    }

    /**
     * Returns the shortest paths for seed unlocks, starting from Tomato.
	 * @return the seedUnlockPathsTomato
	 */
	public DijkstraSP getSeedUnlockPathsTomato() {
		return seedUnlockPathsTomato;
	}

	/**
	 * Returns the shortest paths for seed unlocks, starting from Strawberry.
	 * @return the seedUnlockPathsStrawberry
	 */
	public DijkstraSP getSeedUnlockPathsStrawberry() {
		return seedUnlockPathsStrawberry;
	}

	/**
     * Launches the game.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            MainFrame frame = new MainFrame();

            frame.setVisible(true);
        });
    }
}