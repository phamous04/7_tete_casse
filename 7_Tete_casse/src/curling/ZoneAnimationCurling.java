package curling;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import GestionDesFichiers.GestionnaireDesDonnes;
import char_assaut.ZoneAnimationTank;
import interfaces.Selectionnable;
import javafx.scene.input.MouseEvent;
import menus.InterfaceGenerale;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseMotionAdapter;

/**
 * @author Liangchen Liu
 * 
 */
public class ZoneAnimationCurling extends InterfaceGenerale implements Runnable {
    /** Étiquette d'indice */
    private JLabel lblInfoEtudiant;

    // private static ZoneAnimationCurling curling = new ZoneAnimationCurling();
    /** Gestionnaire des fichiers. */
    private GestionnaireDesDonnes gestionFichier = new GestionnaireDesDonnes();

    private final int NIVEAU = 2;

    /** Temps de repos de l'animation */
    private int tempsDuSleep = 10;
    /** Indique si l'animation est en cours d'exécution. */
    private boolean enCoursDAnimation = false;
    /** L'intervalle de temps */
    private double deltaT = 0.015;
    /** Indique si c'est la première fois que l'animation est exécutée. */
    private boolean premiereFois = true;
    /** Largeur du composant en mètres */
    private double largeurDuComposantEnMetres = 200;
    /** Facteur de mise à l'échelle utilisé lors du dessin. */
    private double pixelsParMetre;
    /** Hauteur du composant en mètres */
    private double hauteurDuComposantEnMetres;
    /** Temps total écoulé depuis le début de la simulation */
    private double tempsTotal = 0;

    private Particule particule;

    private DonnesCurling donnesCurling;

    private double xParticule;
    private double yParticule;

    /** Les instructions lié à la touche "p" du clavier */
    private final String INSTRUCTIONS = "Instructions: \n";

