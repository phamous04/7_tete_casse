package char_assault;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;
import java.awt.geom.Path2D.Double;

public class Terrain {
	private double coeffFriction;
	private double gravite;
	private Double ligneBrisee;

	private int nbSegmentsPourApproximer;

	private double pixelsParMetre = 1;
	private double xMin;
	private double xMax;
	private double y;

	public Terrain(double xMin, double xMax,double y, int nbSegmentsPourApproximer, double coeffFriction, double gravite , double pixelsParMetre) {
		this.xMin = xMin;
		this.xMax = xMax;
		this.y = y;
		this.nbSegmentsPourApproximer = nbSegmentsPourApproximer;
		this.coeffFriction = coeffFriction;
		this.gravite = gravite;
		this.pixelsParMetre = pixelsParMetre;
		creerLaGeometrie();
	}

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
	private double evalFonction(double x) {
		double y;

		y = Math.cos((x / 3.75)) + 625;

		return (y);
	}

	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = (Graphics2D) g2d.create();
		g2dCopie.draw(ligneBrisee);
		AffineTransform mat = new AffineTransform();
		mat.scale(pixelsParMetre, pixelsParMetre);
		mat.translate(-xMin, y);
	}
}
