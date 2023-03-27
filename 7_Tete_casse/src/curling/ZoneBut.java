package curling;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

import interfaces.Dessinable;

public class ZoneBut implements Dessinable {

    private Rectangle2D.Double zoneBut;

    private double x;
    private double y;
    private double largeur;
    private double hauteur;
    private double pixelsParMetre;

    public ZoneBut(double x, double y, double largeur, double hauteur, double pixelsParMetre) {
        this.x = x;
        this.y = y;
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pixelsParMetre = pixelsParMetre;

        creerLaGeometrie();
    }

    private void creerLaGeometrie() {
        zoneBut = new Rectangle2D.Double(x, y, largeur, hauteur);

    }

    @Override
    public void dessiner(Graphics2D g2d) {
        Graphics2D g2dCopie = (Graphics2D) g2d.create();
        AffineTransform mat = new AffineTransform();

        g2dCopie.setColor(Color.darkGray);
        g2dCopie.fill(zoneBut);
    }

    public double getPixelsParMetre() {
        return pixelsParMetre;
    }

    public void setPixelsParMetre(double pixelsParMetre) {
        this.pixelsParMetre = pixelsParMetre;
    }

    public Rectangle2D.Double getZoneBut() {
        return zoneBut;
    }

    public void setZoneBut(Rectangle2D.Double zoneBut) {
        this.zoneBut = zoneBut;
    }

}
