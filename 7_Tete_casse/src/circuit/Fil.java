package circuit;

import java.awt.Graphics2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;

import interfaces.Dessinable;
import interfaces.Selectionnable;

public class Fil implements Dessinable, Serializable, Selectionnable {

	private double courant;
	private double potentiel;
	private Line2D.Double fils = null;
	private double x1, x2;
	private double y1, y2;

	public Fil(double courant, double potentiel) {
		this.courant = courant;
		this.potentiel = potentiel;
	}

	public Fil(double x1, double y1, double x2, double y2, double courant, double potentiel) {
		this.x1 = x1;
		this.y1 = y1;
		this.x2 = x2;
		this.y2 = y2;
		this.courant = courant;
		this.potentiel = potentiel;

		creerLaGeometrie();
	}

	private void creerLaGeometrie() {
		fils = new Line2D.Double(x1, y1, x2, y2);

	}

	@Override
	public void dessiner(Graphics2D g2d) {
		g2d.draw(fils);

	}

	public double getCourant() {
		return courant;
	}

	public void setCourant(double courant) {
		this.courant = courant;
	}

	public double getPotentiel() {
		return potentiel;
	}

	public void setPotentiel(double potentiel) {
		this.potentiel = potentiel;
	}

	@Override
	public boolean contient(double xPix, double yPix) {
		
		return false;
	}

}
