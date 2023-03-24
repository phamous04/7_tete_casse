package moteurPhysique;

import peche.Aimant;
import peche.ObjetAttirable;

/**
 * Cette classe regroupera les calculs physiques lié au notions d'électricité
 * et de magnétisme lié au divers jeux
 * 
 * @author Jason Yin
 *
 */

public class MoteurPhysiqueElecMag {

	private static final double EPSILON = 1e-10;

	/**
	 * Calcul et retourne la vitesse d'une particule entre deux plaques chargés
	 * électriquement et
	 * un champ magnétique
	 * 
	 * @param champMag  Le champs magnétique en Z
	 * @param champElec Le champ magnétiqeu en Y
	 * @param charge    Charge de la particule
	 * @return La vitesse de la particule
	 */
	public static SVector3d calculSelecteurDeVitesse(SVector3d champMag, SVector3d champElec, double charge) {
		SVector3d vitesse;
		
		vitesse = champElec.multiply(charge);

		return vitesse;
	}// fin méthode

	// /**
	//  * Calcul et retourne la vitesse d'une particule entre deux plaques chargés
	//  * électriquement et
	//  * un champ magnétique
	//  * 
	//  * @param champMag  Le champs magnétique en Z
	//  * @param champElec Le champ magnétiqeu en Y
	//  * @param charge    Charge de la particule
	//  * @return La vitesse de la particule
	//  */
	// public static SVector3d calculSelecteurDeVitesse(SVector3d champMag, SVector3d champElec, double charge) {
	// 	SVector3d vitesse;
	// 	if (charge < EPSILON) {
	// 		vitesse = (champMag.cross(champElec)).multiply(-1);
	// 	} // fin if
	// 	else if (charge > EPSILON) {
	// 		vitesse = champMag.cross(champElec);
	// 	} // fin else if
	// 	else {
	// 		vitesse = new SVector3d(0, 0, 0);
	// 	} // fin else
	// 	return vitesse;
	// }// fin méthode

	/**
	 * Calcul et retourne la résistance équivalente de plusieurs résisteurs
	 * identiques
	 * 
	 * @param nbRes      Le nombre de résisteurs identiques
	 * @param resistance Valeur de la résistance
	 * @return La résistance équivalente
	 */
	public static double calculResSerie(double nbRes, double resistance) {
		return nbRes * resistance;
	}// fin méthode

	/**
	 * Calcul et retourne le courant qui traverse le circuit en série
	 * 
	 * @param voltSource L'électromotance de la source
	 * @param resEq      Résistance équivalente du circuit
	 * @return Le courant qui traverse le circuit
	 */
	public static double calculAmpereCircuit(double voltSource, double resEq) {
		return voltSource / resEq;
	}// fin méthode

	/**
	 * Calcul et retourne la force magnétique sur un objet
	 * 
	 * @param aimant Aimant qui exerce une force sur un objet
	 * @param objet  L'objet qui reçoit la force
	 * @return La force magnétique sur un objet
	 */
	public static SVector3d calculAttractMagnetique(Aimant aimant, ObjetAttirable objet) {
		return ((objet.getVitesseInit().cross(aimant.getChampMag()).multiply(objet.getCharge())));
	}// fin méthode

}
