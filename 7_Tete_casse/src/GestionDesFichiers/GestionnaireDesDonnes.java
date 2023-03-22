package GestionDesFichiers;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import char_assaut.DonnesTank;
import char_assaut.ZoneAnimationTank;
import circuit.DonnesCircuit;
import curling.DonnesCurling;
import curling.ZoneAnimationCurling;
import peche.DonnesPeche;

/**
 * Classe offrant une méthode pour charge les données d'un fichier binaire et
 * une méthode pour sauvegarder les données dans un fichier binaire.
 * 
 * @author Caroline Houle
 * @author Liangchen Liu
 */
public class GestionnaireDesDonnes extends JPanel {
    /** Instance JFileChooser */
    private JFileChooser fileChooser;
    /** Variable offrant le nom du dossier sur le bureau */
    private String sousDossierSurBureau = "Tête cassée";
    /** Variable avec le nom du fichier binaire (objet) */
    private String nomFichBin = "Sauv.dat";

    /**
     * Variable pour la réponse du JFileChooser lors du clic sur le bouton ouvrir en
     * 1 ou 0
     */
    private int reponse;
    /** Variable indiquant à quel niveau la sauvegarde a été faite */
    private int niveauSauvegarde = 0;
    /** Instance de Sauvegarde */
    private Sauvegarde sauvegarde = new Sauvegarde();

    private DonnesTank donnesTank;
    private DonnesCircuit donnesCircuit;
    private DonnesCurling donnesCurling;
    private DonnesPeche donnesPeche;

    private static GestionnaireDesDonnes instance = null;

    public static GestionnaireDesDonnes getInstance() {
        if (instance == null) {
            instance = new GestionnaireDesDonnes();
        }

        return instance;

    }

    /**
     * Création du constructeur.
     * 
     */
    // Par Liangchen Liu
    public GestionnaireDesDonnes() {

    }

    /**
     * Méthode pour charger les fichiers binaires
     */
    // Par Liangchen Liu
    public void chargerLesFichiers() {

        fileChooser = new JFileChooser();

        reponse = fileChooser.showOpenDialog(null);

        // Vérifier si l'utilisateur a cliqué sur le bouton ouvrir
        if (reponse == JFileChooser.APPROVE_OPTION) {
            ObjectInputStream ois = null;

            File fichierDeTravail = new File(fileChooser.getSelectedFile().getAbsolutePath());

            try {
                ois = new ObjectInputStream(new FileInputStream(fichierDeTravail));
                sauvegarde = (Sauvegarde) ois.readObject();

                donnesTank = sauvegarde.getDonnesTank();
                donnesCircuit = sauvegarde.getDonnesCircuit();
                donnesCurling = sauvegarde.getDonnesCurling();
                donnesPeche = sauvegarde.getDonnesPeche();


            } // fin try

            catch (ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, "L'objet lu est d'une classe inconnue");
                e.printStackTrace();
            } // fin catch

            catch (InvalidClassException e) {
                JOptionPane.showMessageDialog(null, "Les classes utilis�es pour l'ecriture et la lecture different!");
                e.printStackTrace();
            } // fin catch

            catch (FileNotFoundException e) {
                JOptionPane.showMessageDialog(null, "Fichier  " + fichierDeTravail.toString() + "  introuvable!");
                e.printStackTrace();
            } // fin catch

            catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Erreur rencontree lors de la lecture");
                e.printStackTrace();
            } // fin catch

            finally {
                try {
                    ois.close();

                } catch (IOException e) {
                    JOptionPane.showMessageDialog(null, "Erreur rencontr�e lors de la fermeture!");
                    e.printStackTrace();

                } // fin try catch
            } // fin finally

        } // fin if

    }// fin de la méthode

    /**
     * Méthode pour créer une sauvegarde avec des fichiers binaires
     */
    // Par Liangchen Liu
    public void sauvegarder() {
        File dossier = new File(System.getProperty("user.home"), "Desktop" + "\\" + sousDossierSurBureau);

        if (dossier.mkdir()) {
            System.out.println("\nLe dossier " + dossier.toString() + " a ete cree car il n'existait pas...");
        } // fin if

        File fichierDeTravail = new File(dossier + "\\" + nomFichBin);

        ObjectOutputStream oos = null;

        try {
            oos = new ObjectOutputStream(new FileOutputStream(fichierDeTravail));

            sauvegarde.setDonnesTank(donnesTank);
            sauvegarde.setDonnesCircuit(donnesCircuit);
            sauvegarde.setDonnesCurling(donnesCurling);
            sauvegarde.setDonnesPeche(donnesPeche);

            oos.writeObject(sauvegarde);

            System.out.println("\nLes informations ete ecrites avec succes. \nLe fichier "
                    + fichierDeTravail.toString() + " est pret pour la lecture!");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Erreur � l'ecriture:");
            e.printStackTrace();
        } // fin try catch

        finally {
            try {
                oos.close();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Erreur rencontree lors de la fermeture!");
                e.printStackTrace();
            } // fin try catch
        } // fin finally

    }// fin de la méthode

    

    public DonnesPeche getDonnesPeche() {
        return donnesPeche;
    }

    public void setDonnesPeche(DonnesPeche donnesPeche) {
        this.donnesPeche = donnesPeche;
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

    /**
     * Méthode pour obtenir la classe des données du tank
     * 
     * @return la classe des données du tank
     */
    // Par Liangchen Liu
    public DonnesTank getDonnesTank() {
        return donnesTank;
    }

    /**
     * Méthode pour définir la classe des données du tank
     * 
     * @param donnesTank la classe des données du tank
     */
    // Par Liangchen Liu
    public void setDonnesTank(DonnesTank donnesTank) {
        this.donnesTank = donnesTank;
    }

    /**
     * Méthode pour obtenir le niveau de sauvegarde
     * 
     * @return le niveau de sauvegarde en int
     */
    // Par Liangchen Liu
    public int getNiveauSauvegarde() {
        return niveauSauvegarde;
    }// fin méthode

    /**
     * Méthode pour définir le niveau de sauvegarde
     * 
     * @param niveau le niveau de sauvegarde en int
     */
    // Par Liangchen Liu
    public void setNiveauSauvegarde(int niveau) {
        this.niveauSauvegarde = niveau;
    }// fin méthode

    /**
     * Méthode pour obtenir la réponse du JFileChooser en 1 ou 0
     * 
     * @return la réponse du JFileChooser en int
     */
    // Par Liangchen Liu
    public int getReponse() {
        return reponse;
    }

    /**
     * Méthode pour définir la réponse du JFileChooser en 1 ou 0
     * 
     * @param reponse la réponse du JFileChooser en int
     */
    // Par Liangchen Liu
    public void setReponse(int reponse) {
        this.reponse = reponse;
    }

}// fin classe
