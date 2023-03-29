package peche;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.geom.Path2D;
import java.util.ArrayList;

import GestionDesFichiers.GestionnaireDesDonnes;
import menus.InterfaceGenerale;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * Classe qui représente le panneau de jeu pour le jeu de pêche.
 * 
 * @author Michel Vuu
 *
 */
public class Peche extends InterfaceGenerale {

	private Graphics2D g2d;
	private Tresor tresor;
	private CanneAPeche canne;
	private ObstacleSousEau obstacleEau;
	private ObjetEau objetEau;
	private BarreMagnetique barreMagnetique;
	private Pecheur pecheur;
	private Bateau bateau;
	private ArrayList<Poisson> poissonRandom = new ArrayList<Poisson>();
	private ArrayList<ObstacleSousEau> mineRandom = new ArrayList<ObstacleSousEau>();
	private boolean premiereFois = true;

	private int yTresor = 480;
	private int largeurTresor = 75;
	private int hauteurTresor = 60;

	private int xCanne = 335;
	private int yCanne = 35;
	private int largeurCanne = 90;
	private int hauteurCanne = 90;

	private int xObstacleEau = 500;
	private int yObstacleEau = 480;
	private int largeurObstacleEau = 90;
	private int hauteurObstacleEau = 90;

	private int xBarreMagnet = 50;
	private int yBarreMagnet = 580;
	private int largeurBarreMagnet = 325;
	private int hauteurBarreMagnet = 45;

	private int xPecheur = 280;
	private int yPecheur = 70;
	private int largeurPecheur = 100;
	private int hauteurPecheur = 100;

	private int xBateau = 85;
	private int yBateau = 110;
	private int largeurBateau = 300;
	private int hauteurBateau = 80;

	private String instructions = "Voici les éléments qui seront présents pour le jeu de pêche. Rien n'est fonctionnel pour l'instant.";
	private int largeurDuComposantEnMetres = 100;
	private Object hauteurDuComposantEnMetres;
	private int pixelsParMetre;
	private DonnesPeche donnesPeche;
	private JLabel lblChampMagnetiqueX;
	private JLabel lblChampMagnetiqueY;
	private JLabel lblValeurChampMY;
	private JLabel lblValeurChampMX;
	private JLabel lblForceMagnetiqueMineY;
	private JLabel lblForceMagnetiqueMineX;
	private JLabel lblValeurForceMMineX;
	private JLabel lblValeurForceMMineY;
	private JLabel lblForceMagnetiqueTresorX;
	private JLabel lblForceMagnetiqueTresorY;
	private JLabel lblValeurForceMTresorX;
	private JLabel lblValeurForceMTresorY;
	private JLabel lblMasseMine;
	private JLabel lblValeurMasseMine;
	private JLabel lblMasseTresor;
	private JLabel lblValeurMasseTresor;
	private JLabel lblTensionCordeX;
	private JLabel lblValeurTensionCordeX;
	private JLabel lblTensionCordeY;
	private JLabel lblValeurTensionCordeY;
	private JLabel lblForceGravitationnelleX;
	private JLabel lblValeurForceGravX;
	private JLabel lblForceGravitationnelleY;
	private JLabel lblValeurForceGravY;
	private JLabel lblVitesseRotation;
	private JLabel lblValeurVitRotation;
	private JLabel lblNbEssai;
	private JLabel lblValeurNbEssai;
	private JLabel lblInfoEtudiant;
	private double xMaxSeparator = 1125;

