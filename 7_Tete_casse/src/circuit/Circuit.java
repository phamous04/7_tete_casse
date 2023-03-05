package circuit;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import outils.OutilsImage;

/**
 * 
 * La classe Circuit étend JPanel pour afficher des objets dessinables tels que
 * des ampoules, des résistances et des sources, ainsi qu'une grille.
 * 
 * @author Tin Pham
 * 
 *
 */
public class Circuit extends JPanel {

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

	/**
	 * Crée le panneau.
	 */
	public Circuit() {
		setBackground(Color.white);
		creerObjetsDessinables();
	} //Fin constructeur

	/**
	 * Crée les objets dessinables pour le circuit.
	 */
	private void creerObjetsDessinables() {
		amp = new Ampoule(100, 50, IMAGE_SIZE, IMAGE_SIZE, 0, 0, "light-bulb.png");
		res = new Resistance(150, 50, IMAGE_SIZE, IMAGE_SIZE, 0, 0, 0, "resistor.png");
		source = new Source(200, 50, IMAGE_SIZE, IMAGE_SIZE, 0, 0, "source.png");
	} //Fin méthode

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
		pixelsParUniteX = getWidth() / (xMax - xMin);
		pixelsParUniteY = getHeight() / (yMax - yMin);

		mat.scale(pixelsParUniteX, pixelsParUniteY);
		mat.translate(-xMin, yMax);
		mat.scale(1, -1);

		creerGrid();
		g2d.setColor(Color.lightGray);
		g2d.draw(mat.createTransformedShape(gridX));
		g2d.draw(mat.createTransformedShape(gridY));

		amp.dessiner(g2d);
		res.dessiner(g2d);
		source.dessiner(g2d);
	} //Fin méthode

	/**
	 * Creation du Path2D formant la grille
	 */
	private void creerGrid() {
		gridX = new Path2D.Double();
		for (int k = (int) xMin; k < (int) xMax; k++) { 
			gridX.moveTo(k, yMin);
			gridX.lineTo(k, yMax);
		}// fin pour
		gridY = new Path2D.Double();
		for (int k = (int) yMin; k < (int) yMax; k++) {
			gridY.moveTo(xMin, k);
			gridY.lineTo(xMax, k);
		}// fin pour
	} //Fin méthode

}
