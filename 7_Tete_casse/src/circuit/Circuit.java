package circuit;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import outils.OutilsImage;
import javax.swing.JButton;

/**
 * 
 * La classe Circuit étend JPanel pour afficher des objets dessinables tels que
 * des ampoules, des résistances et des sources, ainsi qu'une grille.
 * 
 * @author Tin Pham
 * 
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

	/** Nombre de pixels par unité en x */
	private double pixelsParUniteX;
	/** Nombre de pixels par unité en y */
	private double pixelsParUniteY;

	/** La taille de l'image pour les objets dessinables */
	private final int IMAGE_SIZE = 50;
	/** L'ampoule dessinée dans le circuit */
	private Ampoule amp;
	/** La résistance dessinée dans le circuit */
	private Resistance res;
	/** La source dessinée dans le circuit */
	private Source source;
	/** Un rectangle fantome pour le resistor */
	private Rectangle2D.Double resFantome;

	private boolean resSelec = false;
	private int posXRes = 150;
	private int posYRes = 50;
	private ArrayList<Resistance> lesResistors;
	private Resistance curRes;

	private int posXAmp = 1025;
	private int posYAmp = 200;

	private int posXSource = 200;
	private int posYSource = 200;

	private int xMaxSeperator = 1300;
	private int yMaxSeperator = 500;

	private double xPre, yPre;
	private int cellSpacing;
	private Ellipse2D.Double pointDeSelection;
	
	
	
		

	/**
	 * Crée le panneau.
	 */
	public Circuit() {
		pointDeSelection = new Ellipse2D.Double(25 - 2.5f, 25 - 2.5f, 5, 5);
		setBackground(Color.white);
		creerObjetsDessinables();
		
		JButton btnRes1 = new JButton("Resistor 1");
		btnRes1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				curRes = new Resistance(posXRes, posYRes, IMAGE_SIZE, IMAGE_SIZE, 0, 0, 0, "resistor.png");
				lesResistors.add(curRes);
				repaint();
			}
		});
		btnRes1.setBounds(63, 540, 89, 23);
		add(btnRes1);
		

		addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
				if(curRes !=null) {
					curRes.setX(e.getX());
					curRes.setY(e.getY());
					repaint();
				}
			} // fin drag

			@Override
			public void mouseMoved(MouseEvent e) {
				System.out.println("X:" + e.getX());
				System.out.println("Y:" + e.getY());
				pointSelection(e.getX(), e.getY());
			}
		});
		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				curRes = getResPos(e.getX(), e.getY());
					/*if (res.contient(e.getX(), e.getY())) {
						resSelec = true;
						xPre = e.getX();
						yPre = e.getY();
					}*/
			}
			@Override
			public void mouseReleased(MouseEvent arg0) {
				resSelec = false;
				curRes = null;
				repaint();
			}
		});
	} // Fin constructeur

	/**
	 * Crée les objets dessinables pour le circuit.
	 */
	private void creerObjetsDessinables() {
		amp = new Ampoule(posXAmp, posYAmp, IMAGE_SIZE, IMAGE_SIZE, 0, 0, "light-bulb.png");
		source = new Source(posXSource, posYSource, IMAGE_SIZE, IMAGE_SIZE, 0, 0, "source.png");

		res = new Resistance(posXRes, posYRes, IMAGE_SIZE, IMAGE_SIZE, 0, 0, 0, "resistor.png");
		lesResistors = new ArrayList<Resistance>();
		addRes();
	} // Fin méthode

	/**
	 * On redéfinit la methode de dessin
	 * 
	 * @param g Le contexte graphique
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;

		AffineTransform mat = new AffineTransform();
		pixelsParUniteX = (getWidth() - (getWidth() - xMaxSeperator)) / (xMax - xMin);
		pixelsParUniteY = getHeight() / (yMax - yMin);

		creerGrid();
		g2d.setColor(Color.lightGray);
		g2d.draw(mat.createTransformedShape(gridX));
		g2d.draw(mat.createTransformedShape(gridY));
		g2d.setColor(Color.red);
		g2d.fill(mat.createTransformedShape(pointDeSelection));
		amp.dessiner(g2d);
		source.dessiner(g2d);
		res.dessiner(g2d);
		for (Resistance res : lesResistors) {
			res.dessiner(g2d);
		}

	} // Fin méthode
	
	private Resistance getResPos(double xPos, double yPos) {
		for (Resistance res: lesResistors) {
			if(res.contient(xPos, yPos)){
				return res;
			}
		}
		return null;
	}

	private Resistance nouveauRes() {
		Rectangle2D.Double resFant = new Rectangle2D.Double(posXRes, posYRes, IMAGE_SIZE, IMAGE_SIZE);
		return (new Resistance(posXRes, posYRes, IMAGE_SIZE, IMAGE_SIZE, 0, 0, 0, "resistor.png"));
	}

	public void addRes() {
		curRes = nouveauRes();
		lesResistors.add(res);

		repaint();
	}

	/**
	 * Creation du Path2D formant la grille
	 */
	private void creerGrid() {
		cellSpacing = 25;
		int numberOfCells = xMaxSeperator / cellSpacing;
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
		repaint();

	}
}
