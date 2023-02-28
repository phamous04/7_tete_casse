package video;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.border.EmptyBorder;

import char_assault.Char_assault_test;

public class Panel_video extends JFrame {

	private JSplitPane splitPane;
	private SwingFXMLPanel swing_fxml_panel = new SwingFXMLPanel();
	private TexteExplication swing_panel;
	private JPanel contentPane;


	/**
	 * Launch the application.
	 */
	/*public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Panel_video frame = new Panel_video();
					frame.setVisible(true);
					frame.swing_fxml_panel.requestFocusInWindow();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}*/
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
		/*setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);
		
		contentPane.add(swing_fxml_panel, BorderLayout.CENTER);*/
	}

}
