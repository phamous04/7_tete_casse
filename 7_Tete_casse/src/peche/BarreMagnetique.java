package peche;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

/**
 * Classe qui représente la barre magnétique
 * 
 * @author Michel Vuu
 *
 */
public class BarreMagnetique {
	private int x;
	private int y;
	private int largeur;
	private int hauteur;
	private Rectangle2D.Double rect;

	public BarreMagnetique(int x, int y, int largeur, int hauteur) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		creerLaGeometrie();
	}

	private void creerLaGeometrie() {
		rect = new Rectangle2D.Double(x, y, largeur, hauteur);
	}

	/**
	 * 
	 * 
	 * @param g2d Le contexte graphique
	 */
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		g2d.draw(rect);
		g2d.setColor(Color.red);
		g2d.fillRect(x, y, largeur / 5, hauteur);
		g2d.fillRect(x + (4 * (largeur / 5)), y, largeur / 5, hauteur);
		g2d.setColor(Color.yellow);
		g2d.fillRect(x + largeur / 5, y, largeur / 5, hauteur);
		g2d.fillRect(x + (3 * (largeur / 5)), y, largeur / 5, hauteur);
		g2d.setColor(Color.green);
		g2d.fillRect(x + (2 * (largeur / 5)), y, largeur / 5, hauteur);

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

}
