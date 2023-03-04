package char_assaut;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

import menus.InterfaceTank;
import moteurPhysique.SVector3d;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;


/**
 * Classe qui représente le panneau de jeu pour le jeu Char_assaut.
 * 
 * @author Michel Vuu
 * @author Liangchen Liu
 * @author Jason Yin
 *
 */
public class ZoneAnimationTank extends InterfaceTank implements Runnable {
	/** Création du char d'assaut */
	private Tank char_assaut;
	/** Nombre de segments pour le terrain courbé */
	private int nbSegmentsPourApproximer = 300;
	/** Position en x du terrain */
	private int x = 1;
	/** Incrémentation pour le déplacement du char d'assaut */
	private int deplacement = 5;
	/** Création du terrain */
	private Terrain terrain;
	/** */
	private double tempsTotalEcoule = 0;
	/** Temps de repos de l'animation */
	private int tempsDuSleep = 10;
	/** Indique si l'animation est en cours d'exécution. */
	private boolean enCoursDAnimation = false;
	/** */
	private double deltaT = 0.015;
	/** */
	private boolean premiereFois = true;
	/** Largeur du composant en mètres */
	private double largeurDuComposantEnMetres = 200;
	/** Facteur de mise à l'échelle utilisé lors du dessin. */
	private double pixelsParMetre;
	/** Hauteur du composant en mètres */
	private double hauteurDuComposantEnMetres;
	/** Position du char d'assaut en x */
	private double xTank = 1;
	/** Position du char d'assaut en y */
	private double yTank = (hauteurDuComposantEnMetres * 6) - 10;
	/** Hauteur du char d'assaut */
	private final double hauteurDuTank = 20;
	/** Largeur du char d'assaut */
	private final double largeurDuTank = 40;
	/** */
	private double x1 = 1;
	/** */
	private double x2 = 1 + 40;
	/** */
	private double y1 = 1;
	/** */
	private double y2 = 1 + 40;
	/** Angle relié au déplacement du char d'assaut*/
	private double theta = 0;

	/** */

	private BouletCanonNormal bouletCanonNormal;
	private boolean etatTire = false;
	private double accelG=-9.80665;
	private float masse = 100;
	private double diametre = 10;
	private double angle = 10;
	private double vitesseInit = 20;
	private SVector3d posTank= new SVector3d(xTank,yTank,0);
	private SVector3d vitesse = new SVector3d(0,0,0);
	private SVector3d acceleration = new SVector3d(0,0,0);
	private SVector3d sommeDesForces = new SVector3d (0,accelG * masse,0);
	private double xMaxSeparator = 1125;
	private double tempsTotal=0;
	private JButton btnTire;
	private JTextArea textAreaPositionBoulet;
	private JTextArea textAreaVitesseBoulet;

