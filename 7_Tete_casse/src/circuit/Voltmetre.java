package circuit;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.awt.geom.Rectangle2D;

import interfaces.Dessinable;
import interfaces.Selectionnable;
import outils.OutilsImage;

/**
 * La classe Voltmetre représente un voltmètre dans un circuit. Elle implémente
 * l'interface Selectionnable et Dessinable.
 * 
 * @author Tin Pham
 *
 */
public class Voltmetre implements Selectionnable, Dessinable {

	private int x;
	private int y;
	private int largeur;
	private int hauteur;
	private double potentiel;
	private Image voltmetre = null;
	private Rectangle2D voltFantome;
	private Rectangle2D rectangleDeSelection;
	private static final long serialVersionUID = 1L;

	/**
	 * Constructeur de la classe Voltmetre
	 * 
	 * @param x         la coordonnée x du coin supérieur gauche du voltmètre
	 * @param y         la coordonnée du coin supérieur gauche du voltmètre
	 * @param largeur   la largeur du voltmètre
	 * @param hauteur   la hauteur du voltmètre donnée y
	 * @param potentiel le potentiel dans le voltmètre
	 * @param image     le chemin d'accès à l'image du voltmètre
	 */
	public Voltmetre(int x, int y, int width, int height, double potentiel, String image) {
		this.x = x;
		this.y = y;
		this.largeur = width;
		this.hauteur = height;
		this.voltmetre = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
		this.voltFantome = new Rectangle2D.Double(this.x, this.y, largeur, hauteur);
		this.rectangleDeSelection = new Rectangle2D.Double(this.x - 5, this.y - 5, largeur + 10, hauteur + 10);
	}//Fin constructeur

	/**
	 * Cette méthode dessine le voltmètre. Elle prend en paramètre un objet "Graphics2D".
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		g2dPrive.drawImage(voltmetre, x, y, null);
	}//Fin méthode

	public double getPotentiel() {
		return potentiel;
	}

	/**
	 * Modifie la coordonnée x de l'angle supérieur gauche du voltmetre.
	 * 
	 * @param x la nouvelle coordonnée x de l'angle supérieur gauche du voltmetre
	 * 
	 */
	public void setX(int x) {
		this.x = x;
		this.voltFantome.setFrame(x, y, largeur, hauteur);
		this.rectangleDeSelection.setFrame(x - 5, y - 5, largeur + 10, hauteur + 10);
	}// Fin méthode

	/**
	 * Modifie la coordonnée y de l'angle supérieur gauche du voltmetre.
	 * 
	 * @param y la nouvelle coordonnée x de l'angle supérieur gauche du voltmetre
	 * 
	 */
	public void setY(int y) {
		this.y = y;
		this.voltFantome.setFrame(x, y, largeur, hauteur);
		this.rectangleDeSelection.setFrame(x - 5, y - 5, largeur + 10, hauteur + 10);
	}// Fin méthode

	/**
	 *
	 * Cette méthode retourne si le voltmètre contient le point (xPix, yPix). Elle
	 * prend en paramètre les coordonnées du point en pixels.
	 */
	@Override
	public boolean contient(double xPix, double yPix) {

		return voltFantome.contains(xPix, yPix);
	}// Fin méthode
}//Fin classe
