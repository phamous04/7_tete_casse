package application;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.formdev.flatlaf.FlatLightLaf;

import GestionDesFichiers.ChargerLesFichiers;
import GestionDesFichiers.Sauvegarde;
import char_assault.Char_assault_test;
import outils.OutilsImage;
import selecteur_niveau.SelecteurDeNiveau;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Graphics;

import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.awt.event.ActionEvent;
import javax.swing.JFileChooser;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Rectangle2D;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import java.awt.event.KeyEvent;
import java.awt.event.KeyAdapter;

/**
 * Classe représentant l'interface principale du jeu.
 * 
 * @author Ismaïl Boukari
 * @author Liangchen Liu
 * 
 */
public class MenuPrincipale extends JPanel {

	/** Instance de la classe chargerLesFichiers */
	private ChargerLesFichiers chargerLesFichiers;
	/** Instance de la classe chargerLesFichiers */
	private ChargerLesFichiers testSauv;

	private JLabel titreMenuPrincipal;
	private JButton btnNouvellePartie;
	private JButton btnContinuerPartie;
	private JButton btnClassement;
	private JButton btnBadges;
	private JButton btnSettings;
	private ImageIcon settingsIcon;

	/** Variable pour la largeur du titre */
	private int largeurTitreMenuPrincipal = 458;
	/** Variable pour la hauteur du titre */
	private int hauteurTitreMenuPrincipal = 64;
	/** Variable pour la postion y du titre */
	private int posYTitreMenuPrincipal = 100;

	/** Variable pour la largeur des boutons */
	private int largeurBoutons = 300;
	/** Variable pour la hauteur des boutons */
	private int hauteurBoutons = 75;
	/** Variable pour la postion y des boutons */
	private int posYInitBoutons = 220;
	/** Variable pour l'espacement entre les boutons */
	private int espacementBoutons = 20;
	/** Variable pour la largeur du bouton des paramètres */
	private int largeurBoutonSettings = 80;
	/** Variable pour l'espacement du bouton des paramètres */
	private int espacementBoutonSettings = 10;

	/** Le support pour lancer des evenements de type PropertyChange */
	private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

	/**
	 * La methode qui permettra de s'ajouter en tant qu'ecouteur
	 */
	//Par Liangchen Liu
	public void addPropertyChangeListener(PropertyChangeListener listener) {
		pcs.addPropertyChangeListener(listener);
	}//fin méthode 

	/**
	 * Constructeur de la scène
	 */
	//Par Ismaïl Boukari
	public MenuPrincipale() {
		initialiserLesComposants();

	}//fin du constructeur

	/**
	 * Méthode qui initialise les composants de la scène
	 */
	//Par Ismaïl Boukari
	private void initialiserLesComposants() {
		setLayout(null);

		titreMenuPrincipal = new JLabel("Tête-Cassée");
		titreMenuPrincipal.setHorizontalAlignment(SwingConstants.CENTER);
		titreMenuPrincipal.setFont(new Font("Arial Black", Font.PLAIN, 65));
		titreMenuPrincipal.setBounds(1300/2 - largeurTitreMenuPrincipal/2, posYTitreMenuPrincipal,
				largeurTitreMenuPrincipal, hauteurTitreMenuPrincipal);
		add(titreMenuPrincipal);

		btnNouvellePartie = new JButton("Nouvelle partie");
		btnNouvellePartie.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				nouvellePartie();

			}//fin méthode  
		});//fin listener
		btnNouvellePartie.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNouvellePartie.setBounds(508, posYInitBoutons, largeurBoutons, hauteurBoutons);
		add(btnNouvellePartie);

		btnContinuerPartie = new JButton("Continuer une partie");
		btnContinuerPartie.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				continuerPartie();

			}//fin méthode 
		});//fin listener
		btnContinuerPartie.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnContinuerPartie.setBounds(508, posYInitBoutons + hauteurBoutons + espacementBoutons, largeurBoutons,
				hauteurBoutons);
		add(btnContinuerPartie);

		btnClassement = new JButton("Classement");
		btnClassement.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnClassement.setBounds(508, posYInitBoutons + 2 * hauteurBoutons + 2 * espacementBoutons, largeurBoutons,
				hauteurBoutons);
		add(btnClassement);

		btnBadges = new JButton("Badges");
		btnBadges.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnBadges.setBounds(508, posYInitBoutons + 3 * hauteurBoutons + 3 * espacementBoutons, largeurBoutons,
				hauteurBoutons);
		add(btnBadges);

		// btnSettings = new JButton("Settings");
		// btnSettings.setBounds(getWidth() - largeurBoutonSettings - espacementBoutonSettings, espacementBoutonSettings,
		// 		largeurBoutonSettings, largeurBoutonSettings);
		// settingsIcon = new ImageIcon(
		// 		OutilsImage.lireImageEtRedimensionner("settings.png", largeurBoutonSettings, largeurBoutonSettings));
		// add(btnBadges);

		btnSettings = new JButton("");
		btnSettings.setBounds(1194, 11, largeurBoutonSettings, largeurBoutonSettings);
		settingsIcon = new ImageIcon(
				OutilsImage.lireImageEtRedimensionner("settings.png", largeurBoutonSettings, largeurBoutonSettings));
		btnSettings.setIcon(settingsIcon);
		btnSettings.setBackground(new Color(0, 0, 0, 0));
		btnSettings.setOpaque(false);
		btnSettings.setBorder(null);
		btnSettings.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				settings();

			}//fin méthode 
		});//fin listener
		add(btnSettings);

		JButton btnTestSauvegardes = new JButton("Bouton test des sauvegardes");
		btnTestSauvegardes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				sauvegarderPartie();
			
			}//fin méthode 
		});//fin listener
		btnTestSauvegardes.setBounds(10, 589, 233, 64);
		add(btnTestSauvegardes);

	}//fin méthode 

	/**
	 * Méthode qui lance une nouvelle partie.
	 */
	// Par Liangchen Liu
	private void nouvellePartie() {
		pcs.firePropertyChange("nouvellePartie", 0, -1);

	}//fin méthode 

	/**
	 * Méthode qui ouvre un menu permettant de selectioner une partie sauvegardée à
	 * continuer.
	 */
	// Par Liangchen Liu
	private void continuerPartie() {
		chargerLesFichiers = new ChargerLesFichiers();
		chargerLesFichiers.chargerLesFichiers();

	}//fin méthode 

	/**
	 * Méthode temporaire qui permet de vérifier si le chargement de fichier fonctionne avec un
	 * fichier de sauvegarde test
	 */
	// Par Liangchen Liu
	private void sauvegarderPartie() {
		testSauv = new ChargerLesFichiers();
		int a = 4;
		testSauv.setNiveauSauvegarde(a);
		testSauv.sauvegarder();

	}//fin méthode 

	/**
	 * Méthode ouvrant un menu qui montre le classement des joueurs.
	 */
	private void classement() {
		// À faire
	}//fin méthode 

	/**
	 * Méthode ouvrant un menu montrant les badges amassés par le joueur.
	 */
	private void badges() {
		// À faire
	}//fin méthode 

	/**
	 * Méthode ouvrant le menu des paramètres.
	 */
	//Par Liangchen Liu
	private void settings() {
		pcs.firePropertyChange("settings", 0, -1);

	}//fin méthode 


}//fin classe
