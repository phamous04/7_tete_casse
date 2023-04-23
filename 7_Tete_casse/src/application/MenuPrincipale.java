package application;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import GestionDesFichiers.GestionnaireDesDonnes;
import outils.OutilsImage;

/**
 * Classe représentant l'interface principale du jeu.
 * 
 * @author Ismaïl Boukari
 * @author Liangchen Liu
 * 
 */
public class MenuPrincipale extends JPanel {

	/** Instance de la classe chargerLesFichiers */
	private GestionnaireDesDonnes chargerLesFichiers;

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
	/** Les instructions lié à la touche "p" du clavier */
	private String instructions = "- Cliquer sur le bouton \"Nouvelle partie\" pour commencer une nouvelle partie où l'utilisateur va être redirigé vers de sélecteur de niveaux. \n"
			+ "- Cliquer sur le bonton \"Continuer une partie\" pour ouvrir l'écran de JFileChooser et choisir un fichier de sauvegarde, qui est disponible su le bureau qui se nomme \"Tête cassée\". Si le fichier est bon, l'application emmnènera directement l'utilisateur vers le sélecteur de niveaux\n"
			+ "- Cliquer sur le bouton image (en haut à droite) pour ouvrir l'écran des paramètres. \n";
	private JButton btnApropos;

	/**
	 * Constructeur de la scène
	 */
	// Par Ismaïl Boukari
	public MenuPrincipale() {
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_P) {
					JOptionPane.showMessageDialog(null, instructions, "Fonctionnalités présentes",
							JOptionPane.INFORMATION_MESSAGE);
					requestFocusInWindow();
				} // fin if
			}// fin méthode
		});// fin listener

		chargerLesFichiers = GestionnaireDesDonnes.getInstance();

		setFocusable(true);
		requestFocusInWindow();

		initialiserLesComposants();
	}// fin du constructeur

	/**
	 * Méthode qui initialise les composants de la scène
	 */
	// Par Ismaïl Boukari
	private void initialiserLesComposants() {
		setLayout(null);

		titreMenuPrincipal = new JLabel("Tête-Cassée");
		titreMenuPrincipal.setForeground(new Color(10, 10, 10));
		titreMenuPrincipal.setHorizontalAlignment(SwingConstants.CENTER);
		titreMenuPrincipal.setFont(new Font("Arial Black", Font.PLAIN, 65));
		titreMenuPrincipal.setBounds(1300 / 2 - largeurTitreMenuPrincipal / 2, posYTitreMenuPrincipal,
				largeurTitreMenuPrincipal, hauteurTitreMenuPrincipal);
		add(titreMenuPrincipal);

		btnNouvellePartie = new JButton("Nouvelle partie");
		btnNouvellePartie.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				nouvellePartie();

			}// fin méthode
		});// fin listener
		btnNouvellePartie.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNouvellePartie.setBounds(508, posYInitBoutons, largeurBoutons, hauteurBoutons);
		add(btnNouvellePartie);

		btnContinuerPartie = new JButton("Continuer une partie");
		btnContinuerPartie.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				continuerPartie();

			}// fin méthode
		});// fin listener
		btnContinuerPartie.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnContinuerPartie.setBounds(508, posYInitBoutons + hauteurBoutons + espacementBoutons, largeurBoutons,
				hauteurBoutons);
		add(btnContinuerPartie);

		btnClassement = new JButton("Classement");
		btnClassement.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				classement();
			}// fin méthode
		});// fin listener
		btnClassement.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnClassement.setBounds(508, posYInitBoutons + 2 * hauteurBoutons + 2 * espacementBoutons, largeurBoutons,
				hauteurBoutons);
		add(btnClassement);

		btnBadges = new JButton("Badges");
		btnBadges.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				badges();
			}// fin méthode
		});// fin listener
		btnBadges.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnBadges.setBounds(508, posYInitBoutons + 3 * hauteurBoutons + 3 * espacementBoutons, largeurBoutons,
				hauteurBoutons);
		add(btnBadges);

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

			}// fin méthode
		});// fin listener
		add(btnSettings);

		btnApropos = new JButton("À propos");
		btnApropos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				aPropos();
				requestFocusInWindow();
			}
		});
		btnApropos.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnApropos.setBounds(508, 600, 300, 75);
		add(btnApropos);

	}// fin méthode

	/**
	 * Méthode qui ouvre un panel montrant les crédits du jeu.
	 */
	// Liangchen Liu
	private void aPropos() {
		String message = " - Ce jeu a été créé par Ismaïl Boukari, Liangchen Liu, Tin Pham, Michel Vuu et Jason Yin\n"
				+ " - 420-SCD-MA INTÉGRATION DES APPRENTISSAGES EN SCIENCES INFOS ET MATHS.\n"
				+ " - 2023\n"
				+ "\nSOURCES POUR LE CODE:\n"
				+ "https://www.scaler.com/topics/selection-sort-java/\n"
				+ "\nSOURCES POUR LES IMAGES:\n"
				+ "https://thenounproject.com/icon/teacher-1050477/\n"
				+ "https://thenounproject.com/icon/arrow-2732431/ \n"
				+ "https://thenounproject.com/icon/back-5153388/\n"
				+ "https://thenounproject.com/icon/fishing-reel-5048314/\n"
				+ "https://thenounproject.com/icon/mine-37069/\n"
				+ "https://thenounproject.com/icon/star-1043734/\n"
				+ "https://thenounproject.com/icon/treasure-2410498/\n"
				+ "https://thenounproject.com/icon/save-1050704/\n"
				+ "https://thenounproject.com/icon/info-5544689/\n"
				+ "https://thenounproject.com/icon/help-4871854/\n"
				+ "https://thenounproject.com/icon/restart-1921262/\n"
				+ "https://thenounproject.com/icon/trash-1371974/\n"
				+ "https://thenounproject.com/icon/arrow-double-2881688/\n"
				+ "https://thenounproject.com/icon/cancel-861785/\n"
				+ "https://thenounproject.com/icon/plus-2310784/\n"
				+ "https://thenounproject.com/icon/minus-1756297/\n"
				+ "https://thenounproject.com/icon/circle-2486900/\n"
				+ "https://thenounproject.com/icon/points-3187865/\n";

		JOptionPane.showMessageDialog(null, message, "Fonctionnalités présentes",
				JOptionPane.INFORMATION_MESSAGE);

	}

	/**
	 * Méthode qui lance une nouvelle partie.
	 */
	// Liangchen Liu
	private void nouvellePartie() {
		firePropertyChange("nouvellePartie", 0, -1);

	}// fin méthode

	/**
	 * Méthode qui ouvre un menu permettant de selectioner une partie sauvegardée à
	 * continuer.
	 */
	// Liangchen Liu
	private void continuerPartie() {
		chargerLesFichiers.chargerLesFichiers();

		if (chargerLesFichiers.getReponse() == JFileChooser.APPROVE_OPTION) {
			int niveau = GestionnaireDesDonnes.getInstance().getNiveau();

			switch (niveau) {
				case 1:
					firePropertyChange("circuit", 0, 1);

					break;
				case 2:
					firePropertyChange("curling", 0, 1);

					break;
				case 3:
					firePropertyChange("peche", 0, 1);

					break;
				case 4:
					firePropertyChange("tank", 0, 1);

					break;

			}

		} // fin if

	}// fin méthode

	/**
	 * Méthode ouvrant un menu qui montre le classement des joueurs.
	 */
	// Liangchen Liu
	private void classement() {
		firePropertyChange("classements", 0, 1);
	}// fin méthode

	/**
	 * Méthode ouvrant un menu montrant les badges amassés par le joueur.
	 */
	// Liangchen Liu
	private void badges() {
		firePropertyChange("badges", 0, 1);
	}// fin méthode

	/**
	 * Méthode ouvrant le menu des paramètres.
	 */
	// Liangchen Liu
	private void settings() {
		firePropertyChange("settings", 0, -1);

	}// fin méthode
}// fin classe
