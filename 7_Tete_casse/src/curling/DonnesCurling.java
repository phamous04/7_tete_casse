package curling;

import java.io.Serializable;

/**
 * Classe enregistrant les donnés du jeu de curling.
 * 
 * @author Liangchen Liu
 */
public class DonnesCurling implements Serializable{
    private static final long serialVersionUID = 102L;

    private double xParticule = 500;
    private double yParticule = 300;


    public double getXParticule() {
        return xParticule;
    }
    public void setXParticule(double x) {
        this.xParticule = x;
    }
    public double getYParticule() {
        return yParticule;
    }
    public void setYParticule(double y) {
        this.yParticule = y;
    }

    
}
