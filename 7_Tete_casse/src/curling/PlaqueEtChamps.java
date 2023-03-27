package curling;

import java.awt.Color;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.Graphics2D;

import interfaces.Dessinable;
import moteurPhysique.MoteurPhysiqueElecMag;

public class PlaqueEtChamps implements Dessinable {

    private Rectangle2D.Double plaques;

    private double x;
    private double y;
    private double largeur;
    private double hauteur;
    private double pixelsParMetre;

    public PlaqueEtChamps(double x, double y, double largeur, double hauteur, double pixelsParMetre) {
        this.x = x;
        this.y = y;
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pixelsParMetre = pixelsParMetre;

        creerLaGeometrie();
    }

    private void creerLaGeometrie() {
        plaques = new Rectangle2D.Double(x, y, largeur, hauteur);

    }

    @Override
    public void dessiner(Graphics2D g2d) {
        Graphics2D g2dCopie = (Graphics2D) g2d.create();
        AffineTransform mat = new AffineTransform();
        mat.scale(pixelsParMetre, pixelsParMetre);
        
        g2dCopie.setColor(Color.darkGray);
        // g2dCopie.scale(pixelsParMetre, pixelsParMetre);
        // g2dCopie.fill(mat.createTransformedShape(plaques));
        g2dCopie.fill(plaques);
    }

    

    public double getPixelsParMetre() {
        return pixelsParMetre;
    }

    public void setPixelsParMetre(double pixelsParMetre) {
        this.pixelsParMetre = pixelsParMetre;
    }

    public Rectangle2D.Double getPlaques() {
        return plaques;
    }

    public void setPlaques(Rectangle2D.Double plaques) {
        this.plaques = plaques;
    }

}
