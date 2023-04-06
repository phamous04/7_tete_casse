package curling;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import GestionDesFichiers.GestionnaireDesDonnes;

public class Temps implements Runnable {

    private boolean panelOuvert = false;

    private long tempsDebut = System.nanoTime();
    private long tempsFin;
    private long tempsEcoule;
    private double temps;

    private DonnesCurling donnesCurling;

    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public Temps() {
        donnesCurling = GestionnaireDesDonnes.getInstance().getDonnesCurling();
        chargerLesDonnees();

    }

    @Override
    public void run() {
        while (panelOuvert) {
            chargerLesDonnees();

            tempsFin = System.nanoTime();

            tempsEcoule = tempsFin - (tempsDebut + 1000000000);

            temps = tempsEcoule / 1000000000;

            donnesCurling.setTemps(temps);
            GestionnaireDesDonnes.getInstance().setDonnesCurling(donnesCurling);

            pcs.firePropertyChange("temps", 0, temps);

            System.out.println("Temps écoulé : " + temps + " s");

            try {
                Thread.sleep(1000);

            } catch (InterruptedException e) {
                e.printStackTrace();

            } // fin try-catch

        } // fin while
        System.out.println("Le thread est mort...!");
    }

    public void demarrer() {
        System.out.println("Le thread est démarré...!");

        if (panelOuvert == false) {
            Thread proc = new Thread(this);
            proc.start();
            panelOuvert = true;
        }

    }

    private void chargerLesDonnees() {
        donnesCurling = GestionnaireDesDonnes.getInstance().getDonnesCurling();

        temps = donnesCurling.getTemps();
    }

    public void arreter() {
        panelOuvert = false;

        tempsDebut = System.nanoTime();
    }

    public boolean isPanelOuvert() {
        return panelOuvert;
    }

    public void setPanelOuvert(boolean panelOuvert) {
        this.panelOuvert = panelOuvert;
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        this.pcs.addPropertyChangeListener(listener);

    }

}
