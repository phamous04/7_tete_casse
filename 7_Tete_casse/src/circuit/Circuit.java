package circuit;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Shape;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.io.File;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import GestionDesFichiers.GestionnaireDesDonnes;
import interfaces.Dessinable;
import outils.OutilsImage;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JToggleButton;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;
import javax.swing.JLabel;

/**
 * 
 * La classe Circuit étend JPanel pour afficher des objets dessinables tels que
 * des ampoules, des résistances et des sources, ainsi qu'une grille.
 * 
 * @author Tin Pham
 * @author Ismaïl Boukari
 * @author Liangchen Liu
 *
 */
public class Circuit extends InterfaceCircuit {

	/** Le Path2D.Double pour la grille en x */
	private Path2D.Double gridX;
	/** Le Path2D.Double pour la grille en y */
	private Path2D.Double gridY;

	/** Valeur par défaut de x minimum */
	private final double DEFAUT_X_MIN = -10;
	/** Valeur par défaut de x maximum */
	private final double DEFAUT_X_MAX = 10;
	/** Valeur par défaut de y minimum */
	private final double DEFAUT_Y_MIN = -10;
	/** Valeur par défaut de y maximum */
	private final double DEFAUT_Y_MAX = 10;

	/** Valeur de xMin */
	private double xMin = DEFAUT_X_MIN;
	/** Valeur de xMax */
	private double xMax = DEFAUT_X_MAX;
	/** Valeur de yMin */
	private double yMin = DEFAUT_Y_MIN;
	/** Valeur de yMax */
	private double yMax = DEFAUT_Y_MAX;

	/** La taille de l'image pour les objets dessinables */
	private final int IMAGE_SIZE = 50;
	/** L'ampoule dessinée dans le circuit */
	private Ampoule amp;
	/** La résistance dessinée dans le circuit */
	private Resistance res;
	/** La source dessinée dans le circuit */
	private Source source;
	/** Valeur bouléenne associé à la sélection d'un résisteur*/
	private boolean resSelec = false;
	/** Position X d'un nouveau résisteur*/
	private int posXRes = 150;
	/** Position y d'un nouveau résisteur */
	private int posYRes = 50;
	/** Les*/
	private ArrayList<Resistance> lesResistors;
	/** Résisteur actuellement sélectionné */
	private Resistance curRes;
	/** Ampèremètre */
	private Amperemetre ampere;
	private int posXampe = 500;
	private int posYampe = 50;
	private Amperemetre curAmpe;
	private boolean ampeSelec = false;
	/** Voltmètre */
	private Voltmetre volt;
	/** Position X d'un nouveau voltmètre*/
	private int posXvolt = 550;
	/** Position Y d'un nouveau voltmètre*/
	private int posYvolt = 50;
	/** Voltmètre actuellement sélectionné */
	private Voltmetre curVolt;
	private boolean voltSelec = false;
	/** Position X d'un nouvel ampèremetre*/
	private int posXAmp = 1025;
	/** Position Y d'un nouvel ampèremetre */
	private int posYAmp = 200;
	
	/** Position X de la source */
	private int posXSource = 200;
	/** Position Y de la source */
	private int posYSource = 200;
	
	/** Position x du séparateur vertical */
	private int xMaxSeperator = 1300;
	/** Position y du séparateur horizontal */
	private int yMaxSeperator = 500;
	/** Espacement d'un cellule*/
	private int cellSpacing;
	/** Cercle associé au point de sélection*/
	private Ellipse2D.Double pointDeSelection;
	/** Point de sélection */
	private Point selection = new Point(0, 0);
	/** Point de sélection précédent */
	private Point selectionPrecedente = new Point(0, 0);
	/** Liste des fils  */
	private ArrayList<Fil> fils = new ArrayList<Fil>();
	/** Valeur bouléenne associé au premier mouvement de la souris */
	private boolean premiereFoisMouseMoved = true;
	/** Fil en création (actuellement)*/
	private Fil filCourant;
	/** Fil en dessous de la source */
	private Fil filSourceInferieur;
	/** Fil au dessus de la source */
	private Fil filSourceSuperieur;
	/** Fil associé à l'ampoule  */
	private Fil filAmpoule;
	/** Données du ciruit à sauvegarder */
	DonnesCircuit donnesCircuit;
	/** Nombre de clics */
	byte clicks = 0;
	/** Résistance équivalente du circuit */
	private double resistanceEquivalente;
	/** Électromotance de la source */
	private final int ELECTROMOTANCE_DE_LA_SOURCE = 10;
	/** Courant */
	private double courant;
	/** Valeur bouléenne associé à la sélection d'un fil */
	private boolean filSelec = false;
	/**Valeur bouléenne associé à si le circuit est fermé ou non */
	private boolean circuitFerme = false;
	/** */
	private JLabel lblTimer;
	/** */
	private long startTime = 0;

