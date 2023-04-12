package circuit;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.geom.Area;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Rectangle2D.Double;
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
	protected double courant = 0;
	/** Le potentiel électrique du fil */
	protected double potentiel = 0;
	/** La géométrie du fil */
	private Rectangle2D.Double fil = null;
	/** Les coordonnées x et y de l'extrémité de départ du fil */
	private double x, width;
	/** Les coordonnées x et y de l'extrémité d'arrivée du fil */
	private double y, height;
	
	private TypeResistance resistance = TypeResistance.RES_NUL;
	
	private Point origine;
	private Point destination;
	private Node origineNode;
	private Node destinationNode;
	protected boolean selectionne = false;
	private Rectangle2D.Double rectangleDeSelection;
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
	public Fil(double x, double y, double width, double height, double courant, double potentiel) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.courant = courant;
		this.potentiel = potentiel;

		creerLaGeometrie();
	} //Fin constructeur
	
	/**
	 * Crée un nouveau fil à partir d'un fil déjà créé (copie)
	 * @param fil
	 */
	public Fil(Fil fil) {
		this.x = fil.getX();
		this.y = fil.getY();
		this.width = fil.getWidth();
		this.height = fil.getHeight();
		this.courant = fil.getCourant();
		this.potentiel = fil.getPotentiel();
		this.origine = fil.getOrigine();
		this.destination = fil.getDestination();
		
		creerLaGeometrie();
	}//Fin méthode
	
	/**
	 * Cette méthode crée la géométrie du fil.
	 */
	private void creerLaGeometrie() {
		fil = new Rectangle2D.Double(x, y, width, height);
		rectangleDeSelection = new Rectangle2D.Double(x-5, y-5, width+10, height+10);
	}//Fin méthode

	/**
	 * Cette méthode dessine le fil. Elle prend en paramètre un objet "Graphics2D".
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = g2d;
		if (selectionne) {
			g2dCopie.setColor(Color.ORANGE);
			g2dCopie.fill(rectangleDeSelection);
			g2dCopie.setColor(Color.RED);
			g2dCopie.drawString("V = " + String.format("%." + 3 + "f", potentiel) + " volt(s)", (int)(x+width/2-15), (int)(y+height/2-15));
			g2dCopie.drawString("I = " + String.format("%." + 3 + "f", courant) + " ampère(s)", (int)(x+width/2-15), (int)(y+height/2-35));
		}
		g2dCopie.setColor(Color.BLACK);
		g2dCopie.fill(fil);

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
		return fil.contains(xPix, yPix);
	}//Fin méthode
	
	public double getX() {
		return x;
	}

	public double getWidth() {
		return width;
	}

	public double getY() {
		return y;
	}

	public double getHeight() {
		return height;
	}

	public void setX(double x) {
		this.x = x;
		creerLaGeometrie();
	}

	public void setWidth(double width) {
		this.width = width;
		creerLaGeometrie();
	}

	public void setY(double y) {
		this.y = y;
		creerLaGeometrie();
	}

	public void setHeight(double height) {
		this.height = height;
		creerLaGeometrie();
	}

	public Point getOrigine() {
		return origine;
	}

	public void setOrigine(Point origine) {
		this.origine = origine;
	}

	public Point getDestination() {
		return destination;
	}

	public void setDestination(Point destination) {
		this.destination = destination;
	}

	public Node getOrigineNode() {
		return origineNode;
	}

	public void setOrigineNode(Node origineNode) {
		this.origineNode = origineNode;
	}

	public Node getDestinationNode() {
		return destinationNode;
	}

	public TypeResistance getResistanceType() {
		return resistance;
	}

	public void setResistanceType(TypeResistance resistance) {
		this.resistance = resistance;
	}

	public void setDestinationNode(Node destinationNode) {
		this.destinationNode = destinationNode;
	}

	public boolean isSelectionne() {
		return selectionne;
	}

	public void setSelectionne(boolean filSelectionne) {
		this.selectionne = filSelectionne;
	}
	
	public Area getArea() {
		return new Area(fil);
	}
}
