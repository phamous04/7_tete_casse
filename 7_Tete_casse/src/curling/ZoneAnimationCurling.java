package curling;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;

import GestionDesFichiers.GestionnaireDesDonnes;
import menus.InterfaceGenerale;
import moteurPhysique.MoteurPhysiqueElecMag;
import moteurPhysique.Objet;
import moteurPhysique.SVector3d;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;
import javax.swing.JSlider;

/**
 * 
 * @author Liangchen Liu
 * @author Caroline Houle
 */
public class ZoneAnimationCurling extends InterfaceGenerale implements Runnable {
    // Composants JSwing
    /** Étiquette d'indice */
    private JLabel lblInfoEtudiant;
    private JSpinner spinnerChampM;
    private JSpinner spinnerChampE;
    private final ButtonGroup buttonGroup = new ButtonGroup();
    private JRadioButton rdbtnVecteurForce;
    private JRadioButton rdbtnVecteurAccel;
    private JRadioButton rdbtnVecteurVitesse;

    /** Temps de repos de l'animation */
    private int tempsDuSleep = 1;
    /** Indique si l'animation est en cours d'exécution. */
    private boolean enCoursDAnimation = false;
    /** L'intervalle de temps */
    private double deltaT = 0.08;
    /** Largeur du composant en mètres */
    private double largeurDuComposantEnMetres = 200;
    /** Facteur de mise à l'échelle utilisé lors du dessin. */
    private double pixelsParMetre;
    /** Hauteur du composant en mètres */
    private double hauteurDuComposantEnMetres;
    /** Temps total écoulé depuis le début de la simulation */
    private double tempsTotal = 0;

    private Graphics2D g2d;

    // Instances des éléments visuels
    private Particule particule;
    private PlaqueEtChamps plaqueHaut;
    private PlaqueEtChamps plaqueBas;
    private ZoneChampElectrique zoneChampElectrique;
    private FlecheVectorielle flecheVit;

    // Instances des classes à fonctions divers
    private DonnesCurling donnesCurling;

    // Instances des variables pour la particule
    private double xParticule;
    private double yParticule;
    private final double X_PARTICULE_INITIALE = 150;
    private final double Y_PARTICULE_INITIALE = 250;

    private float masse = 100;
    private double diametre = 30;
    private double vitesseInit;
    private SVector3d posParticule;
    private SVector3d vitParticule = new SVector3d(0, 0, 0);
    private SVector3d acceleration = new SVector3d(0, 0, 0);
    private SVector3d sommeDesForces = new SVector3d(0, 0, 0);

    private double ionsProtons = 1;
    // private double ionsProtons = 1.6E-19;
    private double ionsElectrons = -1.6E-19;
    private Ellipse2D.Double particuleForme;

    // Instances des variables pour la fleche
    FlecheVectorielle flecheVitParticuleTotal;
    FlecheVectorielle flecheVitParticuleX;
    FlecheVectorielle flecheVitParticuleY;
    FlecheVectorielle flecheAccParticuleTotal;
    FlecheVectorielle flecheAccParticuleY;
    FlecheVectorielle flecheAccParticuleX;
    FlecheVectorielle flecheForce;
    private double distanceFleche;
    private double x1Fleche;
    private double x2Fleche;
    private double y1Fleche;
    private double y2Fleche;
    private double x3Fleche;
    private double y3Fleche;
    private double facteurRedim = 3;
    private boolean flecheMax = false;
    private boolean afficherFlecheVitesse = true;
    private boolean afficherFlecheAccel = false;
    private boolean afficherFlecheForce = false;

    // Instances des variables pour la plaque
    private double xPlaqueHorizontale = 300;
    private double yPlaqueHaut = 150;
    private double yPlaqueBas = 350;
    private double largeurPlaque = 500;
    private double hauteurPlaque = 20;

    private boolean particuleSelectionnee = false;
    private boolean particuleLancee = false;

    // Instances des variables pour la zone de champ électrique et magnétique

