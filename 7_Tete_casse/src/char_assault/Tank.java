package char_assault;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

import interfaces.Dessinable;

public class Tank implements Dessinable{
	private int pointDeVie;
	private int carburant;
	private int bouclier;
	private int nbProjectile;

	private double x;
	private double y;
	private double largeur;
	private double hauteur;

	private Rectangle2D.Double tank = null;
	private double pixelsParMetre = 1;

	public Tank(double x, double y, double largeur, double hauteur, int pointDeVie, int carburant, int bouclier, int nbProjectile, double pixelsParMetre) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.pointDeVie = pointDeVie;
		this.carburant = carburant;
		this.bouclier = bouclier;
		this.nbProjectile = nbProjectile;
		creerLaGeometrie();
	}

	private void creerLaGeometrie() {
		tank = new Rectangle2D.Double(x, y , largeur, hauteur);
		
	}

	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = (Graphics2D) g2d.create();
		g2dCopie.draw(tank);
		
	}
	
}
