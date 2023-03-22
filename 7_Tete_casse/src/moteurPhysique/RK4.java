package moteurPhysique;

/**
 * 
 * Classe représentant l'implémentation de l'algorithme Runge-Kutta d’ordre 4
 * (RK4).
 * 
 * @author Ismaïl Boukari
 *
 */
public class RK4 extends ObjectProperties {

	/**
	 * Pente (accélération) évaluée au début de l'interval.
	 */
	protected SVector3d k1;
	/**
	 * Pente (accélération) évaluée à la moitié de l'interval (utilise k1).
	 */
	protected SVector3d k2;
	/**
	 * Pente (accélération) évaluée à la moitié de l'interval (utilise k2).
	 */
	protected SVector3d k3;
	/**
	 * Pente (accélération) évaluée à la fin de l'interval (utilise k3).
	 */
	protected SVector3d k4;
	/**
	 * Pas de de temps ( pas de simulation )
	 */
	protected double dt;

	/**
	 * 
	 * Constructeur de la classe RK4.
	 * 
	 * @param position       La position de l'objet.
	 * @param vitesse        La vitesse de l'objet.
	 * @param acceleration   L'accélération de l'objet.
	 * @param sommeDesForces La somme des forces appliquées à l'objet.
	 * @param masse          La masse de l'objet.
	 * @param dt             Le pas de temps utilisé pour l'intégration.
	 */
	public RK4(SVector3d position, SVector3d vitesse, SVector3d acceleration, SVector3d sommeDesForces, float masse,
			double dt) {
		this.position = position;
		this.vitesse = vitesse;
		this.acceleration = acceleration;
		this.sommeDesForces = sommeDesForces;
		this.masse = masse;
		this.dt = dt;
	}// fin constructeur

	/**
	 * 
	 * Calcule l'accélération de l'objet en fonction de la somme des forces
	 * appliquées et de sa masse.
	 * 
	 * @param sommeDesForces La somme des forces appliquées à l'objet.
	 * @param masse          La masse de l'objet.
	 * @return La nouvelle accélération de l'objet.
	 */
	public SVector3d calculAccel(SVector3d sommeDesForces, float masse) {
		SVector3d nouvelleAccel = null;
		try {
			nouvelleAccel = MoteurPhysiqueMecanique.calculAcceleration(sommeDesForces, masse);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Erreur dans le calcul de l'acceleration");
		}// fin try catch
		return nouvelleAccel;
	}// fin methode

	/**
	 * 
	 * Calcule la nouvelle vitesse de l'objet en fonction du pas de temps, sa
	 * vitesse actuelle et son accélération actuelle.
	 * 
	 * @param dt           Le pas de temps utilisé pour le calcul.
	 * @param vitesse      La vitesse actuelle de l'objet.
	 * @param acceleration L'accélération actuelle de l'objet.
	 * @return La nouvelle vitesse de l'objet.
	 */
	public SVector3d calculVitesse(double dt, SVector3d vitesse, SVector3d acceleration) {
		SVector3d nouvelleVitesse = null;
		try {
			nouvelleVitesse = MoteurPhysiqueMecanique.calculVitesse(dt, vitesse, acceleration);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Erreur dans le calcul de l'acceleration");
		}// fin try catch
		return nouvelleVitesse;
	}// fin methode

	/**
	 * 
	 * Calcule la nouvelle position de l'objet en utilisant la vitesse actuelle et
	 * le pas de temps.
	 * 
	 * @param dt       le pas de temps pour le calcul.
	 * @param position la position actuelle de l'objet.
	 * @param vitesse  la vitesse actuelle de l'objet.
	 * @return la nouvelle position de l'objet.
	 */
	public SVector3d calculPos(double dt, SVector3d position, SVector3d vitesse) {
		SVector3d nouvellePos = null;
		try {

			nouvellePos = MoteurPhysiqueMecanique.calculPosition(dt, position, vitesse);

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Erreur dans le calcul de l'acceleration");
		}// fin try catch
		return nouvellePos;
	}// fin methode

	/**
	 * Fonction représentant la dérivée de la vitesse (accélération). Cette dernière
	 * calcul l'accélération de l'objet avec la somme des forces appliquée sur
	 * celui-ci.
	 * Cependant, cette méthode pourrait être redéfinie dans les sous-classes si la
	 * force dépend de la position, de la vitesse, de l'accélération ou d'autres
	 * facteurs.
	 * 
	 * @param dt           Le pas de temps pour le calcul.
	 * @param position     La position actuelle de l'objet.
	 * @param vitesse      La vitesse actuelle de l'objet.
	 * @param acceleration L'accélération actuelle de l'objet.
	 * @return La nouvelle accélération calculée a partir de la somme des forces.
	 */
	public SVector3d f(double dt, SVector3d position, SVector3d vitesse, SVector3d acceleration) {
		SVector3d nouvelAccel = calculAccel(this.sommeDesForces, this.masse);
		this.acceleration = nouvelAccel;
		return nouvelAccel;
	}// fin methode

	/**
	 * Méthode faisant une itération de l'algorithme RK4. Elle évalue les pentes
	 * k1,k2,k3,k4 et calcule la vitesse et la position à partir de ces dernières.
	 */
	public void step() {

		SVector3d vitesse_temp, pos_temp;
		this.k1 = f(0, this.position, this.vitesse, this.acceleration);
		vitesse_temp = this.vitesse.add(k1.multiply(dt / 2));
		pos_temp = this.position.add(vitesse_temp.multiply(dt / 2));
		this.k2 = f(dt / 2, pos_temp, vitesse_temp, this.acceleration);
		vitesse_temp = this.vitesse.add(k2.multiply(dt / 2));
		pos_temp = this.position.add(vitesse_temp.multiply(dt / 2));
		this.k3 = f(dt / 2, pos_temp, vitesse_temp, this.acceleration);
		vitesse_temp = this.vitesse.add(k3.multiply(dt));
		pos_temp = this.position.add(vitesse_temp.multiply(dt));
		this.k4 = f(dt, pos_temp, vitesse_temp, this.acceleration);

		this.vitesse = this.vitesse
				.add(k1.add(k2.multiply(2)).add(k3.multiply(2)).add(k4.multiply(4)).multiply(1.0 / 6).multiply(dt));
		this.position = this.position.add(vitesse.multiply(dt));
	}// fin methode

}// fin classe
