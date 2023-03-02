package application;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;

import java.awt.EventQueue;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

import com.formdev.flatlaf.FlatDarkLaf;

import outils.OutilsImage;

import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.awt.event.ActionEvent;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import char_assaut.ZoneAnimationTank;
import menus.InterfaceCircuit;
import menus.InterfaceTank;
import parametres.Parametres;
import selecteur_niveau.SelecteurDeNiveau;

/**
 * Classe qui gère le changement de panel.
 * 
 * @author Ismaïl Boukari
 * @author Jason Yin
 * @author Caroline Houle
 * @author Liangchen Liu
 * 
 */

public class AppPrincipale7 extends JFrame {

	private JPanel contentPane;

	// private InterfaceCircuit interfaceCircuitTest;

	/** Instance du menu du char d'assault */
	private InterfaceTank interfaceTank;

	/** Instance du menu principale */
	private MenuPrincipale menuAccueil;
	/** Instance du menu de sélecteur de niveaux */
	private SelecteurDeNiveau selecNiveau;
	/** Instance du menu des paramètres */
	private Parametres params;
	/** Instance de la zone d'animation du tank */
	private ZoneAnimationTank tank = new ZoneAnimationTank();

	/**
	 * Lancer l'application.
	 */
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
					}

					AppPrincipale7 frame = new AppPrincipale7();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				} // fin try catch
			}// fin run
		});
	}// fin main

	/**
	 * Créer l'interface.
	 */
	public AppPrincipale7() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.setVisible(true);

		setTitle("Tête-Cassée");

		menuAccueil = new MenuPrincipale();
		params = new Parametres();
		selecNiveau = new SelecteurDeNiveau();

		// interfaceCircuitTest = new InterfaceCircuit();
		interfaceTank = new InterfaceTank();

		setResizable(false);
		setContentPane(menuAccueil);
		menuAccueil.setLayout(null);

		menuAccueilPropChange();
		paramsPropChange();
		selecNiveauPropChange();

		// circuitPropChange();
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
						// selecNiveau.setVisible(false);
						// setContentPane(interfaceCircuitTest);
						// interfaceCircuitTest.setVisible(true);
						// interfaceCircuitTest.requestFocusInWindow();

						break;

					case "curling":
						selecNiveau.setVisible(false);
						setContentPane(interfaceTank);
						interfaceTank.setVisible(true);
						interfaceTank.requestFocusInWindow();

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
		interfaceTank.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "selecNiveau":
						System.out.println("test");
						
						interfaceTank.setVisible(false);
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