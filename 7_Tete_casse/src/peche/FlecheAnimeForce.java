package peche;

import java.awt.Graphics2D;
import java.awt.geom.Path2D;
import java.awt.geom.Path2D.Double;

import interfaces.Dessinable;

public class FlecheAnimeForce implements Dessinable{
	
	private double x,y;
	private Path2D.Double hauteurTriangle;
	private double largeur, hauteur;
	
	public FlecheAnimeForce(double x, double y, double hauteur, double largeur) {
		this.x = x;
		this.y = y;
		this.hauteur = hauteur;
		this.largeur = largeur;
		
		creerLaGeometrie();
	}
	
	
	public void creerLaGeometrie() {
		
		hauteurTriangle = new Path2D.Double();
		hauteurTriangle.moveTo(x, y + hauteur);
		hauteurTriangle.lineTo(x+largeur, y + hauteur);
		hauteurTriangle.lineTo(x+largeur/2, y );
		hauteurTriangle.closePath();
	}


	@Override
	public void dessiner(Graphics2D g2d) {
		g2d.fill(hauteurTriangle);
		
	}
	
	
	public double getX() {
		return x;
	}

	
	public void setX(double x) {
		this.x = x;
		creerLaGeometrie();
	}

	
	public double getY() {
		return y;
	}

	
	public void setY(double y) {
		this.y = y;
		creerLaGeometrie();
	}

	
	public double getLargeur() {
		return largeur;
	}

	
	public void setLargeur(double largeur) {
		this.largeur = largeur;
		creerLaGeometrie();
	}

	
	public double getHauteur() {
		return hauteur;
	}

	
	public void setHauteur(double hauteur) {
		this.hauteur = hauteur;
		creerLaGeometrie();
	}
}
