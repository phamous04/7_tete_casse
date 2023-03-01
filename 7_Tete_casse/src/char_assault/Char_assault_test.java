package char_assault;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * Classe qui contient le jeu de char d'assault
 * 
 * @author Michel Vuu
 *
 */
public class Char_assault_test extends JFrame {

	private JPanel contentPane;
	private ZoneAnimation char_assault = new ZoneAnimation();
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Char_assault_test frame = new Char_assault_test();
					frame.setVisible(true);
					frame.char_assault.requestFocusInWindow();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Char_assault_test() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);
		
		contentPane.add(char_assault, BorderLayout.CENTER);
	}

}
