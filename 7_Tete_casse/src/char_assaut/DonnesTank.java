package char_assaut;

import java.awt.Graphics2D;
import java.io.Serializable;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextArea;

import GestionDesFichiers.GestionnaireDesDonnes;
import interfaces.Dessinable;
import menus.InterfaceGenerale;
import moteurPhysique.SVector3d;
import interfaces.Dessinable;

/**
 * Classe enregistrant les données du jeu de char d'assaut.
 * 
 * @author Liangchen Liu
 */
public class DonnesTank implements Serializable{
	private double hauteurDuComposantEnMetres;
	/** Position du char d'assaut en x */
	private double xTank = 1;
	/** Position du char d'assaut en y */
	private double yTank = (hauteurDuComposantEnMetres * 6) - 10;
	/** La position en x du premier coin du char d'assaut. */
	private double x1 = 1;
	/** La position en x du deuxième coin du char d'assaut. */
	private double x2 = 1 + 40;
	/** La position en y du premier coin du char d'assaut. */
	private double y1 = 1;
	/** La position en y du deuxième coin du char d'assaut. */
	private double y2 = 1 + 40;
	/** Angle de rotation lié au déplacement du char d'assaut. */
	private double theta = 0;
	

	public double getXTank() {
		return xTank;
	}
	public void setXTank(double xTank) {
		this.xTank = xTank;
	}
	public double getYTank() {
		return yTank;
	}
	public void setYTank(double yTank) {
		this.yTank = yTank;
	}
	public double getX1() {
		return x1;
	}
	public void setX1(double x1) {
		this.x1 = x1;
	}
	public double getX2() {
		return x2;
	}
	public void setX2(double x2) {
		this.x2 = x2;
	}
	public double getY1() {
		return y1;
	}
	public void setY1(double y1) {
		this.y1 = y1;
	}
	public double getY2() {
		return y2;
	}
	public void setY2(double y2) {
		this.y2 = y2;
	}
	public double getTheta() {
		return theta;
	}
	public void setTheta(double theta) {
		this.theta = theta;
	}


	

}
