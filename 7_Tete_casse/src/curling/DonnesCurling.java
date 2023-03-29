package curling;

import java.io.Serializable;

import moteurPhysique.SVector3d;

/**
 * Classe enregistrant les donnés du jeu de curling.
 * 
 * @author Liangchen Liu
 */
public class DonnesCurling implements Serializable {
    private static final long serialVersionUID = 102L;

    private double xParticule = 150;
    private double yParticule = 250;

    private double chargeQ = 1;
    private float masse = 100;
    private SVector3d champM = new SVector3d(0, 0, 50);
    private SVector3d champE = new SVector3d(0, -1000, 0);

    public float getMasse() {
        return masse;
    }

    public void setMasse(float masse) {
        this.masse = masse;
    }

    public double getChargeQ() {
        return chargeQ;
    }

    public void setChargeQ(double chargeQ) {
        this.chargeQ = chargeQ;
    }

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

    public SVector3d getChampM() {
        return champM;
    }

    public void setChampM(SVector3d champM) {
        this.champM = champM;
    }

    public SVector3d getChampE() {
        return champE;
    }

    public void setChampE(SVector3d champE) {
        this.champE = champE;
    }

}
