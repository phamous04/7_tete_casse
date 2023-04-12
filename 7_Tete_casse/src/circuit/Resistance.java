package circuit;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.awt.geom.Area;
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
	private Rectangle2D.Double resFantome;
	private Rectangle2D.Double rectangleDeSelection;
	
	/**
	 * Constructeur de la classe Resistance.
	 *
	 * @param x          la coordonnée x du coin supérieur gauche de la résistance
	 * @param y          la coor du coin supérieur gauche de la résistance
	 * @param largeur    la largeur de la résistance
	 * @param hauteur    la hauteur de la résistancedonnée y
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
		this.resFantome = new Rectangle2D.Double(this.x, this.y, largeur, hauteur);
		this.rectangleDeSelection = new Rectangle2D.Double(this.x-5, this.y-5, largeur+10, hauteur+10);
		this.resistor = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
		this.setOrigine(new Point(x,y-25));
		this.setDestination(new Point(x+50,y-25));
		setResistanceType(resistance);
	} //Fin constructeur
	
	
	/**
	 * Cette méthode dessine la résistance. Elle prend en paramètre un objet "Graphics2D".
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		g2dPrive.drawImage(resistor, x, y, null);

		if (selectionne) {
			g2dPrive.setColor(Color.yellow);
			g2dPrive.setStroke(new BasicStroke(5));
			g2dPrive.draw(rectangleDeSelection);
			g2dPrive.setColor(Color.GREEN);
			g2dPrive.drawString("dV = " + String.format("%." + 3 + "f", courant*getResistanceType().getResistance()) + " volt(s)", (int)(x+largeur/2-15), (int)(y+hauteur/2-15));
			g2dPrive.drawString("I = " + String.format("%." + 3 + "f", courant) + " ampère(s)", (int)(x+largeur/2-15), (int)(y+hauteur/2-35));
		}
		
	}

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
		this.rectangleDeSelection.setFrame(x-5, y-5, largeur+10, hauteur+10);
		this.getOrigine().setLocation(x, getOrigine().getY());
		this.getDestination().setLocation(x+50, getDestination().getY());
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
		this.rectangleDeSelection.setFrame(x-5, y-5, largeur+10, hauteur+10);
		this.getOrigine().setLocation(getOrigine().getX(), y+25);
		this.getDestination().setLocation(getDestination().getX(), y+25);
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
	
	@Override
	public Area getArea() {
		return new Area(resFantome);
	}
	
}
