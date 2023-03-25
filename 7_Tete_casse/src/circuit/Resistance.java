package circuit;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.Rectangle2D;

import interfaces.Selectionnable;
import outils.OutilsImage;

/**
 * La classe Resistance représente une résistance dans un circuit. Elle hérite
 * de la classe Fil et implémentel'interface Selectionnable.
 * 
 * @author Tin Pham
 *
 */
public class Resistance extends Fil implements Selectionnable {

	/** La résistance de la résistance */
	private TypeResistance resistance;
	/** La coordonnée x du coin supérieur gauche de la résistance */
	private int x;
	/** La coordonnée y du coin supérieur gauche de la résistance */
	private int y;
	/** La largeur de la résistance */
	private int largeur;
	/** La hauteur de la résistance */
	private int hauteur;
	/** L'image du resistor */
	private Image resistor = null;
	/** */
	private Rectangle2D resFantome;

	/**
	 * Constructeur de la classe Resistance.
	 *
	 * @param x          la coordonnée x du coin supérieur gauche de la résistance
	 * @param y          la coordonnée y du coin supérieur gauche de la résistance
	 * @param largeur    la largeur de la résistance
	 * @param hauteur    la hauteur de la résistance
	 * @param courant    le courant dans la résistance
	 * @param potentiel  le potentiel de la résistance
	 * @param resistance la résistance de la résistance
	 * @param image      le chemin d'accès à l'image de la résistance
	 */
	public Resistance(int x, int y, int largeur, int hauteur, double courant, double potentiel, TypeResistance resistance,
			String image) {
		super(courant, potentiel);
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.resistance = resistance;
		this.resFantome = new Rectangle2D.Double(this.x, this.y, largeur, hauteur);
		this.resistor = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);

	} //Fin constructeur

	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		g2dPrive.drawImage(resistor, x, y, null);

	}

	/**
	 * Cette méthode retourne la résistance de la résistance.
	 *
	 * @return la résistance de la résistance
	 */
	public TypeResistance getResistance() {
		return resistance;
	}//Fin méthode

	/**
	 * Cette méthode modifie la résistance de la résistance.
	 *
	 * @param resistance la nouvelle résistance de la résistance
	 */
	public void setResistance(TypeResistance resistance) {
		this.resistance = resistance;
	}//Fin méthode

	/**
	 * Cette méthode retourne la coordonnée x du coin supérieur gauche de la
	 * résistance.
	 *
	 * @return la coordonnée x du coin supérieur gauche de la résistance
	 */
	public double getX() {
		return x;
	}//Fin méthode

	/**
	 * Modifie la coordonnée x de l'angle supérieur gauche de la résistance.
	 * 
	 * @param x la nouvelle coordonnée x de l'angle supérieur gauche de la
	 *          résistance
	 */
	public void setX(int x) {
		this.x = x;
		
		this.resFantome.setFrame(x, y, largeur, hauteur);
	}//Fin méthode

	/**
	 * Retourne la coordonnée y de l'angle supérieur gauche de la résistance.
	 * 
	 * @return la coordonnée y de l'angle supérieur gauche de la résistance
	 */
	public double getY() {
		return y;
	}//Fin méthode

	/**
	 * Modifie la coordonnée y de l'angle supérieur gauche de la résistance.
	 * 
	 * @param y la nouvelle coordonnée y de l'angle supérieur gauche de la
	 *          résistance
	 */
	public void setY(int y) {
		this.y = y;
		
		this.resFantome.setFrame(x, y, largeur, hauteur);
	}//Fin méthode

	/**
	 * Retourne la largeur de la résistance.
	 * 
	 * @return largeur la largeur de la résistance
	 */
	public double getLargeur() {
		return largeur;
	}//Fin méthode

	/**
	 * Modifie la largeur de la résistance.
	 * 
	 * @param largeur la nouvelle largeur de la résistance
	 */
	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}//Fin méthode

	/**
	 * Retourne la hauteur de la résistance.
	 * 
	 * @return la hauteur de la résistance
	 */
	public double getHauteur() {
		return hauteur;
	}//Fin méthode

	/**
	 * Modifie la hauteur de la résistance.
	 * 
	 * @param hauteur la nouvelle hauteur de la résistance
	 */
	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}//Fin méthode
	
	
	/**
	 *
	 * Cette méthode retourne si le fil contient le point (xPix, yPix). Elle prend
	 * en paramètre les coordonnées du point en pixels.
	 */
	@Override
	public boolean contient(double xPix, double yPix) {

		return resFantome.contains(xPix, yPix);
	}//Fin méthode

}
