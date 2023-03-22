package curling;

import java.awt.Color;
import java.awt.geom.Rectangle2D;
import java.awt.Graphics2D;

import interfaces.Dessinable;
import moteurPhysique.MoteurPhysiqueElecMag;



public class PlaqueEtChamps implements Dessinable{

    private MoteurPhysiqueElecMag moteurPhysiqueElecMag = new MoteurPhysiqueElecMag();

    private Rectangle2D plaques;

    private double x;
    private double y;
    private double largeur;
    private double hauteur;

    public PlaqueEtChamps(double x, double y, double largeur, double hauteur) {
        this.x = x;
        this.y = y;
        this.largeur = largeur;
        this.hauteur = hauteur;


        creerLaGeometrie();
    }

    private void creerLaGeometrie() {
        plaques = new Rectangle2D.Double(x, y, largeur, hauteur);

    }

    @Override
    public void dessiner(Graphics2D g2d) {
       Graphics2D g2dCopie = (Graphics2D) g2d.create();

       g2dCopie.setColor(Color.darkGray);
       g2dCopie.fill(plaques);
    }

}
