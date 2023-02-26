package application;

import java.awt.EventQueue;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import char_assault.Char_assault;
import parametres.Parametres;
import selecteur_niveau.SelecteurDeNiveau;

/**
 * Classe qui gère le changement de panel.
 * 
 * @author Caroline Houle
 * @author Liangchen Liu
 * 
 */
public class AppPrincipale7 extends JFrame {

	private JPanel contentPane;

	/**
	 * Lancer l'application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppPrincipale7 frame = new AppPrincipale7();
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
	public AppPrincipale7() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);
		setTitle("Tête-Cassée");

		MenuPrincipale menuAccueil = new MenuPrincipale();
		SelecteurDeNiveau selecNiveau = new SelecteurDeNiveau();
		Parametres params = new Parametres();

		setResizable(false);
		setContentPane(menuAccueil);
		menuAccueil.setLayout(null);

		menuAccueil.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "nouvellePartie":
						menuAccueil.setVisible(false);
						selecNiveau.setVisible(true);
						setContentPane(selecNiveau);

						break;

					case "settings":
						menuAccueil.setVisible(false);
						params.setVisible(true);
						setContentPane(params);
						break;
				}
			}
		});

		selecNiveau.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "menuAccueil":
						selecNiveau.setVisible(false);
						menuAccueil.setVisible(true);
						setContentPane(menuAccueil);

						break;


				}
			}
		});

	}


}