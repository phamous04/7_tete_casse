package peche;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

<<<<<<< HEAD
import moteurPhysique.MoteurPhysiqueElecMag;
import moteurPhysique.SVector3d;
=======
import interfaces.Dessinable;
>>>>>>> branch 'master' of https://gitlab.com/MVuu/7_tete_casse.git
import outils.OutilsImage;

/**
 * Classe qui représente le poisson
 * 
 * @author Michel Vuu
 *
 */
<<<<<<< HEAD
public class Poisson extends ObjetEau {

=======
public class Poisson implements Dessinable {
	/** Position du poisson en x */
	private double x;
	/** Position du poisson en y */
	private double y;
>>>>>>> branch 'master' of https://gitlab.com/MVuu/7_tete_casse.git
	/** Largeur du poisson */
	private double largeur;
	/** Hauteur du poisson */
	private double hauteur;
	/** Masse du poisson */
	private double masse;

	private double pixelsParMetre;

	private Rectangle2D.Double poisson;
	
	private double vitesse;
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
<<<<<<< HEAD
	public Poisson(SVector3d position, SVector3d vitesse, double largeur, double hauteur, double masse, double charge,
			double pixelsParMetre) {
		super(position, vitesse, masse, charge);
		this.position = position;
		this.vitesseInit = vitesse;
=======
	public Poisson(double x, double y, double largeur, double hauteur, double vitesse, double pixelsParMetre) {
		this.x = x;
		this.y = y;
>>>>>>> branch 'master' of https://gitlab.com/MVuu/7_tete_casse.git
		this.largeur = largeur;
		this.hauteur = hauteur;
<<<<<<< HEAD
		this.masse = masse;
=======
		this.vitesse = vitesse;
>>>>>>> branch 'master' of https://gitlab.com/MVuu/7_tete_casse.git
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

<<<<<<< HEAD
	/*
	 * public void deplacement() { this.x += 0.55; creerLaGeometrie(); }
	 */
=======
	public void deplacement() {
		this.x += 0.10 * vitesse;
		creerLaGeometrie();
	}
>>>>>>> branch 'master' of https://gitlab.com/MVuu/7_tete_casse.git
}// fin classe
