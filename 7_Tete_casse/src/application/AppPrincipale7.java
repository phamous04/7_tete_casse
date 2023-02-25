package application;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.formdev.flatlaf.FlatLightLaf;

import outils.OutilsImage;
import selecteur_niveau.SelecteurDeNiveau;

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

/**
 * Classe représentant l'interface principale du jeu.
 * 
 * @author Ismaïl Boukari
 *
 */
public class AppPrincipale7 extends JFrame {
	
	private JPanel contentPane;
	private SelecteurDeNiveau niveaux;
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
	

	
	/**
	 * Lancement de l'application
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					try {
					    UIManager.setLookAndFeel( new FlatLightLaf() );
					    UIManager.put( "Button.arc", 15 );
					    UIManager.put( "Component.arc", 15 );
					    UIManager.put( "CheckBox.arc", 15 );
					    UIManager.put( "ProgressBar.arc", 15 );
					} catch( Exception ex ) {
					    System.err.println( "Failed to initialize LaF" );
					}
					AppPrincipale7 frame = new AppPrincipale7();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Création de la fenêtre
	 */
	public AppPrincipale7() {
		setResizable(false);
		initialiserLesComposants();
	}
	
	private void initialiserLesComposants() {
		setTitle("Tête-Cassée");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		titreMenuPrincipal = new JLabel("Tête-Cassée");
		titreMenuPrincipal.setHorizontalAlignment(SwingConstants.CENTER);
		titreMenuPrincipal.setFont(new Font("Arial Black", Font.PLAIN, 65));
		titreMenuPrincipal.setBounds(getWidth()/2-largeurTitreMenuPrincipal/2, posYTitreMenuPrincipal, largeurTitreMenuPrincipal, hauteurTitreMenuPrincipal);
		contentPane.add(titreMenuPrincipal);
		
		btnNouvellePartie = new JButton("Nouvelle partie");
		btnNouvellePartie.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				nouvellePartie();
			}
		});
		btnNouvellePartie.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNouvellePartie.setBounds(508, posYInitBoutons, largeurBoutons, hauteurBoutons);
		contentPane.add(btnNouvellePartie);
		
		btnContinuerPartie = new JButton("Continuer une partie");
		btnContinuerPartie.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnContinuerPartie.setBounds(508, posYInitBoutons+hauteurBoutons+espacementBoutons, largeurBoutons, hauteurBoutons);
		contentPane.add(btnContinuerPartie);
		
		btnClassement = new JButton("Classement");
		btnClassement.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnClassement.setBounds(508, posYInitBoutons+2*hauteurBoutons+2*espacementBoutons, largeurBoutons, hauteurBoutons);
		contentPane.add(btnClassement);
		
		btnBadges = new JButton("Badges");
		btnBadges.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnBadges.setBounds(508, posYInitBoutons+3*hauteurBoutons+3*espacementBoutons, largeurBoutons, hauteurBoutons);
		contentPane.add(btnBadges);
		
		btnSettings = new JButton("");
		btnSettings.setBounds(1194, 11, largeurBoutonSettings, largeurBoutonSettings);
		settingsIcon = new ImageIcon(OutilsImage.lireImageEtRedimensionner("settings.png", largeurBoutonSettings,largeurBoutonSettings));
		btnSettings.setIcon(settingsIcon);
		btnSettings.setBackground(new Color(0,0,0,0));
		btnSettings.setBorder(null);
		contentPane.add(btnSettings);
	}
	
	/**
	 * Méthode qui lance une nouvelle partie.
	 */
	private void nouvellePartie() {
			contentPane.setVisible(false);
			niveaux = new SelecteurDeNiveau();
			niveaux.addPropertyChangeListener(new PropertyChangeListener() {

				@Override
				public void propertyChange(PropertyChangeEvent evt) {
					if (evt.getPropertyName() == "return") {
						niveaux.setVisible(false);
						contentPane.setVisible(true);
						setContentPane(contentPane);
					}
				}
				
			});			
			niveaux.setVisible(true);
			setContentPane(niveaux);
	}
	/**
	 * Méthode qui ouvre un menu permettant de selectioner une partie sauvegardée à continuer.
	 */
	private void continuerPartie() {
		// À faire
	}
	
	/**
	 * Méthode ouvrant un menu qui montre le classement des joueurs. 
	 */
	private void classement() {
		// À faire
	}
	
	/**
	 * Méthode ouvrant un menu montrant les badges amassés par le joueur. 
	 */
	private void badges() {
		// À faire
	}
	
	/**
	 * Méthode ouvrant le menu des paramètres. 
	 */
	private void settings() {
		// À faire
	}
}
