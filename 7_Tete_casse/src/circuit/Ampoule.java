package circuit;

import java.awt.Graphics2D;
import java.awt.Image;
import java.io.Serializable;

import interfaces.Dessinable;
import outils.OutilsImage;

/**
 * Classe représentant une ampoule électrique dans un circuit électrique. Elle
 * hérite de la classe Fil et implémente l'interface Dessinable et Serializable.
 * 
 * @author Tin Pham
 *
 */
public class Ampoule extends Fil implements Dessinable, Serializable {

	/**  */
	private static final long serialVersionUID = 1L;
	/** Position en x de l'ampoule */
	private int x;
	/** Position en y de l'ampoule */
	private int y;
	/** Largeur de l'ampoule */
	private int largeur;
	/** Hauteur de l'ampoule */
	private int hauteur;
	/** L'image de l'ampoule */
	private Image ampoule = null;

	/**
	 * Constructeur de la classe Ampoule.
	 * 
	 * @param x         la coordonnée x du coin supérieur gauche de l'ampoule
	 * @param y         la coordonnée y du coin supérieur gauche de l'ampoule
	 * @param largeur   la largeur de l'ampoule
	 * @param hauteur   la hauteur de l'ampoule
	 * @param courant   le courant de l'ampoule
	 * @param potentiel le potentiel de l'ampoule
	 * @param image     le chemin d'accès à l'image de l'ampoule
	 */
	public Ampoule(int x, int y, int largeur, int hauteur, double courant, double potentiel, String image) {
		super(courant, potentiel);
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		
		this.ampoule = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);

	}// fin constructeur

	/**
	 * Méthode pour dessiner l'ampoule électrique.
	 * 
	 * @param g2d le contexte graphique
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		g2dPrive.drawImage(ampoule, x, y, null);

	}// fin méthode

	/**
	 * Getter pour la coordonnée x de l'ampoule.
	 * 
	 * @return la coordonnée x de l'ampoule
	 */
	public double getX() {
		return x;

	}// fin méthode

	/**
	 * Setter pour la coordonnée x de l'ampoule.
	 * 
	 * @param x la nouvelle coordonnée x de l'ampoule
	 */
	public void setX(int x) {
		this.x = x;

	}// fin méthode

	/**
	 * Getter pour la coordonnée y de l'ampoule.
	 * 
	 * @return la coordonnée y de l'ampoule
	 */
	public double getY() {
		return y;

	}// fin méthode

	/**
	 * Setter pour la coordonnée y de l'ampoule.
	 * 
	 * @param y la nouvelle coordonnée y de l'ampoule
	 */
	public void setY(int y) {
		this.y = y;

	}// fin méthode

	/**
	 * Getter pour la largeur de l'ampoule.
	 * 
	 * @return la largeur de l'ampoule
	 */
	public int getLargeur() {
		return largeur;

	}// fin méthode

	/**
	 * Setter pour la largeur de l'ampoule.
	 * 
	 * @param largeur la nouvelle largeur de l'ampoule
	 */
	public void setLargeur(int largeur) {
		this.largeur = largeur;

	}// fin méthode

	/**
	 * Getter pour la hauteur de l'ampoule.
	 * 
	 * @return hauteur la hauteur de l'ampoule
	 */
	public int getHauteur() {
		return hauteur;

	}// fin méthode

	/**
	 * Setter pour la hauteur de l'ampoule.
	 * 
	 * @param hauteur la nouvelle hauteur de l'ampoule
	 */
	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;

	}// fin méthode
	
	

}// fin classe
