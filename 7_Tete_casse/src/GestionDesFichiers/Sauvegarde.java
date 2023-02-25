package GestionDesFichiers;

import java.io.Serializable;

/**
 * Classe de sauvegarde des données
 * 
 * @author Liangchen Liu
 */
public class Sauvegarde implements Serializable {
    private int niveau = 0;
    private String a = "nop";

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
        System.out.println(a);
    }

    public void sauvCurling() {
        System.out.println(a);
    }

    public void sauvPeche() {
        System.out.println(a);
    }

    public void sauvTank() {
        this.a = "allo";
        System.out.println(a);
    }

    public int getNiveau() {
        return niveau;
    }

    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }


    public String getA() {
        return a;
    }

    public void setA(String a) {
        this.a = a;
    }
}