	/**
	 * Création du panneau.
	 */
	public Peche() {
		donnesPeche = GestionnaireDesDonnes.getInstance().getDonnesPeche();
		chargerLesDonnees();

		instProf();
		aide();
		exProf();

		setBackground(Color.white);
		setPreferredSize(new Dimension(1300, 700));

		lblChampMagnetiqueX = new JLabel("Champ magnétique (x) :");
		lblChampMagnetiqueX.setBounds(1131, 40, 138, 14);
		add(lblChampMagnetiqueX);

		lblChampMagnetiqueY = new JLabel("Champ magnétique (y) :");
		lblChampMagnetiqueY.setBounds(1131, 66, 138, 14);
		add(lblChampMagnetiqueY);

		lblValeurChampMX = new JLabel("0 N");
		lblValeurChampMX.setBounds(1256, 40, 34, 14);
		add(lblValeurChampMX);

		lblValeurChampMY = new JLabel("0 N");
		lblValeurChampMY.setBounds(1256, 65, 34, 14);
		add(lblValeurChampMY);

		lblForceMagnetiqueMineX = new JLabel("Force magnétique des mines (x) :");
		lblForceMagnetiqueMineX.setBounds(1131, 148, 169, 14);
		add(lblForceMagnetiqueMineX);

		lblForceMagnetiqueMineY = new JLabel("Force magnétique des mines (y) :");
		lblForceMagnetiqueMineY.setBounds(1131, 105, 169, 14);
		add(lblForceMagnetiqueMineY);

		lblValeurForceMMineX = new JLabel("0 N");
		lblValeurForceMMineX.setBounds(1131, 123, 34, 14);
		add(lblValeurForceMMineX);

		lblValeurForceMMineY = new JLabel("0 N");
		lblValeurForceMMineY.setBounds(1131, 168, 34, 14);
		add(lblValeurForceMMineY);

		lblForceMagnetiqueTresorY = new JLabel("Force magnétique du trésor (y) :");
		lblForceMagnetiqueTresorY.setBounds(1131, 237, 159, 14);
		add(lblForceMagnetiqueTresorY);

		lblForceMagnetiqueTresorX = new JLabel("Force magnétique du trésor (x) :");
		lblForceMagnetiqueTresorX.setBounds(1131, 192, 159, 14);
		add(lblForceMagnetiqueTresorX);

		lblValeurForceMTresorX = new JLabel("0 N");
		lblValeurForceMTresorX.setBounds(1131, 212, 34, 14);
		add(lblValeurForceMTresorX);

		lblValeurForceMTresorY = new JLabel("0 N");
		lblValeurForceMTresorY.setBounds(1131, 254, 34, 14);
		add(lblValeurForceMTresorY);

		lblMasseMine = new JLabel("Masse des mines:");
		lblMasseMine.setBounds(1131, 279, 97, 14);
		add(lblMasseMine);

		lblValeurMasseMine = new JLabel("20 kg");
		lblValeurMasseMine.setBounds(1235, 279, 34, 14);
		add(lblValeurMasseMine);

		lblMasseTresor = new JLabel("Masse du trésor :");
		lblMasseTresor.setBounds(1131, 304, 97, 14);
		add(lblMasseTresor);

		lblValeurMasseTresor = new JLabel("35 kg");
		lblValeurMasseTresor.setBounds(1235, 304, 34, 14);
		add(lblValeurMasseTresor);

		lblTensionCordeX = new JLabel("Tension de la corde (x) :");
		lblTensionCordeX.setBounds(1131, 342, 122, 14);
		add(lblTensionCordeX);

		lblValeurTensionCordeX = new JLabel("0 N");
		lblValeurTensionCordeX.setBounds(1256, 342, 34, 14);
		add(lblValeurTensionCordeX);

		lblTensionCordeY = new JLabel("Tension de la corde (y) :");
		lblTensionCordeY.setBounds(1131, 367, 122, 14);
		add(lblTensionCordeY);

		lblValeurTensionCordeY = new JLabel("0 N");
		lblValeurTensionCordeY.setBounds(1256, 367, 34, 14);
		add(lblValeurTensionCordeY);

		lblForceGravitationnelleX = new JLabel("Force Gravitationnelle (x):");
		lblForceGravitationnelleX.setBounds(1131, 401, 97, 14);
		add(lblForceGravitationnelleX);

		lblValeurForceGravX = new JLabel("0 N");
		lblValeurForceGravX.setBounds(1235, 401, 34, 14);
		add(lblValeurForceGravX);

		lblForceGravitationnelleY = new JLabel("Force Gravitationnelle (y):");
		lblForceGravitationnelleY.setBounds(1131, 427, 97, 14);
		add(lblForceGravitationnelleY);

		lblValeurForceGravY = new JLabel("98 N");
		lblValeurForceGravY.setBounds(1235, 427, 34, 14);
		add(lblValeurForceGravY);

		lblVitesseRotation = new JLabel("Vitesse de rotation (utilisateur) :");
		lblVitesseRotation.setBounds(1131, 473, 97, 14);
		add(lblVitesseRotation);

		lblValeurVitRotation = new JLabel("0 rad/s");
		lblValeurVitRotation.setBounds(1235, 473, 34, 14);
		add(lblValeurVitRotation);

		lblNbEssai = new JLabel("Nombre d'essaies :");
		lblNbEssai.setBounds(1131, 502, 97, 14);
		add(lblNbEssai);

		lblValeurNbEssai = new JLabel("10");
		lblValeurNbEssai.setBounds(1235, 502, 34, 14);
		add(lblValeurNbEssai);

		lblInfoEtudiant = new JLabel("Allo");
		lblInfoEtudiant.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblInfoEtudiant.setEnabled(true);
		lblInfoEtudiant.setVisible(false);
		lblInfoEtudiant.setBounds(117, 137, 38, 45);
		add(lblInfoEtudiant);

		canne = new CanneAPeche(xCanne, yCanne, largeurCanne, hauteurCanne, "canne_a_peche.png");
		obstacleEau = new ObstacleSousEau(xObstacleEau, yObstacleEau, largeurObstacleEau, hauteurObstacleEau,
				"obstacle_sous_eau.png");
		barreMagnetique = new BarreMagnetique(xBarreMagnet, yBarreMagnet, largeurBarreMagnet, hauteurBarreMagnet);

		pecheur = new Pecheur(xPecheur, yPecheur, largeurPecheur, hauteurPecheur, "pecheur.png");

		bateau = new Bateau(xBateau, yBateau, largeurBateau, hauteurBateau, "bateau.png");
	}// fin constructeur

