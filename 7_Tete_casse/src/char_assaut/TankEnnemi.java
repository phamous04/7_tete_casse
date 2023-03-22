package char_assaut;

import java.awt.geom.Rectangle2D;
import java.io.Serializable;

import interfaces.Dessinable;

public class TankEnnemi extends Tank implements Dessinable, Serializable {
	/** Nombre de points de vie du char d'assaut */
	private int pointDeVie;
	/** Niveau de carburant que contient le char d'assaut */
	private int carburant=100;
	/** Nombre de points de bouclier du char d'assaut */
	private int bouclier;
	/** Nombre de projectiles que le char d'assaut possède */
	private int nbProjectile;
	/** Position en x du char d'assaut */
	private double x;
	/** Position en y du char d'assaut */
	private double y;
	/** Largeur du char d'assaut */
	private double largeur;
	/** Longueur du char d'assaut */
	private double hauteur;
	/** Initiation du char d'assaut */
	private Rectangle2D.Double tank = null;
	/** Facteur de mise à l'échelle utilisé lors du dessin du char d'assaut. */
	private double pixelsParMetre = 1;
	/** L'angle de rotation lié au déplacement du char d'assaut */
	private double theta = 0;

	public TankEnnemi(double x, double y, double largeur, double hauteur, int pointDeVie, int carburant, int bouclier, int nbProjectile, double pixelsParMetre) {
		super(x, y, largeur, hauteur, pointDeVie, carburant, bouclier, nbProjectile, pixelsParMetre);
		creerLaGeometrie();
	}

	private void creerLaGeometrie() {
		tank = new Rectangle2D.Double(x, y, largeur, hauteur);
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
	}

	public double getY() {
		return y;
	}

	public void setY(double y) {
		this.y = y;
	}

	public double getLargeur() {
		return largeur;
	}

	public void setLargeur(double largeur) {
		this.largeur = largeur;
	}

	public double getHauteur() {
		return hauteur;
	}

	public void setHauteur(double hauteur) {
		this.hauteur = hauteur;
	}

	public Rectangle2D.Double getTank() {
		return tank;
	}

	public void setTank(Rectangle2D.Double tank) {
		this.tank = tank;
	}

	public double getPixelsParMetre() {
		return pixelsParMetre;
	}

	public void setPixelsParMetre(double pixelsParMetre) {
		this.pixelsParMetre = pixelsParMetre;
	}

	public double getTheta() {
		return theta;
	}

	public void setTheta(double theta) {
		this.theta = theta;
	}
	
}
