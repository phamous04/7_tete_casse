package circuit;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;

import interfaces.Selectionnable;
import outils.OutilsImage;

public class Resistance extends Fil implements Selectionnable {

	private double resistance;
	/** */
	private int x;
	/** */
	private int y;
	/** */
	private int largeur;
	/** */
	private int hauteur;
	
	private Image resistor = null;

	/**
	 * @param x
	 * @param y
	 * @param largeur
	 * @param hauteur
	 * @param courant
	 * @param potentiel
	 * @param resistance
	 * @param image 
	 */
	public Resistance(int x, int y, int largeur, int hauteur, double courant, double potentiel,
			double resistance, String image) {
		super(courant, potentiel);
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.resistance = resistance;
		this.resistor = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);

		creerLaGeometrie();
	}

	/**
	 * 
	 */
	private void creerLaGeometrie() {

	}

	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		AffineTransform mat = new AffineTransform();
		g2dPrive.drawImage(resistor, x, y, null);
		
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

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public double getLargeur() {
		return largeur;
	}

	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}

	public double getHauteur() {
		return hauteur;
	}

	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}
	
	

	
}
