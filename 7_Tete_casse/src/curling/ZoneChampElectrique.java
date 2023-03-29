package curling;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

import interfaces.Dessinable;
import outils.OutilsImage;

public class ZoneChampElectrique implements Dessinable {

    private Rectangle2D.Double zoneChampElectrique;

    private double x;
    private double y;
    private double largeur;
    private double hauteur;
    private double pixelsParMetre;

    public ZoneChampElectrique(double x, double y, double largeur, double hauteur, double pixelsParMetre) {
        this.x = x;
        this.y = y;
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pixelsParMetre = pixelsParMetre;

        creerLaGeometrie();
    }

    private void creerLaGeometrie() {
        zoneChampElectrique = new Rectangle2D.Double(x, y, largeur, hauteur);

    }

    @Override
    public void dessiner(Graphics2D g2d) {
        Graphics2D g2dCopie = (Graphics2D) g2d.create();
        AffineTransform mat = new AffineTransform();
        mat.scale(pixelsParMetre, pixelsParMetre);

        g2dCopie.setColor(Color.LIGHT_GRAY);
        g2dCopie.fill(zoneChampElectrique);

    }

    public Rectangle2D.Double getZoneChampElectrique() {
        return zoneChampElectrique;
    }

    public void setZoneChampElectrique(Rectangle2D.Double zoneChampElectrique) {
        this.zoneChampElectrique = zoneChampElectrique;
    }

}
