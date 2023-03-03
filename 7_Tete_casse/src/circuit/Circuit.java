package circuit;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;

import javax.swing.JPanel;

public class Circuit extends JPanel {

	private Path2D.Double gridX, gridY;
	
	/** Valeur de default de x minimum */
	private final double DEFAUT_X_MIN = -10;
	/** Valeur de default de x maximum */
	private final double DEFAUT_X_MAX = 10;
	/** Valeur de default de y minimum */
	private final double DEFAUT_Y_MIN = -10;
	/** Valeur de default de y maximum */
	private final double DEFAUT_Y_MAX = 10;
	
	/** Valeur de xMin */
	private double xMin = DEFAUT_X_MIN;
	/** Valeur de xMax */
	private double xMax = DEFAUT_X_MAX;
	/** Valeur de yMin */
	private double yMin = DEFAUT_Y_MIN;
	/** Valeur de yMax */
	private double yMax = DEFAUT_Y_MAX;
	
	/** Nombres de pixels par unite en x */
	private double pixelsParUniteX;
	/** Nombres de pixels par unite en y */
	private double pixelsParUniteY;
	
	
	
	/**
	 * Create the panel.
	 */
	public Circuit() {
		setBackground(Color.white);
	}
	
	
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
	}
	
	
	/**
	 * Creation du Path2D formant la grille
	 */
	private void creerGrid() {
		gridX = new Path2D.Double();
		for (int k = (int) xMin; k < (int) xMax; k++) {
			gridX.moveTo(k, yMin);
			gridX.lineTo(k, yMax);
		}
		gridY = new Path2D.Double();
		for (int k = (int) yMin; k < (int) yMax; k++) {
			gridY.moveTo(xMin, k);
			gridY.lineTo(xMax, k);
		}
	}

	
}
