package circuit;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.awt.geom.AffineTransform;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;

import interfaces.Selectionnable;
import outils.Utils;

/**
 * La classe Resistance représente une résistance dans un circuit. Elle hérite
 * de la classe Fil et implémentel'interface Selectionnable.
 * 
 * @author Tin Pham
 * @author Ismaïl Boukari
 *
 */
public class Resistance extends Fil implements Selectionnable {

	private final double pi = Math.PI;
	private final double piSur2 = pi/2;
	protected Point pointDeRotation;
	protected Rectangle2D.Double resFantome;
	protected double theta = 0;


	/** La résistance de la résistance */
	/** La coordonnée x du coin supérieur gauche de la résistance */
	private int x;
	/** La coordonnée y du coin supérieur gauche de la résistance */
	private int y;
	/** La largeur de la résistance */
	private int largeur;
	/** La hauteur de la résistance */
	private int hauteur;
	/** L'image du resistor */
	private Image resistor = null;
	private Rectangle2D.Double rectangleDeSelection;
	private Path2D.Double path = new Path2D.Double();
	List<Line2D.Double> lines = new ArrayList<>();

	private AffineTransform mat;

	// Tin Pham
	public Resistance() {
		super(0,0);
	}

	/**
	 * Constructeur de la classe Resistance.
	 *
	 * @param x          la coordonnée x du coin supérieur gauche de la résistance
	 * @param y          la coor du coin supérieur gauche de la résistance
	 * @param largeur    la largeur de la résistance
	 * @param hauteur    la hauteur de la résistancedonnée y
	 * @param courant    le courant dans la résistance
	 * @param potentiel  le potentiel de la résistance
	 * @param resistance la résistance de la résistance
	 * @param image      le chemin d'accès à l'image de la résistance
	 */
	public Resistance(int x, int y, double resistance) {
		super(0, 0);
		this.x = x;
		this.y = y;
		this.largeur = 50;
		this.hauteur = 50;
		this.resFantome = new Rectangle2D.Double(this.x, this.y+10, 50, 30);
		this.origine = new Point(x,y+25);
		this.destination = new Point(x+50,y+25);
		this.resistance = resistance;
		pointDeRotation = new Point(x+25, y+25);
		creerLaGeometrie();
	} //Fin constructeur
		
	// Tin Pham
	public void creerLaGeometrie() {
		double x = this.x;
		double y = this.y+25;
		this.resFantome = new Rectangle2D.Double(this.x, this.y+10, 50, 30);
		double step = 3.15;
		double spike = 10;
		lines.clear();
		lines.add(new Line2D.Double(x, y, x+step, y));
		x+=step;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		lines.add(new Line2D.Double(x, y, x+step, y+spike));
		x+=step;
		y+=spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		lines.add(new Line2D.Double(x, y, x+2*step, y-2*spike));
		x+=2*step;
		y-=2*spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		// lines.add(new Line2D.Double(x, y, x+step, y-spike));
		// x+=step;
		// y-=spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		lines.add(new Line2D.Double(x, y, x+2*step, y+2*spike));
		x+=2*step;
		y+=2*spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		// lines.add(new Line2D.Double(x, y, x+step, y+spike));
		// x+=step;
		// y+=spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		lines.add(new Line2D.Double(x, y, x+2*step, y-2*spike));
		x+=2*step;
		y-=2*spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		// lines.add(new Line2D.Double(x, y, x+step, y-spike));
		// x+=step;
		// y-=spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		lines.add(new Line2D.Double(x, y, x+2*step, y+2*spike));
		x+=2*step;
		y+=2*spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		// lines.add(new Line2D.Double(x, y, x+step, y+spike));
		// x+=step;
		// y+=spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		lines.add(new Line2D.Double(x, y, x+2*step, y-2*spike));
		x+=2*step;
		y-=2*spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		// lines.add(new Line2D.Double(x, y, x+step, y-spike));
		// x+=step;
		// y-=spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		lines.add(new Line2D.Double(x, y, x+2*step, y+2*spike));
		x+=2*step;
		y+=2*spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		// lines.add(new Line2D.Double(x, y, x+step, y+spike));
		// x+=step;
		// y+=spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		lines.add(new Line2D.Double(x, y, x+step, y-spike));
		x+=step;
		y-=spike;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
		lines.add(new Line2D.Double(x, y, x+step, y));
		// x+=step;
		// path.lineTo(x, y);
		// path.moveTo(x, y);
	}
	
