package GestionDesFichiers;

import java.io.Serializable;

import char_assault.Char_assault;

/**
 * Classe de sauvegarde des données
 * 
 * @author Liangchen Liu
 */
public class Sauvegarde implements Serializable {
    private static final long serialVersionUID = 100L;

    private int niveau = 0;

    //Variables pour le jeu de circuits

    //Variables pour le jeu de curling

    //Variables pour le jeu de pêche

    //Variables pour le jeu de char d'assault
    private int positionXTank;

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

        }
    }

    public void sauvCircuit() {

    }

    public void sauvCurling() {

    }

    public void sauvPeche() {

    }

    public void sauvTank() {
        Char_assault tank = new Char_assault();
        this.positionXTank = tank.getX();

    }

    public int getNiveau() {
        return niveau;
    }

    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }

    public int getPositionXTank() {
        return positionXTank;
    }

    public void setPositionXTank(int positionXTank) {
        this.positionXTank = positionXTank;
    }
}
