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


import com.formdev.flatlaf.FlatLightLaf;

import GestionDesFichiers.ChargerLesFichiers;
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

import menu.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import com.formdev.flatlaf.FlatLightLaf;

import char_assault.ZoneAnimation;
import menus.InterfaceCircuit;
import menus.InterfaceTank;
import parametres.Parametres;
import selecteur_niveau.SelecteurDeNiveau;

/**
 * Classe qui gère le changement de panel.
 * 
<<<<<<< HEAD
 * @author Ismaïl Boukari
 * @author Jason Yin
 *
=======
 * @author Caroline Houle
 * @author Liangchen Liu
 * 
>>>>>>> branch 'master' of https://gitlab.com/MVuu/7_tete_casse.git
 */

public class AppPrincipale7 extends JFrame {
	
	private JPanel contentPane; 
	private Reglage reglage;

	private JLabel titreMenuPrincipal;
	private int largeurTitreMenuPrincipal = 458;
	private int hauteurTitreMenuPrincipal = 64;
	private int posYTitreMenuPrincipal = 100;
	private JButton btnNouvellePartie;
	private JButton btnContinuerPartie;
	private JButton btnClassement;
	private JButton btnBadges;
	private int largeurBoutons = 300;
	private int hauteurBoutons = 75;
	private int posYInitBoutons = 220;
	private int espacementBoutons = 20;
	private JButton btnSettings;
	private ImageIcon settingsIcon;
	private int largeurBoutonSettings = 80;
	private int espacementBoutonSettings = 10;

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

					/**try {
						UIManager.setLookAndFeel(new FlatLightLaf());
						UIManager.put("Button.arc", 15);
						UIManager.put("Component.arc", 15);
						UIManager.put("CheckBox.arc", 15);
						UIManager.put("ProgressBar.arc", 15);
					} catch (Exception ex) {
						System.err.println("Failed to initialize LaF");
					}**/
					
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

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.setVisible(true);
		
		reglage= new Reglage();
		contentPane.add(reglage);
		reglage.setLayout(null);
		
		reglage.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				if  (evt.getPropertyName().equals("retourMenuPrin")) {
					reglage.setVisible(false);
					contentPane.setVisible(true);
					setContentPane(contentPane);
					System.out.println("allo");
				}
			}
		});
	
		

		titreMenuPrincipal = new JLabel("Tête-Cassée");
		titreMenuPrincipal.setHorizontalAlignment(SwingConstants.CENTER);
		titreMenuPrincipal.setFont(new Font("Arial Black", Font.PLAIN, 65));
		titreMenuPrincipal.setBounds(getWidth() / 2 - largeurTitreMenuPrincipal / 2, posYTitreMenuPrincipal,
				largeurTitreMenuPrincipal, hauteurTitreMenuPrincipal);
		contentPane.add(titreMenuPrincipal);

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

		btnSettings = new JButton("Settings");

		btnSettings.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		btnSettings.setBounds(getWidth()-largeurBoutonSettings-espacementBoutonSettings, espacementBoutonSettings, largeurBoutonSettings, largeurBoutonSettings);
		settingsIcon = new ImageIcon(OutilsImage.lireImageEtRedimensionner("settings.png", largeurBoutonSettings,largeurBoutonSettings));
		btnSettings.setBounds(getWidth() - largeurBoutonSettings - espacementBoutonSettings, espacementBoutonSettings,
				largeurBoutonSettings, largeurBoutonSettings);
		settingsIcon = new ImageIcon(
				OutilsImage.lireImageEtRedimensionner("settings.png", largeurBoutonSettings, largeurBoutonSettings));
		btnSettings.setIcon(settingsIcon);
		btnSettings.setBackground(new Color(0, 0, 0, 0));
		btnSettings.setBorder(null);
		contentPane.add(btnSettings);

		JButton btnTestSauvegardes = new JButton("Bouton test des sauvegardes");
		btnTestSauvegardes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//sauvegarderPartie();
			}
		});
		btnTestSauvegardes.setBounds(10, 589, 233, 64);
		contentPane.add(btnTestSauvegardes);
	}

	// fin constructeur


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
						selecNiveau.requestFocusInWindow();
						setContentPane(selecNiveau);

						break;

					case "settings":
						menuAccueil.setVisible(false);
						params.setVisible(true);
						params.requestFocusInWindow();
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
						menuAccueil.requestFocusInWindow();
						setContentPane(menuAccueil);

						break;

					case "circuit":
						selecNiveau.setVisible(false);
						interfaceCircuitTest.setVisible(true);
						interfaceCircuitTest.requestFocusInWindow();
						setContentPane(interfaceCircuitTest);

						break;

					case "curling":
						selecNiveau.setVisible(false);
						interfaceTankTest.setVisible(true);
						interfaceTankTest.requestFocusInWindow();
						setContentPane(interfaceTankTest);

						break;

					case "peche":

						break;

					case "tank":
						ZoneAnimation tank = new ZoneAnimation();
						selecNiveau.setVisible(false);
						tank.setVisible(true);
						tank.requestFocusInWindow();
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
						selecNiveau.requestFocusInWindow();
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
						selecNiveau.requestFocusInWindow();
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