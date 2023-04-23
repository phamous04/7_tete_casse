package char_assaut;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;

import interfaces.Dessinable;
import moteurPhysique.*;


/**
 * Classe qui crée un objet de type boulet de canon normal
 * @author Jason Yin
 *
 */

public class BouletCanonNormal extends BouletDeCanon implements Dessinable {

	private double diametre = 1;
	private Ellipse2D.Double boulet;
	private double angle;
	private double pixelsParMetre = 1;
	private double vitesseInit;
	private Area aireBoulet;
	private Shape bouletTransfo;

	/**
	 * Crée un boulet de canon normal
	 * @param position Position du boulet de canon
	 * @param vitesse Vitesse du boulet de canon
	 * @param acceleration Accélération du boulet de canon
	 * @param sommeDesForce Somme des forces appliquées du boulet de canon
	 * @param masse Masse du boulet de canon
	 * @param dt Différence de temps entre les incrémentations de la simulation
	 * @param diametre Diametre du boulet de canon
	 * @param angle Angle de tir du canon
	 * @param vitesseInit Vitesse de tir initial du boulet de canon
	 */
	public BouletCanonNormal(SVector3d position, SVector3d vitesse, SVector3d acceleration, SVector3d sommeDesForce,
			double masse, double dt, double diametre, double angle, double vitesseInit,double pixelsParMetre) {
		super(position, vitesse, acceleration, sommeDesForce, masse);
		this.diametre = diametre;
		this.angle = angle;
		this.vitesseInit = vitesseInit;
		this.pixelsParMetre = pixelsParMetre;
		creerLaGeometrie();

	}//fin du constructeur

	/**
	 * Crée la géométrie du boulet de canon
	 */

	private void creerLaGeometrie() {
		boulet = new Ellipse2D.Double(position.getX(), position.getY(), diametre, diametre);
	}//fin de méthode

	/**
	 * Permet de dessiner la balle, sur le contexte graphique passe en parametre.
	 * @param g2d contexte graphique
	 */
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		AffineTransform mat = new AffineTransform();
		mat.scale(pixelsParMetre, pixelsParMetre);
		bouletTransfo=mat.createTransformedShape(boulet);
		aireBoulet= new Area(bouletTransfo);
		//System.out.println(pixelsParMetre);
		g2dPrive.setColor(Color.CYAN );
		//g2dPrive.fill(boulet);
		g2dPrive.fill(bouletTransfo);
	}//fin de méthode

	/**
	 * Calcule la nouvelle vitesse et la nouvelle position de la balle apres
	 * cet nouvel intervalle de temps.
	 * @param deltaT intervalle de temps (pas)
	 */
	public void avancerUnPas(double deltaT) {
		RK4.step(this,deltaT);
		creerLaGeometrie();
	}//fin méthode
	
	
	public SVector3d getPosition() {
		return position;
	}

	public void setPosition(SVector3d position) {
		this.position = position;
		creerLaGeometrie();
	}

	public SVector3d getVitesse() {
		return vitesse;
	}

	public void setVitesse(SVector3d vitesse) {
		this.vitesse = vitesse;
		creerLaGeometrie();
	}

	public SVector3d getAcceleration() {
		return acceleration;
	}

	public void setAcceleration(SVector3d acceleration) {
		this.acceleration = acceleration;
	}

	public SVector3d getSommeDesForces() {
		return sommeDesForces;
	}

	public void setSommeDesForces(SVector3d sommeDesForce) {
		this.sommeDesForces = sommeDesForce;
	}

	public double getMasse() {
		return masse;
	}

	public void setMasse(double masse) {
		this.masse = masse;
	}


	public Area getAireBoulet() {
		return aireBoulet;
	}

	public void setAireBoulet(Area aireBoulet) {
		this.aireBoulet = aireBoulet;
	}

	public double getPixelsParMetre() {
		return pixelsParMetre;
	}

	public void setPixelsParMetre(double pixelsParMetre) {
		this.pixelsParMetre = pixelsParMetre;
	}	
	/**
	 * Permet de retourner la position du boulet de canon sous forme de String
	 * @return  la position du boulet de canon
	 */
	public String positionToString() {
		return String.format("[%.2f",position.getX())+" , "+String.format("%.2f]",position.getY());
	}
	/**
	 * Permet de retourner la vitesse du boulet de canon sous forme de String
	 * @return  la vitesse du boulet de canon
	 */
	public String vitesseToString() {
		return String.format("[%.2f",vitesse.getX())+" , "+String.format("%.2f]",-vitesse.getY());
	}
	/**
	 * Permet de retourner l'accélération du boulet de canon sous forme de String
	 * @return  l'accélération du boulet de canon
	 */
	public String accelToString() {
		return String.format("[%.2f",acceleration.getX())+" , "+String.format("%.2f]",-acceleration.getY());
	}
	/**
	 * Permet de retourner la somme des forces du boulet de canon sous forme de String
	 * @return  la somme des forces du boulet de canon
	 */
	public String sommeForcesToString() {
		return String.format("[%.2f",sommeDesForces.getX())+" , "+String.format("%.2f]",sommeDesForces.getY());
	}
	
}//fin classe
