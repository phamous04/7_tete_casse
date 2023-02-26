package selecteur_niveau;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class TestSelecteurDeNiveau extends JFrame {

	private JPanel selecteurDeNiveau;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TestSelecteurDeNiveau frame = new TestSelecteurDeNiveau();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public TestSelecteurDeNiveau() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);
		selecteurDeNiveau = new SelecteurDeNiveau();
		selecteurDeNiveau.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(selecteurDeNiveau);
		selecteurDeNiveau.setLayout(null);
		
	}
}
