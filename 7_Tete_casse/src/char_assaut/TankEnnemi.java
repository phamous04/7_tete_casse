package char_assaut;

import java.awt.geom.Rectangle2D;
import java.io.Serializable;

import interfaces.Dessinable;

/**
 * Classe qui représente le char d'assaut ennemi
 * 
 * @author Michel Vuu
 *
 */
public class TankEnnemi extends Tank implements Dessinable, Serializable {

	/**
	 * Constructeur
	 * 
	 * @param x              Position en x du char d'assaut
	 * @param y              Position en y du char d'assaut
	 * @param largeur        Largeur du char d'assaut
	 * @param hauteur        Hauteur du char d'assaut
	 * @param pointDeVie     Nombre de points de vie que le char d'assaut possède
	 * @param carburant      Niveau de carburant que le char d'assaut possède
	 * @param bouclier       Bouclier que le char d'assaut possède
	 * @param nbProjectile   Nombre de projectiles que le char d'assaut possède
	 * @param pixelsParMetre Facteur de mise à l'échelle
	 */
	public TankEnnemi(double x, double y, double largeur, double hauteur, int pointDeVie, int carburant, int bouclier,
			int nbProjectile, double pixelsParMetre) {
		super(x, y, largeur, hauteur, pointDeVie, carburant, bouclier, nbProjectile, pixelsParMetre);
		creerLaGeometrie();
	}

	/**
	 * 
	 */
	private void creerLaGeometrie() {
		tank = new Rectangle2D.Double(x, y, largeur, hauteur);
	}

	/**
	 * 
	 * @return 
	 */
	public int getPointDeVie() {
		return pointDeVie;
	}

	/**
	 * 
	 * @param pointDeVie
	 */
	public void setPointDeVie(int pointDeVie) {
		this.pointDeVie = pointDeVie;
	}
	/**
	 * 
	 */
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
