package GestionDesFichiers;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import char_assault.Char_assault;
import char_assault.Char_assault_test;

import javax.swing.JFileChooser;

/**
 * Classe offrant une méthode pour charge les données d'un fichier binaire
 * 
 * @author Caroline Houle
 * @author Liangchen Liu
 */
public class ChargerLesFichiers extends JFrame {
    // variable offrant le nom du dossier sur le bureau
    private String sousDossierSurBureau = "Tête cassée";
    // Variable aec le nom du fichier binaire (objet)
    private String nomFichBin = "Sauv.dat";
    // Variable pour la réponse du JFileChooser lors du clic sur le bouton ouvrir en
    // 1 ou 0
    private int reponse;

    private int niveauSauvegarde = 0;

    public int getNiveauSauvegarde() {
        return niveauSauvegarde;
    }

    public void setNiveauSauvegarde(int niveau) {
        this.niveauSauvegarde = niveau;
    }

    /**
     * Méthode pour charger les fichiers binaires
     */
    public void chargerLesFichiers() {
        JFileChooser fileChooser = new JFileChooser();

        reponse = fileChooser.showOpenDialog(null);

        // Vérifier si l'utilisateur a cliqué sur le bouton ouvrir
        if (reponse == JFileChooser.APPROVE_OPTION) {
            // fichier = new File(fileChooser.getSelectedFile().getAbsolutePath());

            ObjectInputStream ois = null;

            // chemin d'acces au fichier de travail, qui sera sur le Bureau
            // File fichierDeTravail = new File(System.getProperty("user.home"),
            // "Desktop" + "\\" + sousDossierSurBureau + "\\" + nomFichBinEtud);

            File fichierDeTravail = new File(fileChooser.getSelectedFile().getAbsolutePath());

            try {
                ois = new ObjectInputStream(new FileInputStream(fichierDeTravail));
                Sauvegarde sauvegarde = new Sauvegarde();
                sauvegarde = (Sauvegarde) ois.readObject();

                // Switch case pour les différents cas (tanks, circuits ou autres)

                switch (sauvegarde.getNiveau()) {
                    case 1:

                        break;

                    case 2:

                        break;

                    case 3:

                        break;

                    case 4:
                        Char_assault tank = new Char_assault();
                        tank.setX(sauvegarde.getPositionXTank());

                        Char_assault_test test = new Char_assault_test();
                        test.setVisible(true);

                        break;

                }

            }

            catch (ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, "L'objet lu est d'une classe inconnue");
                e.printStackTrace();
            }

            catch (InvalidClassException e) {
                JOptionPane.showMessageDialog(null, "Les classes utilis�es pour l'ecriture et la lecture different!");
                e.printStackTrace();
            }

            catch (FileNotFoundException e) {
                JOptionPane.showMessageDialog(null, "Fichier  " + fichierDeTravail.toString() + "  introuvable!");
                e.printStackTrace();
            }

            catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Erreur rencontree lors de la lecture");
                e.printStackTrace();
            }

            finally {
                // on exécutera toujours ceci, erreur ou pas
                try {
                    ois.close();
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(null, "Erreur rencontr�e lors de la fermeture!");
                    e.printStackTrace();
                }
            } // fin finally

        }

    }// fin de la méthode

    public void sauvegarder() {

        // AnimationTest animT = new AnimationTest();

        File dossier = new File(System.getProperty("user.home"), "Desktop" + "\\" + sousDossierSurBureau);

        if (dossier.mkdir()) {
            System.out.println("\nLe dossier " + dossier.toString() + " a ete cree car il n'existait pas...");
        }

        File fichierDeTravail = new File(dossier + "\\" + nomFichBin);

        ObjectOutputStream oos = null;

        try {
            oos = new ObjectOutputStream(new FileOutputStream(fichierDeTravail));

            Sauvegarde sauvegarde = new Sauvegarde();
            sauvegarde.setNiveau(niveauSauvegarde);
            sauvegarde.determinerNiveau();

            oos.writeObject(sauvegarde);

            System.out.println("\nLes informations ete ecrites avec succes. \nLe fichier "
                    + fichierDeTravail.toString() + " est pret pour la lecture!");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Erreur � l'ecriture:");
            e.printStackTrace();
        }

        finally {
            // on ex�cutera toujours ceci, erreur ou pas
            try {
                oos.close();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Erreur rencontree lors de la fermeture!");
                e.printStackTrace();
            }
        } // fin finally

    }//fin de la méthode

    

}// fin de la classe
