package circuit;

import java.awt.Graphics2D;
import java.awt.geom.Line2D;
import java.io.Serializable;

import interfaces.Dessinable;
import interfaces.Selectionnable;

/**
 * Cette classe représente un fil électrique dans le circuit électrique. Un fil
 * possède un courant et un potentiel, ainsi que des coordonnées de début et de
 * fin. Il implémente les interfaces "Dessinable" et "Selectionnable".
 * 
 * @author Tin Pham
 *
 */
public class Fil implements Dessinable, Serializable, Selectionnable {

	/** Le courant traversant le fil */
	private double courant;
	/** Le potentiel électrique du fil */
	private double potentiel;
	/** La géométrie du fil */
	private Line2D.Double fils = null;
	/** Les coordonnées x et y de l'extrémité de départ du fil */
	private double x1, x2;
	/** Les coordonnées x et y de l'extrémité d'arrivée du fil */
	private double y1, y2;

	/**
	 * Crée un nouveau fil avec le courant et le potentiel donnés. Les coordonnées
	 * des extrémités ne sont pas spécifiées.
	 * 
	 * @param courant   Le courant traversant le fil.
	 * @param potentiel Le potentiel électrique du fil.
	 */
	public Fil(double courant, double potentiel) {
		this.courant = courant;
		this.potentiel = potentiel;
	} //Fin constructeur

	/**
	 * Crée un nouveau fil avec les coordonnées des extrémités, le courant et le potentiel donnés.
	 * @param x1 La coordonnée x de l'extrémité de départ du fil.
	 * @param y1 La coordonnée y de l'extrémité de départ du fil.
	 * @param x2 La coordonnée x de l'extrémité d'arrivée du fil.
	 * @param y2 La coordonnée y de l'extrémité d'arrivée du fil.
	 * @param courant Le courant traversant le fil.
	 * @param potentiel Le potentiel électrique du fil.
	 */
	public Fil(double x1, double y1, double x2, double y2, double courant, double potentiel) {
		this.x1 = x1;
		this.y1 = y1;
		this.x2 = x2;
		this.y2 = y2;
		this.courant = courant;
		this.potentiel = potentiel;

		creerLaGeometrie();
	} //Fin constructeur

	/**
	 * Cette méthode crée la géométrie du fil.
	 */
	private void creerLaGeometrie() {
		fils = new Line2D.Double(x1, y1, x2, y2);

	}//Fin méthode

	/**
	 * Cette méthode dessine le fil. Elle prend en paramètre un objet "Graphics2D".
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		g2d.draw(fils);

	}//Fin méthode

	/**
	 * Cette méthode retourne le courant dans le fil.
	 * 
	 * @return courant Le courant
	 */
	public double getCourant() {
		return courant;
	}//Fin méthode

	/**
	 * Cette méthode modifie le courant dans le fil. Elle prend en paramètre le
	 * nouveau courant.
	 * 
	 * @param courant Le courant
	 */
	public void setCourant(double courant) {
		this.courant = courant;
	}//Fin méthode

	/**
	 * Cette méthode retourne le potentiel dans le fil.
	 * 
	 * @return potentiel Le potentiel
	 */
	public double getPotentiel() {
		return potentiel;
	}//Fin méthode

	/**
	 * Cette méthode modifie le potentiel dans le fil. Elle prend en paramètre le
	 * nouveau potentiel.
	 * 
	 * @param potentiel Le potentiel
	 */
	public void setPotentiel(double potentiel) {
		this.potentiel = potentiel;
	}//Fin méthode

	/**
	 *
	 * Cette méthode retourne si le fil contient le point (xPix, yPix). Elle prend
	 * en paramètre les coordonnées du point en pixels.
	 */
	@Override
	public boolean contient(double xPix, double yPix) {

		return fils.contains(xPix, yPix);
	}//Fin méthode

}
