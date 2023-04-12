package peche.gestion_des_images;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.net.URL;

import javax.imageio.ImageIO;

/**
 * Classe qui s'occupe de l'image du bateau
 * 
 * @author Michel Vuu
 *
 */
public class ImageBateau {
	private double x;
	private double y;
	private double largeur;
	private double hauteur;
	private Image image = null;
	private URL lienImage;
	private double pixelsParMetre;

	/**
	 * Constructeur
	 * 
	 * @param x       Position de l'image en x
	 * @param y       Position de l'image en y
	 * @param largeur Largeur de l'image
	 * @param hauteur Hauteur de l'image
	 * @param image   Le chemin d'accès à l'image
	 */
	public ImageBateau(double x, double y, double largeur, double hauteur, URL image) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.lienImage = image;

		creerLaGeometrie();
	}// fin constructeur

	/**
	 * Créer l'image du bateau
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
	 * Permet de dessiner le bateau sur le contexte graphique qui est passé en
	 * paramètre
	 * 
	 * @param g2d Le contexte graphique
	 */
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		AffineTransform mat = new AffineTransform();
		mat.scale(pixelsParMetre, pixelsParMetre);
		mat.translate(x, y);
		mat.scale(largeur / image.getWidth(null), hauteur / image.getHeight(null));
		g2dPrive.drawImage(image, mat, null);
	}// fin méthode

	public double getX() {
		return x;
	}// fin méthode

	public void setX(double x) {
		this.x = x;
	}// fin méthode

	public double getY() {
		return y;
	}// fin méthode

	public void setY(double y) {
		this.y = y;
	}// fin méthode

	public double getLargeur() {
		return largeur;
	}// fin méthode

	public void setLargeur(double largeur) {
		this.largeur = largeur;
	}// fin méthode

	public double getHauteur() {
		return hauteur;
	}// fin méthode

	public void setHauteur(double hauteur) {
		this.hauteur = hauteur;
	}// fin méthode

	public double getPixelsParMetre() {
		return pixelsParMetre;
	}// fin méthode

	public void setPixelsParMetre(double pixelsParMetre) {
		this.pixelsParMetre = pixelsParMetre;
	}// fin méthode

}// fin classe