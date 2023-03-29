package peche;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;

import GestionDesFichiers.GestionnaireDesDonnes;
import menus.InterfaceGenerale;
import javax.swing.JLabel;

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

	private String instructions = "";
	private int largeurDuComposantEnMetres = 100;
	private Object hauteurDuComposantEnMetres;
	private int pixelsParMetre;
	private DonnesPeche donnesPeche;
	private JLabel lblChampMagnetiqueX;
	private JLabel lblChampMagnetiqueY;

	/**
	 * Création du panneau.
	 */
	public Peche() {
		setBackground(Color.white);
		setPreferredSize(new Dimension(1300, 700));
		
		lblChampMagnetiqueX = new JLabel("Champ magnétique (x) :");
		lblChampMagnetiqueX.setBounds(1143, 40, 110, 14);
		add(lblChampMagnetiqueX);
		
		lblChampMagnetiqueY = new JLabel("Champ magnétique (y) :");
		lblChampMagnetiqueY.setBounds(1143, 65, 110, 14);
		add(lblChampMagnetiqueY);

		donnesPeche = GestionnaireDesDonnes.getInstance().getDonnesPeche();
		chargerLesDonnees();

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
		}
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

	}// fin méthode

	private void chargerLesDonnees() {

	}
}// fin classe
