package circuit;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.JToggleButton;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import GestionDesFichiers.GestionnaireDesDonnes;
import application.Temps;
import circuit.graph.Edge;
import circuit.graph.Graph;
import outils.Utils;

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
public class Circuit extends InterfaceCircuit implements Runnable {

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
	/** Valeur bouléenne associé à la sélection d'un résisteur */
	private boolean resSelec = false;
	/** Position X d'un nouveau résisteur */
	private int posXRes = 150;
	/** Position y d'un nouveau résisteur */
	private int posYRes = 50;
	/** Les */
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
	/** Position X d'un nouveau voltmètre */
	private int posXvolt = 550;
	/** Position Y d'un nouveau voltmètre */
	private int posYvolt = 50;
	/** Voltmètre actuellement sélectionné */
	private Voltmetre curVolt;
	private boolean voltSelec = false;
	/** Position X d'un nouvel ampèremetre */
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
	/** Espacement d'un cellule */
	private int cellSpacing;
	/** Cercle associé au point de sélection */
	private Ellipse2D.Double pointDeSelection;
	/** Point de sélection */
	private Point selection = new Point(0, 0);
	/** Point de sélection précédent */
	private Point selectionPrecedente = new Point(0, 0);
	/** Liste des fils */
	private ArrayList<Fil> fils = new ArrayList<Fil>();
	/** Valeur bouléenne associé au premier mouvement de la souris */
	private boolean premiereFoisMouseMoved = true;
	/** Fil en création (actuellement) */
	private Fil filCourant;
	/** Fil en dessous de la source */
	private Fil filSourceInferieur;
	/** Fil au dessus de la source */
	private Fil filSourceSuperieur;
	/** Fil associé à l'ampoule */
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
	/** Valeur bouléenne associé à si le circuit est fermé ou non */
	private boolean circuitFerme = false;
	/**  */
	private JLabel lblTimer;
	/** */
	private long startTime = 0;
	/** Liste des noeuds */
	private List<Node> listOfNodes = new ArrayList<Node>();
	/** Liste des arêtes */
	private List<Edge> listOfEdges = new ArrayList<Edge>();
	/** Liste des tensions */
	private List<double[]> listOfVoltage = new ArrayList<double[]>();
	/** Liste des résistances */
	private List<double[]> listOfResistance = new ArrayList<double[]>();
	private Graph graph;
	private JToggleButton tglbtnSource;
	private Fil composantEnAjout = null;
	private JToggleButton tglbtnRes1;
	private Fil composantSelectionne = null;
	private JToggleButton tglbtnFil;
	private double resistance = 2;
	private double electromotance = 10;
	private JSpinner spinnerElectromotance;
	private JSpinner spinnerResistance;
	private Point pointDeSelectionPrecedent = new Point(0, 0);
	private Point pointDrag = new Point(0, 0);
	private boolean enAnimation = false;
	private JButton btnVoltmetre;
	private JButton btnAmperemetre;
	private JButton btnTestCircuit;
	private JToggleButton tglbtnAmpoule;
	private boolean circuitValide = false;
	private Temps classeTemps;
	private long tempsEcoule;

