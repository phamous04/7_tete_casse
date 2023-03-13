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

import char_assaut.ZoneAnimationTank;
import curling.ZoneAnimationCurling;

/**
 * Classe offrant une méthode pour charge les données d'un fichier binaire et
 * une méthode pour sauvegarder les données dans un fichier binaire.
 * 
 * @author Caroline Houle
 * @author Liangchen Liu
 */
public class GestionnaireDesFichiers extends JPanel {
    /** Instance JFileChooser */
    private JFileChooser fileChooser;
    /** Variable offrant le nom du dossier sur le bureau */
    private String sousDossierSurBureau = "Tête cassée";
    /** Variable avec le nom du fichier binaire (objet) */
    private String nomFichBin = "Sauv.dat";
    /** Instance de ZoneAnimationTank */
    private ZoneAnimationTank tank;
    /** Instance de ZoneAnimationCurling */
    private ZoneAnimationCurling curling;

    /**
     * Variable pour la réponse du JFileChooser lors du clic sur le bouton ouvrir en
     * 1 ou 0
     */
    private int reponse;
    /** Variable indiquant à quel niveau la sauvegarde a été faite */
    private int niveauSauvegarde = 0;
    /** Instance de Sauvegarde */
    private Sauvegarde sauvegarde;

    private static GestionnaireDesFichiers instance = null;

    public static GestionnaireDesFichiers getInstance(){
        if (instance == null){
            instance = new GestionnaireDesFichiers();
        } 
            
        return instance;

    }

    /**
     * Création du constructeur.
     * 
     * @param tank instance de ZoneAnimationTank
     */
    // Par Liangchen Liu
    public GestionnaireDesFichiers() {
        // this.curling = curling;
        // this.tank = tank;
        // sauvegarde = new Sauvegarde(curling, tank);
        sauvegarde = new Sauvegarde();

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

                // Switch pour déterminer quels donnés charger(tanks, circuits ou autres)
                switch (sauvegarde.getNiveau()) {
                    case 1:

                        break;

                    case 2:

                        break;

                    case 3:

                        break;

                    case 4:
                        chargerTank();

                        break;

                }// fin switch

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

            sauvegarde.setNiveau(niveauSauvegarde);
            sauvegarde.determinerNiveau();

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

    /**
     * Méthode pour charger les données du tank
     */
    // Par Liangchen Liu
    private void chargerTank() {
        tank.setXTank(sauvegarde.getPositionXTank());
        tank.setYTank(sauvegarde.getPositionYTank());
        tank.setX1(sauvegarde.getX1());
        tank.setX2(sauvegarde.getX2());
        tank.setY1(sauvegarde.getY1());
        tank.setY2(sauvegarde.getY2());
        tank.setTheta(sauvegarde.getTheta());
        repaint();

        JOptionPane.showMessageDialog(null, "Le chargement a ete effectue avec succes!");

    }// fin méthode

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
