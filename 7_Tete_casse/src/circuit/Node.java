package circuit;

import java.awt.Point;
import java.util.LinkedList;

/**
 * 
 * @author Ismaïl Boukari
 *
 */
public class Node {
	
	private double voltage;
	private double courant;
	private Point position;
	private Node next;
	private Node previous;

	
	public Node (Point position, double voltage, double courant) {
		this.voltage = voltage;
		this.courant = courant;
		this.position = position;
		next = null;
		previous = null;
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

	public Node getNext() {
		return next;
	}

	public void setNext(Node next) {
		this.next = next;
		next.setPrevious(this);
	}

	public Node getPrevious() {
		return previous;
	}

	public void setPrevious(Node previous) {
		this.previous = previous;
	}
	
}
