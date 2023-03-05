package char_assaut;

import moteurPhysique.*;


public class BouletDeCanon extends RK4{

	public BouletDeCanon(SVector3d position, SVector3d vitesse, SVector3d acceleration, SVector3d sommeDesForce,
			float masse, double dt) {
		super(position, vitesse, acceleration, sommeDesForce, masse, dt);
		// TODO Auto-generated constructor stub
	}// fin constructeur
	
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
	public SVector3d getSommeDesForces() {
		return sommeDesForces;
	}
	public void setSommeDesForces(SVector3d sommeDesForce) {
		this.sommeDesForces = sommeDesForce;
	}
	public float getMasse() {
		return masse;
	}
	public void setMasse(float masse) {
		this.masse = masse;
	}
	
	

}
