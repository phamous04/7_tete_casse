package peche;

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


	/**
	 * Constructeur
	 * 
	 * @param position Vecteur position de l'aimant
	 * @param charge Charge électrique de l'aimant
	 */
	public Aimant(SVector3d position, double charge) {
		this.position = position;
		this.charge = charge;

	}// fin constructeur
	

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