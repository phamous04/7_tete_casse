package curling;

import java.awt.Graphics2D;
import java.awt.Color;

import interfaces.Dessinable;
import interfaces.Selectionnable;

import java.awt.geom.Ellipse2D;

public class Particule implements Dessinable, Selectionnable {

    private Ellipse2D.Double particule;

    public Particule() {

        
        creerLaGeometrie();
    }

    private void creerLaGeometrie() {
        particule = new Ellipse2D.Double(200,200, 100, 100);
        


    }

    public void dessiner(Graphics2D g2d) {
        Graphics2D g2dCopie = (Graphics2D) g2d.create();
        g2dCopie.setColor(Color.red);
        g2dCopie.fill(particule);
    }

    @Override
    public boolean contient(double xPix, double yPix) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'contient'");
    }

}
