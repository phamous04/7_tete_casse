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
	/** Vecteur champ magnétique */
	private SVector3d champMag;

	/**
	 * Constructeur
	 * 
	 * @param position Vecteur position de l'aimant
	 * @param champMag Vecteur champ magnétique de l'aimant
	 */
	public Aimant(SVector3d position, SVector3d champMag) {
		this.position = position;
		this.champMag = champMag;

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
	 * @return Vecteur champ magnétique de l'aimant
	 */
	public SVector3d getChampMag() {
		return champMag;
	}// fin méthode

	/**
	 * Modifie la valeur du vecteur champ magnétique de l'aimant
	 * 
	 * @param champMag Vecteur champ magnétique
	 */
	public void setChampMag(SVector3d champMag) {
		this.champMag = champMag;
	}// fin méthode
}// fin classe