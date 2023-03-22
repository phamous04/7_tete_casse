package char_assaut;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

import interfaces.Dessinable;

public class Canon implements Dessinable{

	private double x,y;
	private double largeur;
	private double longueur;
	private double angle;
	private double pixelsParMetre = 1;
	
	private Rectangle2D.Double canon = null;

	public Canon (double x, double y, double largeur, double longueur,double angle) {
		this.x=x;
		this.y=y;
		this.largeur=largeur;
		this.longueur=longueur;
		this.angle=angle;
		creerLaGeometrie();
	}
	private void creerLaGeometrie() {
		canon=new Rectangle2D.Double(x, y, longueur, largeur);
	}
	
	private double calculPositionCanon() {
		return angle*(Math.PI/180);
	}
	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = (Graphics2D) g2d.create();
		g2dCopie.rotate(angle-calculPositionCanon(),x,y);
		g2dCopie.setColor(Color.ORANGE);
		g2dCopie.fill(canon);
	}
	public double getX() {
		return x;
		
	}
	public void setX(double x) {
		this.x = x;
		creerLaGeometrie() ;
	}
	public double getY() {
		return y;
	}
	public void setY(double y) {
		this.y = y;
		creerLaGeometrie(); 
	}
	public double getLargeur() {
		return largeur;
	}
	public void setLargeur(double largeur) {
		this.largeur = largeur;
	}
	public double getLongueur() {
		return longueur;
	}
	public void setLongueur(double longueur) {
		this.longueur = longueur;
	}
	public double getAngle() {
		return angle;
	}
	public void setAngle(double angle) {
		this.angle = angle;
		creerLaGeometrie();
	}
	public double getPixelsParMetre() {
		return pixelsParMetre;
	}
	public void setPixelsParMetre(double pixelsParMetre) {
		this.pixelsParMetre = pixelsParMetre;
	}
}
