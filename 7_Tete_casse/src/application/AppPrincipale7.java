package application;

import java.awt.EventQueue;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

import com.formdev.flatlaf.FlatLightLaf;

import char_assault.ZoneAnimation;
import menus.InterfaceCircuit;
import menus.InterfaceTank;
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

	private InterfaceCircuit interfaceCircuitTest;
	private InterfaceTank interfaceTankTest;
	
	/** Instance du menu principale */
	private MenuPrincipale menuAccueil;
	/** Instance du menu de sélecteur de niveaux */
	private SelecteurDeNiveau selecNiveau;
	/** Instance du menu des paramètres */
	private Parametres params;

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
				}//fin try catch
			}//fin run
		});
	}//fin main

	/**
	 * Créer l'interface.
	 */
	public AppPrincipale7() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);
		setTitle("Tête-Cassée");

		menuAccueil = new MenuPrincipale();
		params = new Parametres();

		selecNiveau = new SelecteurDeNiveau();

		interfaceCircuitTest = new InterfaceCircuit();
		interfaceCircuitTest.setFocusable(true);
		interfaceCircuitTest.requestFocusInWindow();
		interfaceTankTest = new InterfaceTank();

		setResizable(false);
		setContentPane(menuAccueil);
		menuAccueil.setLayout(null);

		menuAccueilPropChange();
		selecNiveauPropChange();

		circuitPropChange();
		tankPropChange();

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
						setContentPane(selecNiveau);
						selecNiveau.setVisible(true);
						selecNiveau.requestFocusInWindow();

						break;

					case "settings":
						menuAccueil.setVisible(false);
						setContentPane(params);
						params.setVisible(true);
						params.requestFocusInWindow();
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
						setContentPane(interfaceCircuitTest);
						interfaceCircuitTest.setVisible(true);
						interfaceCircuitTest.requestFocusInWindow();

						break;

					case "curling":
						selecNiveau.setVisible(false);
						setContentPane(interfaceTankTest);
						interfaceTankTest.setVisible(true);
						interfaceTankTest.requestFocusInWindow();

						break;

					case "peche":

						break;

					case "tank":
						ZoneAnimation tank = new ZoneAnimation();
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
	private void circuitPropChange() {
		interfaceCircuitTest.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "selecNiveau":
						interfaceCircuitTest.setVisible(false);
						selecNiveau.setVisible(true);
						setContentPane(selecNiveau);
						selecNiveau.requestFocusInWindow();

						break;

					case "sauvegarder":

						break;

					case "informations":
					
						break;

					case "aide":
						

						break;

					case "reinitialiser":

						break;

					case "exProf":

						break;

					case "suppComp":

						break;

					

				}// fin switch
			}// fin propertyChange
		});

	}// fin méthode

	/**
	 * Méthode qui permet de changer de panel dans le jeu des chars d'assault
	 */
	// Par Liangchen Liu
	private void tankPropChange() {
		interfaceTankTest.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "selecNiveau":
						interfaceTankTest.setVisible(false);
						selecNiveau.setVisible(true);
						setContentPane(selecNiveau);
						selecNiveau.requestFocusInWindow();

						break;

					case "sauvegarder":

						break;

					case "informations":
					
						break;

					case "aide":
						

						break;

					case "reinitialiser":

						break;

					case "exProf":

						break;

					case "prochImg":

						break;

					

				}// fin switch
			}// fin propertyChange
		});

	}// fin méthode

}// fin classe