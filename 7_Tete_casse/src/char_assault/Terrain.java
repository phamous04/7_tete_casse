package char_assault;

import java.awt.Graphics2D;
import java.awt.geom.Path2D;
import java.awt.geom.Path2D.Double;

public class Terrain {
	private double coeffFriction;
	private double gravite;
	private Double ligneBrisee;
	private double xMin = 10;
	private int nbSegmentsPourApproximer = 300;
	private double xMax = 75;

	public Terrain(double coeffFriction, double gravite) {
		this.coeffFriction = coeffFriction;
		this.gravite = gravite;
		creerLaGeometrie();
	}

	private void creerLaGeometrie() {
		// TODO Auto-generated method stub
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

	private double evalFonction(double x) {
		double y;

		y = Math.cos(x / 3.75) + 17.5;

		return (y);
	}

	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = (Graphics2D) g2d.create();
			g2dCopie.draw(ligneBrisee);
	}
}
