package peche;

import java.awt.Image;

import outils.OutilsImage;

public class Poisson {
	private int x;
	private int y;
	private int largeur;
	private int hauteur;
	private Image image = null;

	public Poisson(int x, int y, int largeur, int hauteur, String image) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		this.image = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
	}
}
	