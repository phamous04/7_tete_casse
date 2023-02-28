package video;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.border.EmptyBorder;

public class Panel_video extends JFrame {

	private JSplitPane splitPane;
	private SwingFXMLPanel swing_fxml_panel;
	private TexteExplication swing_panel;


	/**
	 * Launch the application.
	 */
	private void init() {
		setTitle("Tutoriel");
		setSize(500, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());
		
		splitPane = new JSplitPane();
		splitPane.setDividerLocation(0.1);
		splitPane.setResizeWeight(0.3);
		
		swing_fxml_panel = new SwingFXMLPanel();
		swing_panel = new TexteExplication();
		
		
		splitPane.setLeftComponent(swing_panel);
		splitPane.setRightComponent(swing_fxml_panel);
		
		add(splitPane, BorderLayout.CENTER);
	}

	/**
	 * Create the frame.
	 */
	public Panel_video() {
		init();
	}

}
