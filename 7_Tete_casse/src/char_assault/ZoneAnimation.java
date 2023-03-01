package char_assault;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

import menus.InterfaceTank;
import moteurPhysique.SVector3d;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Classe qui représente le panneau de jeu pour le jeu Char_assault.
 * 
 * @author Michel Vuu
 * @author Liangchen Liu
 *
 */
public class ZoneAnimation extends InterfaceTank implements Runnable {
	private Tank char_assault;
	private int nbSegmentsPourApproximer = 300;

	private int x = 0;
	private int deplacement = 5;
	private Terrain terrain;
	private double tempsTotalEcoule = 0;
	private int tempsDuSleep = 50;
	private boolean enCoursDAnimation = false;
	private double deltaT = 0.015;
	private boolean premiereFois = true;
	private double largeurDuComposantEnMetres = 200;
	private double pixelsParMetre;
	private double hauteurDuComposantEnMetres;
	private double xTank =1;
	private double yTank = (hauteurDuComposantEnMetres* 6) - 10;
	private final double hauteurDuTank = 20;
	private final double largeurDuTank = 40;
	private double x1 = 1;
	private double x2 = 1+40;
	private double y1 = 1;
	private double y2 = 1+40;
	private double theta = 0;
	private double xMaxSeparator = 1125;
	/**
	 * Création du panneau.
	 */
	public ZoneAnimation() {
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				deplacementChar(e);
				repaint();
			}

		});
		setBackground(Color.white);
		setPreferredSize(new Dimension(1300, 700));
		terrain = new Terrain(x, getWidth(), hauteurDuComposantEnMetres + getHeight() / 4.0, nbSegmentsPourApproximer,0, 9.8, pixelsParMetre);
		char_assault = new Tank(xTank, yTank, largeurDuTank, hauteurDuTank, 200, 50, 100, 3,pixelsParMetre);
	}

	/**
	 * On redéfinit la methode de dessin
	 * 
	 * @param g Le contexte graphique
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		
		if (premiereFois) {
			pixelsParMetre = getWidth() / largeurDuComposantEnMetres;
			hauteurDuComposantEnMetres = getHeight() / pixelsParMetre;
			terrain.setxMin(x);
			terrain.setxMax(xMaxSeparator);
			terrain.setY(hauteurDuComposantEnMetres);
			terrain.setPixelsParMetre(pixelsParMetre);
			char_assault.setPixelsParMetre(pixelsParMetre);
		}
		terrain.dessiner(g2d);
		adjustTankOnCurve();
		char_assault.dessiner(g2d);

	}

	/**
	 * Méthode pour gérer les déplacements du char en réponse aux touches de clavier
	 * appuyées
	 * 
	 * @param e L'évènement de clavier
	 */
	private void deplacementChar(KeyEvent e) {
		int code = e.getKeyCode();
		switch (code) {
		case KeyEvent.VK_RIGHT:
			if ((x2 + deplacement) < xMaxSeparator) {
				x1 += deplacement;
				x2 += deplacement;
			}
			break;
		case KeyEvent.VK_LEFT:
			if ((x1 - deplacement) > 0) {
				x1 -= deplacement;
				x2 -= deplacement;
			}
			
			break;
		}
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
		repaint();
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		while (enCoursDAnimation) {
			calculerUneIterationPhysique(deltaT);
			repaint();
			try {
				Thread.sleep(tempsDuSleep);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		} // fin while
		System.out.println("Le thread est mort...!");
	}

	/**
	 * Calcul des nouvelles positions pour tous les objets de la scène
	 * 
	 * @param deltaT
	 */
	private void calculerUneIterationPhysique(double deltaT) {

	}
	
	/**
	 * Ajuste la position du tank pour que ce dernier soit collé sur la courbe
	 */
	// Ismaïl Boukari
	public void adjustTankOnCurve() {
		y1 = terrain.evalFonction(x1);
		y2 = terrain.evalFonction(x2);
		
		SVector3d p1p2 = new SVector3d(x2-x1,y2-y1,0).normalize(); // Vecteur unitaire du point (x1,y1) au point (x2,y2)
		if (p1p2.getY() > 0) { // Pente positive
			theta = SVector3d.angleBetween(new SVector3d(1,0,0), p1p2); 
		} else {  // Pente negative ou nulle
			theta = -SVector3d.angleBetween(new SVector3d(1,0,0), p1p2);
		}
				
		xTank = x1+(hauteurDuTank*Math.sin(theta)); // un peu de trigonométrie (hauteur)
		yTank = y1-(hauteurDuTank*Math.cos(theta)); // un peu de trigonométrie (hauteur)
		char_assault.setAngleOfRotation(theta);
		char_assault.setX(xTank);
		char_assault.setY(yTank);

	}
	
}