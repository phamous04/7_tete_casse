package char_assaut;

import java.io.Serializable;

/**
 * Classe enregistrant les données du jeu de char d'assaut.
 * 
 * @author Liangchen Liu
 */
public class DonnesTank implements Serializable{
	/** Version de sérialisation de la classe */
	private static final long serialVersionUID = 104L;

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
	private double angleTir = 20;
	private double nbPVJoueur = 100;
	private double nbBoucJoueur=50;
	private double nbPVEnnemi=100;
	private double nbBoucEnnemi=50;
	private double nbTour=0;
	
	
	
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

	public double getAngleTir() {
		return angleTir;
	}
	public void setAngleTir(double angleTir) {
		this.angleTir = angleTir;
	}
	public double getNbPVJoueur() {
		return nbPVJoueur;
	}
	public void setNbPVJoueur(double nbPVJoueur) {
		this.nbPVJoueur = nbPVJoueur;
	}
	public double getNbBoucJoueur() {
		return nbBoucJoueur;
	}
	public void setNbBoucJoueur(double nbBoucJoueur) {
		this.nbBoucJoueur = nbBoucJoueur;
	}
	public double getNbPVEnnemi() {
		return nbPVEnnemi;
	}
	public void setNbPVEnnemi(double nbPVEnnemi) {
		this.nbPVEnnemi = nbPVEnnemi;
	}
	public double getNbBoucEnnemi() {
		return nbBoucEnnemi;
	}
	public void setNbBoucEnnemi(double nbBoucEnnemi) {
		this.nbBoucEnnemi = nbBoucEnnemi;
	}
	public double getNbTour() {
		return nbTour;
	}
	public void setNbTour(double nbTour) {
		this.nbTour = nbTour;
	}

}