	/**
	 * On redéfinit la methode de dessin
	 * 
	 * @param g Le contexte graphique
	 */
	public void paintComponent(Graphics g) {
		donnesPeche = GestionnaireDesDonnes.getInstance().getDonnesPeche();
		chargerLesDonnees();
		super.paintComponent(g);
		g2d = (Graphics2D) g;

		g2d.setColor(Color.black);
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		if (premiereFois) {
			pixelsParMetre = getWidth() / largeurDuComposantEnMetres;
			hauteurDuComposantEnMetres = getHeight() / pixelsParMetre;
		} // fin si
		chargerLesDonnees();

		canne.dessiner(g2d);
		obstacleEau.dessiner(g2d);
		barreMagnetique.dessiner(g2d);
		pecheur.dessiner(g2d);
		bateau.dessiner(g2d);

		for (int i = 0; i <= 10; i++) {
			int rangeXPoisson = 1000;
			int minY = 300;
			int maxY = 450;
			int rangeYPoisson = maxY - minY + 1;
			int randXPoisson = (int) (Math.random() * rangeXPoisson);
			int randYPoisson = (int) (Math.random() * rangeYPoisson) + minY;
			poissonRandom.add(new Poisson(randXPoisson, randYPoisson, 70, 50, "poisson.png"));
			poissonRandom.get(i).dessiner(g2d);

		} // fin pour
		for (int j = 0; j <= 8; j++) {
			int minXMine = 1;
			int maxXMine = 1000;
			int rangeXMine = maxXMine - minXMine + 1;
			int randXMine = (int) (Math.random() * rangeXMine) + minXMine;
			mineRandom.add(new ObstacleSousEau(randXMine, yObstacleEau, largeurObstacleEau, hauteurObstacleEau,
					"obstacle_sous_eau.png"));
			mineRandom.get(j).dessiner(g2d);
		} // fin pour

		for (int k = 0; k <= 0; k++) {
			int minXTresor = 200;
			int maxXTresor = 900;
			int rangeXTresor = maxXTresor - minXTresor + 1;
			int randXTresor = (int) (Math.random() * rangeXTresor);
			tresor = new Tresor(randXTresor, yTresor, largeurTresor, hauteurTresor, "trésor.png");
			tresor.dessiner(g2d);
		} // fin pour

		Path2D.Double echelle = creerEchelle();
		g2d.drawString("1 mètre = 12 pixels ", (int) (xMaxSeparator - 105), 555);
		g2d.setColor(Color.magenta);
		g2d.draw(echelle);
	}// fin méthode

