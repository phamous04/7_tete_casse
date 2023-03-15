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
     */
    public Sauvegarde() {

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

}// fin classe
