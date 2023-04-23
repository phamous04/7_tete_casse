package menus;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;

import javax.swing.JPanel;

import outils.OutilsImage;

public class VictoireJPanel extends JPanel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Graphics2D g2d;
	private final Color TRANSPARENT_COLOR = new Color(0,0,0,0);
	private int nbEtoiles = 1;
	Image imageVictoire;
	/**
	 * Create the panel.
	 */
	public VictoireJPanel(int nbEtoiles) {
		this.nbEtoiles = nbEtoiles;
		setBackground(TRANSPARENT_COLOR);
		setForeground(TRANSPARENT_COLOR);
		
	}
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		imageVictoire = OutilsImage.lireImageEtRedimensionner("victoire" + nbEtoiles%4 + ".png", getWidth(), getHeight());
		g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.drawImage(imageVictoire,0,0, null);
	}
	
	public void setNbEtoiles(int nbEtoiles) {
		this.nbEtoiles = nbEtoiles;
	}

}
