package peche;

import java.awt.Graphics2D;
import java.awt.Image;

import outils.OutilsImage;

/**
 * Classe qui représente le poisson
 * 
 * @author Michel Vuu
 *
 */
public class Poisson {
	/** Position du poisson en x */
	private int x;
	/** Position du poisson en y */
	private int y;
	/** Largeur du poisson */
	private int largeur;
	/** Hauteur du poisson */
	private int hauteur;
	/** L'image du poisson */
	private Image image = null;

	/**
	 * Constructeur
	 * 
	 * @param x       Position en x du poisson
	 * @param y       Position en y du poisson
	 * @param largeur Largeur du poisson
	 * @param hauteur Hauteur du poisson
	 * @param image   Le chemin d'accès à l'image du poisson
	 */
	public Poisson(int x, int y, int largeur, int hauteur, String image) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.image = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
	}// fin constructeur

	/**
	 * Permet de dessiner le poisson, sur le contexte graphique passe en
	 * parametre.
	 * 
	 * @param g2d Le contexte graphique
	 */
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		g2dPrive.drawImage(image, x, y, null);
	}// fin méthode

	/**
	 * Retourne la valeur de la position en x du poisson
	 * 
	 * @return La position en x du poisson
	 */
	public int getX() {
		return x;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en x et recréer le poisson avec la nouvelle
	 * position en x
	 * 
	 * @param x La position en x du poisson
	 */
	public void setX(int x) {
		this.x = x;
	}// fin méthode

	/**
	 * Retourne la valeur de la position en y du poisson
	 * 
	 * @return La position en y du poisson
	 */
	public int getY() {
		return y;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en y et recréer le poisson avec la nouvelle
	 * position en y
	 * 
	 * @param y La position en y du poisson
	 */
	public void setY(int y) {
		this.y = y;
	}// fin méthode

	/**
	 * Retourne la largeur du poisson
	 * 
	 * @return La largeur du poisson
	 */
	public int getLargeur() {
		return largeur;
	}// fin méthode

	/**
	 * Modifie la valeur de la largeur du poisson et recréer le poisson avec la
	 * nouvelle largeur
	 * 
	 * @param largeur La largeur du poisson
	 */
	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}// fin méthode

	/**
	 * Retourne la hauteur du poisson
	 * 
	 * @return La hauteur du poisson
	 */
	public int getHauteur() {
		return hauteur;
	}// fin méthode

	/**
	 * Modifie la valeur de la hauteur du poisson et recréer le poisson avec la
	 * nouvelle hauteur
	 * 
	 * @param hauteur La hauteur du poisson
	 */
	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}// fin méthode

}// fin classe
