package char_assault;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import menus.InterfaceTank;

/**
 * Classe qui contient le jeu de char d'assault
 * 
 * @author Michel Vuu
 *
 */
public class Jeu_Tank extends JFrame {

	private JPanel contentPane;
	private ZoneAnimation char_assault;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Jeu_Tank frame = new Jeu_Tank();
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
	public Jeu_Tank() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		char_assault = new ZoneAnimation();
		char_assault.setBounds(0, 0, 1126, 561);
		setContentPane(char_assault);

	}
}
