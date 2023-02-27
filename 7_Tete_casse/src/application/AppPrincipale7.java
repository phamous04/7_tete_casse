package application;

import java.awt.EventQueue;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

import com.formdev.flatlaf.FlatLightLaf;

import char_assault.Char_assault;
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
					try {
						UIManager.setLookAndFeel(new FlatLightLaf());
						UIManager.put("Button.arc", 15);
						UIManager.put("Component.arc", 15);
						UIManager.put("CheckBox.arc", 15);
						UIManager.put("ProgressBar.arc", 15);
					} catch (Exception ex) {
						System.err.println("Failed to initialize LaF");
					}
					AppPrincipale7 frame = new AppPrincipale7();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});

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
						selecNiveau.setVisible(true);
						setContentPane(selecNiveau);

						break;

					case "settings":
						menuAccueil.setVisible(false);
						params.setVisible(true);
						setContentPane(params);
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
						menuAccueil.setVisible(true);
						setContentPane(menuAccueil);

						break;

					case "circuit":
						selecNiveau.setVisible(false);
						interfaceCircuitTest.setVisible(true);
						setContentPane(interfaceCircuitTest);

						break;

					case "curling":
						selecNiveau.setVisible(false);
						interfaceTankTest.setVisible(true);
						setContentPane(interfaceTankTest);

						break;

					case "peche":

						break;

					case "tank":
						Char_assault tank = new Char_assault();
						selecNiveau.setVisible(false);
						tank.setVisible(true);
						setContentPane(tank);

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