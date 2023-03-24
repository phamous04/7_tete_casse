package application;

import java.awt.EventQueue;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.JFrame;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

import com.formdev.flatlaf.FlatDarkLaf;

import GestionDesFichiers.GestionnaireDesDonnes;
import char_assaut.DonnesTank;
import char_assaut.ZoneAnimationTank;
import circuit.Circuit;
import circuit.DonnesCircuit;
import curling.DonnesCurling;
import curling.ZoneAnimationCurling;
import parametres.Parametres;
import peche.DonnesPeche;
import selecteur_niveau.SelecteurDeNiveau;

/**
 * Classe qui gère le changement de panel.
 * 
 * @author Ismaïl Boukari
 * @author Liangchen Liu
 * @author Caroline Houle
 * 
 */
public class AppPrincipale7 extends JFrame {
	/** Instance du menu principale */
	private MenuPrincipale menuAccueil;
	/** Instance du menu de sélecteur de niveaux */
	private SelecteurDeNiveau selecNiveau;
	/** Instance du menu des paramètres */
	private Parametres params;
	/** Instance de la zone d'animation du tank */
	private ZoneAnimationTank tank;
	/** Instance de la zone d'animation du curling */
	private ZoneAnimationCurling curling;

	private Circuit circuit;

	private DonnesTank donnesTank;
	private DonnesCircuit donnesCircuit;
	private DonnesCurling donnesCurling;
	private DonnesPeche donnesPeche;

