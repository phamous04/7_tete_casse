package GestionDesFichiers;

import java.io.Serializable;

import char_assaut.DonnesTank;
import char_assaut.ZoneAnimationTank;
import circuit.DonnesCircuit;
import curling.ZoneAnimationCurling;

/**
 * Classe avec les données des jeux
 * 
 * @author Liangchen Liu
 */
public class Sauvegarde implements Serializable {
    /** Version de séralisation de la classe */
    private static final long serialVersionUID = 100L;

    private DonnesTank donnesTank;
    private DonnesCircuit donnesCircuit;

    /**
     * Creation du constructeur
     * 
     * @param tank instance de ZoneAnimationTank
     */
    public Sauvegarde() {
        // this.curling = curling;
        // this.tank = tank;

    }// fin constructeur

    public DonnesTank getDonnesTank() {
        return donnesTank;
    }




    public void setDonnesTank(DonnesTank donnesTank) {
        this.donnesTank = donnesTank;
    }




    public DonnesCircuit getDonnesCircuit() {
        return donnesCircuit;
    }




    public void setDonnesCircuit(DonnesCircuit donnesCircuit) {
        this.donnesCircuit = donnesCircuit;
    }

    // /**
    //  * Méthode pour déterminer le niveau à sauvegarder
    //  */
    // public void determinerNiveau() {
    //     switch (niveau) {
    //         case 1:
    //             sauvCircuit();
    //             break;

    //         case 2:
    //             sauvCurling();
    //             break;

    //         case 3:
    //             sauvPeche();
    //             break;

    //         case 4:
    //             sauvTank();
    //             break;

    //     }// fin switch
    // }// fin méthode

    // /**
    //  * Méthode pour sauvegarder les données du jeu de circuits
    //  */
    // public void sauvCircuit() {

    // }// fin méthode

    // /**
    //  * Méthode pour sauvegarder les données du jeu de curling
    //  */
    // public void sauvCurling() {

    // }// fin méthode

    // /**
    //  * Méthode pour sauvegarder les données du jeu de pêche
    //  */
    // public void sauvPeche() {

    // }// fin méthode

    // /**
    //  * Méthode pour sauvegarder les données du jeu de char d'assault
    //  */
    // public void sauvTank() {


    // }// fin méthode



}// fin classe