	/**
	 * Crée le panneau.
	 */
	// Tin Pham
	public Circuit() {
		donnesCircuit = GestionnaireDesDonnes.getInstance().getDonnesCircuit();
		classeTemps = new Temps(1);

		pointDeSelection = new Ellipse2D.Double(0 - 2.5d, 0 - 2.5d, 5, 5);
		setBackground(Color.white);
		creerObjetsDessinables();
		btnSuppComp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				deleteSelected();
			}
		});
		tglbtnRes1 = new JToggleButton("Résisteur");
		tglbtnRes1.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if (tglbtnRes1.isSelected() && composantEnAjout == null) {
					tglbtnFil.setSelected(false);
					cancelWireCreation();
					System.out.println("Pos X res = " + posXRes);
					System.out.println("Pos Y res = " + posYRes);
					composantEnAjout = new Resistance((int) selection.getX(), (int) selection.getY(), resistance);
					lesResistors.add((Resistance) composantEnAjout);
					fils.add((Resistance) composantEnAjout);
					repaint();
				}
				focus();
			}
		});
		tglbtnRes1.setBounds(351, 514, 120, 186);
		add(tglbtnRes1);

		tglbtnFil = new JToggleButton("Fil");
		tglbtnFil.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if (!tglbtnFil.isSelected()) {
					filSelec = false;
					if (clicks > 0) {
						cancelWireCreation();
						clicks = 0;
					}
				} else {
					filSelec = true;
				}
				focus();
			}
		});
		tglbtnFil.setBounds(10, 514, 120, 186);
		add(tglbtnFil);

		btnTestCircuit = new JButton("SIMULER LE CICRUIT");
		btnTestCircuit.setBackground(new Color(236, 255, 255));
		btnTestCircuit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				simulerLeCircuit();
				focus();
			}
		});
		btnTestCircuit.setBounds(955, 513, 317, 187);
		add(btnTestCircuit);

		btnVoltmetre = new JButton("Voltmètre");
		btnVoltmetre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancelWireCreation();
				volt = new Voltmetre(posXvolt, posYvolt, IMAGE_SIZE, IMAGE_SIZE, 0, "voltmetre.png");
				repaint();
			}
		});
		btnVoltmetre.setBounds(692, 514, 120, 186);
		add(btnVoltmetre);

		btnAmperemetre = new JButton("Ampèremètre");
		btnAmperemetre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancelWireCreation();
				ampere = new Amperemetre(posXampe, posYampe, IMAGE_SIZE, IMAGE_SIZE, 0, "amperemetre.png");
				repaint();
			}
		});
		btnAmperemetre.setBounds(822, 514, 120, 186);
		add(btnAmperemetre);

		lblTimer = new JLabel();
		lblTimer.setBounds(1100, 11, 249, 21);
		lblTimer.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblTimer.setText("Temps écoulé : " + tempsEcoule + " s");
		add(lblTimer);

		tglbtnAmpoule = new JToggleButton("Ampoule");
		tglbtnAmpoule.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if (tglbtnAmpoule.isSelected() && composantEnAjout == null) {
					tglbtnFil.setSelected(false);
					cancelWireCreation();
					tglbtnFil.setSelected(false);
					System.out.println("Ajout d'une source");
					composantEnAjout = new Ampoule(selection.x - cellSpacing, selection.y - 2 * cellSpacing);
					fils.add(composantEnAjout);
					repaint();
				}
				focus();
			}
		});
		tglbtnAmpoule.setBounds(562, 514, 120, 186);
		add(tglbtnAmpoule);

		tglbtnSource = new JToggleButton("Source");
		tglbtnSource.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if (tglbtnSource.isSelected() && composantEnAjout == null) {
					tglbtnFil.setSelected(false);
					cancelWireCreation();
					tglbtnFil.setSelected(false);
					System.out.println("Ajout d'une source");
					composantEnAjout = new Source(selection.x - cellSpacing, selection.y - 2 * cellSpacing,
							electromotance);
					fils.add(composantEnAjout);
					repaint();
				}
				focus();
			}
		});
		tglbtnSource.setBounds(140, 514, 120, 186);
		add(tglbtnSource);

		spinnerElectromotance = new JSpinner();
		spinnerElectromotance.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if (composantSelectionne instanceof Source) {
					electromotance = (double) spinnerElectromotance.getValue();
					composantSelectionne.setPotentiel((double) spinnerElectromotance.getValue());
					if (circuitValide) {
						simulerLeCircuit();
					}
				} else {
					electromotance = (double) spinnerElectromotance.getValue();
				}
			}
		});
		spinnerElectromotance.setModel(new SpinnerNumberModel(Double.valueOf(10), Double.valueOf(0.1),
				Double.valueOf(100), Double.valueOf(0.1)));
		spinnerElectromotance.setToolTipText("Electromotance de la source (V)");
		spinnerElectromotance.setBounds(270, 514, 71, 186);
		add(spinnerElectromotance);

		spinnerResistance = new JSpinner();
		spinnerResistance.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if (composantSelectionne instanceof Resistance) {
					resistance = (double) spinnerResistance.getValue();
					composantSelectionne.setResistance((double) spinnerResistance.getValue());
					if (circuitValide) {
						simulerLeCircuit();
					}
				} else {
					resistance = (double) spinnerResistance.getValue();
				}
			}
		});
		spinnerResistance.setModel(new SpinnerNumberModel(Double.valueOf(2), Double.valueOf(0.1), Double.valueOf(100),
				Double.valueOf(0.1)));
		spinnerResistance.setToolTipText("Résistance du résisteur (Ω)");
		spinnerResistance.setBounds(481, 514, 71, 186);
		add(spinnerResistance);

		// changeTimer();

		addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
				pointSelection(e.getX(), e.getY());
				if (composantSelectionne != null && !filSelec) {
					composantSelectionne
							.setX((int) (pointDrag.getX() + (selection.getX() - pointDeSelectionPrecedent.getX())));
					composantSelectionne
							.setY((int) (pointDrag.getY() + (selection.getY() - pointDeSelectionPrecedent.getY())));
					repaint();
				}
			} // fin drag

			@Override
			public void mouseMoved(MouseEvent e) {
				pointSelection(e.getX(), e.getY());
				gestionDeLAffichageDuVoltageEtCourant(e);
				gestionMouseMoved();
				gestionMouseMovedSource();
				for (int i = 0; i < fils.size(); i++) {
					if (fils.get(i).contient(e.getX(), e.getY()) && clicks == 0) {
						fils.get(i).setSurvole(true);
						break;
					} else {
						fils.get(i).setSurvole(false);
					}
				}
				repaint();
			}
		});
		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				// ampeSelec = isAmpeSelec(e.getX(), e.getY());
				// voltSelec = isVoltSelec(e.getX(), e.getY());
				pointDeSelectionPrecedent = new Point(selection);
				if (composantEnAjout != null) {
					placementComposant();
				} else {
					if (filSelec) {
						clicks++;
						creationFilAuPointDeSelection();
						repaint();
					} else {
						gestionMousePressed(e);
						if (composantSelectionne != null) {
							pointDrag = new Point(composantSelectionne.getX(), composantSelectionne.getY());
							// composantSelectionne.setOrigineReference(new
							// Point(composantSelectionne.getOrigine()));
							// composantSelectionne.setDestinationReference(new
							// Point(composantSelectionne.getDestination()));
							System.out.println("pointDrag = " + pointDrag);
						}
						cancelWireCreation();
						repaint();
					}
				}
			}

			@Override
			public void mouseReleased(MouseEvent arg0) {
				resSelec = false;
				ampeSelec = false;
				voltSelec = false;
				curRes = null;
				repaint();
			}

			@Override
			public void mouseClicked(MouseEvent e) {

			}
		});

		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				gestionKeyPressed(e);
			}
		});

		chargerLesDonnees();

		sauv();
		btnReini();
	} // Fin constructeur

	/**
	 * Crée les objets dessinables pour le circuit.
	 */
	// Tin Pham

	private void creerObjetsDessinables() {
		// amp = new Ampoule(posXAmp, posYAmp, IMAGE_SIZE, IMAGE_SIZE, 0, 0,
		// "light-bulb.png");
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

		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		creerGrid();
		g2d.setColor(Color.lightGray);
		g2d.draw(gridX);
		g2d.draw(gridY);
		// Fil fil = new Fil((7*cellSpacing)-(2), (7*cellSpacing)-(2),
		// (3*cellSpacing)+(4), 4,0,0);
		// fil.dessiner(g2d);
		for (int i = 0; i < fils.size(); i++) {
			fils.get(i).dessiner(g2d);
		} // Fin pour

		if (volt != null) {
			volt.dessiner(g2d);
		} // Fin si
		if (ampere != null) {
			ampere.dessiner(g2d);
		} // Fin si
		if (circuitValide && circuitFerme) {
			for (int i = 0; i < fils.size(); i++) {
				fils.get(i).dessinerCourant(g2d);
			} // Fin pour
		}
		g2d.setColor(Color.red);
		g2d.fill(pointDeSelection);
		for (Node node : listOfNodes) {
			node.dessiner(g2d);
		}
		g2d.setColor(Color.WHITE);
		g2d.fillRect(0, yMaxSeperator + 1, getWidth(), getHeight() - yMaxSeperator + 1);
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
	}// Fin méthode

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
							lblTimer.setText(""+evt.getNewValue());

							break;

						case "tempsEcoule":

							tempsEcoule = (long) evt.getNewValue();

							break;

					}// fin switch
				}// fin propertyChange
			});

		} else {
			classeTemps.reiniTemps();
			classeTemps.arreter();

		}

	}

	// /**
	// * Méthode qui change le temps du chronomètre à chaque milliseconde.
	// */
	// // Tin Pham
	// public void changeTimer() {
	// startTime = System.currentTimeMillis();
	// long elapsedTime = System.currentTimeMillis() - startTime;
	// lblTimer.setText(formatTime(elapsedTime));
	// repaint();

	// }// Fin méthode

	/**
	 * Méthode chargeant les données du circuit à partir de la sauvegarde.
	 */
	// Liangchen Liu
	private void chargerLesDonnees() {
		//tempsEcoule = donnesCircuit.getTempsEcoule();
		fils = donnesCircuit.getFils();
		
	}

	/**
	 * Méthode pour faire sauvegarder le niveau lors du clic sur le bouton.
	 */
	// Liangchen Liu
	private void sauv() {
		btnSauvegarder.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(java.awt.event.ActionEvent arg0) {

				arreter();
				resetNodesOfWires();

				donnesCircuit.setFils(fils);
				donnesCircuit.setTempsEcoule(tempsEcoule);

				GestionnaireDesDonnes.getInstance().setNiveau(1);
				GestionnaireDesDonnes.getInstance().setDonnesCircuit(donnesCircuit);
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
		fils.clear();
		lesResistors.clear();
		clicks = 0;
		donnesCircuit.setFils(fils);

		GestionnaireDesDonnes.getInstance().setDonnesCircuit(donnesCircuit);
		circuitFerme = false;
		requestFocusInWindow();
		repaint();
	}// fin méthode

	/**
	 * Méthode pour faire réinitialiser le niveau lors du clic sur le bouton.
	 */
	// Liangchen Liu
	private void btnReini() {
		btnReinitialiser.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(java.awt.event.ActionEvent arg0) {
				reini();
			}// fin méthode
		});// fin listener

	}

	/**
	 * Méthode retournant le résisteur à la position (xPos, yPos). Cette méthode
	 * retournera "null" s'il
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
			} // Fin si
			else {
				resSelec = false;
			} // Fin sinon
		} // Fin pour
		return null;
	}// Fin méthode

	/**
	 * Méthode qui retourne vrai ou faux si l'ampèremètre est sélectionné
	 * 
	 * @param xPos position x
	 * @param yPos postiion y
	 * @return vrai ou faux
	 */
	private boolean isAmpeSelec(double xPos, double yPos) {
		if (ampere != null) {
			if (ampere.contient(xPos, yPos))
				return true;
			else
				return false;
		} // Fin si
		else {
			return false;
		} // Fin sinon
	}// Fin méthode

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
		} // Fin si
		else {
			return false;
		} // Fin sinon
	}// Fin méthode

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
	 * 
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

		for (Fil fil : fils) {
			if (fil.isPointInside(pointDeSelectionPrecedent)) {
				errorMessage("Un fil existe déjà à cet endroit! Il faut connecter les fils bout à bout.");
				if (clicks > 1) {
					cancelWireCreation();
				}
				clicks = 0;
				return;
			}
		}

		if (clicks == 1) {
			fils.add(new Fil((int) selection.getX() - 2, (int) selection.getY() - 2, 4, 4, 0, 0));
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
					getLastCreatedWire().generatePositionPoints();
					// getLastCreatedWire().generateCurrentRectangles();
					// System.out.println("Liste de points:");
					// for (Point p : getLastCreatedWire().getPoints()) {
					// System.out.println(p.toString());
					// }
				} else if (dx < 0) {
					getLastCreatedWire().setX(getLastCreatedWire().getX() + dx);
					getLastCreatedWire().setWidth(Math.abs(dx) + 4);
					getLastCreatedWire()
							.setDestination(new Point((int) selection.getX(), (int) getLastCreatedWire().getY() + 2));
					getLastCreatedWire().setOrigine(
							new Point((int) selectionPrecedente.getX(), (int) getLastCreatedWire().getY() + 2));

					donnesCircuit.setFils(fils);
					System.out.println("Origine: " + getLastCreatedWire().getOrigine().toString());
					System.out.println("Destination: " + getLastCreatedWire().getDestination().toString());
					getLastCreatedWire().generatePositionPoints();
					// getLastCreatedWire().generateCurrentRectangles();
					// System.out.println("Liste de points:");
					// for (Point p : getLastCreatedWire().getPoints()) {
					// System.out.println(p.toString());
					// }
				} else {
					deleteLastCreatedWire();
				}
				clicks = 0;
			} else {
				if (dy > 0) {
					getLastCreatedWire().setHeight(dy + 4);
					getLastCreatedWire()
							.setDestination(new Point((int) getLastCreatedWire().getX() + 2, (int) selection.getY()));
					getLastCreatedWire().setOrigine(
							new Point((int) getLastCreatedWire().getX() + 2, (int) selectionPrecedente.getY()));

					donnesCircuit.setFils(fils);
					System.out.println("Origine: " + getLastCreatedWire().getOrigine().toString());
					System.out.println("Destination: " + getLastCreatedWire().getDestination().toString());
					getLastCreatedWire().generatePositionPoints();
					// getLastCreatedWire().generateCurrentRectangles();
					// System.out.println("Liste de points:");
					// for (Point p : getLastCreatedWire().getPoints()) {
					// System.out.println(p.toString());
					// }
				} else if (dy < 0) {
					getLastCreatedWire().setY(getLastCreatedWire().getY() + dy);
					getLastCreatedWire().setHeight(Math.abs(dy) + 4);
					getLastCreatedWire().setOrigine(
							new Point((int) getLastCreatedWire().getX() + 2, (int) selectionPrecedente.getY()));
					getLastCreatedWire()
							.setDestination(new Point((int) getLastCreatedWire().getX() + 2, (int) selection.getY()));

					donnesCircuit.setFils(fils);
					System.out.println("Origine: " + getLastCreatedWire().getOrigine().toString());
					System.out.println("Destination: " + getLastCreatedWire().getDestination().toString());
					getLastCreatedWire().generatePositionPoints();
					// getLastCreatedWire().generateCurrentRectangles();
					// System.out.println("Liste de points:");
					// for (Point p : getLastCreatedWire().getPoints()) {
					// System.out.println(p.toString());
					// }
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
		repaint();
	}

	/**
	 * Méthode initialisant les fils par défauts.
	 */
	// Ismaïl Boukari
	private void initialisationDesFils() {
		// filSourceInferieur = new Fil(225 - 2, 250 - 2, 4, 129, 0, 0);
		// filSourceInferieur.setOrigine(new Point(225, 375));
		// filSourceInferieur.setDestination(new Point(225, 250));
		// filSourceInferieur.setOrigineNode(new Node(filSourceInferieur.getOrigine(),
		// 0, 0));
		// filSourceInferieur.setDestinationNode(new
		// Node(filSourceInferieur.getDestination(), 0, 0));
		// filSourceInferieur.getOrigineNode().setNext(filSourceInferieur.getDestinationNode());
		//
		// filSourceSuperieur = new Fil(225 - 2, 75 - 2, 4, 129, 0, 10);
		// filSourceSuperieur.setOrigine(new Point(225, 75 + 125));
		// filSourceSuperieur.setDestination(new Point(225, 75));
		// filSourceSuperieur.setOrigineNode(new Node(filSourceSuperieur.getOrigine(),
		// 10, 0));
		// filSourceSuperieur.setDestinationNode(new
		// Node(filSourceSuperieur.getDestination(), 10, 0));
		// filSourceSuperieur.getOrigineNode().setNext(filSourceSuperieur.getDestinationNode());
		//
		// filSourceInferieur.getDestinationNode().setNext(filSourceSuperieur.getOrigineNode());
		//
		// //
		// filSourceInferieur.getOrigineNode().setNext(filSourceInferieur.getDestinationNode());
		// //
		// filSourceInferieur.getDestinationNode().setNext(filSourceSuperieur.getOrigineNode());
		// //
		// filSourceSuperieur.getOrigineNode().setNext(filSourceSuperieur.getDestinationNode());
		//
		// filAmpoule = new Fil(1050 - 2, 75 - 2, 4, 304, 0, 0);
		// filAmpoule.setOrigine(new Point(1050, 75));
		// filAmpoule.setDestination(new Point(1050, 375));
		// filAmpoule.setResistanceType(TypeResistance.RES_AMPOULE);
		//
		// fils.add(filSourceInferieur);
		// fils.add(filSourceSuperieur);
		// fils.add(filAmpoule);
	}

	// /**
	// * Méthodes connectant les fils. Plus précisément, cette méthode connecte les
	// * extrémités des fils qui sont représentées par des noeuds.
	// */
	// // Ismaïl Boukari
	// private void connectionDesNoeuds() {
	// resetNodesOfWires();
	// Node currentNode = filSourceSuperieur.getDestinationNode();
	// // System.out.println("Initial node Position: " +
	// // currentNode.getPosition().toString());
	// while ((currentNode.next() != null) &&
	// !currentNode.equals(filSourceSuperieur.getOrigineNode())) {
	// currentNode = currentNode.next();
	// // System.out.println("Node Position: " +
	// currentNode.getPosition().toString());
	// // System.out.println("Next " + j);
	// }

	// Point currentNodePosition = currentNode.getPosition();
	// System.out.println("__________________________________________________");
	// System.out.println("Current Node: " + currentNode.getPosition().toString());
	// System.out.println("__________________________________________________");
	// boolean filTrouve = false;
	// do {
	// for (int i = 0; i < fils.size(); i++) {
	// Fil fil = fils.get(i);
	// if (fil.getOrigineNode() == null && fil.getDestinationNode() == null) {
	// if (fil.getOrigine().equals(currentNodePosition)) {
	// // if (!fil.getOrigineNode().equals(currentNode) &&
	// // !fil.getDestinationNode().equals(currentNode)) {
	// fil.setOrigineNode(currentNode);
	// fil.setDestinationNode(new Node(fil.getDestination(), 0, 0));
	// fil.getOrigineNode().setNext(fil.getDestinationNode());
	// System.out.println("__________________________________________________");
	// System.out.println("CONNECTION (TYPE 1) ENTRE");
	// System.out.println("Node 1 position: " +
	// currentNode.getPosition().toString());
	// System.out.println("Node 2 position: " +
	// currentNode.next().getPosition().toString());
	// System.out.println();
	// System.out.println("Fil origine: " + fil.getOrigine().toString());
	// System.out.println("Fil destination: " + fil.getDestination().toString());
	// System.out.println("__________________________________________________");
	// currentNode = currentNode.next();
	// currentNodePosition = currentNode.getPosition();
	// filTrouve = true;
	// break;

	// } else if (fil.getDestination().equals(currentNodePosition)) {
	// // !fil.getOrigineNode().equals(currentNode) &&
	// // !fil.getDestinationNode().equals(currentNode)
	// fil.setOrigineNode(currentNode);
	// fil.setDestinationNode(new Node(fil.getOrigine(), 0, 0));
	// fil.getOrigineNode().setNext(fil.getDestinationNode());
	// System.out.println("__________________________________________________");
	// System.out.println("CONNECTION (TYPE 2) ENTRE");
	// System.out.println("Node 1 position: " +
	// currentNode.getPosition().toString());
	// System.out.println("Node 2 position: " +
	// currentNode.next().getPosition().toString());
	// System.out.println();
	// System.out.println("Fil origine: " + fil.getOrigine().toString());
	// System.out.println("Fil destination: " + fil.getDestination().toString());
	// System.out.println("__________________________________________________");
	// currentNode = currentNode.next();
	// currentNodePosition = currentNode.getPosition();
	// filTrouve = true;
	// break;
	// }
	// } else if (fil.equals(filSourceInferieur) &&
	// fil.getOrigine().equals(currentNodePosition)) {
	// fil.setOrigineNode(currentNode);
	// currentNode.setNext(filSourceInferieur.getDestinationNode());
	// System.out.println("__________________________________________________");
	// System.out.println("CONNECTION (TYPE 3) ENTRE");
	// System.out.println("Node 1 position: " +
	// currentNode.getPosition().toString());
	// System.out.println("Node 2 position: " +
	// currentNode.next().getPosition().toString());
	// System.out.println();
	// System.out.println("Fil origine: " + fil.getOrigine().toString());
	// System.out.println("Fil destination: " + fil.getDestination().toString());
	// System.out.println("__________________________________________________");
	// }
	// filTrouve = false;

	// }
	// } while (filTrouve);
	// }

	/**
	 * Méthode convertissant le circuit en graphe.
	 */
	// Ismaïl Boukari
	private void circuitToGraph() {
		Stack<Fil> wiresToVisit = new Stack<Fil>();
		List<Fil> visitedWires = new ArrayList<Fil>();
		listOfEdges.clear();
		listOfNodes.clear();
		boolean firstIteration = true;
		try {
			wiresToVisit.add(fils.get(0));
		} catch (IndexOutOfBoundsException e) {
			System.out.println("Le circuit est vide. Ajoutez des fils et complétez le circuit!");
		}

		while (!wiresToVisit.isEmpty()) {
			Fil currentWire = wiresToVisit.pop();
			visitedWires.add(currentWire);
			if (firstIteration) {
				currentWire.setOrigineNode(new Node(currentWire.getOrigine(), 0, 0));
				currentWire.setDestinationNode(new Node(currentWire.getDestination(), 0, 0));
				listOfNodes.add(currentWire.getOrigineNode());
				listOfNodes.add(currentWire.getDestinationNode());
				listOfEdges.add(new Edge(0, 1));

				addResistanceOrVoltageSource(currentWire);

				firstIteration = false;
			}
			for (Fil wire : fils) {
				if (!wire.equals(currentWire) && !visitedWires.contains(wire)) {
					if (wire.getOrigine().equals(currentWire.getDestination())) {
						wire.setOrigineNode(currentWire.getDestinationNode());

						boolean nodeAlreadyExists = false;
						for (Node node : listOfNodes) {
							if (node.getPosition().equals(wire.getDestination())) { // Si le noeud existe déjà
								wire.setDestinationNode(node);
								nodeAlreadyExists = true;
								break;
							}
						}

						if (!nodeAlreadyExists) {
							wire.setDestinationNode(new Node(wire.getDestination(), 0, 0));
							listOfNodes.add(wire.getDestinationNode());
						}

						listOfEdges.add(new Edge(listOfNodes.indexOf(wire.getOrigineNode()),
								listOfNodes.indexOf(wire.getDestinationNode())));
						addResistanceOrVoltageSource(wire);
						wiresToVisit.add(wire);
					} else if (wire.getDestination().equals(currentWire.getDestination())) {
						wire.setOrigineNode(currentWire.getDestinationNode());

						boolean nodeAlreadyExists = false;
						for (Node node : listOfNodes) {
							if (node.getPosition().equals(wire.getOrigine())) { // Si le noeud existe déjà
								wire.setDestinationNode(node);
								nodeAlreadyExists = true;
								break;
							}
						}

						if (!nodeAlreadyExists) {
							wire.setDestinationNode(new Node(wire.getOrigine(), 0, 0));
							listOfNodes.add(wire.getDestinationNode());
						}

						wire.setDestination(wire.getOrigine());
						wire.setOrigine(currentWire.getDestination());

						listOfEdges.add(new Edge(listOfNodes.indexOf(wire.getOrigineNode()),
								listOfNodes.indexOf(wire.getDestinationNode())));
						addResistanceOrVoltageSource(wire);
						wiresToVisit.add(wire);
					}

				}
			}
		}
		graph = new Graph(listOfEdges, listOfNodes.size());
		for (double[] potentiel : listOfVoltage) {
			graph.addVoltage((int) potentiel[0], (int) potentiel[1], potentiel[2]);
		}
		for (double[] resistance : listOfResistance) {
			graph.addResistance((int) resistance[0], (int) resistance[1], resistance[2]);
		}

		graph.findAllPossibleCycles();
		graph.printListOfEdges();
		graph.printCycles();
		if (graph.getCycles().isEmpty()) {
			System.out.println("Le circuit n'est pas fermé!");
		}
	}

	private void circuitToGraph2() {

		resetNodesOfWires();
		Stack<Node> nodesToVisit = new Stack<Node>();
		List<Node> visitedNodes = new ArrayList<Node>();

		listOfEdges.clear();
		listOfNodes.clear();
		listOfVoltage.clear();
		listOfResistance.clear();

		Fil currentWire = null;
		try {
			currentWire = fils.get(0);
		
			currentWire.setOrigineNode(new Node(currentWire.getOrigine(), 0, 0));
			currentWire.setDestinationNode(new Node(currentWire.getDestination(), 0, 0));
			listOfNodes.add(currentWire.getOrigineNode());
			listOfNodes.add(currentWire.getDestinationNode());
			listOfEdges.add(new Edge(0, 1));
			currentWire.getDestinationNode().addNeighbour(currentWire.getOrigineNode());
			nodesToVisit.add(currentWire.getDestinationNode());
			nodesToVisit.add(currentWire.getOrigineNode());
			addResistanceOrVoltageSource(currentWire);
			while (!nodesToVisit.isEmpty()) {
				Node currentNode = nodesToVisit.pop();
				Point nodePosition = currentNode.getPosition();
				visitedNodes.add(currentNode);
				for (Fil wire : fils) {
					if (wire.getOrigineNode() == null && wire.getDestinationNode() == null) {
						if (wire.getOrigine().equals(nodePosition)) {
							wire.setOrigineNode(currentNode);
							boolean nodeAlreadyExists = false;
							for (Node node : listOfNodes) {
								if (node.getPosition().equals(wire.getDestination())) { // Si le noeud existe déjà
									wire.setDestinationNode(node);
									nodeAlreadyExists = true;
									break;
								}
							}
							if (!nodeAlreadyExists) {
								wire.setDestinationNode(new Node(wire.getDestination(), 0, 0));
								listOfNodes.add(wire.getDestinationNode());
								nodesToVisit.add(wire.getDestinationNode());
							}
							wire.getOrigineNode().addNeighbour(wire.getDestinationNode());
							listOfEdges.add(new Edge(listOfNodes.indexOf(wire.getOrigineNode()),
									listOfNodes.indexOf(wire.getDestinationNode())));
							addResistanceOrVoltageSource(wire);
						} else if (wire.getDestination().equals(nodePosition)) {
							wire.setOrigineNode(currentNode);
							boolean nodeAlreadyExists = false;
							for (Node node : listOfNodes) {
								if (node.getPosition().equals(wire.getOrigine())) { // Si le noeud existe déjà
									wire.setDestinationNode(node);
									nodeAlreadyExists = true;
									break;
								}
							}
							if (!nodeAlreadyExists) {
								wire.setDestinationNode(new Node(wire.getOrigine(), 0, 0));
								listOfNodes.add(wire.getDestinationNode());
								nodesToVisit.add(wire.getDestinationNode());
							}
							wire.getOrigineNode().addNeighbour(wire.getDestinationNode());
							listOfEdges.add(new Edge(listOfNodes.indexOf(wire.getOrigineNode()),
									listOfNodes.indexOf(wire.getDestinationNode())));
							addResistanceOrVoltageSource(wire);
						}
					}
				}
			}
			graph = new Graph(listOfEdges, listOfNodes.size());
			for (double[] potentiel : listOfVoltage) {
				graph.addVoltage((int) potentiel[0], (int) potentiel[1], potentiel[2]);
			}
			for (double[] resistance : listOfResistance) {
				graph.addResistance((int) resistance[0], (int) resistance[1], resistance[2]);
			}

			graph.findAllPossibleCycles();
			graph.printListOfEdges();
			graph.printCycles();
			
			if (graph.getCycles().isEmpty()) {
				circuitFerme = false;
				JOptionPane.showMessageDialog(null, "Le circuit n'est pas fermé!", "Erreur", JOptionPane.ERROR_MESSAGE);
			} else {
				circuitFerme = true;
			}
		} catch (IndexOutOfBoundsException e) {
			JOptionPane.showMessageDialog(null, "Le circuit est vide. Ajoutez des fils et complétez le circuit!",
					"Erreur", JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Méthode déterminant si le circuit est fermé ou non.
	 * 
	 * @return true si le circuit est fermé, false sinon.
	 */
	// Ismaïl Boukari
	private boolean isCircuitClosed() {
		Node referenceNode = filSourceInferieur.getOrigineNode();
		Node currentNode = referenceNode;
		// while (currentNode.next() != null) {
		// currentNode = currentNode.next();
		// if (currentNode.equals(referenceNode)) {
		// return true;
		// }
		// }
		return false;
	}

	/**
	 * Méthode calculant les valeurs scientifiques du circuit (différences de
	 * potentiel et courant).
	 */
	// Ismaïl Boukari
	private void calculDesValeursScientifiques() {

		for (Node node : listOfNodes) {
			node.setNumber(listOfNodes.indexOf(node));
		}

		graph.findCyclesForAnalysis();
		graph.printCyclesForAnalysis();
		graph.generateAdjacencyMatrixOfCycles();
		graph.printAdjacencyMatrixOfCycles();
		graph.generateKirchhofEquations();
		graph.solveEquations();
		graph.printArrayCurrents();
		graph.generateCurrentMatrix();
		graph.printCurrentMatrix();
		double maxCourrant = Utils.findHighestValue(graph.getCurrentMatrix());
		System.out.println("Max courrant : " + maxCourrant);
		for (Fil wire : fils) {
			int node1 = listOfNodes.indexOf(wire.getOrigineNode());
			int node2 = listOfNodes.indexOf(wire.getDestinationNode());
			double courant = graph.getCurrent(node1, node2);
			if ((Math.abs(courant)/maxCourrant) < 0.00000001) { // Si le courant est négligeable (court-circuit)
				System.out.println("Courant négligeable");
				courant = 0;
			}
			else if (courant < 0) {
				Node origine = wire.getOrigineNode();
				wire.setOrigineNode(wire.getDestinationNode());
				wire.setDestinationNode(origine);
			}
			wire.setCourant(Math.abs(courant));
			genPointsAndCurrentRectangles(wire);
		}

		Queue<Node> nodesToVisit = new LinkedList<Node>();
		List<Node> visitedNodes = new ArrayList<Node>();
		Node currentNode = listOfNodes.get(0);
		nodesToVisit.add(currentNode);

		while (!nodesToVisit.isEmpty()) {
			currentNode = nodesToVisit.remove();
			visitedNodes.add(currentNode);
			for (Node neighbour : currentNode.getNeighbours()) {
				if (!visitedNodes.contains(neighbour)) {
					nodesToVisit.add(neighbour);
					System.out
							.println("Noeud courant : " + currentNode.number + " | Noeud voisin : " + neighbour.number);
					for (Fil wire : fils) {
						if (wire.getOrigineNode().equals(currentNode) && wire.getDestinationNode().equals(neighbour)) {
							if (Resistance.class.isInstance(wire)) {
								double resistance = ((Resistance) wire).getResistance();
								neighbour.setVoltage(currentNode.getVoltage() - resistance * wire.getCourant());
							} else if (Source.class.isInstance(wire)) {
								double electromotance = ((Source) wire).getPotentiel();
								if (wire.getOrigine().equals(currentNode.getPosition())) {
									neighbour.setVoltage(currentNode.getVoltage() + electromotance);
								} else {
									neighbour.setVoltage(currentNode.getVoltage() - electromotance);
								}
								System.out.println("Noeud courant : " + currentNode.number + " | Noeud voisin : "
										+ neighbour.number);
								System.out.println("Electromotance = " + electromotance);
								currentNode.addNdVisited(neighbour);
							} else {
								System.out.println("Noeud courant : " + currentNode.number + " | Noeud voisin : "
										+ neighbour.number);
								System.out.println("Vi = " + neighbour.getVoltage());
								neighbour.setVoltage(neighbour.getVoltage() + currentNode.getVoltage());
								System.out.println("Vf = " + neighbour.getVoltage());
							}
						} else if (wire.getOrigineNode().equals(neighbour)
								&& wire.getDestinationNode().equals(currentNode)) {
							if (Resistance.class.isInstance(wire)) {
								// double resistance = ((Resistance) wire).getResistanceType().getResistance();
								// neighbour.setVoltage(currentNode.getVoltage() + resistance *
								// wire.getCourant());
							} else if (Source.class.isInstance(wire)) {
								double electromotance = ((Source) wire).getPotentiel();
								if (wire.getOrigine().equals(neighbour.getPosition())) {

									neighbour.setVoltage(currentNode.getVoltage() - electromotance);
								} else {
									neighbour.setVoltage(currentNode.getVoltage() + electromotance);
								}
								System.out.println("Noeud courant : " + currentNode.number + " | Noeud voisin : "
										+ neighbour.number);
								System.out.println("2Electromotance = " + electromotance);
								currentNode.addNdVisited(neighbour);

							} else {
								System.out.println("Noeud courant : " + currentNode.number + " | Noeud voisin : "
										+ neighbour.number);
								System.out.println("Vi = " + neighbour.getVoltage());
								neighbour.setVoltage(neighbour.getVoltage() + currentNode.getVoltage());
								System.out.println("Vf = " + neighbour.getVoltage());
							}
						}
					}
				}
			}
		}

	}

	/**
	 * Méthode annulant la création d'un nouveau fil.
	 */
	// Ismaïl Boukari
	private void cancelWireCreation() {
		tglbtnFil.setSelected(false);
		if (clicks > 0) {
			deleteLastCreatedWire();
			clicks = 0;
		}
	}

	/**
	 * Méthode rénitialisant les noeuds de tous les fils du circuit.
	 */
	// Ismaïl Boukari
	private void resetNodesOfWires() {
		for (int i = 0; i < fils.size(); i++) {
			fils.get(i).setOrigineNode(null);
			fils.get(i).setDestinationNode(null);
		}
	}

	/**
	 * Méthode dessinant les différents noeuds avec leur valeur de voltage et
	 * courant respective.
	 */
	// Ismaïl Boukari
	private void drawNodesVoltagesCurrent(Graphics2D g2d) {
		// if (circuitFerme) {
		// Node referenceNode = filSourceSuperieur.getDestinationNode();
		// Node currentNode = filSourceSuperieur.getDestinationNode();
		// do {
		// currentNode.dessiner(g2d);
		// // currentNode = currentNode.next();
		// } while (currentNode != referenceNode);
		// }
	}

	/**
	 * Méthode qui gère l'affichage du voltage et du courant (pour chaque noeud).
	 */
	// Ismaïl Boukari
	private void gestionDeLAffichageDuVoltageEtCourant(MouseEvent e) {
		if (circuitFerme) {
			for (Node node : listOfNodes) {
				if (node.contient(e.getX(), e.getY())) {
					node.setAfficherVoltage(true);
				} else {
					node.setAfficherVoltage(false);
				}
			}
		}
	}

	// Ismaïl Boukari
	public void addResistanceOrVoltageSource(Fil fil) {
		int node1 = listOfNodes.indexOf(fil.getOrigineNode());
		int node2 = listOfNodes.indexOf(fil.getDestinationNode());
		if (Source.class.isInstance(fil)) {
			double[] voltageSource = new double[3];
			if (fil.getOrigine().equals(fil.getOrigineNode().getPosition())) {
				voltageSource[0] = node1; // {0,1,((Source) currentWire).getPotentiel()};
				voltageSource[1] = node2;
				voltageSource[2] = ((Source) fil).getPotentiel();
			} else {
				voltageSource[0] = node2;
				voltageSource[1] = node1;
				voltageSource[2] = ((Source) fil).getPotentiel();
			}
			listOfVoltage.add(voltageSource);
		} else {
			double[] resistance = { node1, node2, fil.getResistance() };
			listOfResistance.add(resistance);
		}  
	}

	// Ismaïl Boukari
	public void gestionMouseMovedSource() {
		if (composantEnAjout != null) {
			// if (selection.x < 25) {
			// sourceEnAjout.setX(25);
			// }
			// else if (selection.x > getWidth()-25) {
			// sourceEnAjout.setX(getWidth()-25);
			// }
			// else {
			// sourceEnAjout.setX(selection.x+25);
			// }

			// if (selection.y < 25) {
			// sourceEnAjout.setY(25);
			// }
			// else if (selection.y > yMaxSeperator-25) {
			// sourceEnAjout.setY(yMaxSeperator-25);
			// }
			// else {
			// sourceEnAjout.setY(selection.y+25);
			// }

			composantEnAjout.setX(selection.x - 25);
			composantEnAjout.setY(selection.y - 25);

			repaint();
		}
	}

	// Ismaïl Boukari
	public void placementComposant() {
		if (composantEnAjout != null) {
			composantEnAjout.setEnPlacement(false);
			unselectAllTglButtons();
			System.out.println("Source placée! - Origine: " + composantEnAjout.getOrigine() + ", Destination: "
					+ composantEnAjout.getDestination());

			composantEnAjout = null;

			repaint();
		}
	}

	// Ismaïl Boukari
	public void focus() {
		this.requestFocusInWindow();
	}

	// Ismaïl Boukari
	public void gestionKeyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
			if (composantEnAjout != null) {
				System.out.println("Rotation de +90");
				composantEnAjout.rotate90Deg();
			} else if (composantSelectionne != null) {
				System.out.println("Rotation de +90");
				composantSelectionne.rotate90Deg();
			}
			repaint();
		} else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
			if (composantEnAjout != null) {
				System.out.println("Rotation de -90");
				composantEnAjout.rotateMinus90Deg();
			} else if (composantSelectionne != null) {
				System.out.println("Rotation de -90");
				composantSelectionne.rotateMinus90Deg();
			}
			repaint();
		} else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
			unselectAllTglButtons();
			cancelCreation();
		} else if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
			deleteSelected();
			repaint();
		}
	}

	// Ismaïl Boukari
	public void gestionMousePressed(MouseEvent e) {
		if (e.getButton() == MouseEvent.BUTTON1) {
			for (Fil fil : fils) {
				if (fil.contient(e.getX(), e.getY())) {
					fil.setSelectionne(true);
					composantSelectionne = fil;
					if (composantSelectionne instanceof Resistance) {
						spinnerResistance.setValue(composantSelectionne.getResistance());
						disableAllButtons();
						spinnerElectromotance.setEnabled(false);
					} else if (composantSelectionne instanceof Source) {
						spinnerElectromotance.setValue(composantSelectionne.getPotentiel());
						disableAllButtons();
						spinnerResistance.setEnabled(false);
					}
					break;
				} else {
					fil.setSelectionne(false);
					enableAllButtons();
					spinnerElectromotance.setEnabled(true);
					spinnerResistance.setEnabled(true);
					composantSelectionne = null;
				}
			}
		}
	}

	// Ismaïl Boukari
	public void cancelCreation() {
		if (composantEnAjout != null) {
			fils.remove(composantEnAjout);
			composantEnAjout = null;
			tglbtnSource.setSelected(false);
			tglbtnRes1.setSelected(false);
			repaint();
		}
	}

	public void deleteSelected() {
		if (composantSelectionne != null) {
			fils.remove(composantSelectionne);
			composantSelectionne = null;
			repaint();
		}
	}

	@Override
	public void run() {
		while (enAnimation) {
			try {
				for (Fil fil : fils) {
					fil.currentAnimationStep();
				}
				repaint();
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			repaint();
		}
		System.out.println("Fin de l'animation");
	}

	public void demarrer() {
		if (!enAnimation) {
			System.out.println("Démarrage de l'animation");
			enAnimation = true;
			Thread t = new Thread(this);
			t.start();
		}
	}

	public void arreter() {
		enAnimation = false;
	}

	public void genPointsAndCurrentRectangles(Fil fil) {
		fil.generatePoints();
		fil.generateCurrentRectangles();
	}

	public void unselectAllTglButtons() {
		tglbtnSource.setSelected(false);
		tglbtnRes1.setSelected(false);
		tglbtnFil.setSelected(false);
		tglbtnAmpoule.setSelected(false);
	}

	public void disableAllButtons() {
		tglbtnSource.setEnabled(false);
		tglbtnRes1.setEnabled(false);
		tglbtnFil.setEnabled(false);
		tglbtnAmpoule.setEnabled(false);
		btnAmperemetre.setEnabled(false);
		btnVoltmetre.setEnabled(false);
		btnTestCircuit.setEnabled(false);
	}

	public void enableAllButtons() {
		tglbtnSource.setEnabled(true);
		tglbtnRes1.setEnabled(true);
		tglbtnFil.setEnabled(true);
		tglbtnAmpoule.setEnabled(true);
		btnAmperemetre.setEnabled(true);
		btnVoltmetre.setEnabled(true);
		btnTestCircuit.setEnabled(true);
	}

	public void clearAllLists() {
		fils.clear();
		listOfEdges.clear();
		listOfNodes.clear();
		listOfResistance.clear();
		listOfVoltage.clear();
	}

	public void simulerLeCircuit() {
		circuitToGraph2();
				if (circuitFerme) {
					try {
						calculDesValeursScientifiques();
						circuitValide = true;
						if (enAnimation) {
							arreter();
						}
						demarrer();
					} catch (ArrayIndexOutOfBoundsException e1) {	
						errorMessage("CIRCUIT INVALIDE: Vous avez probablement créé deux circuits distincts\n" +
						"ou il y a des fils qui ne sont pas connecté au circuit principal. Enlevez\n" +
						"les fils/circuits superflus.");
						circuitValide = false;
					}
				} else {
					JOptionPane.showMessageDialog(null, "CIRCUIT INVALIDE: Le circuit n'est pas fermé.", "Erreur", JOptionPane.ERROR_MESSAGE);
					circuitValide = false;
				}
	}

	public void errorMessage(String message) {
		JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
	}
}
