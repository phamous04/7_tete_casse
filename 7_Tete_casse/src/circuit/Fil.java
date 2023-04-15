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
 * @author Ismaïl Boukari
 *
 */
public class Fil implements Dessinable, Serializable, Selectionnable {

	final protected Color PLACEMENT_COLOR = new Color(0,0,0,100);
	final protected Color SELECTION_COLOR = new Color(127,255,212); 
	final protected Color HOVER_COLOR = new Color(108,180,238,180);

	protected Point origine;
	protected Point destination;
	protected Node origineNode;
	protected Node destinationNode;
	protected boolean enPlacement = true;
	protected boolean survole = false;
	protected boolean selectionne = false;
	/** Le courant traversant le fil */
	protected double courant = 0;
	/** Le potentiel électrique du fil */
	protected double potentiel = 0;
	protected double resistance = 0;
	
	/** La géométrie du fil */
	private Rectangle2D.Double fil = null;
	/** Les coordonnées x et y de l'extrémité de départ du fil */
	private int x, width;
	/** Les coordonnées x et y de l'extrémité d'arrivée du fil */
	private int y, height;
	// private Point origineReference = new Point();
	// private Point destinationReference = new Point();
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
	public Fil(int x, int y, int width, int height, double courant, double potentiel) {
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
		rectangleDeSelection = new Rectangle2D.Double(x-2, y-2, width+4, height+4);
	}//Fin méthode

	/**
	 * Cette méthode dessine le fil. Elle prend en paramètre un objet "Graphics2D".
	 */
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = g2d;
		if (selectionne) {
			g2dCopie.setColor(SELECTION_COLOR);
			g2dCopie.fill(rectangleDeSelection);
		} else if (survole) {
			g2dCopie.setColor(HOVER_COLOR);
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
	
	public int getX() {
		return x;
	}

	public int getWidth() {
		return width;
	}

	public int getY() {
		return y;
	}

	public int getHeight() {
		return height;
	}

	public void setX(int x) {
		int dx = x - this.x;
		System.out.println("dx: " + dx);
		if (origine != null && destination != null) {
			origine.setLocation(origine.getX() + dx, origine.getY());
			destination.setLocation(destination.getX() + dx, destination.getY());
			System.out.println("(DRAG) Origine: " + origine + ", Destination: " + destination);
		}
		this.x = x;
		creerLaGeometrie();
	}
	
	// Tin Pham
	public void setWidth(int width) {
		this.width = width;
		creerLaGeometrie();
	}
	
	// Tin Pham
	public void setY(int y) {
		int dy = y - this.y;
		System.out.println("dy: " + dy);
		if (origine != null && destination != null) {
			origine.setLocation(origine.getX(), origine.getY() + dy);
			destination.setLocation(destination.getX(), destination.getY() + dy);
			System.out.println("(DRAG) Origine: " + origine + ", Destination: " + destination);
		}
		this.y = y;
		creerLaGeometrie();
	}
	
	// Tin Pham
	public void setHeight(int height) {
		this.height = height;
		creerLaGeometrie();
	}

	// Ismaïl Boukari
	public Point getOrigine() {
		return origine;
	}

	// Ismaïl Boukari
	public void setOrigine(Point origine) {
		this.origine = origine;
	}

	// Ismaïl Boukari
	public Point getDestination() {
		return destination;
	}

	// Ismaïl Boukari
	public void setDestination(Point destination) {
		this.destination = destination;
	}

	// Ismaïl Boukari
	public Node getOrigineNode() {
		return origineNode;
	}

	// Ismaïl Boukari
	public void setOrigineNode(Node origineNode) {
		this.origineNode = origineNode;
	}
	
	// Ismaïl Boukari
	public Node getDestinationNode() {
		return destinationNode;
	}

	// Tin Pham
	public double getResistance() {
		return resistance;
	}

	// Tin Pham
	public void setResistance(double resistance) {
		this.resistance = resistance;
	}

		
	// Ismaïl Boukari
	public void setDestinationNode(Node destinationNode) {
		this.destinationNode = destinationNode;
	}

	// Ismaïl Boukari
	public boolean isSelectionne() {
		return selectionne;
	}

	// Ismaïl Boukari
	public void setSelectionne(boolean filSelectionne) {
		this.selectionne = filSelectionne;
	}

	// Ismaïl Boukari
	public boolean isSurvole() {
		return survole;
	}

	// Ismaïl Boukari
	public void setSurvole(boolean filSurvole) {
		this.survole = filSurvole;
	}
	
	// Ismaïl Boukari
	public Area getArea() {
		return new Area(fil);
	}

	// Ismaïl Boukari
	public void rotate90Deg() {
		// Les fils ne seront pas tournés.
	}
	
	// Ismaïl Boukari
	public void rotateMinus90Deg() {
		// Les fils ne seront pas tournés.
	}

	// Ismaïl Boukari
	public boolean isEnPlacement() {
		return enPlacement;
	}

	// Ismaïl Boukari
	public void setEnPlacement(boolean enPlacement) {
		this.enPlacement = enPlacement;
	}

	// public Point getOrigineReference() {
	// 	return origineReference;
	// }

	// public void setOrigineReference(Point origineReference) {
	// 	this.origineReference = origineReference;
	// }

	// public Point getDestinationReference() {
	// 	return destinationReference;
	// }

	// public void setDestinationReference(Point destinationReference) {
	// 	this.destinationReference = destinationReference;
	// }

}
