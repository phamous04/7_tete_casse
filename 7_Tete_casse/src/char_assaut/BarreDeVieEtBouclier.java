package char_assaut;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

import interfaces.Dessinable;

public class BarreDeVieEtBouclier implements Dessinable {
	private int nbPointDeVie;
	private int nbBouclier;
	private final int NB_POINT_DE_VIE_INIT = 100;
	private final int NB_POINT_BOUCLIER_INIT = 50;
	private double xPointDeVie;
	private double yPointDeVie;
	private double xBouclier;
	private double yBouclier;
	private double hauteurBarreVie = 10;
	private double hauteurBarreBouclier = 5;
	private double largeurBarreDeVie;
	private double largeurBarreBouclier;
	private Rectangle2D.Double barreDeVie;
	private Rectangle2D.Double barreBouclier;
	private Rectangle2D.Double barreDeViePerdue;
	private Rectangle2D.Double barreBouclierPerdu;

	public BarreDeVieEtBouclier ( int nbPointDeVie,int nbBouclier,double xPointDeVie,
			double yPointDeVie, double xBouclier, double yBouclier,double largeur ) {
		this.nbPointDeVie=nbPointDeVie;
		this.nbBouclier=nbBouclier;
		this.xPointDeVie=xPointDeVie;
		this.yPointDeVie=yPointDeVie;
		this.xBouclier=xBouclier;
		this.yBouclier=yBouclier;
		this.largeurBarreDeVie=largeur;
		this.largeurBarreBouclier = largeur;
		creerLaGeometrie();
	}

	private void creerLaGeometrie() {
		barreDeVie = new Rectangle2D.Double (xPointDeVie,yPointDeVie,largeurBarreDeVie,hauteurBarreVie);
		barreBouclier = new Rectangle2D.Double(xBouclier, yBouclier, largeurBarreBouclier,hauteurBarreBouclier);
	}

	@Override
	public void dessiner(Graphics2D g2d) {
		Graphics2D g2dCopie = g2d;
		g2dCopie.setColor(Color.green);
		g2dCopie.fill(barreDeVie);
		g2dCopie.setColor(Color.blue);
		g2dCopie.fill(barreBouclier);
		
		gererPerteDeVieEtBouclier();
		g2dCopie.setColor(Color.red);
		g2dCopie.fill(barreDeViePerdue);
		g2dCopie.setColor(Color.darkGray);
		g2dCopie.fill(barreBouclierPerdu);
		
	}
	
	private void gererPerteDeVieEtBouclier() {
		double largeurBarreDeViePerdue = ((-(nbPointDeVie-NB_POINT_DE_VIE_INIT)*largeurBarreDeVie)/NB_POINT_DE_VIE_INIT);
		double xBarreDeViePerdue = xPointDeVie+largeurBarreDeVie-largeurBarreDeViePerdue;
		barreDeViePerdue= new Rectangle2D.Double(xBarreDeViePerdue,yPointDeVie,largeurBarreDeViePerdue,hauteurBarreVie);
		double largeurBarreBouclierPerdu = ((-(nbBouclier-NB_POINT_BOUCLIER_INIT)*largeurBarreBouclier)/NB_POINT_BOUCLIER_INIT);
		double xBarreBouclierPerdu = xBouclier+largeurBarreBouclier-largeurBarreBouclierPerdu;
		barreBouclierPerdu = new Rectangle2D.Double(xBarreBouclierPerdu,yPointDeVie,largeurBarreBouclierPerdu,hauteurBarreBouclier);
		System.out.println("largeurViePerdu: "+ largeurBarreDeViePerdue);
		System.out.println("largeur: "+largeurBarreDeVie);
	}
	
	public double getNbPointDeVie() {
		return nbPointDeVie;
	}
	public void setNbPointDeVie(int nbPointDeVie) {
		this.nbPointDeVie = nbPointDeVie;
	}
	public double getNbBouclier() {
		return nbBouclier;
	}
	public void setNbBouclier(int nbBouclier) {
		this.nbBouclier = nbBouclier;
	}
	public double getxPointDeVie() {
		return xPointDeVie;
	}
	public void setxPointDeVie(double xPointDeVie) {
		this.xPointDeVie = xPointDeVie;
	}
	public double getyPointDeVie() {
		return yPointDeVie;
	}
	public void setyPointDeVie(double yPointDeVie) {
		this.yPointDeVie = yPointDeVie;
	}
	public double getxBouclier() {
		return xBouclier;
	}
	public void setxBouclier(double xBouclier) {
		this.xBouclier = xBouclier;
	}
	public double getyBouclier() {
		return yBouclier;
	}
	public void setyBouclier(double yBouclier) {
		this.yBouclier = yBouclier;
	}
	public double getHauteurBarreVie() {
		return hauteurBarreVie;
	}
	public void setHauteurBarreVie(double hauteurBarreVie) {
		this.hauteurBarreVie = hauteurBarreVie;
	}
	public double getHauteurBarreBouclier() {
		return hauteurBarreBouclier;
	}
	public void setHauteurBarreBouclier(double hauteurBarreBouclier) {
		this.hauteurBarreBouclier = hauteurBarreBouclier;
	}

	public double getLargeurBarreDeVie() {
		return largeurBarreDeVie;
	}

	public void setLargeurBarreDeVie(double largeurBarreDeVie) {
		this.largeurBarreDeVie = largeurBarreDeVie;
	}

	public double getLargeurBarreBouclier() {
		return largeurBarreBouclier;
	}

	public void setLargeurBarreBouclier(double largeurBarreBouclier) {
		this.largeurBarreBouclier = largeurBarreBouclier;
	}



}
