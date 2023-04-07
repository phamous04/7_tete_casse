package curling;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import GestionDesFichiers.GestionnaireDesDonnes;

public class Temps implements Runnable {

    private boolean enCoursDeCalcul;

    private long tempsDebut;
    private long tempsFin;
    private long tempsEcoule;
    private long tempsEcouleSauv;
    private double temps;

    private DonnesCurling donnesCurling;

    private Thread proc;

    private boolean panelOuvert;

    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public Temps() {
        donnesCurling = GestionnaireDesDonnes.getInstance().getDonnesCurling();
        chargerLesDonnees();

        System.out.println(tempsEcouleSauv);

        pcs.firePropertyChange("temps", -1, temps);

    }

    @Override 
    public void run() {
        while (enCoursDeCalcul) {
            donnesCurling = GestionnaireDesDonnes.getInstance().getDonnesCurling();
            chargerLesDonnees();

            tempsFin = System.nanoTime();

            tempsEcoule = tempsFin - (tempsDebut);

            temps = tempsEcoule / 1000000000;

            donnesCurling.setTemps(temps);
            GestionnaireDesDonnes.getInstance().setDonnesCurling(donnesCurling);

            pcs.firePropertyChange("temps", -1, (temps));
            pcs.firePropertyChange("tempsEcoule", -1, (tempsEcoule));

            try {
                Thread.sleep(1000);

            } catch (InterruptedException e) {
                e.printStackTrace();

            } // fin try-catch

        } // fin while
        System.out.println("Le thread est mort...!");
    }

    public void demarrer() {
        System.out.println("Le thread est démarré...! (temps)");

        if (!enCoursDeCalcul) {
            proc = new Thread(this);
            tempsDebut = System.nanoTime() - tempsEcouleSauv;
            proc.start();

            enCoursDeCalcul = true;
        }

    }

    // public void setPanneauOuvert(boolean panneauOuvert) {
    // if (!this.panelOuvert && panneauOuvert) {
    // proc = new Thread(this);
    // }
    // this.panelOuvert = panneauOuvert;

    // }

    private void chargerLesDonnees() {
        donnesCurling = GestionnaireDesDonnes.getInstance().getDonnesCurling();

        tempsEcouleSauv = donnesCurling.getTempsEcoule();
    }

    public void arreter() {
        enCoursDeCalcul = false;

        tempsDebut = System.nanoTime();
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        this.pcs.addPropertyChangeListener(listener);

    }

    public boolean isEnCoursDeCalcul() {
        return enCoursDeCalcul;
    }

    public void setEnCoursDeCalcul(boolean panelOuvert) {
        this.enCoursDeCalcul = panelOuvert;
    }

}
