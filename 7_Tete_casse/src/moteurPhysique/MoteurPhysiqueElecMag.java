package moteurPhysique;

import peche.Aimant;
import peche.ObjetAttirable;

/**
 * Cette classe regroupera les calculs physiques lié au notions d'électricité
 * et de magnétisme lié au divers jeux
 * @author Jason Yin
 *
 */

public class MoteurPhysiqueElecMag {
	
	private static final double EPSILON = 1e-10;
	
	/**
	 * Calcul et retourne la vitesse d'une particule entre deux plaques chargés électriquement et 
	 * un champ magnétique
	 * @param champMag le champs magnétique en Z
	 * @param champElec le champ magnétiqeu en Y
	 * @param charge charge de la particule
	 * @return la vitesse de la particule
	 */
	public static SVector3d calculSelecteurDeVitesse(SVector3d champMag,SVector3d champElec,double charge) {
		SVector3d vitesse;
		if(charge<EPSILON) {
			vitesse=(champMag.cross(champElec)).multiply(-1);
		}else if(charge>EPSILON) {
			vitesse = champMag.cross(champElec);
		}else{
			vitesse= new SVector3d(0,0,0);
		}
		return vitesse;
		
	}
	
	public static double calculResSerie() {
		return 0;
	}
	public static double calculAmpereCircuit() {
		return 0;
	}
	public static double calculVoltCircuit() {
		return 0;
	}
	
	public static SVector3d calculAttractMagnetique(Aimant aimant, ObjetAttirable objet) {
		return((objet.getVitesseInit().cross(aimant.getChampMag()).multiply(objet.getCharge())));
	}
		
		
}
