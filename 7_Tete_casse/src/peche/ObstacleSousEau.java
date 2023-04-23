package peche;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

import org.w3c.dom.css.Rect;

import interfaces.Dessinable;
import outils.OutilsImage;

/**
 * Classe qui représente l'obstacle sous l'eau
 * 
 * @author Michel Vuu
 *
 */
public class ObstacleSousEau implements Dessinable{
	/** Position de l'obstacle sous eau en x */
	private double x;
	/** Position de l'obstacle sous eau en y */
	private double y;
	/** Largeur de l'obstacle sous eau */
	private double largeur;
	/** Hauteur de l'obstacle sous eau */
	private double hauteur;

	private double pixelsParMetre;

	private Rectangle2D.Double mine;

	/**
	 * Constructeur
	 * 
	 * @param x       Position de l'obstacle sous eau en x
	 * @param y       Position de l'obstacle sous eau en y
	 * @param largeur Largeur de l'obstacle sous eau
	 * @param hauteur Hauteur de l'obstacle sous eau
	 * @param image   Le chemin d'accès à l'image de l'obstacle sous eau
	 */
	public ObstacleSousEau(double x, double y, double largeur, double hauteur, double pixelsParMetre) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.pixelsParMetre = pixelsParMetre;

		creerLaGeometrie();
	}// fin constructeur

	private void creerLaGeometrie() {
		mine = new Rectangle2D.Double(x, y, largeur, hauteur);

	}

	/**
	 * Permet de dessiner le char d'assaut, sur le contexte graphique passe en
	 * parametre.
	 * 
	 * @param g2d Le contexte graphique
	 */
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		AffineTransform mat = new AffineTransform();
		mat.scale(pixelsParMetre, pixelsParMetre);

		g2dPrive.draw(mat.createTransformedShape(mine));
	}// fin méthode

	/**
	 * Retourne la valeur de la position en x de l'obstacle sous eau
	 * 
	 * @return La position en x de l'obstacle sous eau
	 */
	public double getX() {
		return x;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en x et recréer l'obstacle sous eau avec la
	 * nouvelle position en x
	 * 
	 * @param x La position en x de l'obstacle sous eau
	 */
	public void setX(double x) {
		this.x = x;
	}// fin méthode

	/**
	 * Retourne la valeur de la position en y de l'obstacle sous eau
	 * 
	 * @return La position en y de l'obstacle sous eau
	 */
	public double getY() {
		return y;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en y et recréer l'obstacle sous eau avec la
	 * nouvelle position en y
	 * 
	 * @param y La position en y de l'obstacle sous eau
	 */
	public void setY(double y) {
		this.y = y;
	}// fin méthode

	/**
	 * Retourne la largeur de l'obstacle sous eau
	 * 
	 * @return La largeur de l'obstacle sous eau
	 */
	public double getLargeur() {
		return largeur;
	}// fin méthode

	/**
	 * Modifie la valeur de la largeur de l'obstacle sous eau et recréer l'obstacle
	 * sous eau avec la nouvelle largeur
	 * 
	 * @param largeur La largeur de l'obstacle sous eau
	 */
	public void setLargeur(double largeur) {
		this.largeur = largeur;
	}// fin méthode

	/**
	 * Retourne la hauteur de l'obstacle sous eau
	 * 
	 * @return La hauteur de l'obstacle sous eau
	 */
	public double getHauteur() {
		return hauteur;
	}// fin méthode

	/**
	 * Modifie la valeur de la hauteur de l'obstacle sous eau et recréer l'obstacle
	 * sous eau avec la nouvelle hauteur
	 * 
	 * @param hauteur La hauteur de l'obstacle sous eau
	 */
	public void setHauteur(double hauteur) {
		this.hauteur = hauteur;
	}// fin méthode

	/**
	 * 
	 * @return
	 */
	public double getPixelsParMetre() {
		return pixelsParMetre;
	}// fin méthode

	/**
	 * 
	 * @param pixelsParMetre
	 */
	public void setPixelsParMetre(double pixelsParMetre) {
		this.pixelsParMetre = pixelsParMetre;
	}// fin méthode

	/**
	 * 
	 * @return
	 */
	public Rectangle2D.Double getMine() {
		return mine;
	}// fin méthode

	/**
	 * 
	 * @param mine
	 */
	public void setMine(Rectangle2D.Double mine) {
		this.mine = mine;
	}// fin méthode

}// fin classe
