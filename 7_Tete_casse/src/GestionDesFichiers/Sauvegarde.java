package GestionDesFichiers;

import java.io.Serializable;

import char_assaut.ZoneAnimationTank;
import curling.ZoneAnimationCurling;

/**
 * Classe avec les données des jeux
 * 
 * @author Liangchen Liu
 */
public class Sauvegarde implements Serializable {
    /** Version de séralisation de la classe */
    private static final long serialVersionUID = 100L;

    private ZoneAnimationTank tank;
    private ZoneAnimationCurling curling;

    /** Variable du niveau sauvegardé */
    private int niveau = 0;

    // Variables pour le jeu de circuits

    // Variables pour le jeu de curling

    // Variables pour le jeu de pêche

    // Variables pour le jeu de char d'assault

    /** Position x du char d'assaut */
    private double positionXTank;
    /** Position y du char d'assaut */
    private double positionYTank;
    /** Position en x du premier coin du char d'assaut */
    private double x1;
    /** Position en x du deuxième coin du char d'assaut */
    private double x2;
    /** La position en y du premier coin du char d'assaut. */
    private double y1;
    /** La position en y du deuxieme coin du char d'assaut. */
    private double y2;
    /** L'angle de rotation du char d'assaut. */
    private double theta = 0;

    /**
     * Creation du constructeur
     * 
     * @param tank instance de ZoneAnimationTank
     */
    public Sauvegarde() {
        // this.curling = curling;
        // this.tank = tank;

    }// fin constructeur

    /**
     * Méthode pour déterminer le niveau à sauvegarder
     */
    public void determinerNiveau() {
        switch (niveau) {
            case 1:
                sauvCircuit();
                break;

            case 2:
                sauvCurling();
                break;

            case 3:
                sauvPeche();
                break;

            case 4:
                sauvTank();
                break;

        }// fin switch
    }// fin méthode

    /**
     * Méthode pour sauvegarder les données du jeu de circuits
     */
    public void sauvCircuit() {

    }// fin méthode

    /**
     * Méthode pour sauvegarder les données du jeu de curling
     */
    public void sauvCurling() {

    }// fin méthode

    /**
     * Méthode pour sauvegarder les données du jeu de pêche
     */
    public void sauvPeche() {

    }// fin méthode

    /**
     * Méthode pour sauvegarder les données du jeu de char d'assault
     */
    public void sauvTank() {
        
        this.positionXTank = tank.getXTank();
        this.positionYTank = tank.getYTank();
        this.x1 = tank.getX1();
        this.x2 = tank.getX2();
        this.y1 = tank.getY1();
        this.y2 = tank.getY2();
        this.theta = tank.getTheta();

        System.out.println("sauv tank classe Sauvegarde");

    }// fin méthode

    /**
     * Méthode pour obtenir le niveau à sauvegarder
     * 
     * @return le niveau à sauvegarder en int
     */
    public int getNiveau() {
        return niveau;
    }// fin méthode

    /**
     * Méthode pour définir le niveau à sauvegarder
     * 
     * @param niveau le niveau à sauvegarder en int
     */
    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }// fin méthode

    public double getPositionXTank() {
        return positionXTank;
    }

    public void setPositionXTank(double positionXTank) {
        this.positionXTank = positionXTank;
    }

    public double getPositionYTank() {
        return positionYTank;
    }

    public void setPositionYTank(double positionYTank) {
        this.positionYTank = positionYTank;
    }

    public double getX1() {
        return x1;
    }

    public void setX1(double x1) {
        this.x1 = x1;
    }

    public double getX2() {
        return x2;
    }

    public void setX2(double x2) {
        this.x2 = x2;
    }

    public double getY1() {
        return y1;
    }

    public void setY1(double y1) {
        this.y1 = y1;
    }

    public double getY2() {
        return y2;
    }

    public void setY2(double y2) {
        this.y2 = y2;
    }

    public double getTheta() {
        return theta;
    }

    public void setTheta(double theta) {
        this.theta = theta;
    }

}// fin classe
