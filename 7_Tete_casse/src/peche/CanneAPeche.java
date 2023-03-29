package peche;

import java.awt.Graphics2D;
import java.awt.Image;

import outils.OutilsImage;

/**
 * Classe qui représente la canne à pêche
 * 
 * @author Michel Vuu
 *
 */
public class CanneAPeche {
	/** Position de la canne à pêche en x */
	private int x;
	/** Position de la canne à pêche en y */
	private int y;
	/** Largeur de la canne à pêche */
	private int largeur;
	/** Hauteur de la canne à pêche */
	private int hauteur;
	/** L'image de la canne à pêche */
	private Image image = null;

	/**
	 * Constructeur
	 * 
	 * @param x       Position de la canne à pêche en x
	 * @param y       Position de la canne à pêche en y
	 * @param largeur Largeur de la canne à pêche
	 * @param hauteur Hauteur de la canne à pêche
	 * @param image   Le chemin d'accès à l'image de la canne à pêche
	 */
	public CanneAPeche(int x, int y, int largeur, int hauteur, String image) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.image = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
	}// fin constructeur

	/**
	 * Permet de dessiner le char d'assaut, sur le contexte graphique passe en
	 * parametre.
	 * 
	 * @param g2d Le contexte graphique
	 */
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		g2dPrive.drawImage(image, x, y, null);
	}// fin méthode

	/**
	 * Retourne la valeur de la position en x de la canne à pêche
	 * 
	 * @return La position en x de la canne à pêche
	 */
	public int getX() {
		return x;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en x et recréer la canne à pêche avec la
	 * nouvelle position en x
	 * 
	 * @param x La position en x de la canne à pêche
	 */
	public void setX(int x) {
		this.x = x;
	}// fin méthode

	/**
	 * Retourne la valeur de la position en y de la canne à pêche
	 * 
	 * @return La position en y de la canne à pêche
	 */
	public int getY() {
		return y;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en y et recréer la canne à pêche avec la
	 * nouvelle position en y
	 * 
	 * @param y La position en y de la canne à pêche
	 */
	public void setY(int y) {
		this.y = y;
	}// fin méthode

	/**
	 * Retourne la largeur de la canne à pêche
	 * 
	 * @return La largeur de la canne à pêche
	 */
	public int getLargeur() {
		return largeur;
	}// fin méthode

	/**
	 * Modifie la valeur de la largeur de la canne à pêche et recréer la canne à
	 * pêche avec la nouvelle largeur
	 * 
	 * @param largeur La largeur de la canne à pêche
	 */
	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}// fin méthode

	/**
	 * Retourne la hauteur de la canne à pêche
	 * 
	 * @return La hauteur de la canne à pêche
	 */
	public int getHauteur() {
		return hauteur;
	}// fin méthode

	/**
	 * Modifie la valeur de la hauteur de la canne à pêche et recréer la canne à
	 * pêche avec la nouvelle hauteur
	 * 
	 * @param hauteur La hauteur de la canne à pêche
	 */
	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}// fin méthode

}// fin classe
