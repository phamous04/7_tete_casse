package char_assaut;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;
import java.awt.geom.Path2D.Double;
import java.io.Serializable;

public class Terrain implements Serializable {
	 /** Version de séralisation de la classe */
	 private static final long serialVersionUID = 1042L;

/**
 * La classe Terrain représente un terrain, qui peut être dessiné dans une
 * interface graphique.
 * 
 * @author Michel Vuu
 *
 */
public class Terrain {
	/** */
	private double gravite;
	/** Déclaration */
	private Double ligneBrisee;
	/** */
	private int nbSegmentsPourApproximer;
	/** Facteur de mise à l'échelle utilisé lors du dessin du bloc. */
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
	 * Creation de l'approximation de la courbe sous la forme d'un Path2D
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
	 * Permet de dessiner le terrain, sur le contexte graphique passe en parametre.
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
	 * Retourne la valeur de pixelsParMetre
	 * 
	 * @return Facteur de mise à l'échelle.
	 */
	public double getPixelsParMetre() {
		return pixelsParMetre;
	}

	/**
	 * Modifie la valeur du pixelsParMetre
	 * 
	 * @param pixelsParMetre Facteur de mise à l'échelle.
	 */
	public void setPixelsParMetre(double pixelsParMetre) {
		this.pixelsParMetre = pixelsParMetre;
	}

	/**
	 * Retourne la valeur de xMin
	 * 
	 * @return xMin
	 */
	public double getxMin() {
		return xMin;
	}

	/**
	 * Modifie la valeur de xMin et
	 * 
	 * @param xMin
	 */
	public void setxMin(double xMin) {
		this.xMin = xMin;
		creerLaGeometrie();
	}

	/**
	 * Retourne la valeur de xMax
	 * 
	 * @return La position maximale de la fonction en x
	 */
	public double getxMax() {
		return xMax;
	}

	/**
	 * Modifie la valeur de xMax 
	 * 
	 * @param xMax La position maximale de la fonction en x
	 */
	public void setxMax(double xMax) {
		this.xMax = xMax;
		creerLaGeometrie();
	}

	/**
	 * Retourne la valeur de y
	 * 
	 * @return La position en y de la fonction
	 */
	public double getY() {
		return y;
	}

	/**
	 * Modifie la valeur de y
	 * 
	 * @param y La position en y de la fonction
	 */
	public void setY(double y) {
		this.y = y;
	}

	/**
	 * Retourne la valeur de l'amplitude
	 * 
	 * @return L'amplitude de la fonction utilisée pour le terrain
	 */
	public double getAmplitude() {
		return amplitude;
	}

	/**
	 * Modifie la valeur de l'amplitude
	 * 
	 * @param amplitude L'amplitude de la fonction utilisée pour le terrain
	 */
	public void setAmplitude(double amplitude) {
		this.amplitude = amplitude;
	}
}// fin classe
