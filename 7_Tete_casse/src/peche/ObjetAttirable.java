package peche;

import moteurPhysique.SVector3d;

public class ObjetAttirable {
	
	SVector3d position;
	SVector3d vitesseInit;
	double masse;
	double charge;
	
	public ObjetAttirable(SVector3d position, SVector3d vitesseInit,double masse,double charge) {
		this.position=position;
		this.vitesseInit=vitesseInit;
		this.masse=masse;
		this.charge=charge;
	}

	public SVector3d getPosition() {
		return position;
	}

	public void setPosition(SVector3d position) {
		this.position = position;
	}

	public SVector3d getVitesseInit() {
		return vitesseInit;
	}

	public void setVitesseInit(SVector3d vitesseInit) {
		this.vitesseInit = vitesseInit;
	}

	public double getMasse() {
		return masse;
	}

	public void setMasse(double masse) {
		this.masse = masse;
	}

	public double getCharge() {
		return charge;
	}

	public void setCharge(double charge) {
		this.charge = charge;
	}
	
	
	
}

