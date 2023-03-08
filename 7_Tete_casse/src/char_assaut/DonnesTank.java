package char_assaut;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextArea;

import GestionDesFichiers.GestionnaireDesFichiers;
import moteurPhysique.SVector3d;

/**
 * Classe enregistrant les données du jeu de char d'assaut.
 * 
 * @author Liangchen Liu
 */
public class DonnesTank {
    /** Étiquette pour la position en x du char d'assaut */
	private JLabel lblXTank;
	/** Étiquette pour la position en y du char d'assaut */
	private JLabel lblYTank;
	/** Étiquette pour la position en x du premier coin du char d'assaut */
	private JLabel lblX1;
	/** Étiquette pour la position en x du deuxième coin du char d'assaut */
	private JLabel lblX2;
	/** Étiquette pour la position en y du premier coin du char d'assaut */
	private JLabel lblY1;
	/** Étiquette pour la position en y du deuxième coin du char d'assaut */
	private JLabel lblY2;
	/** Étiquette pour l'angle de rotation lié au déplacement du char d'assaut */
	private JLabel lblTheta;
	/** Version de séralisation de la classe */
	private static final long serialVersionUID = 100L;
	/** Numéro du niveau. */
	private static final int niveau = 4;
	/** Création du char d'assaut. */
	private Tank char_assaut;
	/** Nombre de segments pour le terrain courbé. */
	private int nbSegmentsPourApproximer = 300;
	/** Position en x du terrain. */
	private int x = 1;
	/** Incrémentation pour le déplacement du char d'assaut. */
	private int deplacement = 5;
	/** Création du terrain. */
	private Terrain terrain;
	/** Le temps total écoulé. */
	private double tempsTotalEcoule = 0;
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
	/** Hauteur du char d'assaut */
	private final double hauteurDuTank = 20;
	/** Largeur du char d'assaut */
	private final double largeurDuTank = 40;
	/** Position du char d'assaut en x */
	private double xTank = 1;
	/** Position du char d'assaut en y */
	private double yTank = (hauteurDuComposantEnMetres * 6) - 10;
	/** La position en x du premier coin du char d'assaut. */
	private double x1 = 1;
	/** La position en x du deuxième coin du char d'assaut. */
	private double x2 = 1 + 40;
	/** La position en y du premier coin du char d'assaut. */
	private double y1 = 1;
	/** La position en y du deuxième coin du char d'assaut. */
	private double y2 = 1 + 40;
	/** Angle de rotation lié au déplacement du char d'assaut. */
	private double theta = 0;
	/** */
	
	/** Objet boulet de canon normal */

	private transient BouletCanonNormal bouletCanonNormal;
	/** État du jeu où on observe le boulet de canon se faire tirer */
	private boolean etatTire = false;

	/** Accéleration de la gravité terreste*/
	private double accelG= 9.80665;
	/** Masse du boulet de canon*/
	private float masse = 100;
	/** Diametre du boulet de canon*/ 
	private double diametre = 10;
	/**Angle de tir du boulet de canon */
	private double angle = 45;
	/** Vitesse initial du boulet de canon */
	private double vitesseInit = 100;
	/** Position vectoriel du char d'assaut*/
	private SVector3d posTank= new SVector3d(xTank,yTank,0);
	/** Vitesse vectoriel du boulet de canon*/
	private SVector3d vitesse = new SVector3d(0,0,0);
	/** Acceleration vectoriel du boulet de canon*/
	private SVector3d acceleration = new SVector3d(0,0,0);
	/** Somme des forces appliqué sur le boulet de canon*/
	private SVector3d sommeDesForces = new SVector3d (0,accelG * masse,0);

	/** Position du char d'assaut en x initial */
	private final double POSITION_INI_TANK_X = 1;
	/** Position du char d'assaut en y initial */
	private final double POSITION_INI_TANK_Y = (hauteurDuComposantEnMetres * 6) - 10;
	/** Position en x du premier coin du char d'assaut */
	private final double X1 = 1;
	/** Position en x du deuxième coin du char d'assaut */
	private final double X2 = 1 + 40;
	/** Position en y du premier coin du char d'assaut */
	private final double Y1 = 1;
	/** Position en y du deuxième coin du char d'assaut */
	private final double Y2 = 1 + 40;
	/** Angle relié au déplacement du char d'assaut initial */
	private final double THETA_INI = 0;
	// /** Gestionnaire des fichiers. */
	// private GestionnaireDesFichiers gestionFichier = new GestionnaireDesFichiers(this);
	/** La position maximale en x du séparateur. */
	private double xMaxSeparator = 1125;
	/** Temps total écoulé depuis le début de la simulation*/
	private double tempsTotal = 0;
	/** Zone de texte pour la position */
	private JTextArea textAreaPositionBoulet;
	/** Zone de texte pour la vitesse*/
	private JTextArea textAreaVitesseBoulet;
	/** Étiquette d'indice*/
	private JLabel lblInfoEtudiant;
	/** Bouton qui arrête l'état de tir*/
	private JButton btnArret;
	/** Bouton qui début l'état de tir*/
	private JButton btnTire;

	/** Les instructions lié à la touche "p" du clavier */
	private String instructions = "- Bouger le char d'aussaut avec les touches directionnelles (gauches/droite) du clavier \n "
			+ "- Cliquer sur le bouton retour (première flèche en haut à gauche) pour revenir au menu principal \n "
			+ "- Cliquer sur le bouton sauvegarder pour sauvegarder votre progression \n "
			+ "- Cliquer sur le bouton reinitialiser pour réinitialiser la position du char d'assaut \n "
			+ "- Survoler le bouton informations (troisième en haut à gauche) où les informations vont être affichées dans une fenêtre pop-up qui disparait quand l'utilisateur enlève la souris de l'icône d'information."
			+ "- Vous pouvez bouger le char d'assaut à un autre endroit et cliquer sur sauvegarder. Quand vous allez charger la sauvegarde, le char devrait être au même endroit que vous l'avez sauvegardé \n "
			+ "- La position du char d'aussault ne sera pas réinitialisé si vous quittez et revenez dans le panel \n "
			+ "- Cliquer sur le bouton \"TIRER\" pour tirer le boulet \n "
			+ "- Cliquer sur le bouton \"Arret\" pour arrêter le boulet \n "
			+ "- Cliquer sur le bouton prochaine image (fleche avec la barre) pour jouer une prochaine image quand le boulet est dans les airs et qu'elle ne bouge pas \n ";


}
