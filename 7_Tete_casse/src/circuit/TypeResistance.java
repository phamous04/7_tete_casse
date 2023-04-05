package circuit;

/**
 * L'énumération TypeResistance représente différents types de résistance.
 * Chaque type de résistance a un niveau de résistance.
 * 
 * @author Michel Vuu
 * @author Tin Pham
 *
 */
public enum TypeResistance {

	//Michel Vuu
	RES_AMPOULE(1.0),RES_FAIBLE(2.0), RES_MOYEN(5.0), RES_FORT(10.0),RES_NUL(0);
	
	/**
	 * Constructeur de TypeResistance
	 * 
	 * @param resistance la résistance
	 */
	//Tin Pham
	private TypeResistance(double resistance) {
		this.resistance = resistance;
	}//Fin constructeur
	
	//Tin Pham
	public double getResistance() {
		return resistance;
	}

	private final double resistance;
}//Fin classe
