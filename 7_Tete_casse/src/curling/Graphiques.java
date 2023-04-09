package curling;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.JPanel;

import GestionDesFichiers.GestionnaireDesDonnes;

import java.awt.event.MouseWheelListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

/**
 * Classe représentant les graphiques pour la vitesse et l'accélération.
 * 
 * @author Liangchen Liu
 */
public class Graphiques extends JPanel {
	private final double DEFAUT_X_MIN = 0;
	private final double DEFAUT_X_MAX = 5;
	private final double DEFAUT_Y_MIN = 0;
	private final double DEFAUT_Y_MAX = 5;

	private double xMin = DEFAUT_X_MIN;
	private double xMax = DEFAUT_X_MAX;
	private double yMin = DEFAUT_Y_MIN;
	private double yMax = DEFAUT_Y_MAX;

	private double ajustementBarreX = 0.01;

	private double xClick;
	private double yClick;

	private int nbSegmentsPourApproximer = 1000;
	private Path2D.Double axes, ligneBrisee, quadrillage;

	private ZoneAnimationCurling zoneAnimationCurling;

	private boolean enCoursDAnimation = false;

	private double xEvalFonction, yEvalFonction;

	/**
	 * Constructeur du panel.
	 */
	public Graphiques() {
		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				xClick = e.getX();
				yClick = e.getY();
				requestFocusInWindow();
			}
		});

		addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
				int directionX = e.getX() - (int) xClick;
				if (directionX < 0) {
					xMax += 0.5;
					xClick = e.getX();
					recadrer(xMin, xMax, yMin, yMax);

				} else {
					if (xMin + 5 != xMax) {
						xMax -= 0.5;
						xClick = e.getX();
						recadrer(xMin, xMax, yMin, yMax);

					}

				}

				int directionY = e.getY() - (int) yClick;
				if (directionY > 0) {
					yMax += 0.5;

					yClick = e.getY();
					ajustementBarreX += 0.01;
					recadrer(xMin, xMax, yMin, yMax);

				} else {
					if (yMin + 5 != yMax) {
						yMax -= 0.5;

						yClick = e.getY();
						ajustementBarreX -= 0.01;
						recadrer(xMin, xMax, yMin, yMax);

					}

				}

			}
		});
		addMouseWheelListener(new MouseWheelListener() {
			public void mouseWheelMoved(MouseWheelEvent e) {
				requestFocusInWindow();
				int direction = e.getWheelRotation();
				if (xMin + 5 == xMax && direction == -1) {
					direction = 0;
				}

				xMax += direction;
				yMax += direction;
				ajustementBarreX += direction * 0.01;
				recadrer(xMin, xMax, yMin, yMax);
			}
		});
		setBackground(Color.white);

	}// fin constructeur

	/**
	 * Permet de dessiner les éléments du graphique sur le contexte graphique qui
	 * passe en parametre.
	 * 
	 * @param g2d Le contexte graphique
	 */
	@Override
	public void paintComponent(Graphics g) {
		double pixelsParUniteX = getWidth() / (xMax - xMin);
		double pixelsParUniteY = getHeight() / (yMax - yMin);

		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;

		AffineTransform mat = new AffineTransform();

		creerAxes();
		if (enCoursDAnimation) {
			creerApproxCourbe();

		} else {
			yEvalFonction = 0;
			yEvalFonction = 0;
			creerApproxCourbe();

		}

		creerQuadrillage();

		mat.scale(pixelsParUniteX, pixelsParUniteY);
		mat.translate(-xMin, yMax);
		mat.scale(1, -1);

		Shape axesTransfo = mat.createTransformedShape(axes);

		Shape ligneBriseeTranfo = mat.createTransformedShape(ligneBrisee);

		Shape quadrillageTransfo = mat.createTransformedShape(quadrillage);

		// on dessine le quadrillage
		g2d.setColor(Color.LIGHT_GRAY);
		g2d.draw(quadrillageTransfo);

		// on dessine les axes
		g2d.setColor(Color.blue);
		g2d.draw(axesTransfo);

		// on dessine les nombres repères
		drawNbReperes(g2d, pixelsParUniteX, pixelsParUniteY);

		// on dessine la courbe
		g2d.setColor(Color.magenta);
		g2d.draw(ligneBriseeTranfo);

	}// fin paintComponent

	/**
	 * Méthode qui permet de dessin les nombres repères
	 * 
	 * @param g2d             graphique 2d
	 * @param pixelsParUniteX Nombre de pixels par unité de x
	 * @param pixelsParUniteY Nombre de pixels par unité de y
	 */
	// Par Alex Phung
	private void drawNbReperes(Graphics2D g2d, double pixelsParUniteX, double pixelsParUniteY) {
		g2d.setColor(Color.GRAY);
		double posTexteX;
		for (int k = (int) xMin; k <= (int) (xMax); k++) {
			posTexteX = (-xMin + k) * pixelsParUniteX + 5;
			g2d.drawString(k + "", (int) (posTexteX), (int) (getHeight() / (yMax - yMin) * yMax) - 5);
		}
		double posTexteY;
		for (int k = (int) yMin; k <= (int) (yMax); k++) {
			posTexteY = getHeight() - (-yMin + k) * pixelsParUniteY + 15;
			g2d.drawString(k + "", (int) (getWidth() / (xMax - xMin) * -xMin) + 5, (int) (posTexteY));

		}
	}// fin méthode

	/**
	 * Creation du Path2D formant les axes
	 */
	private void creerAxes() {
		axes = new Path2D.Double();
		axes.moveTo(xMin, yMin + ajustementBarreX);
		axes.lineTo(xMax, yMin + ajustementBarreX);
		axes.moveTo(xMin, yMin);
		axes.lineTo(xMin, yMax);

	}// fin méthode

	/**
	 * Creation de l'approximation de la courbe sous la forme d'un Path2D
	 */
	private void creerApproxCourbe() {

		ligneBrisee = new Path2D.Double();
		xEvalFonction = xMin; // on commence a l'extreme gauche
		yEvalFonction = evalFonction(xEvalFonction);
		ligneBrisee.moveTo(xEvalFonction, yEvalFonction);

		for (int k = 1; k < nbSegmentsPourApproximer + 1; k++) {

			xEvalFonction = xMin + k * (xMax - xMin) / nbSegmentsPourApproximer; // on calcule le nouveau x, un peu plus loin,
			// où on évaluera la fonction de nouveau

			yEvalFonction = evalFonction(xEvalFonction); // modifier cette ligne!!!
			ligneBrisee.lineTo(xEvalFonction, yEvalFonction); // modifier cette ligne!!!

		} // fin for

	}// fin méthode

	/**
	 * Creation du Path2D formant le quadrillage
	 */
	// Par Alex Phung
	private void creerQuadrillage() {
		quadrillage = new Path2D.Double();
		double nbUniteX = xMax - xMin;
		double nbUniteY = yMax - yMin;
		for (int i = 1; i < nbUniteX; i++) {
			quadrillage.moveTo(xMin + i, yMin);
			quadrillage.lineTo(xMin + i, yMax);
		}
		for (int i = 1; i < nbUniteY; i++) {
			quadrillage.moveTo(xMin, yMin + i + 0.01);
			quadrillage.lineTo(xMax, yMin + i + 0.01);
		}

	}// fin méthode

	public boolean isEnCoursDAnimation() {
		return enCoursDAnimation;
	}

	public void setEnCoursDAnimation(boolean enCoursDAnimation) {
		this.enCoursDAnimation = enCoursDAnimation;
	}

	/**
	 * Evaluation de la valeur de la fonction en vigueur pour un x donné
	 * 
	 * @param x Valeur de x
	 * @return Valeur de la fonction pour ce x, en fonction de la fonction en
	 *         vigueur
	 */
	// Par Liangchen Liu
	private double evalFonction(double x) {
		return x;

	}// fin méthode

	/**
	 * Modifie le nombre de petits segments de droite qui formeront la courbe
	 * (nombre
	 * d'echantillonages)
	 * 
	 * @param nbSegmentsPourApproximer Le nombre de segments voulus
	 */
	public void setNbSegmentsPourApproximer(int nbSegmentsPourApproximer) {
		this.nbSegmentsPourApproximer = nbSegmentsPourApproximer;
		repaint(); // refaire la courbe!
	}// fin méthode

	/**
	 * Permet de modifier les limites entre lesquelles la fonction sera tracee
	 * 
	 * @param xMin Abcisse minimale visible
	 * @param xMax Abcisse maximale visible
	 * @param yMin Ordonnee minimale visible
	 * @param yMax Ordonnee maximale visible
	 */
	public void recadrer(double xMin, double xMax, double yMin, double yMax) {
		this.xMin = xMin;
		this.xMax = xMax;
		this.yMin = yMin;
		this.yMax = yMax;
		repaint(); // refaire la courbe!
	}// fin méthode

	/**
	 * Fonction pour réinitialiser toutes les variables à leur valeur d'origine
	 */
	// Par Alex Phung
	public void reinitialiser() {
		this.xMin = DEFAUT_X_MIN;
		this.xMax = DEFAUT_X_MAX;
		this.yMin = DEFAUT_Y_MIN;
		this.yMax = DEFAUT_Y_MAX;

		repaint();
	}// fin méthode

	/**
	 * Getter pour récuperer la valeur de xMin
	 * 
	 * @return xMin la valeur de xMin
	 */
	// Par Alex Phung
	public double getxMin() {
		return xMin;
	}// fin méthode

	/**
	 * Getter pour récuperer la valeur de xMax
	 * 
	 * @return xMax la valeur de xMin
	 */
	// Par Alex Phung
	public double getxMax() {
		return xMax;
	}// fin méthode

	/**
	 * Getter pour récuperer la valeur de yMin
	 * 
	 * @return xMin la valeur de yMin
	 */
	// Par Alex Phung
	public double getyMin() {
		return yMin;
	}// fin méthode

	/**
	 * Getter pour récuperer la valeur de yMax
	 * 
	 * @return xMin la valeur de yMax
	 */
	// Par Alex Phung
	public double getyMax() {
		return yMax;
	}// fin méthode

}// fin classe
