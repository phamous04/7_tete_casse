package moteurPhysique;

/**
 * Classe qui créer un projectile qui testera la fonctionnalité de l'algortithme rk4
 * @author Jason Yin
 *
 */

public class ProjectileATester extends RK4 {

	SVector3d position;
	SVector3d vitesse;
	SVector3d acceleration;
	SVector3d sommeDesForce;
	float masse;
	public ProjectileATester(SVector3d position, SVector3d vitesse, SVector3d acceleration, SVector3d sommeDesForce, float masse) {
		super(position, vitesse, acceleration, sommeDesForce,masse);
	}
	public SVector3d getPosition() {
		return position;
	}
	public void setPosition(SVector3d position) {
		this.position = position;
	}
	public SVector3d getVitesse() {
		return vitesse;
	}
	public void setVitesse(SVector3d vitesse) {
		this.vitesse = vitesse;
	}
	public SVector3d getAcceleration() {
		return acceleration;
	}
	public void setAcceleration(SVector3d acceleration) {
		this.acceleration = acceleration;
	}
	public SVector3d getSommeDesForce() {
		return sommeDesForce;
	}
	public void setSommeDesForce(SVector3d sommeDesForce) {
		this.sommeDesForce = sommeDesForce;
	}
	public float getMasse() {
		return masse;
	}
	public void setMasse(float masse) {
		this.masse = masse;
	}
	
}