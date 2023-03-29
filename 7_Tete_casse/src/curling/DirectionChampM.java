package curling;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;

import outils.OutilsImage;

/**
 * Classe qui représente la direction de l'image du champ magnétique
 * 
 * @author Michel Vuu
 * @author Liangchen Liu
 */
public class DirectionChampM {
	/** Position du trésor en x */
	private int x;
	/** Position du trésor en y */
	private int y;
	/** Largeur du trésor */
	private int largeur;
	/** Hauteur du trésor */
	private int hauteur;
	/** L'image du trésor */
	private Image image = null;

	/**
	 * Constructeur pour l'image de la direction du champ magnétique
	 * 
	 * @param x       Position du trésor en x
	 * @param y       Position du trésor en y
	 * @param largeur Largeur du trésor
	 * @param hauteur Hauteur du trésor
	 * @param image   Le chemin d'accès à l'image du champ magnétique
	 */
	// Michel Vuu
	public DirectionChampM(int x, int y, int largeur, int hauteur, String image) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.image = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
	}// fin constructeur

	/**
	 * Permet de dessiner l'image du champ magnétique sur le contexte graphique qui
	 * passe en parametre.
	 * 
	 * @param g2d Le contexte graphique
	 */
	// Par Liangchen Liu
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = (Graphics2D) g2d.create();
		AffineTransform mat = new AffineTransform();
		mat.rotate(Math.toRadians(90), x, y);
		g2dCopie.setTransform(mat);
		g2dCopie.drawImage(image, x, y, null);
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
