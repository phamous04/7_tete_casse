package peche;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

import interfaces.Dessinable;
import outils.OutilsImage;

/**
 * Classe qui représente le poisson
 * 
 * @author Michel Vuu
 *
 */
public class Poisson implements Dessinable {
	/** Position du poisson en x */
	private double x;
	/** Position du poisson en y */
	private double y;
	/** Largeur du poisson */
	private double largeur;
	/** Hauteur du poisson */
	private double hauteur;

	private double pixelsParMetre;

	private Rectangle2D.Double poisson;
	
	private double vitesse;
	/**
	 * Constructeur
	 * 
	 * @param x       Position en x du poisson
	 * @param y       Position en y du poisson
	 * @param largeur Largeur du poisson
	 * @param hauteur Hauteur du poisson
	 * @param image   Le chemin d'accès à l'image du poisson
	 */
	public Poisson(double x, double y, double largeur, double hauteur, double vitesse, double pixelsParMetre) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.vitesse = vitesse;
		this.pixelsParMetre = pixelsParMetre;

		creerLaGeometrie();
	}// fin constructeur

	private void creerLaGeometrie() {
		poisson = new Rectangle2D.Double(x, y, largeur, hauteur);

	}

	/**
	 * Permet de dessiner le poisson, sur le contexte graphique passe en parametre.
	 * 
	 * @param g2d Le contexte graphique
	 */
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		AffineTransform mat = new AffineTransform();
		mat.scale(pixelsParMetre, pixelsParMetre);

		g2dPrive.setColor(Color.white);
		g2dPrive.draw(mat.createTransformedShape(poisson));
	}// fin méthode

	/**
	 * Retourne la valeur de la position en x du poisson
	 * 
	 * @return La position en x du poisson
	 */
	public double getX() {
		return x;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en x et recréer le poisson avec la nouvelle
	 * position en x
	 * 
	 * @param x La position en x du poisson
	 */
	public void setX(double x) {
		this.x = x;
	}// fin méthode

	/**
	 * Retourne la valeur de la position en y du poisson
	 * 
	 * @return La position en y du poisson
	 */
	public double getY() {
		return y;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en y et recréer le poisson avec la nouvelle
	 * position en y
	 * 
	 * @param y La position en y du poisson
	 */
	public void setY(double y) {
		this.y = y;
	}// fin méthode

	/**
	 * Retourne la largeur du poisson
	 * 
	 * @return La largeur du poisson
	 */
	public double getLargeur() {
		return largeur;
	}// fin méthode

	/**
	 * Modifie la valeur de la largeur du poisson et recréer le poisson avec la
	 * nouvelle largeur
	 * 
	 * @param largeur La largeur du poisson
	 */
	public void setLargeur(double largeur) {
		this.largeur = largeur;
	}// fin méthode

	/**
	 * Retourne la hauteur du poisson
	 * 
	 * @return La hauteur du poisson
	 */
	public double getHauteur() {
		return hauteur;
	}// fin méthode

	/**
	 * Modifie la valeur de la hauteur du poisson et recréer le poisson avec la
	 * nouvelle hauteur
	 * 
	 * @param hauteur La hauteur du poisson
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
	public Rectangle2D.Double getPoisson() {
		return poisson;
	}// fin méthode

	/**
	 * 
	 * @param poisson
	 */
	public void setPoisson(Rectangle2D.Double poisson) {
		this.poisson = poisson;
	}// fin méthode

	public void deplacement() {
		this.x += 0.10 * vitesse;
		creerLaGeometrie();
	}
}// fin classe
