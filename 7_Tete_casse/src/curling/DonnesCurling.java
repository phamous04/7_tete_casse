package curling;

import java.io.Serializable;

import moteurPhysique.SVector3d;

/**
 * Classe enregistrant les donnés du jeu de curling.
 * 
 * @author Liangchen Liu
 */
public class DonnesCurling implements Serializable {
    /** Version de sérialisation de la classe */
    private static final long serialVersionUID = 102L;
    /** Position de la particule en x */
    private double xParticule = 150;
    /** Position de la particule en y */
    private double yParticule = 250;
    /** Charge de la particule */
    private double chargeQ = 1;
    /** Masse de la particule */
    private float masse = 100;
    /** Champ magnétique */
    private SVector3d champM = new SVector3d(0, 0, 50);
    /** Champ électrique */
    private SVector3d champE = new SVector3d(0, -1000, 0);

    private SVector3d forceM = new SVector3d(0, 0, 0);

    private SVector3d forceE = new SVector3d(0, 0, 0);

    private SVector3d vitesseX = new SVector3d(0, 0, 0);

    private SVector3d vitesseY = new SVector3d(0, 0, 0);

    private SVector3d accelerationX = new SVector3d(0, 0, 0);

    private SVector3d accelerationY = new SVector3d(0, 0, 0);

    private double points = 0;

    private double temps = 0;

    private double tirsRestants = 0;

    public double getxParticule() {
        return xParticule;
    }

    public void setxParticule(double xParticule) {
        this.xParticule = xParticule;
    }

    public double getyParticule() {
        return yParticule;
    }

    public void setyParticule(double yParticule) {
        this.yParticule = yParticule;
    }

    public SVector3d getForceM() {
        return forceM;
    }

    public void setForceM(SVector3d forceM) {
        this.forceM = forceM;
    }

    public SVector3d getForceE() {
        return forceE;
    }

    public void setForceE(SVector3d forceE) {
        this.forceE = forceE;
    }

    public SVector3d getVitesseX() {
        return vitesseX;
    }

    public void setVitesseX(SVector3d vitesseX) {
        this.vitesseX = vitesseX;
    }

    public SVector3d getVitesseY() {
        return vitesseY;
    }

    public void setVitesseY(SVector3d vitesseY) {
        this.vitesseY = vitesseY;
    }

    public SVector3d getAccelerationX() {
        return accelerationX;
    }

    public void setAccelerationX(SVector3d accelerationX) {
        this.accelerationX = accelerationX;
    }

    public SVector3d getAccelerationY() {
        return accelerationY;
    }

    public void setAccelerationY(SVector3d accelerationY) {
        this.accelerationY = accelerationY;
    }

    public double getPoints() {
        return points;
    }

    public void setPoints(double points) {
        this.points = points;
    }

    public double getTemps() {
        return temps;
    }

    public void setTemps(double temps) {
        this.temps = temps;
    }

    public double getTirsRestants() {
        return tirsRestants;
    }

    public void setTirsRestants(double tireRestants) {
        this.tirsRestants = tireRestants;
    }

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

}// fin classe