	/**
	 * Crée le panneau.
	 */
	// Tin Pham
	public Circuit() {
		donnesCircuit = GestionnaireDesDonnes.getInstance().getDonnesCircuit();
		chargerLesDonnees();

		pointDeSelection = new Ellipse2D.Double(0 - 2.5d, 0 - 2.5d, 5, 5);
		setBackground(Color.white);
		creerObjetsDessinables();

		JButton btnRes1 = new JButton("Résisteur 1");
		btnRes1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancelWireCreation();
				System.out.println("Pos X res = " + posXRes);
				System.out.println("Pos Y res = " + posYRes);
				curRes = new Resistance(posXRes, posYRes, IMAGE_SIZE, IMAGE_SIZE, 0, 0, TypeResistance.RES_FAIBLE,
						"resistor.png");
				lesResistors.add(curRes);
				fils.add(curRes);
				repaint();
			}
		});
		btnRes1.setBounds(160, 511, 140, 140);
		add(btnRes1);

		JButton btnRes2 = new JButton("Résisteur 2");
		btnRes2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancelWireCreation();
				curRes = new Resistance(posXRes, posYRes, IMAGE_SIZE, IMAGE_SIZE, 0, 0, TypeResistance.RES_MOYEN,
						"resistor_moyen.png");
				lesResistors.add(curRes);
				fils.add(curRes);
				repaint();
			}
		});

		btnRes2.setBounds(310, 511, 140, 140);
		add(btnRes2);

		JButton btnRes3 = new JButton("Résisteur 3");
		btnRes3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancelWireCreation();
				curRes = new Resistance(posXRes, posYRes, IMAGE_SIZE, IMAGE_SIZE, 0, 0, TypeResistance.RES_FORT,
						"resistor_fort.png");
				lesResistors.add(curRes);
				fils.add(curRes);
				repaint();
			}
		});
		btnRes3.setBounds(460, 511, 140, 140);
		add(btnRes3);

		JToggleButton tglbtnFil = new JToggleButton("Fil");
		tglbtnFil.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if (!tglbtnFil.isSelected()) {
					filSelec = false;
					if (clicks == 1) {
						clicks = 0;
					}
				} else {
					filSelec = true;
				}
			}
		});
		tglbtnFil.setBounds(10, 511, 140, 140);
		add(tglbtnFil);

		JButton btnTestCircuit = new JButton("SIMULER LE CICRUIT");
		btnTestCircuit.setBackground(new Color(236, 255, 255));
		btnTestCircuit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				connectionDesNoeuds();
				if (isCircuitClosed()) {
					System.out.println("Le cicuit est ferme! Calcul des valeurs scientifiques...");
					try {
						calculDesValeursScientifiques();
						circuitFerme = true;

						repaint();
					} catch (Exception e1) {
						e1.printStackTrace();
						System.out.println("Erreur dans le calcul des valeurs scientifiques");
					}
				} else {
					System.out.println("Le cicuit n'est pas ferme!");
				}
			}
		});
		btnTestCircuit.setBounds(1060, 511, 212, 140);
		add(btnTestCircuit);

		JButton btnVoltmetre = new JButton("Voltmètre");
		btnVoltmetre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancelWireCreation();
				volt = new Voltmetre(posXvolt, posYvolt, IMAGE_SIZE, IMAGE_SIZE, 0, "voltmetre.png");
				repaint();
			}
		});
		btnVoltmetre.setBounds(610, 511, 140, 140);
		add(btnVoltmetre);

		JButton btnAmperemetre = new JButton("Ampèremètre");
		btnAmperemetre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancelWireCreation();
				ampere = new Amperemetre(posXampe, posYampe, IMAGE_SIZE, IMAGE_SIZE, 0, "amperemetre.png");
				repaint();
			}
		});
		btnAmperemetre.setBounds(760, 511, 140, 140);
		add(btnAmperemetre);

		JButton btnOhmmetre = new JButton("Ohmmètre");
		btnOhmmetre.setBounds(910, 511, 140, 140);
		add(btnOhmmetre);

		lblTimer = new JLabel("00:00:00.000");
		lblTimer.setBounds(1177, 11, 95, 45);
		add(lblTimer);
		// changeTimer();

		addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
				pointSelection(e.getX(), e.getY());
				if (curRes != null && resSelec && !filSelec) {
					curRes.setX((e.getX() / cellSpacing) * cellSpacing);
					curRes.setY((e.getY() / cellSpacing) * cellSpacing);
					System.out.println("Origine (drag) = " + curRes.getOrigine().toString());
					System.out.println("Destination (drag) = " + curRes.getDestination().toString());
					repaint();
				}
				if (ampere != null && ampeSelec && !filSelec) {
					ampere.setX((e.getX() / cellSpacing) * cellSpacing);
					ampere.setY((e.getY() / cellSpacing) * cellSpacing);
					repaint();
				}
				if (volt != null && voltSelec && !filSelec) {
					volt.setX((e.getX() / cellSpacing) * cellSpacing);
					volt.setY((e.getY() / cellSpacing) * cellSpacing);
					repaint();
				}
			} // fin drag

			@Override
			public void mouseMoved(MouseEvent e) {
				pointSelection(e.getX(), e.getY());
				gestionDeLAffichageDuVoltageEtCourant(e);
				gestionMouseMoved();
				for (int i = 0; i < fils.size(); i++) {
					if (fils.get(i).contient(e.getX(), e.getY()) && clicks == 0) {
						fils.get(i).setSelectionne(true);
						break;
					} else {
						fils.get(i).setSelectionne(false);
					}
				}
				repaint();
			}
		});
		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				curRes = getResPos(e.getX(), e.getY());
				ampeSelec = isAmpeSelec(e.getX(), e.getY());
				voltSelec = isVoltSelec(e.getX(), e.getY());
				
				if (filSelec) {
					clicks++;
					creationFilAuPointDeSelection();
					repaint();
				} else {
					cancelWireCreation();
					repaint();
				}
			}

			@Override
			public void mouseReleased(MouseEvent arg0) {
				gestionDeSuppressionRes();
				resSelec = false;
				ampeSelec = false;
				voltSelec = false;
				curRes = null;
				repaint();
			}
		});

		sauv();
		reini();
	} // Fin constructeur

	/**
	 * Crée les objets dessinables pour le circuit.
	 */
