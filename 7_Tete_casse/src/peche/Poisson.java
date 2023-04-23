package peche;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

import moteurPhysique.MoteurPhysiqueElecMag;
import moteurPhysique.SVector3d;
import interfaces.Dessinable;
import outils.OutilsImage;

/**
 * Classe qui représente le poisson
 * 
 * @author Michel Vuu
 *
 */
public class Poisson extends ObjetEau implements Dessinable {

	private SVector3d position;
	/** Position du poisson en x */
	private double x;
	/** Position du poisson en y */
	private double y;
	/** Largeur du poisson */
	private double largeur;
	/** Hauteur du poisson */
	private double hauteur;
	/** Masse du poisson */
	private double masse = 0.4;

	private double pixelsParMetre;

	private Rectangle2D.Double poisson;

	private SVector3d vitesse;

	/**
	 * Constructeur
	 * 
	 * @param position Position du poisson
	 * @param vitesse  Vitesse du poisson
	 * @param largeur  Largeur du poisson
	 * @param hauteur  Hauteur du poisson
	 * @param masse    Masse du poisson
	 * @param charge   Charge du poisson
	 * @param image    Le chemin d'accès à l'image du poisson
	 */

	public Poisson(SVector3d position, SVector3d vitesse, double largeur, double hauteur, double masse, double charge,
			double pixelsParMetre) {
		super(position, vitesse, masse, charge);
		this.position = position;
		this.vitesseInit = vitesse;
		this.vitesse = vitesse;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.masse = masse;
		this.pixelsParMetre = pixelsParMetre;

		creerLaGeometrie();
	}// fin constructeur

	/**
	 * 
	 */
	private void creerLaGeometrie() {
		poisson = new Rectangle2D.Double(position.getX(), position.getY(), largeur, hauteur);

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

	public SVector3d getPosition() {
		return position;
	}

	public void setPosition(SVector3d position) {
		this.position = position;
	}

	public double getX() {
		return position.getX();
	}

	public void setX(double x) {
		this.x = x;
		this.position = new SVector3d(x, position.getY(), 0);
	}

	public double getY() {
		return position.getY();
	}

	public void setY(double y) {
		this.y = y;
		this.position = new SVector3d(position.getX(), y, 0);
	}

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
	 * Retourne la masse du poisson
	 * 
	 * @return La masse du poisson
	 */
	public double getMasse() {
		return masse;
	}

	/**
	 * Modifie la valeur de la masse du poisson et recréer le poisson avec la
	 * nouvelle masse
	 * 
	 * @param masse La masse du poisson
	 */
	public void setMasse(double masse) {
		this.masse = masse;
	}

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
		x = position.getX();
		this.x += 0.01 * vitesse.getX();
		System.out.println(vitesse);
		position = new SVector3d(x, position.getY(), 0);
	}
}// fin classe