    public ZoneAnimationCurling() {
        donnesCurling = GestionnaireDesDonnes.getInstance().getDonnesCurling();
        chargerLesDonnees();

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(java.awt.event.MouseEvent e) {
                if (contains(e.getX(), e.getY())) {
                    System.out.println(e.getX() + " " + e.getY());

                }
            }
        });

        instProf();
        infoJoueur();
        sauv();
        reini();
        aide();
        exProf();
        prochImg();

        setBackground(Color.white);
        setPreferredSize(new Dimension(1300, 700));

        lblInfoEtudiant = new JLabel("Allo");
        lblInfoEtudiant.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblInfoEtudiant.setEnabled(true);
        lblInfoEtudiant.setVisible(false);
        lblInfoEtudiant.setBounds(117, 137, 38, 45);
        add(lblInfoEtudiant);

        particule = new Particule(xParticule, yParticule);

    }

    /**
     * On redéfinit la methode de dessin
     * 
     * @param g Le contexte graphique
     */
    // Michel Vuu
    @Override
    public void paintComponent(Graphics g) {
        donnesCurling = GestionnaireDesDonnes.getInstance().getDonnesCurling();

        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.black);
        if (premiereFois) {
            pixelsParMetre = getWidth() / largeurDuComposantEnMetres;
            hauteurDuComposantEnMetres = getHeight() / pixelsParMetre;

            // terrain.setxMin(x);
            // terrain.setxMax(xMaxSeparator);
            // terrain.setPixelsParMetre(pixelsParMetre);
            // char_assaut.setPixelsParMetre(pixelsParMetre);

            premiereFois = false;
        } // fin if

        chargerLesDonnees();

        particule.dessiner(g2d);

        // terrain.dessiner(g2d);
        // adjustTankOnCurve();
        // char_assaut.dessiner(g2d);
        // bouletCanonNormal.dessiner(g2d);
        // actuEtiquettes();
        // if(etatTire) {
        // bouletCanonNormal.setPosition(new
        // SVector3d(bouletCanonNormal.getPosition().getX(),bouletCanonNormal.getPosition().getY(),0));
        // bouletCanonNormal.dessiner(g2d);

    }// fin methode

    @Override
    public void run() {
        donnesCurling.setXParticule(100);
        donnesCurling.setYParticule(100);


    }// fin methode

    /**
     * Demarre le thread s'il n'est pas deja demarre
     */
    // Par Caroline Houle
    public void demarrer() {
        if (!enCoursDAnimation) {
            Thread proc = new Thread(this);
            proc.start();
            enCoursDAnimation = true;
            // bouletCanonNormal.f(deltaT, posTank, vitesse, acceleration);

        } // fin if
    }// fin methode

    /**
     * Calcul des nouvelles positions pour tous les objets de la scène
     * 
     * @param deltaT L'intervalle de temps
     */
    // Jason Yin
    private void calculerUneIterationPhysique(double deltaT) {
        tempsTotal += deltaT;
        // bouletCanonNormal.avancerUnPas(deltaT);

    }// fin méthode

    /**
     * Méthode pour charger les données de la classe DonneesTank
     */
    // Par Liangchen Liu
    private void chargerLesDonnees() {
        xParticule = donnesCurling.getXParticule();
        yParticule = donnesCurling.getYParticule();

    }// fin méthode

    /**
     * Demande l'arret du thread (prochain tour de boucle)
     */
    // Caroline Houle
    public void arreter() {
        enCoursDAnimation = false;
    }// fin methode

    /**
     * Méthode pour faire apparaitre les instructions pour le professeur
     */
    // Par Liangchen Liu
    private void instProf() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                repaint();

                if (e.getKeyCode() == KeyEvent.VK_P) {
                    JOptionPane.showMessageDialog(null, INSTRUCTIONS, "Fonctionnalités présentes",
                            JOptionPane.INFORMATION_MESSAGE);
                    requestFocusInWindow();
                } // fin if
            }// fin méthode

        });// fin listener
    }// fin méthode

    /**
     * Méthode pour faire sauvegarder le niveau lors du clic sur le bouton
     */
    // Par Liangchen Liu
    private void sauv() {
        btnSauvegarder.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent arg0) {
                JOptionPane.showMessageDialog(null, "Sauvegarde effectuée", "Notification",
                        JOptionPane.INFORMATION_MESSAGE);

                GestionnaireDesDonnes.getInstance().sauvegarder();

                requestFocusInWindow();
            }// fin méthode
        });// fin listener

    }// fin méthode

    /**
     * Méthode pour faire réinitialiser le niveau lors du clic sur le bouton
     */
    // Par Liangchen Liu
    private void reini() {
        btnReinitialiser.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent arg0) {
                // xTank = POSITION_INI_TANK_X;
                // yTank = POSITION_INI_TANK_Y;
                // x1 = X1;
                // x2 = X2;
                // y1 = Y1;
                // y2 = Y2;
                // theta = THETA_INI;

                // donnesTank.setXTank(xTank);
                // donnesTank.setYTank(yTank);
                // donnesTank.setTheta(theta);
                // donnesTank.setX1(x1);
                // donnesTank.setX2(x2);
                // donnesTank.setY1(y1);
                // donnesTank.setY2(y2);

                // GestionnaireDesDonnes.getInstance().setDonnesTank(donnesTank);

                repaint();
                requestFocusInWindow();
            }// fin méthode
        });// fin listener

    }// fin méthode

    /**
     * Méthode pour ouvrir le menu avec des instructions lors du clic sur le bouton
     */
    // Par Liangchen Liu
    private void aide() {
        btnAide.addActionListener(new ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent arg0) {
                JOptionPane.showMessageDialog(null, INSTRUCTIONS, "Fonctionnalités présentes",
                        JOptionPane.INFORMATION_MESSAGE);

                repaint();
                requestFocusInWindow();
            }// fin méthode
        });// fin listener

    }// fin méthode

    /**
     * Méthode pour ouvrir le menu avec des instructions lors du clic sur le bouton
     */
    // Par Liangchen Liu
    private void infoJoueur() {
        btnInformations.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblInfoEtudiant.setVisible(true);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblInfoEtudiant.setVisible(false);
            }// fin méthode
        });// fin listener

    }// fin méthode

    /**
     * Méthode pour ouvrir le menu d'instructions au professeur avec lors du clic
     * sur le bouton
     */
    // Par Liangchen Liu
    private void exProf() {
        btnExProf.addActionListener(new ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent arg0) {
                JOptionPane.showMessageDialog(null, INSTRUCTIONS, "Fonctionnalités présentes",
                        JOptionPane.INFORMATION_MESSAGE);

                repaint();
                requestFocusInWindow();
            }// fin méthode
        });// fin listener

    }// fin méthode

    /**
     * Méthode pour passer au prochaine image lors du clic sur le bouton
     */
    // Par Liangchen Liu
    private void prochImg() {
        btnProchImg.addActionListener(new ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent arg0) {
                calculerUneIterationPhysique(deltaT);
                repaint();
                requestFocusInWindow();
            }// fin méthode
        });// fin listener

    }// fin méthode

}
