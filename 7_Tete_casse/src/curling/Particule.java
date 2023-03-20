package curling;

import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.BasicStroke;
import java.awt.Color;

import interfaces.Dessinable;
import interfaces.Selectionnable;

import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;

public class Particule implements Dessinable, Selectionnable {

    private Ellipse2D.Double particule;


    private double x;
    private double y;
    private double largeur;
    private double hauteur;

    private boolean particuleSelectionne;

    public Particule(double x, double y, double largeur, double hauteur) {
        this.x = x;
        this.y = y;
        this.largeur = largeur;
        this.hauteur = hauteur;

        creerLaGeometrie();
    }

    private void creerLaGeometrie() {

        particule = new Ellipse2D.Double(x, y, largeur, hauteur);

    }

    public void dessiner(Graphics2D g2d) {
        Graphics2D g2dCopie = (Graphics2D) g2d.create();
        
        if (particuleSelectionne) {
            g2d.setStroke(new BasicStroke(4));
			g2d.setColor(Color.black);
            g2d.draw(particule);
        } 

        g2dCopie.setColor(Color.red);
        g2dCopie.fill(particule);
    }

    @Override
    public boolean contient(double xPix, double yPix) {
        if (particule.contains(xPix, yPix)) {
            return true;
            
        } else {
            return false;

        }
    }


    public boolean getParticuleSelectionne() {
        return particuleSelectionne;
    }

    public void setParticuleSelectionne(boolean selection) {
        this.particuleSelectionne = selection;
    }

    

}
