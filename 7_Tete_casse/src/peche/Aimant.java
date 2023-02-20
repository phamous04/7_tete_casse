package peche;

import moteurPhysique.SVector3d;

public class Aimant {

	private SVector3d position;
	private SVector3d champMag;

	public Aimant( SVector3d position,SVector3d champMag) {;
	this.position=position;
	this.champMag=champMag;

	}

	public SVector3d getPosition() {
		return position;
	}

	public void setPosition(SVector3d position) {
		this.position = position;
	}

	public SVector3d getChampMag() {
		return champMag;
	}

	public void setChampMag(SVector3d champMag) {
		this.champMag = champMag;
	}
}