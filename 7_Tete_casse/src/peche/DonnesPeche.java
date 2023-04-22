package peche;

import java.io.Serializable;

/**
 * Classe enregistrant les donnés du jeu de curling.
 * 
 * @author Michel Vuu
 */
public class DonnesPeche implements Serializable {
    private static final long serialVersionUID = 103L;

    private long tempsEcoule = 0;
    private double temps = 0;
    private double tour = 0;

    public double getTour() {
        return tour;
    }

    public void setTour(double tour) {
        this.tour = tour;
    }

    public double getTemps() {
        return temps;
    }

    public void setTemps(double temps) {
        this.temps = temps;
    }

    public long getTempsEcoule() {
        return tempsEcoule;
    }

    public void setTempsEcoule(long tempsEcoule) {
        this.tempsEcoule = tempsEcoule;
    }
    

}