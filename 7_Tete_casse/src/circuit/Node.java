package circuit;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.geom.Ellipse2D;
import java.io.Serializable;
import java.util.LinkedList;

import interfaces.Dessinable;
import interfaces.Selectionnable;

/**
 * 
 * @author Ismaïl Boukari
 *
 */
public class Node implements Serializable,Dessinable,Selectionnable{
	
	private double voltage;
	private double courant;
	private Point position;
	private Node next;
	private Ellipse2D.Double cercle;
	private final double rayon = 10;
	private boolean afficherVoltage = false;
	
	public Node (Point position, double voltage, double courant) {
		this.voltage = voltage;
		this.courant = courant;
		this.position = position;
		cercle = new Ellipse2D.Double(position.getX()-rayon/2,position.getY()-rayon/2,rayon,rayon);
		next = null;
	}
	
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = g2d;
		g2dCopie.setColor(Color.BLUE);
		g2dCopie.fill(cercle);
		g2dCopie.setColor(Color.GREEN);
		if (afficherVoltage){
			g2dCopie.drawString("V = " + String.format("%." + 3 + "f", voltage) + " volt(s)", (int)position.getX()-15, (int)position.getY()-15);
			g2dCopie.drawString("I = " + String.format("%." + 3 + "f", courant) + " ampère(s)", (int)position.getX()-15, (int)position.getY()-35);
		}
	}
	
	public boolean isAfficherVoltage() {
		return afficherVoltage;
	}

	public void setAfficherVoltage(boolean afficherVoltage) {
		this.afficherVoltage = afficherVoltage;
	}

	public double getVoltage() {
		return voltage;
	}

	public void setVoltage(double voltage) {
		this.voltage = voltage;
	}

	public double getCourant() {
		return courant;
	}

	public void setCourant(double courant) {
		this.courant = courant;
	}

	public Point getPosition() {
		return position;
	}

	public void setPosition(Point position) {
		this.position = position;
	}

	public Node next() {
		return next;
	}

	public void setNext(Node next) {
		this.next = next;
	}

	@Override
	public boolean contient(double xPix, double yPix) {
		return cercle.contains(xPix, yPix);
	}

	

	
}
