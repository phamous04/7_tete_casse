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

	/**
	 * Create the panel.
	 */
	public Char_assault() {
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				switch (e.getKeyCode()) {
				case KeyEvent.VK_RIGHT:
					
					break;
				case KeyEvent.VK_LEFT:

					break;
				default:
				}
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
		terrain_plat = new Line2D.Double(0, getHeight() - 20, getWidth(), getHeight() - 20);
		bloc_test = new Rectangle2D.Double(0, getHeight() - 50, 50, 30);
		g2d.setColor(Color.black);
		g2d.setStroke(new BasicStroke(4));
		g2d.draw(terrain_plat);
		g2d.draw(bloc_test);

	}
}
