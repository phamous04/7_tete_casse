package peche;

import java.awt.Graphics2D;
import java.awt.Image;

import outils.OutilsImage;


/**
 * Classe qui s'occupe du bateau 
 * @author Michel Vuu
 *
 */
public class Bateau {
	private int x;
	private int y;
	private int largeur;
	private int hauteur;
	private Image image = null;

	/**
	 * Constructeur
	 * 
	 * @param x       Position en x du bateau
	 * @param y       Position en y du bateau
	 * @param largeur Largeur du bateau
	 * @param hauteur Hauteur du bateau
	 * @param image   Le chemin d'accès à l'image du bateau
	 */
	public Bateau(int x, int y, int largeur, int hauteur, String image) {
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
	 * Retourne la valeur de la position en x du bateau
	 * 
	 * @return La position en x du bateau
	 */
	public int getX() {
		return x;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en x et recréer le bateau avec la nouvelle
	 * position en x
	 * 
	 * @param x La position en x du bateau
	 */
	public void setX(int x) {
		this.x = x;
	}// fin méthode

	/**
	 * Retourne la valeur de la position en y du bateau
	 * 
	 * @return La position en y du bateau
	 */
	public int getY() {
		return y;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en y et recréer le bateau avec la nouvelle
	 * position en y
	 * 
	 * @param y La position en y du bateau
	 */
	public void setY(int y) {
		this.y = y;
	}// fin méthode

	/**
	 * Retourne la largeur du bateau
	 * 
	 * @return La largeur du bateau
	 */
	public int getLargeur() {
		return largeur;
	}// fin méthode

	/**
	 * Modifie la valeur de la largeur du bateau et recréer le bateau avec la
	 * nouvelle largeur
	 * 
	 * @param largeur La largeur du bateau
	 */
	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}// fin méthode

	/**
	 * Retourne la hauteur du bateau
	 * 
	 * @return La hauteur du bateau
	 */
	public int getHauteur() {
		return hauteur;
	}// fin méthode

	/**
	 * Modifie la valeur de la hauteur du bateau et recréer le bateau avec la
	 * nouvelle hauteur
	 * 
	 * @param hauteur La hauteur du bateau
	 */
	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}// fin méthode

}// fin classe
