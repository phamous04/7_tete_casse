package GestionDesFichiers;

import java.io.Serializable;

import char_assaut.ZoneAnimationTank;

/**
 * Classe avec les données des jeux
 * 
 * @author Liangchen Liu
 */
public class Sauvegarde implements Serializable {
    /** Version de séralisation de la classe */
    private static final long serialVersionUID = 100L;

    /** Variable du niveau sauvegardé */
    private int niveau = 0;

    //Variables pour le jeu de circuits

    //Variables pour le jeu de curling

    //Variables pour le jeu de pêche

    //Variables pour le jeu de char d'assault
    /** Position x du char d'aussault */
    private int positionXTank;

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

        }//fin switch
    }//fin méthode

    /**
     * Méthode pour sauvegarder les données du jeu de circuits
     */
    public void sauvCircuit() {

    }//fin méthode

    /**
     * Méthode pour sauvegarder les données du jeu de curling
     */
    public void sauvCurling() {

    }//fin méthode

    /**
     * Méthode pour sauvegarder les données du jeu de pêche
     */
    public void sauvPeche() {

    }//fin méthode

    /**
     * Méthode pour sauvegarder les données du jeu de char d'assault
     */
    public void sauvTank() {
        ZoneAnimationTank tank = new ZoneAnimationTank();
        this.positionXTank = tank.getX();

    }//fin méthode

    /**
     * Méthode pour obtenir le niveau à sauvegarder
     * @return le niveau à sauvegarder en int
     */
    public int getNiveau() {
        return niveau;
    }//fin méthode

    /**
     * Méthode pour définir le niveau à sauvegarder
     * @param niveau le niveau à sauvegarder en int
     */
    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }//fin méthode

    /**
     * Méthode pour obtenir la position x du char d'assault
     * @return la position x du char d'assault en int
     */
    public int getPositionXTank() {
        return positionXTank;
    }//fin méthode

    /**
     * Méthode pour définir la position x du char d'assault
     * @param positionXTank la position x du char d'assault en int
     */
    public void setPositionXTank(int positionXTank) {
        this.positionXTank = positionXTank;
    }//fin méthode

}//fin classe
