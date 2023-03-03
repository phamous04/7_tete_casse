package char_assaut;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;
import java.awt.geom.Path2D.Double;
import java.io.Serializable;

public class Terrain implements Serializable {
	 /** Version de séralisation de la classe */
	 private static final long serialVersionUID = 1042L;

	/** */
	private double gravite;
	/** */
	private Double ligneBrisee;
	/** */
	private int nbSegmentsPourApproximer;
	/** */
	private double pixelsParMetre = 1;
	/** */
	private double xMin;
	/** */
	private double xMax;
	/** */
	private double y;
	/** */
	private double amplitude = 10;
	/** */
	private double periode = 45;

	/**
	 * 
	 * @param xMin
	 * @param xMax
	 * @param y
	 * @param nbSegmentsPourApproximer
	 * @param gravite
	 * @param pixelsParMetre
	 */
	public Terrain(double xMin, double xMax, double y, int nbSegmentsPourApproximer, double gravite,
			double pixelsParMetre) {
		this.xMin = xMin;
		this.xMax = xMax;
		this.y = y;
		this.nbSegmentsPourApproximer = nbSegmentsPourApproximer;
		this.gravite = gravite;
		this.pixelsParMetre = pixelsParMetre;
		creerLaGeometrie();
	}

	/**
	 * 
	 */
	private void creerLaGeometrie() {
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
	public double evalFonction(double x) {
		double y;

		y = amplitude * Math.cos(x / periode) + 400;

		return (y);
	}

	/**
	 * 
	 * @param g2d Le contexte graphique
	 */
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = (Graphics2D) g2d.create();
		g2dCopie.draw(ligneBrisee);
		AffineTransform mat = new AffineTransform();
		mat.scale(pixelsParMetre, pixelsParMetre);
		mat.translate(-xMin, y);
	}

	/**
	 * 
	 * @return
	 */
	public double getPixelsParMetre() {
		return pixelsParMetre;
	}

	/**
	 * 
	 * @param pixelsParMetre
	 */
	public void setPixelsParMetre(double pixelsParMetre) {
		this.pixelsParMetre = pixelsParMetre;
	}

	/**
	 * 
	 * @return
	 */
	public double getxMin() {
		return xMin;
	}

	/**
	 * 
	 * @param xMin
	 */
	public void setxMin(double xMin) {
		this.xMin = xMin;
		creerLaGeometrie();
	}

	/**
	 * 
	 * @return
	 */
	public double getxMax() {
		return xMax;
	}

	/**
	 * 
	 * @param xMax
	 */
	public void setxMax(double xMax) {
		this.xMax = xMax;
		creerLaGeometrie();
	}

	/**
	 * 
	 * @return
	 */
	public double getY() {
		return y;
	}

	/**
	 * 
	 * @param y
	 */
	public void setY(double y) {
		this.y = y;
	}

	/**
	 * 
	 * @return
	 */
	public double getAmplitude() {
		return amplitude;
	}

	/**
	 * 
	 * @param amplitude
	 */
	public void setAmplitude(double amplitude) {
		this.amplitude = amplitude;
	}
}// fin classe
