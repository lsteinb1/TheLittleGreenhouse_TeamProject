package greenhouseManager;

import java.awt.BorderLayout;

import javax.swing.JFrame;

/**
 * TODO
 */
@SuppressWarnings("serial")
public class MainFrame extends JFrame {

	/**
	 * 
	 */
	public MainFrame() {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600); // placeholder size
        setLayout(new BorderLayout());
        
        this.add(new GraphicsPanel());
	}

	public static void main(String[] args) {
		new MainFrame().setVisible(true);
		// TODO Auto-generated method stub
	}

}
