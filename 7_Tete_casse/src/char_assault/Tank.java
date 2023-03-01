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
	private double theta = 0;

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
		g2dCopie.rotate(theta,x,y);
		g2dCopie.fill(tank);
		
	}
	
	public void setAngleOfRotation(double theta) {
		 this.theta = theta;
	}

	public int getPointDeVie() {
		return pointDeVie;
	}

	public void setPointDeVie(int pointDeVie) {
		this.pointDeVie = pointDeVie;
	}

	public int getCarburant() {
		return carburant;
	}

	public void setCarburant(int carburant) {
		this.carburant = carburant;
	}

	public int getBouclier() {
		return bouclier;
	}

	public void setBouclier(int bouclier) {
		this.bouclier = bouclier;
	}

	public int getNbProjectile() {
		return nbProjectile;
	}

	public void setNbProjectile(int nbProjectile) {
		this.nbProjectile = nbProjectile;
	}

	public double getX() {
		return x;
	}

	public void setX(double x) {
		this.x = x;
		creerLaGeometrie();
	}

	public double getY() {
		return y;
	}

	public void setY(double y) {
		this.y = y;
		creerLaGeometrie();
	}

	public double getLargeur() {
		return largeur;
	}

	public void setLargeur(double largeur) {
		this.largeur = largeur;
		creerLaGeometrie();
	}

	public double getHauteur() {
		return hauteur;
	}

	public void setHauteur(double hauteur) {
		this.hauteur = hauteur;
		creerLaGeometrie();
	}


	public double getPixelsParMetre() {
		return pixelsParMetre;
	}

	public void setPixelsParMetre(double pixelsParMetre) {
		this.pixelsParMetre = pixelsParMetre;
	}
	
	
}
