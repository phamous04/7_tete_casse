package char_assaut;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

import interfaces.Dessinable;
import moteurPhysique.*;

public class BouletCanonNormal extends BouletDeCanon implements Dessinable {

	private double diametre = 1;
	private Ellipse2D.Double boulet;
	private double angle;
	private double pixelsParMetre = 1;
	private double vitesseInit;

	public BouletCanonNormal(SVector3d position, SVector3d vitesse, SVector3d acceleration, SVector3d sommeDesForce,
			float masse, double dt, double diametre, double angle, double vitesseInit) {
		super(position, vitesse, acceleration, sommeDesForce, masse, dt);
		this.diametre = diametre;
		this.angle = angle;
		this.vitesseInit = vitesseInit;
		creerLaGeometrie();

	}// fin constructeur

	private void creerLaGeometrie() {
		boulet = new Ellipse2D.Double(position.getX(), position.getY(), diametre, diametre);

	}// fin methode

	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dPrive = (Graphics2D) g2d.create();
		g2dPrive.scale(pixelsParMetre, pixelsParMetre);
		g2dPrive.setColor(Color.cyan);
		g2dPrive.fill(boulet);
	}// fin methode 

	public void avancerUnPas(double deltaT) {
		this.step();
		creerLaGeometrie();
	}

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

	public float getMasse() {
		return masse;
	}

	public void setMasse(float masse) {
		this.masse = masse;
	}
}
