package menus;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class TestMenuFinJeu extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TestMenuFinJeu frame = new TestMenuFinJeu(200,200);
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
	public TestMenuFinJeu(int x, int y) {
		setAlwaysOnTop(true);
		setUndecorated(true);
		setForeground(new Color(0,0,0,0));
		setBackground(new Color(0,0,0,0));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(x, y, 875, 500);
		contentPane = new VictoireJPanel(2);
		
		setContentPane(contentPane);
	}

}
