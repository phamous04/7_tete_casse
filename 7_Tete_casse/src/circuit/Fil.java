package circuit;

public class Fil {
	
	double courant;
	double potentiel;
	
	public Fil ( double courant, double potentiel) {
		this.courant=courant;
		this.potentiel=potentiel;
	}

	public double getCourant() {
		return courant;
	}

	public void setCourant(double courant) {
		this.courant = courant;
	}

	public double getPotentiel() {
		return potentiel;
	}

	public void setPotentiel(double potentiel) {
		this.potentiel = potentiel;
	}

}
