package peche.gestion_des_images;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.net.URL;

import javax.imageio.ImageIO;

/**
 * Classe qui s'occupe de l'image du trésor
 * 
 * @author Michel Vuu
 *
 */

public class ImageTresor {
	private double x;
	private double y;
	private double largeur;
	private double hauteur;
	private Image image;
	private URL lienImage;
	private double pixelsParMetre;
	private double theta = 35;

	/**
	 * Constructeur
	 * 
	 * @param x       Position de l'image en x
	 * @param y       Position de l'image en y
	 * @param largeur Largeur de l'image
	 * @param hauteur Hauteur de l'image
	 * @param image   Le chemin d'accès à l'image
	 */
	public ImageTresor(double x, double y, double largeur, double hauteur, URL image) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.lienImage = image;

		creerLaGeometrie();
	}// fin constructeur

	/**
	 * Créer l'image du trésor
	 */
	private void creerLaGeometrie() {
		image = null;
		try {
			image = ImageIO.read(lienImage);
		} // fin try
		catch (Exception e) {
			System.out.println("Erreur pendant la lecture du fichier d'image");

		} // fin catch

	}// fin méthode

	/**
	 * Permet de dessiner le trésor sur le contexte graphique qui est passé en
	 * paramètre
	 * 
	 * @param g2d Le contexte graphique
	 */
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		AffineTransform mat = new AffineTransform();
		mat.scale(pixelsParMetre, pixelsParMetre);
	//	mat.rotate(Math.toRadians(theta));
		mat.translate(x, y);
		mat.scale(largeur / image.getWidth(null), hauteur / image.getHeight(null));
		g2dPrive.drawImage(image, mat, null);
	}// fin méthode

	/**
	 * 
	 * @return
	 */
	public double getX() {
		return x;
	}// fin méthode

	/**
	 * 
	 * @param x
	 */
	public void setX(double x) {
		this.x = x;
	}// fin méthode

	/**
	 * 
	 * @return
	 */
	public double getY() {
		return y;
	}// fin méthode

	/**
	 * 
	 * @param y
	 */
	public void setY(double y) {
		this.y = y;
	}// fin méthode

	/**
	 * 
	 * @return
	 */
	public double getLargeur() {
		return largeur;
	}// fin méthode

	/**
	 * 
	 * @param largeur
	 */
	public void setLargeur(double largeur) {
		this.largeur = largeur;
	}// fin méthode

	/**
	 * 
	 * @return
	 */
	public double getHauteur() {
		return hauteur;
	}// fin méthode

	/**
	 * 
	 * @param hauteur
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

}// fin classe
