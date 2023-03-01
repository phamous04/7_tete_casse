package char_assault;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;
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
public class ZoneAnimation extends JPanel implements Runnable {
	private Tank char_assault;
	private int nbSegmentsPourApproximer = 300;

	private int x = 1;
	private int xTank =1;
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
		}
		terrain = new Terrain(x, getWidth(), hauteurDuComposantEnMetres + getHeight() / 4.0, nbSegmentsPourApproximer,0, 9.8, pixelsParMetre);
		terrain.dessiner(g2d);
		char_assault = new Tank(xTank, (hauteurDuComposantEnMetres* 6) - 10, 40, 20, 200, 50, 100, 3,pixelsParMetre);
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
			xTank += deplacement;

			break;
		case KeyEvent.VK_LEFT:
			xTank -= deplacement;
			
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
}