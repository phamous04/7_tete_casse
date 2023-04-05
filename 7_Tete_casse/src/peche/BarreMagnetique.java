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

	/**
	 * Constructeur
	 * 
	 * @param x       Position en x de la barre magnétique
	 * @param y       Position en y de la barre magnétique
	 * @param largeur Largeur de la barre magnétique
	 * @param hauteur Hauteur de la barre magnétique
	 */
	public BarreMagnetique(int x, int y, int largeur, int hauteur) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		creerLaGeometrie();
	}

	/**
	 * Permet de créer la barre magnétique qui sera affiché
	 */
	private void creerLaGeometrie() {
		rect = new Rectangle2D.Double(x, y, largeur, hauteur);
	}

	/**
	 * Permet de dessiner la barre magnétique, sur le contexte graphique passe en
	 * parametre.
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

	/**
	 * Retourne la valeur de la position en x de la barre magnétique
	 * 
	 * @return La position en x de la barre magnétique
	 */
	public int getX() {
		return x;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en x et recréer la barre magnétique avec la
	 * nouvelle position en x
	 * 
	 * @param x La position en x de la barre magnétique
	 */
	public void setX(int x) {
		this.x = x;
	}// fin méthode

	/**
	 * Retourne la valeur de la position en y de la barre magnétique
	 * 
	 * @return La position en y de la barre magnétique
	 */
	public int getY() {
		return y;
	}// fin méthode

	/**
	 * Modifie la valeur de la position en y et recréer la barre magnétique avec la
	 * nouvelle position en y
	 * 
	 * @param y La position en y de la barre magnétique
	 */
	public void setY(int y) {
		this.y = y;
	}// fin méthode

	/**
	 * Retourne la largeur de la barre magnétique
	 * 
	 * @return La largeur de la barre magnétique
	 */
	public int getLargeur() {
		return largeur;
	}// fin méthode

	/**
	 * Modifie la valeur de la largeur de la barre magnétique et recréer la barre
	 * magnétique avec la nouvelle largeur
	 * 
	 * @param largeur La largeur de la barre magnétique
	 */
	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}// fin méthode

	/**
	 * Retourne la hauteur de la barre magnétique
	 * 
	 * @return La hauteur de la barre magnétique
	 */
	public int getHauteur() {
		return hauteur;
	}// fin méthode

	/**
	 * Modifie la valeur de la hauteur de la barre magnétique et recréer la barre
	 * magnétique avec la nouvelle hauteur
	 * 
	 * @param hauteur La hauteur de la barre magnétique
	 */
	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}// fin méthode

}// fin classe