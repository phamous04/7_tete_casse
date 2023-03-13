package char_assaut;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.RoundRectangle2D;

import outils.OutilsImage;

public class AmelioCarburant {
	private int x;
	private int y;
	private int largeur;
	private int hauteur;
	private int carburant;
	private RoundRectangle2D.Double rectangle;
	private final int arc = 15;
	private Image image = null;

	public AmelioCarburant(int x, int y, int largeur, int hauteur, int carburant, String image) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.image = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
	}

	public void creerLaGeometrie() {
		rectangle = new RoundRectangle2D.Double(this.x, this.y, this.largeur, this.hauteur, this.arc, this.arc);
	}

	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = (Graphics2D) g2d.create();
		g2d.draw(rectangle);
		g2dCopie.drawImage(image, x, y, null);
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getLargeur() {
		return largeur;
	}

	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}

	public int getHauteur() {
		return hauteur;
	}

	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}

	public int getPointDeVie() {
		return carburant;
	}

	public void setPointDeVie(int pointDeVie) {
		this.carburant = pointDeVie;
	}

	public Image getImage() {
		return image;
	}

	public void setImage(Image image) {
		this.image = image;
	}

}
