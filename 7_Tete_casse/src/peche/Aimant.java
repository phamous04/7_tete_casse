package peche;

import java.awt.geom.Rectangle2D;

import moteurPhysique.SVector3d;

/**
 * Classe Aimant représente l'aimant
 * 
 * @author Jason Yin
 * @author Tin Pham
 *
 */
public class Aimant {
	/** Vecteur position */
	private SVector3d position;
	/** Position de l'aimant en x */
	private double x;
	/** Position de l'aimant en y */
	private double y;
	/** Charge électrique */
	private double charge;
	/** Rectangle fantome */
	private Rectangle2D.Double aimant;
	/** Largeur de l'aimant */
	private double largeur;
	/** Hauteur de l'aimant */
	private double hauteur;

	/**
	 * Constructeur
	 * 
	 * @param position Vecteur position de l'aimant
	 * @param charge   Charge électrique de l'aimant
	 */
	// Jason Yin
	public Aimant(SVector3d position, double charge) {
		this.position = position;
		this.charge = charge;
		creerLaGeometrie();
	}// fin constructeur

	/**
	 * Creer l'aimant
	 */
	// Jason Yin
	private void creerLaGeometrie() {
		aimant = new Rectangle2D.Double(position.getX(), position.getY(), hauteur, largeur);
	}

	/**
	 * Retourne le rectangle fantome
	 * 
	 * @return Le rectangle fantome
	 */
	// Jason Yin
	public Rectangle2D.Double getAimant() {
		return aimant;
	}// fin methode

	/**
	 * Modifie le rectangle fantome et recreer l'aimant avec le nouveau rectangle
	 * fantome
	 * 
	 * @param aimant Le rectangle fantome
	 */
	// Jason Yin
	public void setAimant(Rectangle2D.Double aimant) {
		this.aimant = aimant;
	}// fin methode

	/**
	 * Retourne la largeur de l'aimant
	 * 
	 * @return La largeur de l'aimant
	 */
	// Jason Yin
	public double getLargeur() {
		return largeur;
	}// fin methode

	/**
	 * Modifie la valeur de la largeur et recreer l'aimant avec la nouvelle largeur
	 * 
	 * @param largeur La largeur de l'aimant
	 */
	// Jason Yin
	public void setLargeur(double largeur) {
		this.largeur = largeur;
	}// fin methode

	/**
	 * Retourne la hauteur de l'aimant
	 * 
	 * @return La hauteur de l'aimant
	 */
	// Jason Yin
	public double getHauteur() {
		return hauteur;
	}// fin methode

	/**
	 * Modifie la valeur de la hauteur de l'aimant et recreer l'aimant avec la
	 * nouvelle hauteur
	 * 
	 * @param hauteur La hauteur de l'aimant
	 */
	// Jason Yin
	public void setHauteur(double hauteur) {
		this.hauteur = hauteur;
	}// fin methode

	/**
	 * Retourne le vecteur position de l'aimant
	 * 
	 * @return Vecteur position de l'aimant
	 */
	// Jason Yin
	public SVector3d getPosition() {
		return position;
	}// fin méthode

	/**
	 * Retourne le x de l'aimant
	 * 
	 * @return Le x de l'aimant
	 */
	// Jason Yin
	public double getX() {
		return position.getX();
	}// fin methode

	/**
	 * Modifie la valeur de x de l'aimant et recreer le poisson avec la nouvelle
	 * valeur de x
	 * 
	 * @param x Le x de l'aimant
	 */
	// Jason Yin
	public void setX(double x) {
		this.x = x;
		this.position = new SVector3d(x, position.getY(), 0);
	}// fin methode

	/**
	 * Retourne le y de l'aimant
	 * 
	 * @return Le y de l'aimant
	 */
	// Jason Yin
	public double getY() {
		return position.getY();
	}// fin methode

	/**
	 * Modifie la valeur de y de l'aimant et recreer le poisson avec la nouvelle
	 * valeur de y
	 * 
	 * @param y Le y de l'aimant
	 */
	// Jason Yin
	public void setY(double y) {
		this.y = y;
		this.position = new SVector3d(position.getX(), y, 0);
	}// fin methode

	/**
	 * Modifie la valeur de vecteur position de l'aimant
	 * 
	 * @param position Vecteur position
	 */
	// Jason Yin
	public void setPosition(SVector3d position) {
		this.position = position;
	}// fin méthode

	/**
	 * Retourne le vecteur champ magnétique de l'aimant
	 * 
	 * @return Charge électrique de l'aimant
	 */
	// Jason Yin
	public double getCharge() {
		return charge;
	}// fin méthode

	/**
	 * Modifie la valeur de la charge de l'aimant
	 * 
	 * @param charge Charge de l'aimant
	 */
	// Jason Yin
	public void setCharge(double charge) {
		this.charge = charge;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en appliquant un déplacement vertical
	 * 
	 * @param deplacement Le déplacement de l'aimant
	 */
	// Tin Pham
	public void deplacement(double deplacement) {
		y = position.getY();
		this.y += deplacement;
		position = new SVector3d(position.getX(), y, 0);
	}// fin methode
}// fin classe