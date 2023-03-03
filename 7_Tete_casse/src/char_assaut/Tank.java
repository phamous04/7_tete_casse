package char_assaut;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;

import interfaces.Dessinable;

/**
 * 
 * @author Michel Vuu
 *
 */
public class Tank implements Dessinable {
	/** */

public class Tank implements Dessinable,Serializable {
	


	private int pointDeVie;
	/** */
	private int carburant;
	/** */
	private int bouclier;
	/** */
	private int nbProjectile;
	/** */
	private double x;
	/** */
	private double y;
	/** */
	private double largeur;
	/** */
	private double hauteur;

	/** */
	private Rectangle2D.Double tank = null;
	/** */
	private double pixelsParMetre = 1;
	/** */
	private double theta = 0;

	/**
	 * 
	 * @param x
	 * @param y
	 * @param largeur
	 * @param hauteur
	 * @param pointDeVie
	 * @param carburant
	 * @param bouclier
	 * @param nbProjectile
	 * @param pixelsParMetre
	 */
	public Tank(double x, double y, double largeur, double hauteur, int pointDeVie, int carburant, int bouclier,
			int nbProjectile, double pixelsParMetre) {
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

	/**
	 * 
	 */
	private void creerLaGeometrie() {
		tank = new Rectangle2D.Double(x, y, largeur, hauteur);

	}

	/**
	 * 
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = (Graphics2D) g2d.create();
		g2dCopie.rotate(theta, x, y);
		g2dCopie.fill(tank);

	}

	/**
	 * 
	 * @param theta
	 */
	public void setAngleOfRotation(double theta) {
		this.theta = theta;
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
	 * @return
	 */
	public int getCarburant() {
		return carburant;
	}

	/**
	 * 
	 * @param carburant
	 */
	public void setCarburant(int carburant) {
		this.carburant = carburant;
	}

	/**
	 * 
	 * @return
	 */
	public int getBouclier() {
		return bouclier;
	}

	/**
	 * 
	 * @param bouclier
	 */
	public void setBouclier(int bouclier) {
		this.bouclier = bouclier;
	}

	/**
	 * 
	 * @return
	 */
	public int getNbProjectile() {
		return nbProjectile;
	}

	/**
	 * 
	 * @param nbProjectile
	 */
	public void setNbProjectile(int nbProjectile) {
		this.nbProjectile = nbProjectile;
	}

	/**
	 * 
	 * @return
	 */
	public double getX() {
		return x;
	}

	/**
	 * 
	 * @param x
	 */
	public void setX(double x) {
		this.x = x;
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
		creerLaGeometrie();
	}

	/**
	 * 
	 * @return
	 */
	public double getLargeur() {
		return largeur;
	}

	/**
	 * 
	 * @param largeur
	 */
	public void setLargeur(double largeur) {
		this.largeur = largeur;
		creerLaGeometrie();
	}

	/**
	 * 
	 * @return
	 */
	public double getHauteur() {
		return hauteur;
	}

	/**
	 * 
	 * @param hauteur
	 */
	public void setHauteur(double hauteur) {
		this.hauteur = hauteur;
		creerLaGeometrie();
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

}
