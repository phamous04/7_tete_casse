package circuit;

import java.awt.Graphics2D;

import interfaces.Selectionnable;

public class Resistance extends Fil implements Selectionnable {

	private double resistance;
	/** */
	private double x;
	/** */
	private double y;
	/** */
	private double largeur;
	/** */
	private double hauteur;

	/**
	 * @param x
	 * @param y
	 * @param largeur
	 * @param hauteur
	 * @param courant
	 * @param potentiel
	 * @param resistance
	 */
	public Resistance(double x, double y, double largeur, double hauteur, double courant, double potentiel,
			double resistance) {
		super(courant, potentiel);
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.resistance = resistance;

		creerLaGeometrie();
	}

	/**
	 * 
	 */
	private void creerLaGeometrie() {

	}

	@Override
	public void dessiner(Graphics2D g2d) {

	}

	/**
	 * @return
	 */
	public double getResistance() {
		return resistance;
	}

	/**
	 * @param resistance
	 */
	public void setResistance(double resistance) {
		this.resistance = resistance;
	}

}