	/**
	 * Cette méthode dessine la résistance. Elle prend en paramètre un objet "Graphics2D".
	 */
	@Override
	// Ismail Boukari
	public void dessiner(Graphics2D g2d) {
		
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		mat = g2dPrive.getTransform();
		mat.rotate(theta, pointDeRotation.x, pointDeRotation.y);
		// g2dPrive.draw(path);
		if (enPlacement) {
			g2dPrive.setColor(PLACEMENT_COLOR);
			g2dPrive.setStroke(new BasicStroke(4));
			for (Line2D line: lines) {
				g2dPrive.draw(mat.createTransformedShape(line));
			}
		} else {
			if (selectionne) {
				g2dPrive.setColor(SELECTION_COLOR);
				g2dPrive.setStroke(new BasicStroke(7));
				for (Line2D line: lines) {
					g2dPrive.draw(mat.createTransformedShape(line));
				}
			}
			if (survole) {
				g2dPrive.setColor(HOVER_COLOR);
				g2dPrive.setStroke(new BasicStroke(7));
				for (Line2D line: lines) {
					g2dPrive.draw(mat.createTransformedShape(line));
				}
				g2dPrive.setColor(Color.GREEN);
				g2dPrive.drawString("dV = " + String.format("%." + 3 + "f", courant*getResistance()) + " volt(s)", (int)(x+largeur/2-15), (int)(y+hauteur/2-15));
				g2dPrive.drawString("I = " + String.format("%." + 3 + "f", courant) + " ampère(s)", (int)(x+largeur/2-15), (int)(y+hauteur/2-35));
				g2dPrive.drawString("R = " + String.format("%." + 3 + "f", resistance) + " ohms(s)", (int)(x+largeur/2-15), (int)(y+hauteur/2-45));
			}

			g2dPrive.setColor(Color.black);
			g2dPrive.setStroke(new BasicStroke(4));
			for (Line2D line: lines) {
				g2dPrive.draw(mat.createTransformedShape(line));
			}
			if (origine != null && destination != null && survole) { // Je veux que les cercles apparaissent au dessus du fil.
				cercleOriginine.setFrame(origine.getX()-rayon/2, origine.getY()-rayon/2, rayon, rayon);
				cercleDestination.setFrame(destination.getX()-rayon/2, destination.getY()-rayon/2, rayon, rayon);
				g2dPrive.setColor(COULEUR_CERCLE);
				g2dPrive.fill(cercleOriginine);
				g2dPrive.fill(cercleDestination);
				g2dPrive.setStroke(new BasicStroke(2));
				g2dPrive.setColor(Color.BLACK);
				g2dPrive.draw(cercleOriginine);
				g2dPrive.draw(cercleDestination);
			}
		}
	}

	/**
	 * Cette méthode retourne la coordonnée x du coin supérieur gauche de la
	 * résistance.
	 *
	 * @return la coordonnée x du coin supérieur gauche de la résistance
	 */
	// Tin Pham
	public int getX() {
		return x;
	}//Fin méthode

	/**
	 * Modifie la coordonnée x de l'angle supérieur gauche de la résistance.
	 * 
	 * @param x la nouvelle coordonnée x de l'angle supérieur gauche de la
	 *          résistance
	 */
	// Tin Pham
	public void setX(int x) {
		this.x = x;
		pointDeRotation.x = x+largeur/2;
		origine.setLocation(x,y+25);
		destination.setLocation(x+50,y+25);
		Utils.rotatePoint(origine, pointDeRotation, theta);
		Utils.rotatePoint(destination, pointDeRotation, theta);
		creerLaGeometrie();
		if (!enPlacement) {
			generatePositionPoints();
		}
	}//Fin méthode

