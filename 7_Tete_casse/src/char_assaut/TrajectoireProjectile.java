package char_assaut;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;

public class TrajectoireProjectile {

	private double gravite;
	private double vitesse;
	private double vitesseX;
	private double vitesseY;
	private Path2D.Double ligneBrisee;
	private Area aireTest;
	private int nbSegmentsPourApproximer;
	private double pixelsParMetre=1;
	private double xMin;
	private double y;
	private double x;
	private double xInit;
	private double yInit;
	private double angle;
	private double temps;
	private boolean estDehors =false;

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
		//estDehors = true;
		
		for(int i =0;i<500;i++){
			//if(estDehors) {
				Ellipse2D.Double cerclePredict = new Ellipse2D.Double(x,y,5,5);
				g2dCopie.setColor(Color.black);
				g2dCopie.fill(cerclePredict);
				temps +=0.1;
				x=xInit+ vitesseX*temps;
				y= evalFonction(temps);
				//Area aireInterieur = new Area (cerclePredict);
				//Area aireTestSub = aireTest;
			//System.out.println("dessine " + i+ " fois");
				//aireInterieur.subtract(aireTestSub);
				//if(aireInterieur.isEmpty()) {
					//System.out.println("stopped");
					//estDehors=false;
			
		}
	}// fin méthode

	public Area getAireTest() {
		return aireTest;
	}
	public void setAireTest(Area aireTest) {
		this.aireTest = aireTest;
	}

}