<<<<<<< HEAD
	// Tin Pham
=======
	//Tin Pham
>>>>>>> branch 'master' of https://gitlab.com/MVuu/7_tete_casse.git
	private void creerObjetsDessinables() {
		amp = new Ampoule(posXAmp, posYAmp, IMAGE_SIZE, IMAGE_SIZE, 0, 0, "light-bulb.png");
		source = new Source(posXSource, posYSource, IMAGE_SIZE, IMAGE_SIZE, 0, 0, "source.png");
		initialisationDesFils();
		lesResistors = new ArrayList<Resistance>();

	} // Fin méthode

	/**
	 * On redéfinit la methode de dessin
	 * 
	 * @param g Le contexte graphique
	 */
	@Override
	// Tin Pham
	public void paintComponent(Graphics g) {

		donnesCircuit = GestionnaireDesDonnes.getInstance().getDonnesCircuit();
		chargerLesDonnees();

		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;

		creerGrid();
		g2d.setColor(Color.lightGray);
		g2d.draw(gridX);
		g2d.draw(gridY);
		g2d.setColor(Color.red);
		g2d.fill(pointDeSelection);
		// Fil fil = new Fil((7*cellSpacing)-(2), (7*cellSpacing)-(2),
		// (3*cellSpacing)+(4), 4,0,0);
		// fil.dessiner(g2d);
		for (int i = 0; i < fils.size(); i++) {
			fils.get(i).dessiner(g2d);
		}//Fin pour
		amp.dessiner(g2d);
		source.dessiner(g2d);
		drawNodesVoltagesCurrent(g2d);
		
		if(volt!= null) {
			volt.dessiner(g2d);
		}//Fin si
		if(ampere != null) {
			ampere.dessiner(g2d);
		}//Fin si
	} // Fin méthode
	
	/** 
	 * Méthode qui fait la mise en forme du temps
	 */
	// Tin Pham
	private String formatTime(long timeInMillis) {
		int hours = (int) (timeInMillis / 3600000);
		int minutes = (int) ((timeInMillis - hours * 3600000) / 60000);
		int seconds = (int) ((timeInMillis - hours * 3600000 - minutes * 60000) / 1000);
		int millis = (int) (timeInMillis - hours * 3600000 - minutes * 60000 - seconds * 1000);
		return String.format("%02d:%02d:%02d.%03d", hours, minutes, seconds, millis);
	}//Fin méthode

	/** 
	 * Méthode qui change le temps du chronomètre à chaque milliseconde.
	 */
	// Tin Pham
	public void changeTimer() {
		startTime = System.currentTimeMillis();
		long elapsedTime = System.currentTimeMillis() - startTime;
		lblTimer.setText(formatTime(elapsedTime));
		repaint();

	}//Fin méthode
	
	/** 
	 * Méthode chargeant les données du circuit à partir de la sauvegarde.
	 */
	// Par Liangchen Liu
	private void chargerLesDonnees() {
		fils = donnesCircuit.getFils();
	}

	/**
	 * Méthode pour faire sauvegarder le niveau lors du clic sur le bouton.
	 */
	// Par Liangchen Liu
	private void sauv() {
		btnSauvegarder.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(java.awt.event.ActionEvent arg0) {
				JOptionPane.showMessageDialog(null, "Sauvegarde effectuée", "Notification",
						JOptionPane.INFORMATION_MESSAGE);

				GestionnaireDesDonnes.getInstance().setDonnesCircuit(donnesCircuit);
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
				fils = new ArrayList<Fil>();
				lesResistors = new ArrayList<Resistance>();

				donnesCircuit.setFils(fils);

				GestionnaireDesDonnes.getInstance().setDonnesCircuit(donnesCircuit);
				initialisationDesFils();
				circuitFerme = false;
				repaint();
				requestFocusInWindow();
			}// fin méthode
		});// fin listener

	}// fin méthode
	
	/** 
	 * Méthode retournant le résisteur à la position (xPos, yPos). Cette méthode retournera "null" s'il 
	 * n'y a aucun résisteur à cette position.
	 * 
	 * @param xPos position x
	 * @param yPos postiion y
	 * @return Le résisteur à la position (xPos, yPos).
	 */
	// Tin Pham
	private Resistance getResPos(double xPos, double yPos) {
		for (Resistance res : lesResistors) {
			if (res.contient(xPos, yPos)) {
				resSelec = true;
				return res;
			}//Fin si
			else {
				resSelec = false;
			}//Fin sinon
		}//Fin pour
		return null;
<<<<<<< HEAD
	}
	
	// Tin Pham
	private void isAmpeSelec(double xPos, double yPos) {
		if (ampere.contient(xPos, yPos)) {
			ampeSelec = true;
		}else {
		ampeSelec = false;
		}
	}
	
	// Tin Pham
	private void isVoltSelec(double xPos, double yPos) {
		if (volt.contient(xPos, yPos)) {
			voltSelec = true;
		} else {
		voltSelec = false;	
		}
	}
