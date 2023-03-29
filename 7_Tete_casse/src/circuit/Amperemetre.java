package circuit;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.awt.geom.Rectangle2D;

import interfaces.Dessinable;
import interfaces.Selectionnable;
import outils.OutilsImage;

/**
 * La classe Amperemetre représente un ampèremètre dans un circuit. Elle
 * implémente l'interface Selectionnable et Dessinable.
 * 
 * @author Tin Pham
 *
 */
public class Amperemetre implements Selectionnable, Dessinable {

	private int x;
	private int y;
	private int largeur;
	private int hauteur;
	private double courant;
	private Image amperemetre = null;
	private Rectangle2D ampeFantome;
	private Rectangle2D rectangleDeSelection;
	private boolean selectionne = false;
	private static final long serialVersionUID = 1L;

	/**
	 * Constructeur de la classe Amperemetre
	 * 
	 *@param x          la coordonnée x du coin supérieur gauche de l'ampèremètre
	 * @param y          la coordonnée du coin supérieur gauche de l'ampèremètre
	 * @param largeur    la largeur de l'ampèremètre
	 * @param hauteur    la hauteur de l'ampèremètre donnée y
	 * @param courant    le courant dans l'ampèremètre
	 * @param image      le chemin d'accès à l'image de l'ampèremètre
	 */
	public Amperemetre(int x, int y, int largeur, int hauteur, double courant, String image) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.amperemetre = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
		this.ampeFantome = new Rectangle2D.Double(this.x, this.y, largeur, hauteur);
		this.rectangleDeSelection = new Rectangle2D.Double(this.x - 5, this.y - 5, largeur + 10, hauteur + 10);
	}//Fin constructeur

	/**
	 * Cette méthode dessine l'ampèremètre. Elle prend en paramètre un objet "Graphics2D".
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		g2dPrive.drawImage(amperemetre, x, y, null);

		if (selectionne) {
			g2dPrive.setColor(Color.yellow);
			g2dPrive.setStroke(new BasicStroke(5));
			g2dPrive.draw(rectangleDeSelection);
		}//Fin si
	}//Fin méthode

	public double getCourant() {
		return courant;
	}

	/**
	 * Modifie la coordonnée x de l'angle supérieur gauche de l'amperemetre.
	 * 
	 * @param x la nouvelle coordonnée x de l'angle supérieur gauche de
	 *          l'amperemetre
	 * 
	 */
	public void setX(int x) {
		this.x = x;
		this.ampeFantome.setFrame(x, y, largeur, hauteur);
		this.rectangleDeSelection.setFrame(x - 5, y - 5, largeur + 10, hauteur + 10);
	}// Fin méthode

	/**
	 * Modifie la coordonnée y de l'angle supérieur gauche de l'amperemetre.
	 * 
	 * @param y la nouvelle coordonnée x de l'angle supérieur gauche de
	 *          l'amperemetre
	 * 
	 */
	public void setY(int y) {
		this.y = y;
		this.ampeFantome.setFrame(x, y, largeur, hauteur);
		this.rectangleDeSelection.setFrame(x - 5, y - 5, largeur + 10, hauteur + 10);
	}// Fin méthode

	/**
	 *
	 * Cette méthode retourne si l'ampèremètre contient le point (xPix, yPix). Elle prend
	 * en paramètre les coordonnées du point en pixels.
	 */
	@Override
	public boolean contient(double xPix, double yPix) {

		return ampeFantome.contains(xPix, yPix);
	}//Fin méthode
}//Fin classe