	private void chargerLesDonnees() {

	}// fin méthode

	/**
	 * Méthode pour ouvrir le menu avec des instructions lors du clic sur le bouton
	 */
	// Par Liangchen Liu
	private void aide() {
		btnAide.addActionListener(new ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent arg0) {
				JOptionPane.showMessageDialog(null, instructions, "Fonctionnalités présentes",
						JOptionPane.INFORMATION_MESSAGE);

				repaint();
				requestFocusInWindow();
			}// fin méthode
		});// fin listener

	}// fin méthode

	/**
	 * Méthode pour ouvrir le menu avec des instructions lors du clic sur le bouton
	 */
	// Par Liangchen Liu
	private void infoJoueur() {
		btnInformations.addMouseListener(new java.awt.event.MouseAdapter() {
			public void mouseEntered(java.awt.event.MouseEvent evt) {
				lblInfoEtudiant.setVisible(true);
			}

			public void mouseExited(java.awt.event.MouseEvent evt) {
				lblInfoEtudiant.setVisible(false);
			}// fin méthode
		});// fin listener

	}// fin méthode

	private void instProf() {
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
	}// fin méthode

	/**
	 * Méthode pour ouvrir le menu d'instructions au professeur avec lors du clic
	 * sur le bouton
	 */
	// Par Liangchen Liu
	private void exProf() {
		btnExProf.addActionListener(new ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent arg0) {
				JOptionPane.showMessageDialog(null, instructions, "Fonctionnalités présentes",
						JOptionPane.INFORMATION_MESSAGE);

				repaint();
				requestFocusInWindow();
			}// fin méthode
		});// fin listener

	}// fin méthode

	/**
	 * Méthode qui créer l'échelle pour estimer le nombre de mètre que possède le
	 * composant
	 * 
	 * @return un Path2D qui représente le nombre de pixel par mètre
	 */
	// Jason Yin
	private Path2D.Double creerEchelle() {
		Path2D.Double echelle = new Path2D.Double();
		echelle.moveTo(xMaxSeparator - 30, 538);
		echelle.lineTo(xMaxSeparator - 30, 545);
		echelle.lineTo(xMaxSeparator - 42, 545);
		echelle.lineTo(xMaxSeparator - 42, 538);
		echelle.lineTo(xMaxSeparator - 42, 545);
		echelle.lineTo(xMaxSeparator - 54, 545);
		echelle.lineTo(xMaxSeparator - 54, 538);
		echelle.lineTo(xMaxSeparator - 54, 545);
		echelle.lineTo(xMaxSeparator - 66, 545);
		echelle.lineTo(xMaxSeparator - 66, 538);
		echelle.lineTo(xMaxSeparator - 66, 545);
		echelle.lineTo(xMaxSeparator - 78, 545);
		echelle.lineTo(xMaxSeparator - 78, 538);
		echelle.lineTo(xMaxSeparator - 78, 545);
		return echelle;
	}// fin méthode
}// fin classe
