package circuit;

public class Resistance extends Fil{
	
	double resistance;

	public Resistance(double courant, double potentiel, double resistance) {
		super(courant, potentiel);
		this.resistance=resistance;
	}

	public double getResistance() {
		return resistance;
	}

	public void setResistance(double resistance) {
		this.resistance = resistance;
	}

}