=======
	}//Fin méthode

	/**
	 * Méthode qui retourne vrai ou faux si l'ampèremètre est sélectionné
	 * 
	 * @param xPos position x
	 * @param yPos postiion y
	 * @return vrai ou faux
	 */
	private boolean isAmpeSelec(double xPos, double yPos) {
		if (ampere.contient(xPos, yPos) && ampere != null) {
			return true;
		}//Fin si
		else {
		return false;
		}//Fin sinon
	}//Fin méthode

	/**
	 * Méthode qui retourne vrai ou faux si le voltmètre est sélectionné
	 * 
	 * @param xPos position x
	 * @param yPos postiion y
	 * @return vrai ou faux
	 */
	private boolean isVoltSelec(double xPos, double yPos) {
		if (volt.contient(xPos, yPos) && volt != null) {
			return true;
		}//Fin si 
		else {
		return false;	
		}//Fin sinon
	}//Fin méthode
>>>>>>> branch 'master' of https://gitlab.com/MVuu/7_tete_casse.git

	/**
	 * Creation du Path2D formant la grille
	 */
	// Tin Pham
	private void creerGrid() {
		cellSpacing = 25;
		gridX = new Path2D.Double();
		for (int k = 0; k <= xMaxSeperator / cellSpacing; k++) {
			gridX.moveTo(k * cellSpacing, 0);
			gridX.lineTo(k * cellSpacing, yMaxSeperator);
		} // fin pour
		gridY = new Path2D.Double();

		for (int k = 0; k < yMaxSeperator / cellSpacing; k++) {
			gridY.moveTo(0, k * cellSpacing);
			gridY.lineTo(xMaxSeperator, k * cellSpacing);
		} // fin pour
	} // Fin méthode
	
	/**
	 * Méthode ajustant le point de sélection à la position (x,y).
	 * @param x postion x
	 * @param y position y
	 */
	// Ismaïl Boukari
	private void pointSelection(int x, int y) {
		int nX, nY;

		if (y > yMaxSeperator) {
			y = yMaxSeperator;
		}
		double a = (double) x / cellSpacing;
		int b = x / cellSpacing;
		if ((a - b) >= 0.5f) {
			nX = (int) (x / cellSpacing) + 1;
		} else {
			nX = (int) (x / cellSpacing);
		}

		a = (double) y / cellSpacing;
		b = y / cellSpacing;
		if ((a - b) >= 0.5f) {
			nY = (int) (y / cellSpacing) + 1;
		} else {
			nY = (int) (y / cellSpacing);
		}

		pointDeSelection.setFrame(nX * cellSpacing - 2.5f, nY * cellSpacing - 2.5f, 5, 5);
		selection.move(nX * cellSpacing, nY * cellSpacing);

	}
	
	/** 
	 * Méthode créant un fil au point de sélection.
	 * 
	 */
	// Ismaïl Boukari
	private void creationFilAuPointDeSelection() {
		if (clicks == 1) {
			fils.add(new Fil(selection.getX() - 2, selection.getY() - 2, 4, 4, 0, 0));
			selectionPrecedente = new Point(selection);
			filCourant = fils.get(fils.size() - 1);
		}
		if (clicks == 2) {
			int dx = (int) (selection.getX() - selectionPrecedente.getX());
			int dy = (int) (selection.getY() - selectionPrecedente.getY());

			fils.set(fils.size() - 1, new Fil(filCourant));
			if (Math.abs(dx) > Math.abs(dy)) {
				if (dx > 0) {
					getLastCreatedWire().setWidth(dx + 4);
					getLastCreatedWire().setOrigine(
							new Point((int) selectionPrecedente.getX(), (int) getLastCreatedWire().getY() + 2));
					getLastCreatedWire()
							.setDestination(new Point((int) selection.getX(), (int) getLastCreatedWire().getY() + 2));

					donnesCircuit.setFils(fils);
					System.out.println("Origine: " + getLastCreatedWire().getOrigine().toString());
					System.out.println("Destination: " + getLastCreatedWire().getDestination().toString());
				} else if (dx < 0) {
					getLastCreatedWire().setX(getLastCreatedWire().getX() + dx);
					getLastCreatedWire().setWidth(Math.abs(dx) + 4);
					getLastCreatedWire()
							.setOrigine(new Point((int) selection.getX(), (int) getLastCreatedWire().getY() + 2));
					getLastCreatedWire().setDestination(
							new Point((int) selectionPrecedente.getX(), (int) getLastCreatedWire().getY() + 2));

					donnesCircuit.setFils(fils);
					System.out.println("Origine: " + getLastCreatedWire().getOrigine().toString());
					System.out.println("Destination: " + getLastCreatedWire().getDestination().toString());
				} else {
					deleteLastCreatedWire();
				}
				clicks = 0;
			} else {
				if (dy > 0) {
					getLastCreatedWire().setHeight(dy + 4);
					getLastCreatedWire()
							.setOrigine(new Point((int) getLastCreatedWire().getX() + 2, (int) selection.getY()));
					getLastCreatedWire().setDestination(
							new Point((int) getLastCreatedWire().getX() + 2, (int) selectionPrecedente.getY()));

					donnesCircuit.setFils(fils);
					System.out.println("Origine: " + getLastCreatedWire().getOrigine().toString());
					System.out.println("Destination: " + getLastCreatedWire().getDestination().toString());
				} else if (dy < 0) {
					getLastCreatedWire().setY(fils.get(fils.size() - 1).getY() + dy);
					getLastCreatedWire().setHeight(Math.abs(dy) + 4);
					getLastCreatedWire().setOrigine(
							new Point((int) getLastCreatedWire().getX() + 2, (int) selectionPrecedente.getY()));
					getLastCreatedWire()
							.setDestination(new Point((int) getLastCreatedWire().getX() + 2, (int) selection.getY()));

					donnesCircuit.setFils(fils);
					System.out.println("Origine: " + getLastCreatedWire().getOrigine().toString());
					System.out.println("Destination: " + getLastCreatedWire().getDestination().toString());

				} else {
					deleteLastCreatedWire();
				}
				clicks = 0;
			}
		}

		premiereFoisMouseMoved = true;

	}
	
	/** 
	 * Méthode qui gère les événements "mouseMouved" pour le dessin des fils.
	 */
	// Ismaïl Boukari
	private void gestionMouseMoved() {
		if (clicks == 1) {
			if (premiereFoisMouseMoved) {
				filCourant = fils.get(fils.size() - 1);
				premiereFoisMouseMoved = false;
			}
			int dx = (int) (selection.getX() - selectionPrecedente.getX());
			int dy = (int) (selection.getY() - selectionPrecedente.getY());
			fils.set(fils.size() - 1, new Fil(filCourant));
			if (Math.abs(dx) > Math.abs(dy)) {
				if (dx > 0) {
					fils.get(fils.size() - 1).setWidth(dx + 4);
				} else if (dx < 0) {
					fils.get(fils.size() - 1).setX(fils.get(fils.size() - 1).getX() + dx);
					fils.get(fils.size() - 1).setWidth(Math.abs(dx) + 4);
				}
			} else {
				if (dy > 0) {
					fils.get(fils.size() - 1).setHeight(dy + 4);
				} else if (dy < 0) {
					fils.get(fils.size() - 1).setY(fils.get(fils.size() - 1).getY() + dy);
					fils.get(fils.size() - 1).setHeight(Math.abs(dy) + 4);
				}
			}
		}
	}
	
	/**
	 * Méthode retournant le dernier fil créée.
	 */
	// Ismaïl Boukari
	private Fil getLastCreatedWire() {
		return fils.get(fils.size() - 1);
	}
	
	/**
	 * Méthode supprimant le dernier fil créée.
	 */
	// Ismaïl Boukari
	private void deleteLastCreatedWire() {
		fils.remove(fils.size() - 1);
	}
	
	/** 
	 * Méthode initialisant les fils par défauts.
	 */
	// Ismaïl Boukari
	private void initialisationDesFils() {
		filSourceInferieur = new Fil(225 - 2, 250 - 2, 4, 129, 0, 0);
		filSourceInferieur.setOrigine(new Point(225, 375));
		filSourceInferieur.setDestination(new Point(225, 250));
		filSourceInferieur.setOrigineNode(new Node(filSourceInferieur.getOrigine(), 0, 0));
		filSourceInferieur.setDestinationNode(new Node(filSourceInferieur.getDestination(), 0, 0));
		filSourceInferieur.getOrigineNode().setNext(filSourceInferieur.getDestinationNode());

		filSourceSuperieur = new Fil(225 - 2, 75 - 2, 4, 129, 0, 10);
		filSourceSuperieur.setOrigine(new Point(225, 75 + 125));
		filSourceSuperieur.setDestination(new Point(225, 75));
		filSourceSuperieur.setOrigineNode(new Node(filSourceSuperieur.getOrigine(), 10, 0));
		filSourceSuperieur.setDestinationNode(new Node(filSourceSuperieur.getDestination(), 10, 0));
		filSourceSuperieur.getOrigineNode().setNext(filSourceSuperieur.getDestinationNode());

		filSourceInferieur.getDestinationNode().setNext(filSourceSuperieur.getOrigineNode());

//		filSourceInferieur.getOrigineNode().setNext(filSourceInferieur.getDestinationNode());
//		filSourceInferieur.getDestinationNode().setNext(filSourceSuperieur.getOrigineNode());
//		filSourceSuperieur.getOrigineNode().setNext(filSourceSuperieur.getDestinationNode());

		filAmpoule = new Fil(1050 - 2, 75 - 2, 4, 304, 0, 0);
		filAmpoule.setOrigine(new Point(1050, 75));
		filAmpoule.setDestination(new Point(1050, 375));
		filAmpoule.setResistanceType(TypeResistance.RES_AMPOULE);

		fils.add(filSourceInferieur);
		fils.add(filSourceSuperieur);
		fils.add(filAmpoule);
	}
	
	/** 
	 * Méthodes connectant les fils. Plus précisément, cette méthode connecte les extrémités des fils qui sont représentées par des noeuds.
	 */
	// Ismaïl Boukari
	private void connectionDesNoeuds() {
		resetNodesOfWires();
		Node currentNode = filSourceSuperieur.getDestinationNode();
		int j = 0;
//		System.out.println("Initial node Position: " + currentNode.getPosition().toString());
		while ((currentNode.next() != null) && !currentNode.equals(filSourceSuperieur.getOrigineNode())) {
			j++;
			currentNode = currentNode.next();
//			System.out.println("Node Position: " + currentNode.getPosition().toString());
//			System.out.println("Next " + j);
		}

		Point currentNodePosition = currentNode.getPosition();
		System.out.println("__________________________________________________");
		System.out.println("Current Node: " + currentNode.getPosition().toString());
		System.out.println("__________________________________________________");
		boolean filTrouve = false;
		do {
			for (int i = 0; i < fils.size(); i++) {
				Fil fil = fils.get(i);
				if (fil.getOrigineNode() == null && fil.getDestinationNode() == null) {
					if (fil.getOrigine().equals(currentNodePosition)) {
						// if (!fil.getOrigineNode().equals(currentNode) &&
						// !fil.getDestinationNode().equals(currentNode)) {
						fil.setOrigineNode(currentNode);
						fil.setDestinationNode(new Node(fil.getDestination(), 0, 0));
						fil.getOrigineNode().setNext(fil.getDestinationNode());
						System.out.println("__________________________________________________");
						System.out.println("CONNECTION (TYPE 1) ENTRE");
						System.out.println("Node 1 position: " + currentNode.getPosition().toString());
						System.out.println("Node 2 position: " + currentNode.next().getPosition().toString());
						System.out.println();
						System.out.println("Fil origine: " + fil.getOrigine().toString());
						System.out.println("Fil destination: " + fil.getDestination().toString());
						System.out.println("__________________________________________________");
						currentNode = currentNode.next();
						currentNodePosition = currentNode.getPosition();
						filTrouve = true;
						break;

					} else if (fil.getDestination().equals(currentNodePosition)) {
						// !fil.getOrigineNode().equals(currentNode) &&
						// !fil.getDestinationNode().equals(currentNode)
						fil.setOrigineNode(currentNode);
						fil.setDestinationNode(new Node(fil.getOrigine(), 0, 0));
						fil.getOrigineNode().setNext(fil.getDestinationNode());
						System.out.println("__________________________________________________");
						System.out.println("CONNECTION (TYPE 2) ENTRE");
						System.out.println("Node 1 position: " + currentNode.getPosition().toString());
						System.out.println("Node 2 position: " + currentNode.next().getPosition().toString());
						System.out.println();
						System.out.println("Fil origine: " + fil.getOrigine().toString());
						System.out.println("Fil destination: " + fil.getDestination().toString());
						System.out.println("__________________________________________________");
						currentNode = currentNode.next();
						currentNodePosition = currentNode.getPosition();
						filTrouve = true;
						break;
					}
				} else if (fil.equals(filSourceInferieur) && fil.getOrigine().equals(currentNodePosition)) {
					fil.setOrigineNode(currentNode);
					currentNode.setNext(filSourceInferieur.getDestinationNode());
					System.out.println("__________________________________________________");
					System.out.println("CONNECTION (TYPE 3) ENTRE");
					System.out.println("Node 1 position: " + currentNode.getPosition().toString());
					System.out.println("Node 2 position: " + currentNode.next().getPosition().toString());
					System.out.println();
					System.out.println("Fil origine: " + fil.getOrigine().toString());
					System.out.println("Fil destination: " + fil.getDestination().toString());
					System.out.println("__________________________________________________");
				}
				filTrouve = false;

			}
		} while (filTrouve);
	}
	
	/** 
	 * Méthode déterminant si le circuit est fermé ou non.
	 * @return true si le circuit est fermé, false sinon.
	 */
	// Ismaïl Boukari
	private boolean isCircuitClosed() {
		Node referenceNode = filSourceInferieur.getOrigineNode();
		Node currentNode = referenceNode;
		while (currentNode.next() != null) {
			currentNode = currentNode.next();
			if (currentNode.equals(referenceNode)) {
				return true;
			}
		}
		return false;
	}
	
	/** 
	 * Méthode calculant les valeurs scientifiques du circuit (différences de potentiel et courant).
	 */
	// Ismaïl Boukari
	private void calculDesValeursScientifiques() {

		Node referenceNode = filSourceInferieur.getOrigineNode();
		Node currentNode = referenceNode;
		resistanceEquivalente = 0;

		do { // Calcul de la résistance équilalente
			for (int i = 0; i < fils.size(); i++) {
				if (currentNode.equals(fils.get(i).getOrigineNode())) {
					resistanceEquivalente += fils.get(i).getResistanceType().getResistance();
					break;
				}
			}
			currentNode = currentNode.next();
		} while (currentNode != referenceNode);

		System.out.println("Résistance équilalente: " + resistanceEquivalente + " ohm(s)");
		courant = ELECTROMOTANCE_DE_LA_SOURCE / resistanceEquivalente; // Calcul du courant
		System.out.println("Courant: " + courant + " ampère(s)");

		referenceNode = filSourceSuperieur.getOrigineNode();
		currentNode = referenceNode;

		do { // Calcul des différences de potentiel
			for (int i = 0; i < fils.size(); i++) {
				if (currentNode.equals(fils.get(i).getOrigineNode())) {
					currentNode.setCourant(courant);
					currentNode.next().setVoltage(
							currentNode.getVoltage() - (fils.get(i).getResistanceType().getResistance() * courant));
					break;
				}
			}
			currentNode = currentNode.next();
		} while (currentNode != referenceNode);
	}
	
	/** 
	 * Méthode annulant la création d'un nouveau fil.
	 */
	// Ismaïl Boukari
	private void cancelWireCreation() {
		if (clicks > 0) {
			clicks = 0;
			deleteLastCreatedWire();
		}
	}
	
	/** 
	 * Méthode rénitialisant les noeuds de tous les fils du circuit.
	 */
	// Ismaïl Boukari
	private void resetNodesOfWires() {
		for (int i = 3; i < fils.size(); i++) {
			fils.get(i).setOrigineNode(null);
			fils.get(i).setDestinationNode(null);
		}
		for (int i = 3; i < lesResistors.size(); i++) {
			lesResistors.get(i).setOrigineNode(null);
			lesResistors.get(i).setDestinationNode(null);
		}
		initialisationDesFils();
	}
	
	/** 
	 * Méthode dessinant les différents noeuds avec leur valeur de voltage et courant respective.
	 */
	// Ismaïl Boukari
	private void drawNodesVoltagesCurrent(Graphics2D g2d) {
		Node referenceNode = filSourceSuperieur.getDestinationNode();
		Node currentNode = filSourceSuperieur.getDestinationNode();
		if (circuitFerme) {
			do {
				currentNode.dessiner(g2d);
				currentNode = currentNode.next();
			} while (currentNode != referenceNode);
		}
	}

	/** 
	 * Méthode qui gère l'affichage du voltage et du courant (pour chaque noeud).
	 */
	// Ismaïl Boukari
	private void gestionDeLAffichageDuVoltageEtCourant(MouseEvent e) {
		if (circuitFerme) {
			Node referenceNode = filSourceSuperieur.getDestinationNode();
			Node currentNode = filSourceSuperieur.getDestinationNode();
			do {
				if (currentNode.contient(e.getX(), e.getY())) {
					currentNode.setAfficherVoltage(true);
				} else {
					currentNode.setAfficherVoltage(false);
				}
				currentNode = currentNode.next();
			} while (currentNode != referenceNode);
		}
	}
	
	/** 
	 * Méthode qui gère la suppression des résisteurs.
	 */
	// Ismaïl Boukari
	public void gestionDeSuppressionRes() {
		if (curRes != null) {
			Rectangle2D.Double recDelete = new Rectangle2D.Double(btnSuppComp.getX(), btnSuppComp.getY(),
					btnSuppComp.getWidth(), btnSuppComp.getHeight());
			Area aireIntersection = curRes.getArea();
			aireIntersection.intersect(new Area(recDelete));
			if (!aireIntersection.isEmpty()) {
				fils.remove(fils.indexOf(curRes));
				circuitFerme = false;
			}
		}
	}
}
