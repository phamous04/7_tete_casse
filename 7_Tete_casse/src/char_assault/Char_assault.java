package char_assault;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Path2D.Double;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Classe qui représente le panneau de jeu pour le jeu Char_assault.
 * 
 * @author Michel Vuu
 * @author Liangchen Liu
 *
 */
public class Char_assault extends JPanel implements Runnable{
	private Rectangle2D.Double bloc_test;
	private Path2D.Double ligneBrisee;
	private int nbSegmentsPourApproximer = 300;
	private double xMin = 10;
	private double xMax = 75;
	private double yMin = 20;
	private double yMax = 0;
	private int x = 1;

	private int y_terrain;
	private int y_char;
	private int deplacement = 5;

	private double pixelsParUniteY;
	private double pixelsParUniteX;
	private Rectangle2D.Double rect;
	private int nbRect = 100000;
	private boolean premiereFois=true;
	private double tempsTotalEcoule = 0;
	private int tempsDuSleep = 50;
	private boolean enCoursDAnimation= false;
	private double deltaT = 0.015;

	/**
	 * Création du panneau.
	 */
	public Char_assault() {
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				deplacementChar(e);
				repaint();
			}

		});
		setBackground(Color.white);
		setPreferredSize(new Dimension(1000, 400));
		new Rectangle2D.Double();
		bloc_test = new Rectangle2D.Double();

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
		AffineTransform mat = new AffineTransform();
		pixelsParUniteX = getWidth() / (xMax - xMin);
		pixelsParUniteY = getHeight() / (yMax - yMin);

		mat.scale(pixelsParUniteX, pixelsParUniteY);
		mat.translate(-xMin, yMax);
		mat.scale(1, -1);

		creerApproxCourbe();
		creerRect(g2d, mat);
		y_terrain = getHeight() - 20;
		y_char = (int) 420;
		new Rectangle2D.Double(0, y_terrain, getWidth(), getHeight() - 20);
		bloc_test = new Rectangle2D.Double(x, y_char, 50, 30);
		g2d.setColor(Color.black);
		g2d.setStroke(new BasicStroke(4));
		// g2d.draw(terrain_plat);
		g2d.draw(bloc_test);
		g2d.draw(mat.createTransformedShape(ligneBrisee));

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
				x += deplacement;
				
				break;
			case KeyEvent.VK_LEFT:
				x -= deplacement;
				
				break; 
		}
	}

	/**
	 * Evaluation de la valeur de la fonction en vigueur pour un x donné
	 * 
	 * @param x Valeur de x
	 * @return Valeur de la fonction pour ce x, en fonction de la fonction en
	 *         vigueur
	 * 
	 */
	private double evalFonction(double x) {
		double y;

		y = Math.cos(x / 3.75) + 17.5;

		return (y);
	}

	/**
	 * Création de l'approximation de la courbe sous la forme d'un Path2D
	 */
	private void creerApproxCourbe() {
		double x, y;

		ligneBrisee = new Path2D.Double();
		x = xMin; // on commence a l'extreme gauche
		y = evalFonction(x);
		ligneBrisee.moveTo(x, y);

		for (int k = 1; k < nbSegmentsPourApproximer + 1; k++) {

			x = xMin + k * (xMax - xMin) / nbSegmentsPourApproximer; // on calcule le nouveau x, un peu plus loin,
																		// où on évaluera la fonction de nouveau

			y = evalFonction(x); // modifier cette ligne!!!
			ligneBrisee.lineTo(x, y); // modifier cette ligne!!!

		} // fin for

	}

	private void creerRect(Graphics2D g2d, AffineTransform mat) {
		double largeur = (xMax - xMin) / this.nbRect;
		double hauteur;

		for (double i = (xMin + largeur / 2); i < (xMax); i += largeur) {
			hauteur = evalFonction(i);
			if (hauteur > 0) {
				rect = new Rectangle2D.Double(i - largeur / 2, hauteur, largeur, hauteur);
				// g2d.setColor(Color.white);
				// g2d.fill(mat.createTransformedShape(rect));
				g2d.draw(mat.createTransformedShape(rect));
			}
		} // fin methode
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		while (enCoursDAnimation) {	
			System.out.println("Un tour de run...on avance de " + deltaT + " secondes");
			calculerUneIterationPhysique(deltaT);
			repaint();
			try {
				Thread.sleep(tempsDuSleep);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}//fin while
		System.out.println("Le thread est mort...!");
	}
	private void calculerUneIterationPhysique(double deltaT) {
	
	}
}