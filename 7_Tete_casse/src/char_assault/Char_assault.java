package char_assault;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Path2D.Double;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Char_assault extends JPanel {
	private Line2D.Double terrain_plat;
	private Rectangle2D.Double bloc_test;
	private Path2D.Double ligneBrisee;
	private int nbSegmentsPourApproximer = 30;
	private double xMin = 5;
	private double xMax = 75;
	private double yMin = 30;
	private double yMax = 0;
	int x = 1;
	int y_terrain;
	int y_char;
	int deplacement = 5;
	private double pixelsParUniteY;
	private double pixelsParUniteX;
	

	/**
	 * Create the panel.
	 */
	public Char_assault() {
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				deplacementChar(e);
				repaint();
			}

		});
		setBackground(Color.white);
		setPreferredSize(new Dimension(1000, 400));
		terrain_plat = new Line2D.Double();
		bloc_test = new Rectangle2D.Double();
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
		
		creerApproxCourbe();
		y_terrain = getHeight() - 20;
		y_char = getHeight() - 50;
		terrain_plat = new Line2D.Double(0, y_terrain, getWidth(), getHeight() - 20);
		bloc_test = new Rectangle2D.Double(x, y_char, 50, 30);
		g2d.setColor(Color.black);
		g2d.setStroke(new BasicStroke(4));
		g2d.draw(terrain_plat);
		g2d.draw(bloc_test);
		g2d.draw(mat.createTransformedShape(ligneBrisee));
	}

	private void deplacementChar(KeyEvent e) {
		int code = e.getKeyCode();
		switch (code) {
		case KeyEvent.VK_RIGHT:
			x += deplacement;
			break;
		case KeyEvent.VK_LEFT:
			x -= deplacement;
			break;
		}
	}
	private double evalFonction(double x) {
		double y;
		
		y = Math.cos(x);

		return (y);
	}
	private void creerApproxCourbe() {
		double x, y;

		ligneBrisee = new Path2D.Double();
		x = xMin; // on commence a l'extreme gauche
		y = evalFonction(x) - 50;
		ligneBrisee.moveTo(x, y);

		for (int k = 1; k < nbSegmentsPourApproximer + 1; k++) {

			x = xMin + k * (xMax - xMin) / nbSegmentsPourApproximer; // on calcule le nouveau x, un peu plus loin,
																		// où on évaluera la fonction de nouveau

			y = evalFonction(x); // modifier cette ligne!!!
			ligneBrisee.lineTo(x, y); // modifier cette ligne!!!

		} // fin for

	}
}