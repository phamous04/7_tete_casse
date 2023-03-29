package peche;

import java.awt.Graphics2D;
import java.awt.Image;

import outils.OutilsImage;

/**
 * Classe qui représente le pêcheur
 * 
 * @author Michel Vuu
 *
 */
public class Pecheur {
	private int x;
	private int y;
	private int largeur;
	private int hauteur;
	private Image image = null;

	/**
	 * Constructeur
	 * 
	 * @param x       Position en x du pêcheur
	 * @param y       Position en y du pêcheur
	 * @param largeur Largeur du pêcheur
	 * @param hauteur Hauteur du pêcheur
	 * @param image   Le chemin d'accès à l'image du pêcheur
	 */
	public Pecheur(int x, int y, int largeur, int hauteur, String image) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.image = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
	}

	/**
	 * Permet de dessiner le poisson, sur le contexte graphique passe en parametre.
	 * 
	 * @param g2d Le contexte graphique
	 */
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		g2dPrive.drawImage(image, x, y, null);
	}// fin méthode

	/**
	 * Retourne la valeur de la position en x du pêcheur
	 * 
	 * @return La position en x du pêcheur
	 */
	public int getX() {
		return x;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en x et recréer le pêcheur avec la nouvelle
	 * position en x
	 * 
	 * @param x La position en x du pêcheur
	 */
	public void setX(int x) {
		this.x = x;
	}// fin méthode

	/**
	 * Retourne la valeur de la position en y du pêcheur
	 * 
	 * @return La position en y du pêcheur
	 */
	public int getY() {
		return y;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en y et recréer le pêcheur avec la nouvelle
	 * position en y
	 * 
	 * @param y La position en y du pêcheur
	 */
	public void setY(int y) {
		this.y = y;
	}// fin méthode

	/**
	 * Retourne la largeur du pêcheur
	 * 
	 * @return La largeur du pêcheur
	 */
	public int getLargeur() {
		return largeur;
	}// fin méthode

	/**
	 * Modifie la valeur de la largeur du pêcheur et recréer le pêcheur avec la
	 * nouvelle largeur
	 * 
	 * @param largeur La largeur du pêcheur
	 */
	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}// fin méthode

	/**
	 * Retourne la hauteur du pêcheur
	 * 
	 * @return La hauteur du pêcheur
	 */
	public int getHauteur() {
		return hauteur;
	}// fin méthode

	/**
	 * Modifie la valeur de la hauteur du pêcheur et recréer le pêcheur avec la
	 * nouvelle hauteur
	 * 
	 * @param hauteur La hauteur du pêcheur
	 */
	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}// fin méthode

}// fin classe