	/**
	 * Lancer l'application.
	 */
	// Ismaïl Boukari
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {

					try {
						UIManager.setLookAndFeel(new FlatDarkLaf());
						UIManager.put("Button.arc", 15);
						UIManager.put("Component.arc", 15);
						UIManager.put("CheckBox.arc", 15);
						UIManager.put("ProgressBar.arc", 15);
					} catch (Exception ex) {
						System.err.println("Failed to initialize LaF");
					} // fin try catch

					AppPrincipale7 frame = new AppPrincipale7();
					frame.setVisible(true);

				} catch (Exception e) {
					e.printStackTrace();
				} // fin try catch
			}// fin run
		});
	}// fin main

	/**
	 * Constructeur de la scène
	 */
	// Ismaïl Boukari
	public AppPrincipale7() {
		donnesTank = new DonnesTank();
		donnesCircuit = new DonnesCircuit();
		donnesCurling = new DonnesCurling();
		donnesPeche = new DonnesPeche();

		GestionnaireDesDonnes.getInstance().setDonnesCircuit(donnesCircuit);
		GestionnaireDesDonnes.getInstance().setDonnesCurling(donnesCurling);
		GestionnaireDesDonnes.getInstance().setDonnesPeche(donnesPeche);
		GestionnaireDesDonnes.getInstance().setDonnesTank(donnesTank);

		tank = new ZoneAnimationTank();
		//curling = new ZoneAnimationCurling();
		circuit = new Circuit();

		menuAccueil = new MenuPrincipale();
		params = new Parametres();
		selecNiveau = new SelecteurDeNiveau();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);

		menuAccueil.setBorder(new EmptyBorder(5, 5, 5, 5));

		setTitle("Tête-Cassée");

		setResizable(false);
		setContentPane(menuAccueil);
		requestFocusInWindow();
		menuAccueil.setLayout(null);
		menuAccueil.setVisible(true);

		menuAccueilPropChange();
		paramsPropChange();
		selecNiveauPropChange();

		circuitPropChange();
		tankPropChange();
		//curlingPropChange();

	}// fin constructeur

	/**
	 * Méthode qui permet de changer de panel dans le menu principal
	 */
	// Par Liangchen Liu
	private void menuAccueilPropChange() {
		menuAccueil.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "nouvellePartie":
						menuAccueil.setVisible(false);
						selecNiveau.setVisible(true);
						setContentPane(selecNiveau);
						selecNiveau.requestFocusInWindow();

						break;

					case "settings":
						menuAccueil.setVisible(false);
						params.setVisible(true);
						setContentPane(params);
						params.requestFocusInWindow();

						break;
				}// fin switch
			}// fin propertyChange
		});

	}// fin méthode

	/**
	 * Méthode qui permet de changer de panel dans les paramètres
	 */
	// Par Liangchen Liu
	private void paramsPropChange() {
		params.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "menuAccueil":
						params.setVisible(false);
						menuAccueil.setVisible(true);
						setContentPane(menuAccueil);
						menuAccueil.requestFocusInWindow();

						break;
				}// fin switch
			}// fin propertyChange
		});

	}// fin méthode

	/**
	 * Méthode qui permet de changer de panel dans le selecteur de niveau
	 */
	// Par Liangchen Liu
	private void selecNiveauPropChange() {
		selecNiveau.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "menuAccueil":
						selecNiveau.setVisible(false);
						setContentPane(menuAccueil);
						menuAccueil.setVisible(true);
						menuAccueil.requestFocusInWindow();

						break;

					case "circuit":
						selecNiveau.setVisible(false);
						setContentPane(circuit);
						circuit.setVisible(true);
						circuit.requestFocusInWindow();

						break;

					case "curling":
						selecNiveau.setVisible(false);
						curling.setVisible(true);
						setContentPane(curling);
						curling.requestFocusInWindow();

						break;

					case "peche":

						break;

					case "tank":
						selecNiveau.setVisible(false);
						tank.setVisible(true);
						setContentPane(tank);
						tank.requestFocusInWindow();

						break;

				}// fin switch
			}// fin propertyChange
		});
	}// fin méthode

	/**
	 * Méthode qui permet de changer de panel dans le jeu des circuits
	 */
	// Par Liangchen Liu
	// private void circuitPropChange() {
	// this.tank.addPropertyChangeListener(new PropertyChangeListener() {
	// public void propertyChange(PropertyChangeEvent evt) {
	// switch (evt.getPropertyName()) {
	// case "selecNiveau":
	// interfaceCircuitTest.setVisible(false);
	// selecNiveau.setVisible(true);
	// setContentPane(selecNiveau);
	// selecNiveau.requestFocusInWindow();

	// break;

	// case "sauvegarder":

	// break;

	// case "informations":

	// break;

	// case "aide":

	// break;

	// case "reinitialiser":

	// break;

	// case "exProf":

	// break;

	// case "suppComp":

	// break;

	// }// fin switch
	// }// fin propertyChange
	// });

	// }// fin méthode

	/**
	 * Méthode qui permet de changer de panel dans le jeu des chars d'assault
	 */
	// Par Liangchen Liu
	private void tankPropChange() {
		tank.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "selecNiveau":
						tank.setVisible(false);
						selecNiveau.setVisible(true);
						setContentPane(selecNiveau);
						selecNiveau.requestFocusInWindow();

						break;

				}// fin switch
			}// fin propertyChange
		});

	}// fin méthode

	/**
	 * Méthode qui permet de changer de panel dans le jeu de curling
	 */
	// Par Liangchen Liu
	private void curlingPropChange() {
		curling.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "selecNiveau":
						curling.setVisible(false);
						selecNiveau.setVisible(true);
						setContentPane(selecNiveau);
						selecNiveau.requestFocusInWindow();

						break;

				}// fin switch
			}// fin propertyChange
		});

	}// fin méthode
	/**
	 * Méthode qui permet de changer de panel dans le jeu de curling
	 */
	// Par Liangchen Liu
	private void circuitPropChange() {
		circuit.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "selecNiveau":
						circuit.setVisible(false);
						selecNiveau.setVisible(true);
						setContentPane(selecNiveau);
						selecNiveau.requestFocusInWindow();

						break;

				}// fin switch
			}// fin propertyChange
		});

	}// fin méthode

}// fin classe