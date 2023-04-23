package peche;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.net.URL;
import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

import GestionDesFichiers.GestionnaireDesDonnes;
import application.Temps;
import classements.DonnesClassements;
import classements.InformationEssais;
import menus.FenetreAideInstructions;
import menus.InterfaceGenerale;
import menus.MenuFinJeu;
import moteurPhysique.MoteurPhysiqueElecMag;
import moteurPhysique.SVector3d;
import peche.gestion_des_images.ImageAimant;
import peche.gestion_des_images.ImageBateau;
import peche.gestion_des_images.ImageCanneAPeche;
import peche.gestion_des_images.ImageObstacleSousEau;
import peche.gestion_des_images.ImagePecheur;
import peche.gestion_des_images.ImagePoisson;
import peche.gestion_des_images.ImageTresor;

/**
 * Classe qui représente le panneau de jeu pour le jeu de pêche.
 * 
 * @author Michel Vuu
 * @author Tin Pham
 *
 */
public class Peche extends InterfaceGenerale implements Runnable {

	/** Le contexte graphique */
	private Graphics2D g2d;
	/** Le trésor */
	private Tresor tresor;
	/** La canne à peche */
	private CanneAPeche canne;
	/** La barre magnétique */
	private BarreElectrique barreElectrique;
	/** Le pecheur */
	private Pecheur pecheur;
	/** Le bateau */
	private Bateau bateau;
	/** Liste de poissons */
	private ArrayList<Poisson> poissonRandom = new ArrayList<Poisson>();
	/** Liste de mines */
	private ArrayList<ObstacleSousEau> mineRandom = new ArrayList<ObstacleSousEau>();
	/** Fleche pour selectionner force */
	private FlecheAnimeForce fleche;
	/** L'aimant */
	private Aimant aimant;

	/** Premiere fois */
	private boolean premiereFois = true;
	/** */
	private double xFleche = 205;
	/** */
	private double yFleche = 580 + 45;
	/** */
	private double largeurFleche = 15;
	/** */
	private double hauteurFleche = 20;

	/** */
	private double yTresor = 5.15;
	/** */
	private double largeurTresor = 0.6;
	/** */
	private double hauteurTresor = 0.6;

	/** */
	private double xCanne = 4.2;
	/** */
	private double yCanne = 0.415;
	/** */
	private double largeurCanne = 0.7;
	/** */
	private double hauteurCanne = 0.7;

	/** */
	private double yObstacleEau = 4.8;
	/** */
	private double largeurObstacleEau = 1;
	/** */
	private double hauteurObstacleEau = 1;

	/** */
	private double xBarreMagnet = 50;
	/** */
	private double yBarreMagnet = 580;
	/** */
	private double largeurBarreMagnet = 325;
	/** */
	private double hauteurBarreMagnet = 45;

	/** */
	private double xPecheur = 3.7;
	/** */
	private double yPecheur = 0.5;
	/** */
	private double largeurPecheur = 1;
	/** */
	private double hauteurPecheur = 1;

	/** */
	private double xBateau = 1.0;
	/** */
	private double yBateau = 0.50;
	/** */
	private double largeurBateau = 3.5;
	/** */
	private double hauteurBateau = 1.3;

	/** */
	private SVector3d posAimant = new SVector3d(xCanne, yCanne, 0);
	/** */
	private double chargeAimant = 3;
	/** */
	private double largeurAimant = 0.2;
	/** */
	private double hauteurAimant = 0.3;
	/** */
	private double xInitial = xCanne + largeurCanne - largeurAimant;
	/** */
	private double yInitial = yCanne + 0.5;

	/** */
	private double xInitCorde = xCanne + largeurCanne - largeurAimant + 0.07;
	/** */
	private double yInitCorde = yCanne + 0.05;

	/** */
	private String instructions = "Voici les éléments qui seront présents pour le jeu de pêche. Rien n'est fonctionnel pour l'instant.";
	/** */
	private double largeurDuComposantEnMetres = 13.00;
	/** */
	private double hauteurDuComposantEnMetres;
	/** */
	private double pixelsParMetre;
	/** */
	private DonnesPeche donnesPeche;
	/** */
	private JLabel lblChampMagnetiqueX;
	/** */
	private JLabel lblChampMagnetiqueY;
	/** */
	private JLabel lblValeurChampMY;
	/** */
	private JLabel lblValeurChampMX;
	/** */
	private JLabel lblForceMagnetiqueMineY;
	/** */
	private JLabel lblForceMagnetiqueMineX;
	/** */
	private JLabel lblValeurForceMMineX;
	/** */
	private JLabel lblValeurForceMMineY;
	/** */
	private JLabel lblForceMagnetiqueTresorX;
	/** */
	private JLabel lblForceMagnetiqueTresorY;
	/** */
	private JLabel lblValeurForceMTresorX;
	/** */
	private JLabel lblValeurForceMTresorY;
	/** */
	private JLabel lblMasseMine;
	/** */
	private JLabel lblValeurMasseMine;
	/** */
	private JLabel lblMasseTresor;
	/** */
	private JLabel lblValeurMasseTresor;
	/** */
	private JLabel lblTensionCordeX;
	/** */
	private JLabel lblValeurTensionCordeX;
	/** */
	private JLabel lblTensionCordeY;
	/** */
	private JLabel lblValeurTensionCordeY;
	/** */
	private JLabel lblForceGravitationnelleX;
	/** */
	private JLabel lblValeurForceGravX;
	/** */
	private JLabel lblForceGravitationnelleY;
	/** */
	private JLabel lblValeurForceGravY;
	/** */
	private JLabel lblInfoEtudiant;
	/** */
	private double xMaxSeparator = 1125;

