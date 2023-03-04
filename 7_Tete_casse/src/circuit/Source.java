package circuit;

import java.awt.Graphics2D;

import interfaces.Selectionnable;

public class Source extends Fil implements Selectionnable {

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
	 */
	public Source(double x, double y, double largeur, double hauteur, double courant, double potentiel) {
		super(courant, potentiel);
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;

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
}
