package curling;

import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.BasicStroke;
import java.awt.Color;

import interfaces.Dessinable;
import interfaces.Selectionnable;

import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;

import GestionDesFichiers.GestionnaireDesDonnes;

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

        g2dCopie.setColor(Color.blue);
        g2dCopie.fill(particule);
    }

    /**
     * Calcule la nouvelle vitesse et la nouvelle position de la balle apres
     * cet nouvel intervalle de temps.
     * 
     * @param deltaT intervalle de temps (pas)
     */
    public void avancerUnPas(double deltaT) {
        this.x += deltaT;
        creerLaGeometrie();

    }// fin méthode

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

}
