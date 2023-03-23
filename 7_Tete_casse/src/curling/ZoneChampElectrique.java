package curling;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

import interfaces.Dessinable;

public class ZoneChampElectrique implements Dessinable {

    private Rectangle2D zoneChampElectrique;

    private double x;
    private double y;
    private double largeur;
    private double hauteur;

    public ZoneChampElectrique(double x, double y, double largeur, double hauteur) {
        this.x = x;
        this.y = y;
        this.largeur = largeur;
        this.hauteur = hauteur;

        creerLaGeometrie();
    }

    private void creerLaGeometrie() {
        zoneChampElectrique = new Rectangle2D.Double(x, y, largeur, hauteur);

    }

    @Override
    public void dessiner(Graphics2D g2d) {
        Graphics2D g2dCopie = (Graphics2D) g2d.create();

        g2dCopie.setColor(Color.LIGHT_GRAY);
        g2dCopie.fill(zoneChampElectrique); 

    }
}