	/** */
	private double rangeXPoisson;
	/** */
	private double minY;
	/** */
	private double maxY;
	/** */
	private double rangeYPoisson;
	/** */
	private double randXPoisson;
	/** */
	private double randYPoisson;
	/** */
	private boolean enCoursDAnimation = false;
	/** */
	private double tempsTotal;
	/** */
	private long tempsDuSleep = 20;
	/** */
	private double deltaT = 0.05;

	/** La position maximale en x du séparateur en mètres */
	private double xMaxSeparatorMetres = 11.25;

	/** */
	private double yMaxSeperatorMetres = 5.6;

	/** */
	private double xMaxEchelle;
	/** */
	private double xMinEchelle;
	/** */
	private double xMilieuEchelle;

	/** */
	private double direction = 1;

	/** */
	private URL lienImagePoisson = getClass().getClassLoader().getResource("poisson.png");
	/** */
	private URL lienImageTresor = getClass().getClassLoader().getResource("trésor.png");
	/** */
	private URL lienImageCanne = getClass().getClassLoader().getResource("canne_a_peche.png");
	/** */
	private URL lienImageMine = getClass().getClassLoader().getResource("obstacle_sous_eau.png");
	/** */
	private URL lienImagePecheur = getClass().getClassLoader().getResource("pecheur.png");
	/** */
	private URL lienImageBateau = getClass().getClassLoader().getResource("bateau.png");
	/** */
	private URL lienImageAimant = getClass().getClassLoader().getResource("crochet.png");

	/** */
	private ImageBateau imageBateau;
	/** */
	private ImageCanneAPeche imageCanne;
	/** */
	private ImageObstacleSousEau imageMine;
	/** */
	private ImagePecheur imagePecheur;
	/** */
	private ImageTresor imageTresor;
	/** */
	private ImagePoisson imagePoisson;
	/** */
	private ImageAimant imageAimant;
	/** */
	private double minXTresor;
	/** */
	private double maxXTresor;
	/** */
	private double rangeXTresor;
	/** */
	private double randXTresor;
	/** */
	private double minXMine;
	/** */
	private double maxXMine;
	/** */
	private double rangeXMine;
	/** */
	private double randXMine;
	/** */
	private double xPoisson = -0.7;
	/** */
	private Poisson poisson;
	/** Centre en x du spinner */
	private double centreX = 2;
	/** Centre en y du spinner */
	private double centreY = 1.27;
	/** Rayon du spinner */
	private double rayon = 0.12;
	/** Facteur de redimesionnement */
	private double facteurRedim = 500;
	/** Angle du point rouge */
	private double angle = 0;
	/** Angle total */
	private double angleTotal = 0;
	/** Nombre de tours fait par l'utilisateur */
	private double tour = 0;
	/** Maximum de tours */
	private double maxTours = 1000;
	/** Regarde si le point rouge tourne */
	private boolean tourne = false;
	/** La direction dans lequel on tourne */
	private int directionSpinner = 0;
	/** Etiquette pour le temps */
	private JLabel lblTemps;
	/** */
	private Temps classeTemps;
	/** Temps */
	private long tempsEcoule;
	/** Largeur du poisson */
	private double largeurPoisson = 0.7;
	/** Hauteur du poisson */
	private double hauteurPoisson = 0.5;
	/** Masse du poisson */
	private double massePoisson = 4;
	/** Mine */
	private ObstacleSousEau mine;

	/** Nombre de poissons */
	private int nbPoisson = 7;
	/** Nombre de mines */
	private int nbMine = 4;
	/** Rectangle blanc pour cacher le dépassement dans le zone des données */
	private Rectangle2D.Double max;
	/** Minimum de vitesse */
	private double minVitesse;
	/** Maximum de vitesse */
	private double maxVitesse;
	/** Intervalle de vitesse */
	private double rangeVitesse;
	/** Valeur de vitesse aleatoire */
	private double randXVitesse;
	/** L'eau */
	private Rectangle2D.Double eau;
	/** Position d'un poisson */
	private SVector3d posPoisson;
	/** Vitesse d'un poisson */
	private SVector3d vitesse;
	/** Charge d'un poisson */
	private double chargePoisson = -0.9;
	/** Position d'une mine */
	private SVector3d posMine;
	/** Vitesse d'une mine */
	private SVector3d vitesseMine;
	/** Masse d'une mine */
	private double masseMine = 12;
	/** Charge d'une mine */
	private double chargeMine = -1.8;

	/** Taille de fenetre */
	private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
	/** Taille de la tete de fleche pour le vecteur vitesse des poissons */
	private double tailleTeteFleche = 0.1;

	private Line2D.Double ligne;

	private double clicks;

	private MenuFinJeu menuFinJeu;
	private int nbTours;

	private double masseTresor = 34;
	private double chargeTresor = -2;

