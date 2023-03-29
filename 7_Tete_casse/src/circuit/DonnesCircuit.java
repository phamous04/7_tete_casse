package circuit;

import java.io.Serializable;
import java.util.ArrayList;
/**
 * 
 * Classe représentant les données du jeu de circuit à sauvegarder.
 * @author Liangchen Liu
 *
 */
public class DonnesCircuit implements Serializable {
    private static final long serialVersionUID = 101L;
    
    private ArrayList<Fil> fils = new ArrayList<Fil>();

    public ArrayList<Fil> getFils() {
        return fils;
    }

    public void setFils(ArrayList<Fil> fils) {
        this.fils = fils;
    }


}
