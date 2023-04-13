package circuit;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.Area;
import java.awt.geom.Rectangle2D;

import interfaces.Selectionnable;
import outils.OutilsImage;

/**
 * La classe Source répresente la source d'un circuit, qui peut être dessiné sur
 * un interface graphique
 * 
 * @author Tin Pham
 *
 */
public class Source extends Fil implements Selectionnable {

	/** Position en x de la source */
	private int x;
	/** Position en y de la source */
	private int y;
	/** Largeur de la source */
	private int largeur;
	/** Hauteur de la source */
	private int hauteur;
	/** L'image de la source */
	private Image source;
	Rectangle2D.Double ligneVertSup;
	Rectangle2D.Double borneSup;
	Rectangle2D.Double ligneVertInf;
	Rectangle2D.Double borneInf;
	Area aireDeDessin;

	/**
	 * Crée une nouvelle source avec les coordonnées x et y, la largeur et la hauteur
	 * données, ainsi que le courant et le potentiel.
	 * 
	 * @param x         La position en x de la source
	 * @param y         La position en y de la source
	 * @param courant   Le courant traversant la source
	 * @param potentiel Le potentiel électrique de la source
	 */
	public Source(int x, int y, double courant, double potentiel) {
		super(courant, potentiel);
		this.x = x;
		this.y = y;
		this.largeur = 50;
		this.hauteur = 50;
		creerLaGeometrie();
	}
	public void creerLaGeometrie() {
		ligneVertSup = new Rectangle2D.Double(x + largeur/2-2, y-2, 4, hauteur/2-3);
		ligneVertInf = new Rectangle2D.Double(x + largeur/2-2, y+hauteur/2+5, 4, hauteur/2-2);
		borneSup = new Rectangle2D.Double(x + largeur/2-15, y+hauteur/2-5, 30, 4);
		borneInf = new Rectangle2D.Double(x + largeur/2-10, y+hauteur/2+2, 20, 4);

		aireDeDessin = new Area(ligneVertSup);
		aireDeDessin.add(new Area(ligneVertInf));
		aireDeDessin.add(new Area(borneSup));
		aireDeDessin.add(new Area(borneInf));

	}

	/**
	 * Permet de dessiner la source, sur le contexte graphique passe en parametre.
	 * 
	 * @param g2d Le contexte graphique
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		g2dPrive.setColor(Color.BLACK);
		g2dPrive.fill(aireDeDessin);
	}//Fin méthode

	/**
	 * Retourne la position en x de la source
	 * 
	 * @return La position en x
	 */
	public double getX() {
		return x;
	}//Fin méthode

	/**
	 * Modifie la valeur de la position en x de la source
	 * 
	 * @param x La position en x de la source
	 */
	public void setX(int x) {
		this.x = x;
	}//Fin méthode

	/**
	 * Retourne la position en y de la source
	 * 
	 * @return La position en y de la source
	 */
	public double getY() {
		return y;
	}//Fin méthode

	/**
	 * Modifie la valeur de la position en y de la source
	 * 
	 * @param y La position en y de la source
	 */
	public void setY(int y) {
		this.y = y;
	}//Fin méthode

	/**
	 * Retourne la largeur de la source
	 * 
	 * @return La largeur de la source
	 */
	public int getLargeur() {
		return largeur;
	}//Fin méthode

	/**
	 * Modifie la valeur de la largeur de la source
	 * 
	 * @param largeur La largeur de la source
	 */
	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}//Fin méthode

	/**
	 * Retourne la hauteur de la source
	 * 
	 * @return La hauteur de la source
	 */
	public int getHauteur() {
		return hauteur;
	}//Fin méthode

	/**
	 * Modifie la valeur de la hauteur de la source
	 * 
	 * @param hauteur La hauteur de la source
	 */
	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}//Fin méthode
	
	@Override
	public boolean contient(double xPix, double yPix) {
		return false;
	}
}
