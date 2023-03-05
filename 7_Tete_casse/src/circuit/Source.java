package circuit;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;

import interfaces.Selectionnable;
import outils.OutilsImage;

public class Source extends Fil implements Selectionnable {

	/** */
	private int x;
	/** */
	private int y;
	/** */
	private int largeur;
	/** */
	private int hauteur;
	
	private Image source;

	/**
	 * @param x
	 * @param y
	 * @param largeur
	 * @param hauteur
	 * @param courant
	 * @param potentiel
	 */
	public Source(int x, int y, int largeur, int hauteur, double courant, double potentiel, String image) {
		super(courant, potentiel);
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.source = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
		
	}

	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		AffineTransform mat = new AffineTransform();
		g2dPrive.drawImage(source, x, y, null);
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

	public int getLargeur() {
		return largeur;
	}

	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}

	public int getHauteur() {
		return hauteur;
	}

	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}
	
}
