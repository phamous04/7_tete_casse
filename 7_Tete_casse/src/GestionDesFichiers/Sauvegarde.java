package GestionDesFichiers;

import java.io.Serializable;

import char_assaut.DonnesTank;
import char_assaut.ZoneAnimationTank;
import circuit.DonnesCircuit;
import curling.DonnesCurling;
import curling.ZoneAnimationCurling;
import peche.DonnesPeche;

/**
 * Classe avec les données des jeux
 * 
 * @author Liangchen Liu
 */
public class Sauvegarde implements Serializable {
    /** Version de séralisation de la classe */
    private static final long serialVersionUID = 100L;

    private DonnesCircuit donnesCircuit;
    private DonnesTank donnesTank;
    private DonnesCurling donnesCurling;
    private DonnesPeche donnesPeche;

    /**
     * Creation du constructeur
     * 
     */
    public Sauvegarde() {

    }// fin constructeur

    

    public DonnesPeche getDonnesPeche() {
        return donnesPeche;
    }



    public void setDonnesPeche(DonnesPeche donnesPeche) {
        this.donnesPeche = donnesPeche;
    }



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

    public DonnesCurling getDonnesCurling() {
        return donnesCurling;
    }

    public void setDonnesCurling(DonnesCurling donnesCurling) {
        this.donnesCurling = donnesCurling;
    }

    

}// fin classe