	/**
	 * Retourne la coordonnée y de l'angle supérieur gauche de la résistance.
	 * 
	 * @return la coordonnée y de l'angle supérieur gauche de la résistance
	 */
	// Tin Pham
	public int getY() {
		return y;
	}//Fin méthode

	/**
	 * Modifie la coordonnée y de l'angle supérieur gauche de la résistance.
	 * 
	 * @param y la nouvelle coordonnée y de l'angle supérieur gauche de la
	 *          résistance
	 */
	// Tin Pham
	public void setY(int y) {
		this.y = y;
		pointDeRotation.y = y+hauteur/2;
		origine.setLocation(x,y+25);
		destination.setLocation(x+50,y+25);
		Utils.rotatePoint(origine, pointDeRotation, theta);
		Utils.rotatePoint(destination, pointDeRotation, theta);
		creerLaGeometrie();
		if (!enPlacement) {
			generatePositionPoints();
		}	
	}//Fin méthode

	/**
	 * Retourne la largeur de la résistance.
	 * 
	 * @return largeur la largeur de la résistance
	 */
	// Tin Pham
	public int getLargeur() {
		return largeur;
	}//Fin méthode

	/**
	 * Modifie la largeur de la résistance.
	 * 
	 * @param largeur la nouvelle largeur de la résistance
	 */
	// Tin Pham
	public void setLargeur(int largeur) {
		this.largeur = largeur;
	}//Fin méthode

	/**
	 * Retourne la hauteur de la résistance.
	 * 
	 * @return la hauteur de la résistance
	 */
	// Ismaïl Boukari
	public int getHauteur() {
		return hauteur;
	}//Fin méthode

	/**
	 * Modifie la hauteur de la résistance.
	 * 
	 * @param hauteur la nouvelle hauteur de la résistance
	 */
	// Ismaïl Boukari
	public void setHauteur(int hauteur) {
		this.hauteur = hauteur;
	}//Fin méthode
	
	
	/**
	 *
	 * Cette méthode retourne si le fil contient le point (xPix, yPix). Elle prend
	 * en paramètre les coordonnées du point en pixels.
	 */
	@Override
	// Ismaïl Boukari
	public boolean contient(double xPix, double yPix) {
		AffineTransform matContient = new AffineTransform();
		matContient.rotate(theta, pointDeRotation.x, pointDeRotation.y);
		return matContient.createTransformedShape(resFantome).contains(xPix, yPix);
	}//Fin méthode
	
	// @Override
	// public Area getArea() {
	// 	return new Area(resFantome);
	// }

	// Ismaïl Boukari
	@Override
	public void rotate90Deg() {
		if (Utils.almostEqual(theta,2*pi, 0.01f)) {
			theta = piSur2;
		}
		else {
			theta += piSur2;
		}
		origine.setLocation(x+25,y+50);
		destination.setLocation(x+25,y);
		Utils.rotatePoint(origine, pointDeRotation, theta);
		Utils.rotatePoint(destination, pointDeRotation, theta);
		if (!enPlacement) {
			generatePositionPoints();
		}
	}
	
	// Ismaïl Boukari
	@Override
	public void rotateMinus90Deg() {
		if (Utils.almostEqual(theta,-2*pi, 0.01f)) {
			theta = -piSur2;
		}
		else {
			theta -= piSur2;
		}
		origine.setLocation(x+25,y+50);
		destination.setLocation(x+25,y);
		Utils.rotatePoint(origine, pointDeRotation, theta);
		Utils.rotatePoint(destination, pointDeRotation, theta);
		if (!enPlacement) {
			generatePositionPoints();
		}
	}
	
}
