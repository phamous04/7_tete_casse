package peche;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;

import menus.InterfaceGenerale;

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
	private ArrayList<Poisson> poissonRandom = new ArrayList<Poisson>();
	private ArrayList<ObstacleSousEau> mineRandom = new ArrayList<ObstacleSousEau>();
	private boolean premiereFois = true;

	/**
	 * Création du panneau.
	 */
	public Peche() {
		setBackground(Color.white);
		setPreferredSize(new Dimension(1300, 700));

		tresor = new Tresor(150, 300, 75, 60, "trésor.png");
		canne = new CanneAPeche(300, 400, 90, 90, "canne_a_peche.png");
		obstacleEau = new ObstacleSousEau(500, 600, 80, 80, "obstacle_sous_eau.png");
		barreMagnetique = new BarreMagnetique(50, 580, 325, 45);

	}

	/**
	 * On redéfinit la methode de dessin
	 * 
	 * @param g Le contexte graphique
	 */
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g2d = (Graphics2D) g;

		if (premiereFois) {

		}
		tresor.dessiner(g2d);
		canne.dessiner(g2d);
		obstacleEau.dessiner(g2d);
		barreMagnetique.dessiner(g2d);
		for (int i = 0; i <= 10; i++) {
			int rangeX = 1000;
			int rangeY = 400;
			int randX = (int) (Math.random() * rangeX);
			int randY = (int) (Math.random() * rangeY);
			poissonRandom.add(new Poisson(randX, randY, 70, 50, "poisson.png"));
			poissonRandom.get(i).dessiner(g2d);
		}
		for (int j = 0; j <= 5; j++) {
			
		}

	}// fin méthode

}// fin classe
