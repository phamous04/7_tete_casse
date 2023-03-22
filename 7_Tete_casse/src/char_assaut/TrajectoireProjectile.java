package char_assaut;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;

public class TrajectoireProjectile {

	private double gravite;
	private double vitesse;
	private double vitesseX;
	private double vitesseY;
	private Path2D.Double ligneBrisee;
	private int nbSegmentsPourApproximer;
	private double pixelsParMetre=1;
	private double xMin;
	private double y;
	private double x;
	private double xInit;
	private double yInit;
	private double angle;
	private double temps;
	
	public TrajectoireProjectile(double x,double y,double angle,
			double gravite,double vitesse,double pixelsParMetre) {
		this.x = x;
		this.y=y;
		this.xInit=x+5
				;
		this.yInit=y;
		this.gravite = gravite;
		this.vitesse = vitesse;
		this.angle=angle;
		this.vitesseX=Math.cos(Math.toRadians(angle))*vitesse;
		this.vitesseY=Math.sin(Math.toRadians(angle))*vitesse;
		this.pixelsParMetre = pixelsParMetre;
		this.temps=0;
	}
	private void creerLaGeometrie() {
		double x, y,xMax;

		ligneBrisee = new Path2D.Double();
		x = 0; // on commence a l'extreme gauche
		y = evalFonction(x);
		xMax=300;
		ligneBrisee.moveTo(x, y);

		for (int k = 1; k < nbSegmentsPourApproximer + 1; k++) {

			x = xMin + k * (xMax - xMin) / nbSegmentsPourApproximer; // on calcule le nouveau x, un peu plus loin,
																		// où on évaluera la fonction de nouveau

			y = evalFonction(x); // modifier cette ligne!!!
			ligneBrisee.lineTo(x, y); // modifier cette ligne!!!

		} // fin for
	}// fin méthode
	
	public double evalFonction(double x) {
		double y;

		y = (yInit+5)-((gravite/-2)*(x*x)- (vitesseY) * x );

		return (y);
	}// fin méthode
	
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = (Graphics2D) g2d.create();
		for ( int i = 0; i<1000;i++) {
			g2dCopie.fill(new Ellipse2D.Double(x,y,5,5));
			temps +=0.1;
			x=xInit+ vitesseX*temps;
			y= evalFonction(temps);
		}
	}// fin méthode
	
	private double formuleQuad() {
		double rac1,rac2;
		double resultat=0;
		rac1=(-vitesse + (Math.sqrt(vitesse*vitesse-4*gravite*xMin)/2*gravite));
		rac2=(-vitesse - (Math.sqrt(vitesse*vitesse-4*gravite*xMin)/2*gravite));
		if(rac1>rac2) {
			resultat=rac1;
		}else {
			resultat=rac2;
		}
		return resultat;
	}
	
}
