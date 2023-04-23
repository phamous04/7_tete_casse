package peche;

import java.awt.geom.Rectangle2D;

import moteurPhysique.SVector3d;

/**
 * Classe Aimant représente l'aimant
 * 
 * @author Jason Yin
 *
 */
public class Aimant {
	/** Vecteur position */
	private SVector3d position;
	/** Charge électrique */
	private double charge;
	/** Rectangle fantome*/
	private Rectangle2D.Double aimant;
	/** Largeur de l'aimant*/
	private double largeur;
	/** Hauteur de l'aimant*/
	private double hauteur;

	/**
	 * Constructeur
	 * 
	 * @param position Vecteur position de l'aimant
	 * @param charge   Charge électrique de l'aimant
	 */
	public Aimant(SVector3d position, double charge) {
		this.position = position;
		this.charge = charge;
		creerLaGeometrie();
	}// fin constructeur

	/**
	 * Creer l'aimant
	 */
	private void creerLaGeometrie() {
		aimant = new Rectangle2D.Double(position.getX(), position.getY(), hauteur, largeur);
	}

	/**
	 * Retourne le rectangle fantome
	 * 
	 * @return Le rectangle fantome
	 */
	public Rectangle2D.Double getAimant() {
		return aimant;
	}// fin methode

	/**
	 * Modifie le rectangle fantome et recreer l'aimant avec le nouveau rectangle
	 * fantome
	 * 
	 * @param aimant Le rectangle fantome
	 */
	public void setAimant(Rectangle2D.Double aimant) {
		this.aimant = aimant;
	}// fin methode

	/**
	 * Retourne la largeur de l'aimant
	 * 
	 * @return La largeur de l'aimant
	 */
	public double getLargeur() {
		return largeur;
	}// fin methode

	/**
	 * Modifie la valeur de la largeur et recreer l'aimant avec la nouvelle largeur
	 * 
	 * @param largeur La largeur de l'aimant
	 */
	public void setLargeur(double largeur) {
		this.largeur = largeur;
	}// fin methode

	/**
	 * Retourne la hauteur de l'aimant
	 * 
	 * @return La hauteur de l'aimant
	 */
	public double getHauteur() {
		return hauteur;
	}// fin methode

	/**
	 * Modifie la valeur de la hauteur de l'aimant et recreer l'aimant avec la
	 * nouvelle hauteur
	 * 
	 * @param hauteur La hauteur de l'aimant
	 */
	public void setHauteur(double hauteur) {
		this.hauteur = hauteur;
	}// fin methode

	/**
	 * Retourne le vecteur position de l'aimant
	 * 
	 * @return Vecteur position de l'aimant
	 */
	public SVector3d getPosition() {
		return position;
	}// fin méthode

	/**
	 * Modifie la valeur de vecteur position de l'aimant
	 * 
	 * @param position Vecteur position
	 */
	public void setPosition(SVector3d position) {
		this.position = position;
	}// fin méthode

	/**
	 * Retourne le vecteur champ magnétique de l'aimant
	 * 
	 * @return Charge électrique de l'aimant
	 */
	public double getCharge() {
		return charge;
	}// fin méthode

	/**
	 * Modifie la valeur de la charge de l'aimant
	 * 
	 * @param charge Charge de l'aimant
	 */
	public void setCharge(double charge) {
		this.charge = charge;
	}// fin méthode
}// fin classe