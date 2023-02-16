package char_assault;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Char_assault extends JPanel {
	private Line2D.Double terrain_plat;
	private Rectangle2D.Double bloc_test;
	int x = 0;
	int y_terrain;
	int y_char;
	int deplacement = 5;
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
		y_terrain = getHeight() - 20;
		y_char = getHeight() - 50;
		terrain_plat = new Line2D.Double(0, y_terrain, getWidth(), getHeight() - 20);
		bloc_test = new Rectangle2D.Double(x, y_char, 50, 30);
		g2d.setColor(Color.black);
		g2d.setStroke(new BasicStroke(4));
		g2d.draw(terrain_plat);
		g2d.draw(bloc_test);

	}
	private void deplacementChar(KeyEvent e) {
		int code = e.getKeyCode();
		switch(code) {
		case KeyEvent.VK_RIGHT:
			x += deplacement; 
			break;
		case KeyEvent.VK_LEFT:
			x -= deplacement;
			break;
		}
	}
}