	/**
	 * Création du panneau.
	 */
	// Michel Vuu
	public Peche() {

		donnesPeche = GestionnaireDesDonnes.getInstance().getDonnesPeche();
		classeTemps = new Temps(3);
		chargerLesDonnees();

		addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {

				Point p = e.getPoint();
				double x = p.x / facteurRedim;
				double y = p.y / facteurRedim;

				double dx = x - centreX;
				double dy = y - centreY;
				double dist = Math.sqrt(dx * dx + dy * dy);

				if (dist < rayon) {

					double nouvelleAngle = Math.atan2(dy, dx);
					if (tourne) {
						double deltaAngle = nouvelleAngle - angle;

						if (deltaAngle > Math.PI) {
							deltaAngle -= Math.PI * 2;
						} else if (deltaAngle < -Math.PI) {
							deltaAngle += Math.PI * 2;
						}

						int nouvelleDirection;
						if (deltaAngle > 0) {
							nouvelleDirection = 1;
						} else {
							nouvelleDirection = -1;
						}

						if (directionSpinner != 0 && directionSpinner != nouvelleDirection) {
							deltaAngle *= -1;
						}
						angleTotal += deltaAngle;
						tour += deltaAngle * rayon;

						deplacementFilEtAimant(deltaAngle * rayon);
						System.out.println("Delta angle : " + deltaAngle);
						// System.out.println("Position : " + aimant.getX() + " , " + aimant.getY());

					} else {
						tourne = true;
					}
					angle = nouvelleAngle;
				} else {
					tourne = false;
					directionSpinner = 0;
				}

				repaint();
			}

		});

		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				//gestionClicSourisDemarrerArreter();

				clicks++;

				if (clicks > 2) {
					clicks = 0;
				}
			}

			@Override
			public void mouseReleased(MouseEvent e) {

				Point p = e.getPoint();
				double x = p.x / facteurRedim;
				double y = p.y / facteurRedim;

				double dx = x - centreX;
				double dy = y - centreY;
				double dist = Math.sqrt(dx * dx + dy * dy);

				if (dist > rayon) {
					tourne = false;
				}
			}

		});

		instProf();

		sauv();

		aide();

		exProf();

		infoJoueur();

		setBackground(Color.white);
		setPreferredSize(new Dimension(1300, 700));

		lblChampMagnetiqueX = new JLabel("Champ magnétique (x) :");
		lblChampMagnetiqueX.setBounds(1131, 51, 138, 14);
		add(lblChampMagnetiqueX);

		lblChampMagnetiqueY = new JLabel("Champ magnétique (y) :");
		lblChampMagnetiqueY.setBounds(1131, 92, 138, 14);
		add(lblChampMagnetiqueY);

		lblValeurChampMX = new JLabel("0 N");
		lblValeurChampMX.setBounds(1131, 76, 34, 14);
		add(lblValeurChampMX);

		lblValeurChampMY = new JLabel("0 N");
		lblValeurChampMY.setBounds(1131, 112, 34, 14);
		add(lblValeurChampMY);

		lblForceMagnetiqueMineX = new JLabel("Force magnétique des mines:");
		lblForceMagnetiqueMineX.setBounds(1131, 134, 202, 14);
		add(lblForceMagnetiqueMineX);

		lblForceMagnetiqueMineY = new JLabel("Force magnétique des mines:");
		lblForceMagnetiqueMineY.setBounds(1131, 180, 202, 14);
		add(lblForceMagnetiqueMineY);

		lblValeurForceMMineX = new JLabel("0 N");
		lblValeurForceMMineX.setBounds(1176, 205, 34, 14);
		add(lblValeurForceMMineX);

		lblValeurForceMMineY = new JLabel("0 N");
		lblValeurForceMMineY.setBounds(1176, 155, 34, 14);
		add(lblValeurForceMMineY);

		lblForceMagnetiqueTresorY = new JLabel("Force magnétique du trésor:");
		lblForceMagnetiqueTresorY.setBounds(1131, 280, 169, 14);
		add(lblForceMagnetiqueTresorY);

		lblForceMagnetiqueTresorX = new JLabel("Force magnétique du trésor:");
		lblForceMagnetiqueTresorX.setBounds(1131, 235, 202, 14);
		add(lblForceMagnetiqueTresorX);

		lblValeurForceMTresorX = new JLabel("0 N");
		lblValeurForceMTresorX.setBounds(1176, 260, 34, 14);
		add(lblValeurForceMTresorX);

		lblValeurForceMTresorY = new JLabel("0 N");
		lblValeurForceMTresorY.setBounds(1176, 297, 34, 14);
		add(lblValeurForceMTresorY);

		lblMasseMine = new JLabel("Masse des mines:");
		lblMasseMine.setBounds(1131, 322, 97, 14);
		add(lblMasseMine);

		lblValeurMasseMine = new JLabel((int) masseMine + " kg");
		lblValeurMasseMine.setBounds(1235, 319, 34, 21);
		add(lblValeurMasseMine);

		lblMasseTresor = new JLabel("Masse du trésor :");
		lblMasseTresor.setBounds(1131, 347, 97, 14);
		add(lblMasseTresor);

		lblValeurMasseTresor = new JLabel((int) masseTresor + " kg");
		lblValeurMasseTresor.setBounds(1235, 344, 34, 21);
		add(lblValeurMasseTresor);

		lblTensionCordeX = new JLabel("Tension de la corde (x) :");
		lblTensionCordeX.setBounds(1131, 372, 138, 14);
		add(lblTensionCordeX);

		lblValeurTensionCordeX = new JLabel("0 N");
		lblValeurTensionCordeX.setBounds(1131, 398, 34, 14);
		add(lblValeurTensionCordeX);

		lblTensionCordeY = new JLabel("Tension de la corde (y) :");
		lblTensionCordeY.setBounds(1131, 423, 138, 14);
		add(lblTensionCordeY);

		lblValeurTensionCordeY = new JLabel("0 N");
		lblValeurTensionCordeY.setBounds(1131, 444, 34, 14);
		add(lblValeurTensionCordeY);

		lblForceGravitationnelleX = new JLabel("Force Gravitationnelle (x):");
		lblForceGravitationnelleX.setBounds(1131, 469, 138, 14);
		add(lblForceGravitationnelleX);

		lblValeurForceGravX = new JLabel("0 N");
		lblValeurForceGravX.setBounds(1131, 491, 34, 14);
		add(lblValeurForceGravX);

		lblForceGravitationnelleY = new JLabel("Force Gravitationnelle (y):");
		lblForceGravitationnelleY.setBounds(1131, 516, 138, 14);
		add(lblForceGravitationnelleY);

		lblValeurForceGravY = new JLabel("98 N");
		lblValeurForceGravY.setBounds(1131, 537, 34, 14);
		add(lblValeurForceGravY);

		lblInfoEtudiant = new JLabel("Pêche le trésor afin de gagner le jeu");
		lblInfoEtudiant.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblInfoEtudiant.setEnabled(true);
		lblInfoEtudiant.setVisible(false);
		lblInfoEtudiant.setBounds(50, 188, 317, 45);
		add(lblInfoEtudiant);

		lblTemps = new JLabel();
		lblTemps.setText("Temps écoulé : " + tempsEcoule + " s");
		lblTemps.setHorizontalAlignment(SwingConstants.RIGHT);
		lblTemps.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblTemps.setBounds(852, 8, 249, 21);
		add(lblTemps);

		JLabel lblForceMag = new JLabel("Force électrique");
		lblForceMag.setBounds(0, 562, 130, 14);
		add(lblForceMag);

		JLabel lblWidget = new JLabel("Tourner pour faire remonter");
		lblWidget.setBounds(759, 580, 169, 14);
		add(lblWidget);

		JLabel lblEnYMines = new JLabel("En Y:");
		lblEnYMines.setBounds(1131, 205, 53, 14);
		add(lblEnYMines);

		JLabel lblEnYTresor = new JLabel("En Y:");
		lblEnYTresor.setBounds(1131, 297, 53, 14);
		add(lblEnYTresor);

		JLabel lblEnXMines = new JLabel("En X:");
		lblEnXMines.setBounds(1131, 155, 53, 14);
		add(lblEnXMines);

		JLabel lblEnXTresor = new JLabel("En X:");
		lblEnXTresor.setBounds(1131, 260, 53, 14);
		add(lblEnXTresor);

		posAimant = new SVector3d(xCanne, yCanne, 0);

		canne = new CanneAPeche(xCanne, yCanne, largeurCanne, hauteurCanne, pixelsParMetre);

		barreElectrique = new BarreElectrique(xBarreMagnet, yBarreMagnet, largeurBarreMagnet, hauteurBarreMagnet,
				pixelsParMetre);

		pecheur = new Pecheur(xPecheur, yPecheur, largeurPecheur, hauteurPecheur, pixelsParMetre);

		bateau = new Bateau(xBateau, yBateau, largeurBateau, hauteurBateau, pixelsParMetre);

		imageBateau = new ImageBateau(xBateau, yBateau, largeurBateau, hauteurBateau, lienImageBateau);

		imageCanne = new ImageCanneAPeche(xCanne, yCanne, largeurCanne, hauteurCanne, lienImageCanne);

		imagePecheur = new ImagePecheur(xPecheur, yPecheur, largeurPecheur, hauteurPecheur, lienImagePecheur);

		fleche = new FlecheAnimeForce(xFleche, yFleche, hauteurFleche, largeurFleche);

		aimant = new Aimant(posAimant, chargeAimant);

		menuFinJeu = new MenuFinJeu();
		menuFinJeuPropChange();

	}// fin constructeur

	/**
	 * On redéfinit la methode de dessin
	 * 
	 * @param g Le contexte graphique
	 */
	// Michel Vuu
	public void paintComponent(Graphics g) {
		donnesPeche = GestionnaireDesDonnes.getInstance().getDonnesPeche();
		chargerLesDonnees();

		super.paintComponent(g);
		g2d = (Graphics2D) g;

		if (premiereFois) {
			pixelsParMetre = getWidth() / largeurDuComposantEnMetres;
			hauteurDuComposantEnMetres = getHeight() / pixelsParMetre;
			max = new Rectangle2D.Double(xMaxSeparator, 0, getWidth() - xMaxSeparator, yMaxSeperatorMetres * 100);
			eau = new Rectangle2D.Double(0, 165, xMaxSeparator, 398);
			positionPoisson();
			positionMine();
			positionTresor();
			positionAimant();
			premiereFois = false;

		} // fin si

		g2d.setColor(Color.black);
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		g2d.setColor(new Color(95, 160, 245));
		g2d.fill(eau);

		g2d.setColor(Color.black);

		dessinePoisson();
		dessineMine();
		dessineTresor();

		barreElectrique.setPixelsParMetre(pixelsParMetre);
		bateau.setPixelsParMetre(pixelsParMetre);
		pecheur.setPixelsParMetre(pixelsParMetre);
		canne.setPixelsParMetre(pixelsParMetre);
		imageBateau.setPixelsParMetre(pixelsParMetre);
		imageCanne.setPixelsParMetre(pixelsParMetre);
		imagePecheur.setPixelsParMetre(pixelsParMetre);

		chargerLesDonnees();

		barreElectrique.dessiner(g2d);

		fleche.dessiner(g2d);

		imageCanne.dessiner(g2d);
		imageTresor.dessiner(g2d);
		imageBateau.dessiner(g2d);
		imagePecheur.dessiner(g2d);

		Path2D.Double echelle = creerEchelle();
		g2d.drawString("1 mètre = 13 pixels ", (int) (xMaxSeparator - 105), 555);
		g2d.setColor(Color.magenta);
		g2d.draw(echelle);

		g2d.setColor(Color.BLACK);
		g2d.drawOval((int) ((centreX - rayon) * facteurRedim), (int) ((centreY - rayon) * facteurRedim),
				(int) (rayon * 2 * facteurRedim), (int) (rayon * 2 * facteurRedim));

		// System.out.println(((int) tour + " / " + (int) maxTours));

		g2d.setColor(Color.RED);
		Point p = getMousePosition();

		if (p != null) {
			double x = p.x / facteurRedim;
			double y = p.y / facteurRedim;
			double dx = x - centreX;
			double dy = y - centreY;
			double dist = Math.sqrt(dx * dx + dy * dy);

			if (dist < rayon) {
				g2d.fillOval(p.x - 5, p.y - 5, 10, 10);
			}
			// System.out.println("Angle: " + Math.toDegrees(angle));
			// System.out.println("Angle total: " + Math.toDegrees(angleTotal));
		}

		flecheVecVitPoisson();

		g2d.setColor(Color.white);
		g2d.fill(max);

		positionAimant();
		dessineAimant();

		
		ligneCanne();

		if (clicks < 2) {
			deplacerAimantSurArc();
		}

		if (clicks >= 2) {
			mouvementFleche();
		}
	
	}

	/**
	 * Méthode qui permet de calculer le temps écoulé
	 * 
	 * @param panelOuvert booléen qui détermine si le panel est ouvert ou non
	 */
	// Liangchen Liu
	public void calculerTempsEcoule(boolean panelOuvert) {
		if (panelOuvert) {
			classeTemps.demarrer();
			classeTemps.addPropertyChangeListener(new PropertyChangeListener() {
				public void propertyChange(PropertyChangeEvent evt) {
					switch (evt.getPropertyName()) {
					case "temps":
						lblTemps.setText("" + evt.getNewValue());

						break;

					case "tempsEcoule":

						tempsEcoule = (long) evt.getNewValue();

						break;

					}// fin switch
				}// fin propertyChange
			});

		} else {
			classeTemps.arreter();

		}

	}

	/**
	 * 
	 */
	// Michel Vuu
	private void chargerLesDonnees() {
		// tour = donnesPeche.getNbTours();

		nbTours = donnesPeche.getNbTours();
	}// fin méthode

	/**
	 * Méthode pour faire sauvegarder le niveau lors du clic sur le bouton.
	 */
	// Liangchen Liu
	private void sauv() {
		btnSauvegarder.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(java.awt.event.ActionEvent arg0) {

				donnesPeche.setTempsEcoule(tempsEcoule);

				GestionnaireDesDonnes.getInstance().setNiveau(3);
				GestionnaireDesDonnes.getInstance().setDonnesPeche(donnesPeche);
				GestionnaireDesDonnes.getInstance().sauvegarder();

				requestFocusInWindow();
			}// fin méthode
		});// fin listener

	}// fin méthode

	/**
	 * Méthode pour faire réinitialiser les données du niveau
	 */
	// Liangchen Liu
	public void reini() {
		classeTemps.reiniTemps();
		GestionnaireDesDonnes.getInstance().setDonnesPeche(donnesPeche);

		repaint();
		requestFocusInWindow();
	}// fin méthode

	/**
	 * Méthode pour ouvrir le menu avec des instructions lors du clic sur le bouton
	 */
	// Liangchen Liu
	private void aide() {
		btnAide.addActionListener(new ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent arg0) {
				btnAide.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent arg0) {
						FenetreAideInstructions fenetreAideInstructions = new FenetreAideInstructions(
								new String[] { "Instructions/Peche/page1.png", "Instructions/Peche/page1.png" });

						fenetreAideInstructions.setVisible(true);

					}// fin méthode
				});// fin listener

			}// fin méthode
		});// fin listener

	}// fin méthode

	/**
	 * Méthode pour ouvrir le menu avec des instructions lors du clic sur le bouton
	 */
	// Liangchen Liu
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

	private void instProf() {
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_P) {
					JOptionPane.showMessageDialog(null, instructions, "Fonctionnalités présentes",
							JOptionPane.INFORMATION_MESSAGE);
					requestFocusInWindow();
				} // fin if
			}// fin méthode

		});// fin listener
	}// fin méthode

	/**
	 * Méthode pour ouvrir le menu d'instructions au professeur avec lors du clic
	 * sur le bouton
	 */
	// Liangchen Liu
	private void exProf() {
		btnExProf.addActionListener(new ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent arg0) {
				JOptionPane.showMessageDialog(null, instructions, "Fonctionnalités présentes",
						JOptionPane.INFORMATION_MESSAGE);

				repaint();
				requestFocusInWindow();
			}// fin méthode
		});// fin listener

	}// fin méthode

	/**
	 * Méthode qui créer l'échelle pour estimer le nombre de mètre que possède le
	 * composant
	 * 
	 * @return un Path2D qui représente le nombre de pixel par mètre
	 */
	// Jason Yin
	private Path2D.Double creerEchelle() {
		Path2D.Double echelle = new Path2D.Double();
		xMaxEchelle = 130 / pixelsParMetre;
		xMinEchelle = 30 / pixelsParMetre;
		xMilieuEchelle = ((130 + 30) / 2) / pixelsParMetre;

		echelle.moveTo((xMaxSeparatorMetres - xMinEchelle) * pixelsParMetre, 538);
		echelle.lineTo((xMaxSeparatorMetres - xMinEchelle) * pixelsParMetre, 545);
		echelle.lineTo((xMaxSeparatorMetres - xMaxEchelle) * pixelsParMetre, 545);
		echelle.lineTo((xMaxSeparatorMetres - xMaxEchelle) * pixelsParMetre, 538);
		echelle.lineTo((xMaxSeparatorMetres - xMaxEchelle) * pixelsParMetre, 545);
		echelle.lineTo((xMaxSeparatorMetres - xMilieuEchelle) * pixelsParMetre, 545);
		echelle.lineTo((xMaxSeparatorMetres - xMilieuEchelle) * pixelsParMetre, 538);
		echelle.lineTo((xMaxSeparatorMetres - xMilieuEchelle) * pixelsParMetre, 545);

		return echelle;
	}// fin méthode

	/**
	 * Méthode qui s'occupe à dessiner l'aimant
	 */
	// Tin Pham
	private void dessineAimant() {
		imageAimant = new ImageAimant(posAimant.getX(), posAimant.getY(), largeurAimant, hauteurAimant,
				lienImageAimant);
		imageAimant.setPixelsParMetre(pixelsParMetre);
		imageAimant.dessiner(g2d);

	}

	/**
	 * Méthode qui s'occupe de placer l'aimant
	 */
	// Tin Pham
	private void positionAimant() {
		posAimant = new SVector3d(xInitial, yInitial, 0);
		aimant = new Aimant(posAimant, chargeAimant);
	}

	/**
	 * Méthode qui s'occupe de dessiner la ligne de la canne à peche
	 */
	// Tin Pham
	private void ligneCanne() {
		ligne = new Line2D.Double(xInitCorde, yInitCorde, posAimant.getX() + largeurAimant / 2, posAimant.getY());

		AffineTransform mat = new AffineTransform();
		mat.scale(pixelsParMetre, pixelsParMetre);

		g2d.setColor(Color.black);
		g2d.draw(mat.createTransformedShape(ligne));
	}

	/**
	 * Méthode qui s'occupe à dessiner les poissons
	 */
	// Michel Vuu
	private void dessinePoisson() {
		for (Poisson autre : poissonRandom) {
			imagePoisson = new ImagePoisson(autre.getX(), autre.getY(), largeurPoisson, hauteurPoisson,
					lienImagePoisson);
			imagePoisson.setPixelsParMetre(pixelsParMetre);
			imagePoisson.dessiner(g2d);

		}
	}

	/**
	 * Méthode qui s'occupe de placer les poissons
	 */
	// Michel Vuu
	private void positionPoisson() {
		while (poissonRandom.size() < nbPoisson) {

			rangeXPoisson = 10;
			minY = 2.5;
			maxY = 3;
			rangeYPoisson = maxY - minY + 1;
			randXPoisson = (Math.random() * rangeXPoisson);
			randYPoisson = (Math.random() * rangeYPoisson) + minY;

			minVitesse = 0.3;
			maxVitesse = 1.2;
			rangeVitesse = maxVitesse - minVitesse + 1;
			randXVitesse = (Math.random() * rangeVitesse) + minVitesse;
			vitesse = new SVector3d(randXVitesse, 0, 0);

			posPoisson = new SVector3d(randXPoisson, randYPoisson, 0);

			poisson = new Poisson(posPoisson, vitesse, largeurPoisson, hauteurPoisson, massePoisson, chargePoisson,
					pixelsParMetre);
			boolean collision = false;
			for (Poisson autre : poissonRandom) {
				if (poisson.getPoisson().intersects(autre.getPoisson())) {
					collision = true;
					break;
				}
			}
			if (!collision) {
				poissonRandom.add(poisson);
			}
		}
	}

	/**
	 * Méthode qui s'occupe de dessiner les mines
	 */
	// Michel Vuu
	private void dessineMine() {
		for (ObstacleSousEau autre : mineRandom) {
			imageMine = new ImageObstacleSousEau(autre.getX(), autre.getY(), largeurObstacleEau, hauteurObstacleEau,
					lienImageMine);
			imageMine.setPixelsParMetre(pixelsParMetre);
			imageMine.dessiner(g2d);

		}
	}

	/**
	 * Méthode qui s'occupe de placer les mines
	 */
	// Michel Vuu
	private void positionMine() {
		while (mineRandom.size() < nbMine) {
			minXMine = 2;
			maxXMine = 9;
			rangeXMine = maxXMine - minXMine + 1;
			randXMine = (Math.random() * rangeXMine) + minXMine;

			posMine = new SVector3d(randXMine, yObstacleEau, 0);

			vitesseMine = new SVector3d(0, 0, 0);

			mine = new ObstacleSousEau(posMine, vitesseMine, largeurObstacleEau, hauteurObstacleEau, masseMine,
					chargeMine, pixelsParMetre);
			boolean collision = false;
			Area mineAire = new Area(mine.getMine());
			for (ObstacleSousEau autre : mineRandom) {
				Area mineAutre = new Area(autre.getMine());
				mineAutre.intersect(mineAire);
				if (!mineAutre.isEmpty()) {
					collision = true;
					break;
				}
			}
			if (!collision) {
				mineRandom.add(mine);
			}
		}

	}

	/**
	 * Méthode qui s'occupe de placer le trésor
	 */
	// Michel Vuu
	private void positionTresor() {

		boolean estValide = false;
		while (!estValide) {
			minXTresor = 3.5;
			maxXTresor = 7.5;
			rangeXTresor = maxXTresor - minXTresor + 1;
			randXTresor = (Math.random() * rangeXTresor) + minXTresor;
			tresor = new Tresor(randXTresor, yTresor, largeurTresor, hauteurTresor, masseTresor, chargeTresor,
					pixelsParMetre);

			boolean collision = false;
			for (ObstacleSousEau autre : mineRandom) {
				if (tresor.getTresor().intersects(autre.getMine())) {
					collision = true;
					break;
				}
			}

			if (!collision) {
				estValide = true;
			}
		}
	}

	/**
	 * Méthode qui s'occupe de dessiner le trésor
	 */
	// Michel Vuu
	private void dessineTresor() {
		imageTresor = new ImageTresor(randXTresor, yTresor, largeurTresor, hauteurTresor, lienImageTresor);
		imageTresor.setPixelsParMetre(pixelsParMetre);
		imageTresor.dessiner(g2d);
	}

	/**
	 * Méthode qui se charge du déplacement des poissons
	 */
	// Michel Vuu
	private void mouvementPoisson() {

		for (Poisson poisson : poissonRandom) {
			poisson.deplacement();

			if (poisson.getX() > xMaxSeparatorMetres) {
				poisson.setX(-largeurPoisson);
			}
		}
		repaint();
	}

	/**
	 * Demande l'arret du thread (prochain tour de boucle)
	 */
	// Caroline Houle
	public void arreter() {
		enCoursDAnimation = false;
	}

	/**
	 * Demarre le thread s'il n'est pas deja demarre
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
	 * Méthode qui effectue l'animation des poissons
	 */
	// Michel Vuu
	@Override
	public void run() {

		while (enCoursDAnimation) {

			// mouvementFleche();

			mouvementPoisson();

			deplacerAimantSurArc();
			
			

			// repaint();

			try {
				Thread.sleep(tempsDuSleep);

			} catch (InterruptedException e) {
				e.printStackTrace();
			} // fin try-catch
		} // fin while
		System.out.println("Le thread est mort...!");
	}// fin méthode
	

	/**
	 * Déplace la flèche horizontalement à une vitesse donnée, tant qu'elle ne dépasse pas les limites de la barre électrique.
	 */
	// Tin Pham
	private void mouvementFleche() {
		double deplacement = 0.55;
		double vitesse = 20;
		double xTemp = fleche.getX();

		if ((fleche.getX() + largeurFleche / 2) >= (barreElectrique.getX() + largeurBarreMagnet)) {
			direction = -1;
		} else if ((fleche.getX() + largeurFleche / 2) <= barreElectrique.getX()) {
			direction = 1;
		}
		fleche.setX(xTemp += direction * deplacement * vitesse);
		repaint();

	}

	/**
	 * Calcule une itération physique en utilisant les lois de l'électromagnétisme pour mettre à jour les positions des poissons et des mines.
	 * 
	 * @param deltaT le temps écoulé depuis la dernière itération.
	 */
	//Tin Pham
	private void calculerUneIterationPhysique(double deltaT) {
		for (Poisson poisson : poissonRandom) {
			SVector3d force = MoteurPhysiqueElecMag.calculForceElectrique(aimant, poisson);
			SVector3d accel = MoteurPhysiqueElecMag.calculAcceleration(force, aimant, poisson);
			SVector3d vit = MoteurPhysiqueElecMag.calculVitesse(deltaT, poisson.getVitesseInit(), accel);
			SVector3d pos = MoteurPhysiqueElecMag.calculPosition(deltaT, poisson.getPosition(), vit);

			poisson.setPosition(pos);
		}
		for (ObstacleSousEau mine : mineRandom) {

			SVector3d force = MoteurPhysiqueElecMag.calculForceElectrique(aimant, mine);
			SVector3d accel = MoteurPhysiqueElecMag.calculAcceleration(force, aimant, mine);
			SVector3d vit = MoteurPhysiqueElecMag.calculVitesse(deltaT, mine.getVitesseInit(), accel);
			SVector3d pos = MoteurPhysiqueElecMag.calculPosition(deltaT, mine.getPosition(), vit);

			mine.setPosition(pos);

		}

	}

	/**
	 * Déplace l'aimant le long de l'arc défini par la ligne, en faisant un quart de
	 * tour.
	 */
	//Tin Pham
	private void deplacerAimantSurArc() {
		double angleInit = Math.toRadians(270);

		double xDebut = xInitial;
		double yDebut = yInitial;

		double rayon = ligne.getY2() - ligne.getY1();
		double deplacement = rayon * Math.toRadians(90);

		double tempsEntreImages = deltaT / deplacement;

		double angle = angleInit;
		boolean monte = true;

		if (monte) {
			angle += tempsEntreImages;
			if (angle >= angleInit + Math.toRadians(90)) {
				monte = false;
			} else {
				angle -= tempsEntreImages;
				if (angle <= angleInit) {
					monte = true;
				}
			}
		}

		double xFin = aimant.getPosition().getX() + rayon * Math.cos(angle);
		double yFin = aimant.getPosition().getX() + rayon * Math.sin(angle);

		SVector3d positionFin = new SVector3d(xFin, yFin, 0);

		// System.out.println("Debut : " + xDebut +" , " +yDebut);
		// System.out.println("Fin : " + xFin + " , " + yFin);

		aimant.setPosition(positionFin);
		repaint();

	}

	/**
	 * Gère l'action lorsqu'un clic de souris est effectué sur le bouton de
	 * démarrage/arrêt d'animation. Si l'animation est en cours, l'arrête. Sinon, la
	 * démarre.
	 */
	private void gestionClicSourisDemarrerArreter() {
		if (enCoursDAnimation) {
			arreter();
		} else {
			demarrer();
		}
	}

	/**
	 * Méthode qui s'occupe d'enlever du 5 secondes au temps total quand
	 * l'utilisateur attrape un poisson
	 */
	// Michel Vuu
	private void tempsPoisson() {
		Area hook = new Area(aimant.getAimant());

		boolean contact = false;
		for (Poisson poisson : poissonRandom) {
			Area poissonFantome = new Area();
			poissonFantome.intersect(hook);
			if (!poissonFantome.isEmpty()) {
				contact = true;
				break;
			}
			if (!contact) {
				tempsEcoule = tempsEcoule - 5;
			}
		}
	}

	private void flecheVecVitPoisson() {
		for (Poisson autre : poissonRandom) {
			FlecheVectorielle vecVitesse;
			vecVitesse = new FlecheVectorielle(autre.getX() + (largeurPoisson / 2), autre.getY() + (hauteurPoisson / 2),
					vitesse);
			vecVitesse.setCouleurFleche(Color.red);
			vecVitesse.redimensionneCorps(0.3);
			vecVitesse.setAngleTete(90);
			vecVitesse.setLongueurTraitDeTete(tailleTeteFleche);
			vecVitesse.setPixelsParMetre(pixelsParMetre);
			vecVitesse.dessiner(g2d);
		}
	}

	/**
	 * Déplace l'aimant d'une distance donnée et met à jour sa position sur l'axe
	 * des ordonnées.
	 * 
	 * @param deplacement La distance de déplacement de l'aimant.
	 */
	//Tin Pham
	private void deplacementFilEtAimant(double deplacement) {

		aimant.deplacement(deplacement);

		System.out.println("Position y : " + aimant.getY());

		repaint();
	}

	private void win() {
		Area tresorAire = new Area(tresor.getTresor());
		Area hook = new Area(aimant.getAimant());
		boolean gagne = false;

		tresorAire.intersect(hook);

		if (!tresorAire.isEmpty()) {
			gagne = true;
			victoire();
		}
	}

	private void lose() {
		Area mineAire = new Area(mine.getMine());
		Area hook = new Area(aimant.getAimant());
		boolean perdre = false;

		mineAire.intersect(hook);

		if (!mineAire.isEmpty()) {
			perdre = true;
			defaite();
		}

	}

	/**
	 * Méthode pour faire afficher l'écran de victoire
	 */
	// Liangchen Liu
	private void victoire() {
		menuFinJeu.setVisible(true);
		classeTemps.arreter();

		DonnesClassements donnesClassements = GestionnaireDesDonnes.getInstance().getDonnesClassements();
		ArrayList<InformationEssais> tempPeche = donnesClassements.getPecheArrayList();
		tempPeche.add(new InformationEssais("Peche", nbTours, Math.round(tempsEcoule / 1000000000.0)));
		GestionnaireDesDonnes.getInstance().getDonnesClassements().setCurlingArrayList(tempPeche);

		GestionnaireDesDonnes.getInstance().getDonnesBadges().setBadgeGpeche7(true);

		if (Math.round(tempsEcoule / 1000000000.0) <= 120) {
			System.out.println("3 étoiles");
			GestionnaireDesDonnes.getInstance().getDonnesEtoiles().setNbEtoilesCurling(3);
			menuFinJeu.getBtnSuivant().setEnabled(true);
			menuFinJeu.majEtoilesAffiches(2);
			menuFinJeu.getLblVictoireOuDefaite().setText("Victoire!");

		} else if (Math.round(tempsEcoule / 1000000000.0) <= 180 && Math.round(tempsEcoule / 1000000000.0) > 120) {
			GestionnaireDesDonnes.getInstance().getDonnesEtoiles().setNbEtoilesCurling(2);
			menuFinJeu.getBtnSuivant().setEnabled(true);
			menuFinJeu.majEtoilesAffiches(2);
			menuFinJeu.getLblVictoireOuDefaite().setText("Victoire!");

		} else if (Math.round(tempsEcoule / 1000000000.0) <= 240 && Math.round(tempsEcoule / 1000000000.0) > 180) {
			GestionnaireDesDonnes.getInstance().getDonnesEtoiles().setNbEtoilesCurling(1);
			menuFinJeu.getBtnSuivant().setEnabled(true);
			menuFinJeu.majEtoilesAffiches(2);
			menuFinJeu.getLblVictoireOuDefaite().setText("Victoire!");

		} else {
			GestionnaireDesDonnes.getInstance().getDonnesEtoiles().setNbEtoilesCurling(0);
			menuFinJeu.getBtnSuivant().setEnabled(false);
			menuFinJeu.majEtoilesAffiches(2);
			menuFinJeu.getLblVictoireOuDefaite().setText("Victoire!");
			menuFinJeu.getLblLent().setVisible(true);

		}

	}

	/**
	 * Méthode pour faire afficher l'écran de défaite
	 */
	// Liangchen Liu
	private void defaite() {
		menuFinJeu.setVisible(true);
		menuFinJeu.getBtnSuivant().setEnabled(false);

		menuFinJeu.getLblVictoireOuDefaite().setText("Défaite!");
		menuFinJeu.getLblLent().setVisible(true);
		menuFinJeu.getLblLent().setText("Vous n'avez plus assez de tirs!");
		classeTemps.arreter();

	}

	/**
	 * Écouteur pour le menu de fin de jeu
	 */
	// Liangchen Liu
	private void menuFinJeuPropChange() {
		menuFinJeu.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
				case "return":
					firePropertyChange("selecNiveau", 0, 1);
					menuFinJeu.setVisible(false);

					break;

				case "recommencer":
					reini();
					classeTemps.demarrer();
					menuFinJeu.setVisible(false);
					break;

				case "suivant":
					firePropertyChange("suivant", 0, 1);
					menuFinJeu.setVisible(false);

					break;

				}// fin switch
			}// fin propertyChange
		});

		menuFinJeu.addWindowListener(new java.awt.event.WindowAdapter() {
			@Override
			public void windowClosing(java.awt.event.WindowEvent windowEvent) {
				classeTemps.demarrer();
				reini();

			}
		});

	}
}// fin classe
