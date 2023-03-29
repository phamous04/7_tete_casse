package curling;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

import interfaces.Dessinable;
import outils.OutilsImage;

public class ZoneBut implements Dessinable {

    private Rectangle2D.Double zoneBut;

    private double x;
    private double y;
    private double largeur;
    private double hauteur;
    private double pixelsParMetre;

    private Image image = null;

    public ZoneBut(double x, double y, double largeur, double hauteur, double pixelsParMetre, String image) {
        this.x = x;
        this.y = y;
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pixelsParMetre = pixelsParMetre;

        this.image = OutilsImage.lireImageEtRedimensionner(image, (int) largeur, (int) hauteur);

        creerLaGeometrie();
    }

    private void creerLaGeometrie() {
        zoneBut = new Rectangle2D.Double(x, y, largeur, hauteur);

    }

    @Override
    public void dessiner(Graphics2D g2d) {
        Graphics2D g2dCopie = (Graphics2D) g2d.create();
        AffineTransform mat = new AffineTransform();

        g2dCopie.setColor(Color.magenta);
        g2dCopie.fill(zoneBut);
        g2dCopie.drawImage(image, (int) x, (int) y, null);
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getLargeur() {
        return largeur;
    }

    public void setLargeur(double largeur) {
        this.largeur = largeur;
    }

    public double getHauteur() {
        return hauteur;
    }

    public void setHauteur(double hauteur) {
        this.hauteur = hauteur;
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
