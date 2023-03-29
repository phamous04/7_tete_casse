package peche;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * Classe qui contient le jeu de pêche
 * 
 * @author Michel Vuu
 *
 */
public class Jeu_Peche extends JFrame {

	private JPanel contentPane;
	private Peche peche;

	/**
	 * Lance l'application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Jeu_Peche frame = new Jeu_Peche();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}//fin méthode

	/**
	 * Création du cadre.
	 */
	public Jeu_Peche() {
		peche = new Peche();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(peche);
		contentPane.setLayout(null);

	}// fin constructeur
}// fin classe
