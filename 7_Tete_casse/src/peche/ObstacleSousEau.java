package peche;

import java.awt.Graphics2D;
import java.awt.Image;

import outils.OutilsImage;

/**
 * Classe qui représente l'obstacle sous l'eau
 * 
 * @author Michel Vuu
 *
 */
public class ObstacleSousEau {
	/** Position de l'obstacle sous eau en x */
	private int x;
	/** Position de l'obstacle sous eau en y */
	private int y;
	/** Largeur de l'obstacle sous eau */
	private int largeur;
	/** Hauteur de l'obstacle sous eau */
	private int hauteur;
	/** L'image de l'obstacle sous eau */
	private Image image = null;

	/**
	 * Constructeur
	 * 
	 * @param x       Position de l'obstacle sous eau en x
	 * @param y       Position de l'obstacle sous eau en y
	 * @param largeur Largeur de l'obstacle sous eau
	 * @param hauteur Hauteur de l'obstacle sous eau
	 * @param image   Le chemin d'accès à l'image de l'obstacle sous eau
	 */
	public ObstacleSousEau(int x, int y, int largeur, int hauteur, String image) {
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
	 * Retourne la valeur de la position en x de l'obstacle sous eau
	 * 
	 * @return La position en x de l'obstacle sous eau
	 */
	public int getX() {
		return x;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en x et recréer l'obstacle sous eau avec la
	 * nouvelle position en x
	 * 
	 * @param x La position en x de l'obstacle sous eau
	 */
	public void setX(int x) {
		this.x = x;
	}// fin méthode

	/**
	 * Retourne la valeur de la position en y de l'obstacle sous eau
	 * 
	 * @return La position en y de l'obstacle sous eau
	 */
	public int getY() {
		return y;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en y et recréer l'obstacle sous eau avec la
	 * nouvelle position en y
	 * 
	 * @param y La position en y de l'obstacle sous eau
	 */
	public void setY(int y) {
		this.y = y;
	}// fin méthode

	/**
	 * Retourne la largeur de l'obstacle sous eau
	 * 
	 * @return La largeur de l'obstacle sous eau
	 */
	public int getLargeur() {
		return largeur;
	}// fin méthode

	/**
	 * Modifie la valeur de la largeur de l'obstacle sous eau et recréer l'obstacle
	 * sous eau avec la nouvelle largeur
	 * 
	 * @param largeur La largeur de l'obstacle sous eau
	 */
	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}// fin méthode

	/**
	 * Retourne la hauteur de l'obstacle sous eau
	 * 
	 * @return La hauteur de l'obstacle sous eau
	 */
	public int getHauteur() {
		return hauteur;
	}// fin méthode

	/**
	 * Modifie la valeur de la hauteur de l'obstacle sous eau et recréer l'obstacle
	 * sous eau avec la nouvelle hauteur
	 * 
	 * @param hauteur La hauteur de l'obstacle sous eau
	 */
	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}// fin méthode

}// fin classe