	/**
	 * Création du panneau.
	 */
	public ZoneAnimationTank() {
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				deplacementChar(e);
				repaint();
			}

		});
		setBackground(Color.white);
		setPreferredSize(new Dimension(1300, 700));
		
		btnTire = new JButton("TIREZ!!!");
		btnTire.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				etatTire=true;
				demarrer();
			}
		});
		btnTire.setBounds(928, 582, 152, 105);
		add(btnTire);
		
		textAreaPositionBoulet = new JTextArea();
		textAreaPositionBoulet.setBounds(1136, 34, 121, 68);
		add(textAreaPositionBoulet);
		
		textAreaVitesseBoulet = new JTextArea();
		textAreaVitesseBoulet.setBounds(1136, 115, 121, 68);
		add(textAreaVitesseBoulet);
		terrain = new Terrain(x, getWidth(), hauteurDuComposantEnMetres + getHeight() / 4.0, nbSegmentsPourApproximer,
				9.8, pixelsParMetre);
		char_assaut = new Tank(xTank, yTank, largeurDuTank, hauteurDuTank, 200, 50, 100, 3, pixelsParMetre);
		
		vitesse=new SVector3d(((Math.cos(angle*Math.PI/180))*vitesseInit), ((Math.sin(angle*Math.PI/180))*vitesseInit),0);
		bouletCanonNormal= new BouletCanonNormal(posTank,vitesse,acceleration,sommeDesForces
				,masse,deltaT,diametre,angle,vitesseInit);
	}

	/**
	 * On redéfinit la methode de dessin
	 * 
	 * @param g Le contexte graphique
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		g2d.setColor(Color.black);
		if (premiereFois) {
			pixelsParMetre = getWidth() / largeurDuComposantEnMetres;
			hauteurDuComposantEnMetres = getHeight() / pixelsParMetre;
			terrain.setxMin(x);
			terrain.setxMax(xMaxSeparator);
			terrain.setPixelsParMetre(pixelsParMetre);
			char_assaut.setPixelsParMetre(pixelsParMetre);
			premiereFois = false;
		}
		terrain.dessiner(g2d);
		adjustTankOnCurve();
		char_assaut.dessiner(g2d);
		bouletCanonNormal.dessiner(g2d);
	}

	/**
	 * Méthode pour gérer les déplacements du char en réponse aux touches de clavier
	 * appuyées
	 * 
	 * @param e L'évènement de clavier
	 */
	//Michel Vuu
	private void deplacementChar(KeyEvent e) {
		int code = e.getKeyCode();
		switch (code) {
			case KeyEvent.VK_RIGHT:
				if ((x2 + deplacement) < xMaxSeparator) {
					x1 += deplacement;
					x2 += deplacement;
				}
				break;
			case KeyEvent.VK_LEFT:
				if ((x1 - deplacement) > 0) {
					x1 -= deplacement;
					x2 -= deplacement;
				}

				break;
		}
	}


	/**
	* Retourne la valeur de x
	* @return 
	*/
	public int getX() {
		return x;
	}

	/**
	 * Modifie la valeur de x
	 * @param x La position du terrain en x
	 */
	public void setX(int x) {
		this.x = x;
		repaint();
	}

	/**	
	 * Méthode qui effectue l'animation du projectile 
	 */
	//Jason Yin
	@Override
	public void run() {
		// TODO Auto-generated method stub
		while (enCoursDAnimation) {
			calculerUneIterationPhysique(deltaT);
			textAreaPositionBoulet.setText("postion boulet: "+ "\n"+bouletCanonNormal.getPosition().toString());
			textAreaVitesseBoulet.setText("vitesse boulet"+ "\n"+ bouletCanonNormal.getVitesse().toString());
			repaint();
			try {
				Thread.sleep(tempsDuSleep);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		} // fin while
		System.out.println("Le thread est mort...!");
	}

	/**
	 * Demarre le thread s'il n'est pas deja demarre
	 */
	//Caroline Houle
	public void demarrer() {
		if (!enCoursDAnimation) { 
			Thread proc = new Thread(this);
			proc.start();
			enCoursDAnimation = true;
			bouletCanonNormal.f(deltaT, posTank, vitesse, acceleration);
		}
	}//fin methode
	
	/**
	 * Calcul des nouvelles positions pour tous les objets de la scène
	 * 
	 * @param deltaT
	 */
	//Jason Yin
	private void calculerUneIterationPhysique(double deltaT) {
		tempsTotal+=deltaT;
		bouletCanonNormal.avancerUnPas(deltaT);
	}
	/**
	 * Ajuste la position du tank pour que ce dernier soit collé sur la courbe
	 */
	// Ismaïl Boukari
	public void adjustTankOnCurve() {
		y1 = terrain.evalFonction(x1);
		y2 = terrain.evalFonction(x2);

		SVector3d p1p2 = new SVector3d(x2 - x1, y2 - y1, 0).normalize(); // Vecteur unitaire du point (x1,y1) au point
																			// (x2,y2)
		if (p1p2.getY() > 0) { // Pente positive
			theta = SVector3d.angleBetween(new SVector3d(1, 0, 0), p1p2);
		} else { // Pente negative ou nulle
			theta = -SVector3d.angleBetween(new SVector3d(1, 0, 0), p1p2);
		}

		xTank = x1 + (hauteurDuTank * Math.sin(theta)); // un peu de trigonométrie (hauteur)
		yTank = y1 - (hauteurDuTank * Math.cos(theta)); // un peu de trigonométrie (hauteur)
		char_assaut.setAngleOfRotation(theta);
		char_assaut.setX(xTank);
		char_assaut.setY(yTank);
		posTank=new SVector3d(char_assaut.getX(),char_assaut.getY(),0);
		if(!etatTire) {
		bouletCanonNormal.setPosition(posTank);
		textAreaPositionBoulet.setText("postion boulet: "+"\n"+ bouletCanonNormal.getPosition().toString());
		textAreaVitesseBoulet.setText("vitesse boulet"+ "\n"+ bouletCanonNormal.getVitesse().toString());

		}
	}

	public Tank getChar_assaut() {
		return char_assaut;
	}

	public void setChar_assaut(Tank char_assaut) {
		this.char_assaut = char_assaut;
		repaint();
	}

	public double getX1() {
		return x1;
	}

	public void setX1(double x1) {
		this.x1 = x1;
		repaint();
	}

	public double getX2() {
		return x2;
	}

	public void setX2(double x2) {
		this.x2 = x2;
		repaint();
	}

	public double getY1() {
		return y1;
	}

	public void setY1(double y1) {
		this.y1 = y1;
		repaint();
	}

	public double getY2() {
		return y2;
	}

	public void setY2(double y2) {
		this.y2 = y2;
		repaint();
	}

	public double getXTank() {
		return xTank;
	}

	public void setXTank(double xTank) {
		this.xTank = xTank;
		repaint();
	}

	public double getYTank() {
		return yTank;
	}

	public void setYTank(double yTank) {
		this.yTank = yTank;
		repaint();
	}
}