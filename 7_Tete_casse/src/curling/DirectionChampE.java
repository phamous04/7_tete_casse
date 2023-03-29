package curling;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;

import outils.OutilsImage;

/**
 * Classe qui représente la direction de l'image du champ électrique
 * 
 * @author Michel Vuu
 * @author Liangchen Liu
 *
 */
public class DirectionChampE {
	/** Position de l'image en x */
	private int x;
	/** Position de l'image en y */
	private int y;
	/** Largeur de l'image */
	private int largeur;
	/** Hauteur de l'image */
	private int hauteur;
	/** L'image de la direction du champ électrique */
	private Image image = null;
	/** La zone du champ électrique est négatif ou pas */
	private boolean zoneChampNegatif = true;

	/**
	 * Constructeur pour l'image de la direction du champ électrique
	 * 
	 * @param x       Position du l'image en x
	 * @param y       Position du l'image en y
	 * @param largeur Largeur du l'image
	 * @param hauteur Hauteur du l'image
	 * @param image   Le chemin d'accès à l'image de la direction du champ
	 *                électrique
	 */
	// Michel Vuu
	public DirectionChampE(int x, int y, int largeur, int hauteur, String image) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.image = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
	}// fin constructeur

	/**
	 * Permet de dessiner l'image du champ électrique sur le contexte graphique qui
	 * passe en parametre.
	 * 
	 * @param g2d Le contexte graphique
	 */
	// Par Liangchen Liu
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = (Graphics2D) g2d.create();
		AffineTransform mat = new AffineTransform();

		if (zoneChampNegatif == true) {
			mat.rotate(Math.toRadians(90), x + largeur / 2, y + hauteur / 2);
			g2dCopie.setTransform(mat);

		} else {
			mat.rotate(Math.toRadians(270), x + largeur / 2, y + hauteur / 2);
			g2dCopie.setTransform(mat);
		} // fin if
			// g2dPrive.rotate(Math.toRadians(90), largeur / 2, hauteur / 2);
		g2dCopie.drawImage(image, x, y, null);

	}// fin méthode

	public boolean getZoneChampNegatif() {
		return zoneChampNegatif;
	}// fin méthode

	public void setZoneChampNegatif(boolean particuleNegatif) {
		this.zoneChampNegatif = particuleNegatif;
	}// fin méthode

	/**
	 * Retourne la valeur de la position en x du trésor
	 * 
	 * @return La position en x du trésor
	 */
	public int getX() {
		return x;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en x et recréer le trésor avec la nouvelle
	 * position en x
	 * 
	 * @param x La position en x du trésor
	 */
	public void setX(int x) {
		this.x = x;
	}// fin méthode

	/**
	 * Retourne la valeur de la position en y du trésor
	 * 
	 * @return La position en y du trésor
	 */
	public int getY() {
		return y;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en y et recréer le trésor avec la nouvelle
	 * position en y
	 * 
	 * @param y La position en y du trésor
	 */
	public void setY(int y) {
		this.y = y;
	}// fin méthode

	/**
	 * Retourne la largeur du trésor
	 * 
	 * @return La largeur du trésor
	 */
	public int getLargeur() {
		return largeur;
	}// fin méthode

	/**
	 * Modifie la valeur de la largeur du trésor et recréer le trésor avec la
	 * nouvelle largeur
	 * 
	 * @param largeur La largeur du trésor
	 */
	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}// fin méthode

	/**
	 * Retourne la hauteur du trésor
	 * 
	 * @return La hauteur du trésor
	 */
	public int getHauteur() {
		return hauteur;
	}// fin méthode

	/**
	 * Modifie la valeur de la hauteur du trésor et recréer le trésor avec la
	 * nouvelle hauteur
	 * 
	 * @param hauteur La hauteur du trésor
	 */
	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}// fin méthode
}// fin classe
