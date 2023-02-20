package testsPourMenu;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JFileChooser;

public class Load extends JFrame {

    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

	public void addPropertyChangeListener(PropertyChangeListener listener) {
		this.pcs.addPropertyChangeListener(listener);
	}

    private String sousDossierSurBureau = "TestApp";
    private String nomFichBinEtud = "Sauv.dat";

    private AnimationTest animT;

    public void chargerLesFichiers() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.showOpenDialog(null);

        int reponse = fileChooser.showOpenDialog(null);

        if (reponse == JFileChooser.APPROVE_OPTION) {
            // fichier = new File(fileChooser.getSelectedFile().getAbsolutePath());

            ObjectInputStream ois = null;

            // chemin d'acces au fichier de travail, qui sera sur le Bureau
            // File fichierDeTravail = new File(System.getProperty("user.home"),
            //         "Desktop" + "\\" + sousDossierSurBureau + "\\" + nomFichBinEtud);

            File fichierDeTravail = new File(fileChooser.getSelectedFile().getAbsolutePath());

            try {
                ois = new ObjectInputStream(new FileInputStream(fichierDeTravail));
                animT = (AnimationTest) ois.readObject();
                
                SauvegardeTest sauvegarde = new SauvegardeTest();

                this.pcs.firePropertyChange("position", null, sauvegarde.valeurSpin);
                

                MenuTest menu = new MenuTest();
                menu.setVisible(true);

                System.out.println(sauvegarde.valeurSpin);

                // MenuTest test = new MenuTest(animT);

                // test.setVisible(true);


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
                // on ex�cutera toujours ceci, erreur ou pas
                try {
                    ois.close();
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(null, "Erreur rencontr�e lors de la fermeture!");
                    e.printStackTrace();
                }
            } // fin finally

        }

    }

    // public void lireFichierBinBureau() {
    //     ObjectInputStream ois = null;

    //     // chemin d'acces au fichier de travail, qui sera sur le Bureau
    //     File fichierDeTravail = new File(System.getProperty("user.home"),
    //             "Desktop" + "\\" + sousDossierSurBureau + "\\" + nomFichBinEtud);

    //     // on teste si le fichier � lire existe
    //     if (!fichierDeTravail.exists()) {
    //         JOptionPane.showMessageDialog(null,
    //                 "Probleme! Le fichier " + fichierDeTravail.toString() + " n'existe pas...");
    //     }

    //     try {
    //         ois = new ObjectInputStream(new FileInputStream(fichierDeTravail));
    //         SauvegardeTest sauvT = (SauvegardeTest) ois.readObject();
    //         AnimationTest animT = (AnimationTest) ois.readObject();
    //         JOptionPane.showMessageDialog(null, "* * * Voici l'information des objets Etudiant lus dans le fichier "
    //                 + nomFichBinEtud + "\n" + sauvT.toString() + "\n" + animT.toString());

    //     }

    //     catch (ClassNotFoundException e) {
    //         JOptionPane.showMessageDialog(null, "L'objet lu est d'une classe inconnue");
    //         e.printStackTrace();
    //     }

    //     catch (InvalidClassException e) {
    //         JOptionPane.showMessageDialog(null, "Les classes utilis�es pour l'ecriture et la lecture different!");
    //         e.printStackTrace();
    //     }

    //     catch (FileNotFoundException e) {
    //         JOptionPane.showMessageDialog(null, "Fichier  " + fichierDeTravail.toString() + "  introuvable!");
    //         e.printStackTrace();
    //     }

    //     catch (IOException e) {
    //         JOptionPane.showMessageDialog(null, "Erreur rencontree lors de la lecture");
    //         e.printStackTrace();
    //     }

    //     finally {
    //         // on ex�cutera toujours ceci, erreur ou pas
    //         try {
    //             ois.close();
    //         } catch (IOException e) {
    //             JOptionPane.showMessageDialog(null, "Erreur rencontr�e lors de la fermeture!");
    //             e.printStackTrace();
    //         }
    //     } // fin finally

    // }

}
