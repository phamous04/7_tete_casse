package curling;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import GestionDesFichiers.GestionnaireDesDonnes;

/**
 * Classe qui permet de lancer seulement le jeu de curling
 * 
 * @author Liangchen Liu
 */
public class Jeu_curling extends JFrame {
	private JPanel contentPane;
	/** Instance de la classe ZoneAnimationCurling */
	private ZoneAnimationCurling curling;
	/** Instance de la classe DonnesCurling */
	DonnesCurling donnesCurling = new DonnesCurling();

	/**
	 * Lancer l'application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Jeu_curling frame = new Jeu_curling();
					frame.setVisible(true);
					frame.curling.requestFocusInWindow();
				} catch (Exception e) {
					e.printStackTrace();
				} // fin try catch
			}// fin méthede
		});
	}// fin méthode

	/**
	 * Constructeur de la scène.
	 */
	public Jeu_curling() {
		donnesCurling = new DonnesCurling();
		GestionnaireDesDonnes.getInstance().setDonnesCurling(donnesCurling);

		curling = new ZoneAnimationCurling();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		setContentPane(curling);
		curling.requestFocusInWindow();
	}// fin constructeur

}// fin classe
