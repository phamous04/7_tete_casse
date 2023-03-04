package selecteur_niveau;

import java.awt.Graphics2D;
import java.awt.geom.RoundRectangle2D;

import interfaces.Dessinable;
import interfaces.Selectionnable;
/**
 * 
 * @author Ismaïl Boukari
 *
 */
public class RectangleNiveau implements Dessinable, Selectionnable {
	
	private int x;
	private int y;
	private int largeur;
	private int hauteur;
	private final int arc = 15;
	private RoundRectangle2D.Double rectangle;

	RectangleNiveau(int x, int y, int largeur, int hauteur) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
	}
	
	RectangleNiveau(int largeur, int hauteur) {
		this.x = 0;
		this.y = 0;
		this.largeur = largeur;
		this.hauteur = hauteur;
	}
	
	public  void creationDeLaGeometrie() {
		rectangle = new RoundRectangle2D.Double(this.x,this.y, this.largeur, this.hauteur, this.arc, this.arc);
	}
	
	@Override
	public void dessiner(Graphics2D g2d) {
		g2d.fill(rectangle);
	}
	
	public boolean contains(int x, int y) {
		return rectangle.contains(x, y);
	}
	
	public void setFrame(int x, int y, int largeur, int hauteur) {
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
	}

	public void setPosition(int x, int y) {
		this.x = x;
		this.y = y;
	}
	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public int getLargeur() {
		return largeur;
	}

	public int getHauteur() {
		return hauteur;
	}

	public void setX(int x) {
		this.x = x;
	}

	public void setY(int y) {
		this.y = y;
	}

	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}

	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}

	@Override
	public boolean contient(double xPix, double yPix) {
		
		return rectangle.contains(xPix, yPix);
	}
	
}