    private Rectangle2D.Double zoneChampElectriqueForme;
    private Rectangle2D.Double plaqueHautForme;
    private Rectangle2D.Double plaqueBasForme;
    private SVector3d champM;
    private SVector3d champE;

    // Instances de variables pour le but
    private Rectangle2D.Double zoneButFormeExt;
    private Rectangle2D.Double zoneButFormeMilieu;
    private double xBut;
    private double yBut;
    private double largeurBut;
    private double hauteurBut;
    private ZoneBut zoneButExt;
    private ZoneBut zoneButMilieu;

    private double hauteurZoneAnimation = 560;
    private double largeurZoneAnimation = 1125;

    private int hauteurExtBut1 = 188;
    private int hauteurExtBut2 = 372;

    private int hauteurExtButMilieu = 184;

    private double hauteurButMin = 30;
    private double hauteurButMoyen = 60;
    private double hauteurButMax = 90;

    private boolean partieTerminee = false;

    /** Les instructions lié à la touche "p" du clavier */
    private final String INSTRUCTIONS = "Instructions: \n";
    private JLabel lblChampMTexte;
    private JLabel lblChampETexte;
    private JSlider sliderChampM;
    private JSlider sliderChampE;

    /**
     * Constructeur de la scène
     */
    // Par Liangchen Liu
    public ZoneAnimationCurling() {
        btnProchImg.setBounds(205, 503, 45, 45);
        btnExProf.setBounds(150, 503, 45, 45);
        btnReinitialiser.setBounds(95, 503, 45, 45);
        btnAide.setBounds(40, 503, 45, 45);
        btnInformations.setBounds(40, 137, 45, 45);
        btnSauvegarder.setBounds(40, 81, 45, 45);
        donnesCurling = GestionnaireDesDonnes.getInstance().getDonnesCurling();
        chargerLesDonnees();

        largeurBut = 20;
        xBut = largeurZoneAnimation - largeurBut;
        yBut = 30;
        hauteurBut = 30;

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (particuleSelectionnee && !enCoursDAnimation && xParticule == X_PARTICULE_INITIALE) {
                    x2Fleche = xParticule + diametre / 2;
                    y2Fleche = yParticule + diametre / 2;
                    x1Fleche = e.getX();
                    y1Fleche = e.getY();

                    flecheVit.setX2(x2Fleche);
                    flecheVit.setY2(y2Fleche);
                    flecheVit.setX1(x1Fleche);
                    flecheVit.setY1(y1Fleche);

                    x3Fleche = x2Fleche - e.getX();
                    y3Fleche = y2Fleche - e.getY();

                    distanceFleche = Math.sqrt(Math.pow(x3Fleche, 2) + Math.pow(y3Fleche, 2));

                    if (distanceFleche >= 100) {
                        double angle = Math.atan2(y3Fleche, x3Fleche);

                        double xTemp = Math.cos(angle) * 100;
                        double yTemp = Math.sin(angle) * 100;

                        flecheVit.setX1(x2Fleche - xTemp);
                        flecheVit.setY1(y2Fleche - yTemp);

                        vitParticule = new SVector3d(xTemp * 0.2, yTemp * 0.2, 0);
                        particule.setVitesse(vitParticule);

                        flecheMax = true;
                    } else {
                        vitParticule = new SVector3d(x3Fleche * 0.2, y3Fleche * 0.2, 0);
                        particule.setVitesse(vitParticule);

                        flecheMax = false;
                    }

                    particuleLancee = true;
                    repaint();

                }

            }

        });

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (particule.contient(e.getX(), e.getY()) && !enCoursDAnimation
                        && xParticule == X_PARTICULE_INITIALE) {

                    particuleSelectionnee = true;
                    particule.setParticuleSelectionne(particuleSelectionnee);

                    repaint();

                }

            } // fin pressed

            @Override
            public void mouseReleased(MouseEvent arg0) {
                if (!enCoursDAnimation && xParticule == X_PARTICULE_INITIALE && particuleLancee) {
                    particuleSelectionnee = false;
                    particule.setParticuleSelectionne(particuleSelectionnee);

                    flecheVit.setLongueurFleche(0);
                    flecheVit = new FlecheVectorielle(0, 0, 0, 0);

                    demarrer();
                    repaint();
                }

            } // fin released
        });

        instProf();
        infoJoueur();
        sauv();
        btnReini();
        aide();
        exProf();
        prochImg();

        composantsJSwing();

        donnesCurling.setChampM(champM);
        donnesCurling.setChampE(champE);

        flecheVit = new FlecheVectorielle(0, 0, 0, 0);
        posParticule = new SVector3d(xParticule, yParticule, 0);

        vitParticule = new SVector3d(0, 0, 0);
        particule = new Particule(posParticule, vitParticule, acceleration, sommeDesForces, diametre, vitesseInit,
                masse, deltaT, pixelsParMetre);

        plaqueHaut = new PlaqueEtChamps(xPlaqueHorizontale, yPlaqueHaut, largeurPlaque, hauteurPlaque, pixelsParMetre);
        plaqueBas = new PlaqueEtChamps(xPlaqueHorizontale, yPlaqueBas, largeurPlaque, hauteurPlaque, pixelsParMetre);

        zoneChampElectrique = new ZoneChampElectrique(xPlaqueHorizontale, yPlaqueHaut + hauteurPlaque,
                largeurPlaque, yPlaqueBas - (yPlaqueHaut + hauteurPlaque), pixelsParMetre);

        zoneButExt = new ZoneBut(xBut, yBut, largeurBut, hauteurBut, pixelsParMetre);
        zoneButMilieu = new ZoneBut(xBut, yBut + hauteurBut, largeurBut, hauteurBut, pixelsParMetre);

        particuleForme = particule.getParticule();
        zoneChampElectriqueForme = zoneChampElectrique.getZoneChampElectrique();
        plaqueHautForme = plaqueHaut.getPlaques();
        plaqueBasForme = plaqueBas.getPlaques();

        determinerPositionHauteurBut();

        particule.setChampM(new SVector3d(0, 0, 0));
        particule.setChampE(new SVector3d(0, 0, 0));

    }

    /**
     * On redéfinit la methode de dessin
     * 
     * @param g Le contexte graphique
     */
    // Liangchen Liu
    @Override
    public void paintComponent(Graphics g) {
        donnesCurling = GestionnaireDesDonnes.getInstance().getDonnesCurling();
        chargerLesDonnees();

        super.paintComponent(g);
        g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        pixelsParMetre = getWidth() / largeurDuComposantEnMetres;
        hauteurDuComposantEnMetres = getHeight() / pixelsParMetre;

        // plaqueHaut.setPixelsParMetre(pixelsParMetre);

        plaqueHaut.dessiner(g2d);
        plaqueBas.dessiner(g2d);
        zoneChampElectrique.dessiner(g2d);

        zoneButExt.dessiner(g2d);
        zoneButMilieu.dessiner(g2d);

        particule.dessiner(g2d);

        if (enCoursDAnimation || particuleSelectionnee) {
            spinnerChampE.setEnabled(false);
            spinnerChampM.setEnabled(false);

        } else {
            spinnerChampE.setEnabled(true);
            spinnerChampM.setEnabled(true);
        }

        particuleForme = particule.getParticule();
        zoneChampElectriqueForme = zoneChampElectrique.getZoneChampElectrique();

        plaqueHautForme = plaqueHaut.getPlaques();
        plaqueBasForme = plaqueBas.getPlaques();

        calculColliZoneChamps();
        calculColliPlaques();
        calculColliBut();

        particule.setChampM(new SVector3d(0, 0, 0));
        particule.setChampE(new SVector3d(0, 0, 0));
        particule.setChargeQ(ionsProtons);

        if (particuleSelectionnee || particuleLancee) {
            dessinerFlechVecIni();
            dessinerFlechVecLance();

        }

        repaint();

    }// fin methode

    private void determinerPositionHauteurBut() {
        int rExtremiteSection = (int) (Math.random() * 2);
        int rExtremiteSection1 = (int) (Math.random() * hauteurExtBut1);
        int rExtremiteSection2 = rExtremiteSection1 + hauteurExtBut2;

        int rLongueurSectionMilieu = (int) (Math.random() * hauteurExtButMilieu + hauteurExtBut1);

        if (rLongueurSectionMilieu + hauteurButMin > hauteurExtBut2) {
            zoneButMilieu = new ZoneBut(xBut,
                    rLongueurSectionMilieu - (rLongueurSectionMilieu + hauteurButMin - hauteurExtBut2), largeurBut,
                    hauteurButMin, pixelsParMetre);

        } else {
            zoneButMilieu = new ZoneBut(xBut, rLongueurSectionMilieu, largeurBut, hauteurButMin, pixelsParMetre);

        }

        int rLongueur = (int) (Math.random() * 2);
        if (rExtremiteSection == 1) {
            if (rLongueur == 1) {
                if (rExtremiteSection1 + hauteurButMoyen > hauteurExtBut1) {
                    zoneButExt = new ZoneBut(xBut,
                            rExtremiteSection1 - (rExtremiteSection1 + hauteurButMoyen - hauteurExtBut1),
                            largeurBut, hauteurButMoyen, pixelsParMetre);

                } else {
                    zoneButExt = new ZoneBut(xBut, rExtremiteSection1, largeurBut, hauteurButMoyen, pixelsParMetre);

                }

            } else {

                if (yBut + hauteurButMoyen > rExtremiteSection1) {
                    zoneButExt = new ZoneBut(xBut,
                            rExtremiteSection1 - (rExtremiteSection1 + hauteurButMax - hauteurExtBut1),
                            largeurBut, hauteurButMax, pixelsParMetre);

                } else {
                    zoneButExt = new ZoneBut(xBut, rExtremiteSection1, largeurBut, hauteurButMax, pixelsParMetre);

                }

            }

        } else {
            if (rLongueur == 2) {
                if (rExtremiteSection2 + hauteurButMoyen > hauteurZoneAnimation) {
                    zoneButExt = new ZoneBut(xBut,
                            rExtremiteSection2 - (rExtremiteSection2 + hauteurButMoyen - hauteurZoneAnimation),
                            largeurBut, hauteurButMoyen, pixelsParMetre);

                } else {
                    zoneButExt = new ZoneBut(xBut, rExtremiteSection2, largeurBut, hauteurButMoyen, pixelsParMetre);

                }

            } else {
                if (rExtremiteSection2 + hauteurButMax > hauteurZoneAnimation) {
                    zoneButExt = new ZoneBut(xBut, yBut - (yBut + hauteurButMax - hauteurZoneAnimation), largeurBut,
                            hauteurButMax, pixelsParMetre);

                } else {
                    zoneButExt = new ZoneBut(xBut, rExtremiteSection2, largeurBut, hauteurButMax, pixelsParMetre);

                }

            }

        }
        zoneButFormeMilieu = zoneButMilieu.getZoneBut();
        zoneButFormeExt = zoneButExt.getZoneBut();

    }

    private void calculColliBut() {
        Area aireParticule = new Area(particuleForme);
        Area aireZoneButExt = new Area(zoneButFormeExt);
        Area aireZoneButMilieu = new Area(zoneButFormeMilieu);

        Area totalExt = new Area(aireParticule);
        totalExt.subtract(aireZoneButExt);

        Area zoneButExt = new Area(aireParticule);
        zoneButExt.intersect(aireZoneButExt);

        Area totalMilieu = new Area(aireParticule);
        totalMilieu.subtract(aireZoneButMilieu);

        Area zoneButMilieu = new Area(aireParticule);
        zoneButMilieu.intersect(aireZoneButMilieu);

        if (!zoneButExt.isEmpty() || !zoneButMilieu.isEmpty()) {
            reini();

        }

    }

    private void calculColliZoneChamps() {
        Area aireParticule = new Area(particuleForme);
        Area aireZoneChampElectriqueMagnetique = new Area(zoneChampElectriqueForme);
        Area total = new Area(aireParticule);
        total.subtract(aireZoneChampElectriqueMagnetique);

        Area zoneParticule = new Area(aireParticule);
        zoneParticule.intersect(aireZoneChampElectriqueMagnetique);

        if (!zoneParticule.isEmpty()) {
            g2d.setColor(Color.black);
            particule.setParticule(particuleForme);

            particule.setChampM(champM);
            particule.setChampE(champE);

            particule.dessiner(g2d);
            g2d.fill(particuleForme);

        }
        if (total.isEmpty()) {
            g2d.setColor(Color.black);
            particule.setParticule(particuleForme);

            particule.setChampM(champM);
            particule.setChampE(champE);

            particule.dessiner(g2d);
            g2d.fill(particuleForme);

        }

    }

    private void calculColliPlaques() {
        Area aireParticule = new Area(particuleForme);
        Area airePlaqueBasForme = new Area(plaqueBasForme);
        Area total = new Area(aireParticule);
        total.subtract(airePlaqueBasForme);

        Area zonePlaqueBas = new Area(aireParticule);
        zonePlaqueBas.intersect(airePlaqueBasForme);

        if (!zonePlaqueBas.isEmpty()) {
            reini();

        }

        Area airePlaqueHautForme = new Area(plaqueHautForme);
        total.subtract(airePlaqueHautForme);

        Area zonePlaqueHaut = new Area(aireParticule);
        zonePlaqueHaut.intersect(airePlaqueHautForme);

        if (!zonePlaqueHaut.isEmpty()) {

            reini();
        }

    }

    @Override
    public void run() {
        while (enCoursDAnimation) {
            calculerUneIterationPhysique(deltaT);

            try {
                Thread.sleep(tempsDuSleep);

            } catch (InterruptedException e) {
                e.printStackTrace();
            } // fin try-catch
        } // fin while
        System.out.println("Le thread est mort...!");

    }// fin methode

    /**
     * Demarre le thread s'il n'est pas deja demarre
     * 
     */
    // Par Caroline Houle
    public void demarrer() {
        if (!enCoursDAnimation) {
            Thread proc = new Thread(this);
            proc.start();
            enCoursDAnimation = true;

        } // fin if
    }// fin methode

    /**
     * Calcul des nouvelles positions pour tous les objets de la scène
     * 
     * @param deltaT L'intervalle de temps
     */
    // Par Liangchen Liu
    private void calculerUneIterationPhysique(double deltaT) {
        tempsTotal += deltaT;
        particule.avancerUnPas(deltaT);

        donnesCurling.setXParticule(particule.getX());
        donnesCurling.setYParticule(particule.getY());

    }// fin méthode

    /**
     * Demande l'arret du thread (prochain tour de boucle)
     */
    // Caroline Houle
    public void arreter() {
        enCoursDAnimation = false;
    }// fin methode

    /**
     * Méthode pour charger les données de la classe DonneesTank
     */
    // Par Liangchen Liu
    private void chargerLesDonnees() {
        xParticule = donnesCurling.getXParticule();
        yParticule = donnesCurling.getYParticule();
        champE = donnesCurling.getChampE();
        champM = donnesCurling.getChampM();

    }// fin méthode

    /**
     * Méthode pour faire apparaitre les instructions pour le professeur
     */
    // Par Liangchen Liu
    private void instProf() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_P) {
                    JOptionPane.showMessageDialog(null, INSTRUCTIONS, "Fonctionnalités présentes",
                            JOptionPane.INFORMATION_MESSAGE);
                    requestFocusInWindow();
                } // fin if

                if (e.getKeyCode() == KeyEvent.VK_S) {
                    arreter();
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
                if (!enCoursDAnimation) {
                    JOptionPane.showMessageDialog(null, "Sauvegarde effectuée", "Notification",
                            JOptionPane.INFORMATION_MESSAGE);

                    donnesCurling.setXParticule(xParticule);
                    donnesCurling.setYParticule(yParticule);
                    donnesCurling.setChampE(champE);
                    donnesCurling.setChampM(champM);

                    GestionnaireDesDonnes.getInstance().setDonnesCurling(donnesCurling);

                    GestionnaireDesDonnes.getInstance().sauvegarder();

                    requestFocusInWindow();

                } else {
                    JOptionPane.showMessageDialog(null,
                            "Veuillez attendre que l'animation termine avant de sauvegarder", "Notification",
                            JOptionPane.INFORMATION_MESSAGE);

                    requestFocusInWindow();
                }

            }// fin méthode
        });// fin listener

    }// fin méthode

    /**
     * Méthode pour faire réinitialiser le niveau lors du clic sur le bouton
     */
    // Par Liangchen Liu
    private void btnReini() {
        btnReinitialiser.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                reini();
            }// fin méthode
        });// fin listener

    }// fin méthode

    private void reini() {
        partieTerminee = true;
        determinerPositionHauteurBut();

        enCoursDAnimation = false;
        particuleLancee = false;
        particuleSelectionnee = false;
        xParticule = X_PARTICULE_INITIALE;
        yParticule = Y_PARTICULE_INITIALE;
        afficherFlecheVitesse = true;
        afficherFlecheAccel = false;
        afficherFlecheForce = false;

        particule = new Particule(posParticule, vitParticule, acceleration, sommeDesForces, diametre,
                vitesseInit, masse, deltaT, pixelsParMetre);

        particule.setVitesse(new SVector3d(0, 0, 0));
        particule.setChampM(new SVector3d(0, 0, 0));
        particule.setChampE(new SVector3d(0, 0, 0));

        donnesCurling.setXParticule(xParticule);
        donnesCurling.setYParticule(yParticule);
        donnesCurling.setChampE(champE);
        donnesCurling.setChampM(champM);

        GestionnaireDesDonnes.getInstance().setDonnesCurling(donnesCurling);

        repaint();
        requestFocusInWindow();

    }

    /**
     * Méthode pour ouvrir le menu avec des instructions lors du clic sur le bouton
     */
    // Par Liangchen Liu
    private void aide() {
        btnAide.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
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
        btnInformations.addMouseListener(new MouseAdapter() {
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

    /**
     * Composants JSwing
     */
    // Par Liangchen Liu
    private void composantsJSwing() {
        setBackground(Color.white);
        setPreferredSize(new Dimension(1300, 700));

        lblInfoEtudiant = new JLabel("Allo");
        lblInfoEtudiant.setBounds(117, 137, 38, 45);
        lblInfoEtudiant.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblInfoEtudiant.setEnabled(true);
        lblInfoEtudiant.setVisible(false);
        setLayout(null);
        add(lblInfoEtudiant);

        spinnerChampM = new JSpinner();
        spinnerChampM.setBounds(404, 589, 190, 36);
        spinnerChampM.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                champM = new SVector3d(0, 0, (Double) spinnerChampM.getValue());
                donnesCurling.setChampM(champM);
                sliderChampM.setValue((int) champM.getZ());

            }
        });
        spinnerChampM.setModel(new SpinnerNumberModel(new Double(champM.getZ()), null, null, new Double(1)));
        add(spinnerChampM);

        spinnerChampE = new JSpinner();
        spinnerChampE.setBounds(731, 589, 190, 36);
        spinnerChampE.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                champE = new SVector3d(0, (Double) spinnerChampE.getValue(), 0);
                donnesCurling.setChampE(champE);
                sliderChampE.setValue((int) champE.getY());

            }
        });
        spinnerChampE.setModel(new SpinnerNumberModel(champE.getY(), null, null, 1));
        add(spinnerChampE);

        rdbtnVecteurVitesse = new JRadioButton("Vecteur Vitesse");
        rdbtnVecteurVitesse.setBounds(1136, 554, 127, 21);
        rdbtnVecteurVitesse.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                afficherFlecheVitesse = rdbtnVecteurVitesse.isSelected();
                afficherFlecheAccel = rdbtnVecteurAccel.isSelected();
                afficherFlecheForce = rdbtnVecteurForce.isSelected();
                requestFocusInWindow();
            }
        });
        buttonGroup.add(rdbtnVecteurVitesse);
        rdbtnVecteurVitesse.setSelected(true);
        add(rdbtnVecteurVitesse);

        rdbtnVecteurAccel = new JRadioButton("Vecteur Accélération");
        rdbtnVecteurAccel.setBounds(1136, 586, 127, 21);
        rdbtnVecteurAccel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                afficherFlecheVitesse = rdbtnVecteurVitesse.isSelected();
                afficherFlecheAccel = rdbtnVecteurAccel.isSelected();
                afficherFlecheForce = rdbtnVecteurForce.isSelected();
                requestFocusInWindow();
            }
        });
        buttonGroup.add(rdbtnVecteurAccel);
        add(rdbtnVecteurAccel);

        rdbtnVecteurForce = new JRadioButton("Vecteur Forces");
        rdbtnVecteurForce.setBounds(1136, 620, 127, 21);
        rdbtnVecteurForce.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                afficherFlecheVitesse = rdbtnVecteurVitesse.isSelected();
                afficherFlecheAccel = rdbtnVecteurAccel.isSelected();
                afficherFlecheForce = rdbtnVecteurForce.isSelected();
                requestFocusInWindow();
            }
        });

        buttonGroup.add(rdbtnVecteurForce);
        add(rdbtnVecteurForce);

        lblChampMTexte = new JLabel("Champ Magnétique");
        lblChampMTexte.setBounds(435, 570, 141, 13);
        add(lblChampMTexte);

        lblChampETexte = new JLabel("Champ Électrique");
        lblChampETexte.setBounds(780, 570, 109, 13);
        add(lblChampETexte);

        sliderChampM = new JSlider();
        sliderChampM.setMinimum(-500);
        sliderChampM.setMaximum(500);
        sliderChampM.setBounds(394, 635, 200, 22);
        sliderChampM.setValue((int) donnesCurling.getChampM().getZ());
        add(sliderChampM);
        sliderChampM.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                donnesCurling.setChampM(new SVector3d(0, 0, sliderChampM.getValue()));
                spinnerChampM.setValue((double) sliderChampM.getValue());
            }
        });

        sliderChampE = new JSlider();
        sliderChampE.setMinimum(-1000);
        sliderChampE.setMaximum(1000);
        sliderChampE.setBounds(721, 634, 200, 22);
        sliderChampE.setValue((int) donnesCurling.getChampE().getY());
        add(sliderChampE);
        sliderChampE.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                donnesCurling.setChampE(new SVector3d(0, sliderChampE.getValue(), 0));
                spinnerChampE.setValue((double) sliderChampE.getValue());
            }
        });

    }

    /**
     * Méthode pour dessiner la flèche de la vitesse initialle
     */
    // Par Liangchen Liu
    private void dessinerFlechVecIni() {
        g2d.setStroke(new BasicStroke(2));
        flecheVit.setCouleurFleche(Color.red);
        flecheVit.redimensionneCorps(1);
        flecheVit.setAngleTete(90);
        flecheVit.setLongueurTraitDeTete(5);
        flecheVit.setPixelsParMetre(pixelsParMetre);

        flecheVit.dessiner(g2d);

    }

    /**
     * Méthode pour dessiner la flèche de la vitesse initialle
     */
    // Par Liangchen Liu
    private void dessinerFlechVecLance() {
        flecheVitParticuleTotal = new FlecheVectorielle(particule.getPosition().getX() + diametre / 2,
                particule.getPosition().getY() + diametre / 2, particule.getVitesse());
        g2d.setStroke(new BasicStroke(2));
        flecheVitParticuleTotal.setCouleurFleche(Color.red);
        flecheVitParticuleTotal.redimensionneCorps(facteurRedim);
        flecheVitParticuleTotal.setAngleTete(90);
        flecheVitParticuleTotal.setLongueurTraitDeTete(5);
        flecheVitParticuleTotal.setPixelsParMetre(pixelsParMetre);

        flecheVitParticuleX = new FlecheVectorielle(particule.getPosition().getX() + diametre / 2,
                particule.getPosition().getY() + diametre / 2, new SVector3d(particule.getVitesse().getX(), 0, 0));

        flecheVitParticuleX.setCouleurFleche(Color.BLUE);
        flecheVitParticuleX.redimensionneCorps(facteurRedim);
        flecheVitParticuleX.setAngleTete(90);
        flecheVitParticuleX.setLongueurTraitDeTete(5);
        flecheVitParticuleX.setPixelsParMetre(pixelsParMetre);

        flecheVitParticuleY = new FlecheVectorielle(particule.getPosition().getX() + diametre / 2,
                particule.getPosition().getY() + diametre / 2, new SVector3d(0, particule.getVitesse().getY(), 0));
        flecheVitParticuleY.setCouleurFleche(Color.GREEN);
        flecheVitParticuleY.redimensionneCorps(facteurRedim);
        flecheVitParticuleY.setAngleTete(90);
        flecheVitParticuleY.setLongueurTraitDeTete(5);
        flecheVitParticuleY.setPixelsParMetre(pixelsParMetre);

        flecheAccParticuleTotal = new FlecheVectorielle(particule.getPosition().getX() + diametre / 2,
                particule.getPosition().getY() + diametre / 2, particule.getAcceleration());

        flecheAccParticuleTotal.setCouleurFleche(Color.BLACK);
        flecheAccParticuleTotal.redimensionneCorps(facteurRedim);
        flecheAccParticuleTotal.setAngleTete(90);
        flecheAccParticuleTotal.setLongueurTraitDeTete(5);
        flecheAccParticuleTotal.setPixelsParMetre(pixelsParMetre);

        flecheAccParticuleY = new FlecheVectorielle(particule.getPosition().getX() + diametre / 2,
                particule.getPosition().getY() + diametre / 2,
                new SVector3d(0, particule.getAcceleration().getY(), 0));

        flecheAccParticuleY.setCouleurFleche(Color.BLACK);
        flecheAccParticuleY.redimensionneCorps(facteurRedim);
        flecheAccParticuleY.setAngleTete(90);
        flecheAccParticuleY.setLongueurTraitDeTete(5);
        flecheAccParticuleY.setPixelsParMetre(pixelsParMetre);

        flecheAccParticuleX = new FlecheVectorielle(particule.getPosition().getX() + diametre / 2,
                particule.getPosition().getY() + diametre / 2,
                new SVector3d(particule.getAcceleration().getX(), 0, 0));

        flecheAccParticuleX.setCouleurFleche(Color.BLACK);
        flecheAccParticuleX.redimensionneCorps(facteurRedim);
        flecheAccParticuleX.setAngleTete(90);
        flecheAccParticuleX.setLongueurTraitDeTete(5);
        flecheAccParticuleX.setPixelsParMetre(pixelsParMetre);

        FlecheVectorielle flecheForce = new FlecheVectorielle(particule.getPosition().getX() + diametre / 2,
                particule.getPosition().getY() + diametre / 2, particule.getSommeDesForces());
        flecheForce.setCouleurFleche(Color.BLACK);
        flecheForce.redimensionneCorps(facteurRedim);
        flecheForce.setAngleTete(90);
        flecheForce.setLongueurTraitDeTete(5);
        flecheForce.setPixelsParMetre(pixelsParMetre);

        if (afficherFlecheVitesse) {
            flecheVitParticuleX.dessiner(g2d);
            flecheVitParticuleY.dessiner(g2d);
            flecheVitParticuleTotal.dessiner(g2d);
        }
        if (afficherFlecheAccel) {
            flecheAccParticuleTotal.dessiner(g2d);
            flecheAccParticuleX.dessiner(g2d);
            flecheAccParticuleY.dessiner(g2d);
        }
        if (afficherFlecheForce) {
            flecheForce.dessiner(g2d);
        }
        flecheVitParticuleX.dessiner(g2d);
        flecheVitParticuleY.dessiner(g2d);
        flecheVitParticuleTotal.dessiner(g2d);

    }
}
