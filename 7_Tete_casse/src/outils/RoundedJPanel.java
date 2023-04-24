package outils;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.io.IOException;

import javax.swing.JPanel;

/**
 * 
 * @author Ismaïl Boukari
 *
 */
public class RoundedJPanel extends JPanel {
	// la couleur de premier plan (couleur du texte) du panneau arrondi
	private Color foregroundColor;
	// la couleur de fond du panneau arrondi
	private Color backgroundColor;
	// l'arc des coins du panneau arrondi
	private int arc;
	// Valeur d'une largeur d'un quelconque panneau
	private double largeur;
	// Valeur d'une hauteur d'un quelconque panneau
	private double hauteur;
	// Objet de type Graphics2D servant à dessiner les différents éléments
	private Graphics2D g2d;
	// la police d'interlignage pour les textes en semi-gras
	protected static Font interSemiBold;
	// la police d'interlignage pour les textes en gris moyen
	protected static Font interMedium;
	// la police d'interlignage pour les textes en noir
	protected static Font interBlack;
	// la police d'interlignage pour les textes par défaut
	protected static Font inter;

	/**
	 * Crée un nouveau panneau arrondi avec les couleurs et l'arc spécifiés.
	 *
	 * @param foregroundColor la couleur de premier plan (couleur du texte) du
	 *                        panneau arrondi
	 * @param backgroundColor la couleur de fond du panneau arrondi
	 * @param arc             l'arc des coins du panneau arrondi
	 */
	public RoundedJPanel(Color foregroundColor, Color backgroundColor, int arc) {
		try {
			interSemiBold = Font.createFont(Font.TRUETYPE_FONT,
					RoundedJPanel.class.getClassLoader().getResourceAsStream(("Inter-SemiBold.ttf")));
			interMedium = Font.createFont(Font.TRUETYPE_FONT,
					RoundedJPanel.class.getClassLoader().getResourceAsStream(("Inter-Medium.ttf")));
			interBlack = Font.createFont(Font.TRUETYPE_FONT,
					RoundedJPanel.class.getClassLoader().getResourceAsStream(("Inter-Black.ttf")));
			inter = Font.createFont(Font.TRUETYPE_FONT,
					RoundedJPanel.class.getClassLoader().getResourceAsStream(("Inter-Regular.ttf")));
		} catch (FontFormatException | IOException e) {
			e.printStackTrace();
		}
		this.foregroundColor = foregroundColor;
		this.backgroundColor = backgroundColor;
		this.arc = arc;
		setBackground(this.backgroundColor);
		setForeground(this.foregroundColor);
		setLayout(null);
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		largeur = getWidth();
		hauteur = getHeight();

		g2d.setColor(foregroundColor);
		g2d.fillRoundRect(0, 0, (int) largeur - 1, (int) hauteur - 1, 30, 30);

	}

	/**
	 * Obtient l'objet Graphics2D utilisé pour dessiner dans le panneau arrondi.
	 *
	 * @return l'objet Graphics2D utilisé pour dessiner dans le panneau arrondi
	 */
	public Graphics2D getG2D() {
		return this.g2d;
	}

	/**
	 * Obtient la police d'interlignage pour les textes par défaut.
	 *
	 * @return la police d'interlignage pour les textes par défaut
	 */
	public static Font getInter() {
		return inter;
	}

	/**
	 * Définit la police d'interlignage pour les textes par défaut.
	 *
	 * @param inter la police d'interlignage pour les textes par défaut
	 */
	public static void setInter(Font inter) {
		RoundedJPanel.inter = inter;
	}

	/**
	 * Obtient la police d'interlignage pour les textes en semi-gras.
	 *
	 * @return la police d'interlignage pour les textes en semi-gras
	 */
	public static Font getInterSemiBold() {
		return interSemiBold;
	}

	/**
	 * Définit la police d'interlignage pour les textes en semi-gras.
	 *
	 * @param interSemiBold la police d'interlignage pour les textes en semi-gras
	 */
	public static void setInterSemiBold(Font interSemiBold) {
		RoundedJPanel.interSemiBold = interSemiBold;
	}

	/**
	 * Obtient la police d'interlignage pour les textes en gris moyen.
	 *
	 * @return la police d'interlignage pour les textes en gris moyen
	 */
	public static Font getInterMedium() {
		return interMedium;
	}

	/**
	 * Définit la police d'interlignage pour les textes en gris moyen.
	 *
	 * @param interMedium la police d'interlignage pour les textes en gris moyen
	 */
	public static void setInterMedium(Font interMedium) {
		RoundedJPanel.interMedium = interMedium;
	}

	/**
	 * Obtient la police d'interlignage pour les textes en noir.
	 *
	 * @return la police d'interlignage pour les textes en noir
	 */
	public static Font getInterBlack() {
		return interBlack;
	}

	/**
	 * Définit la police d'interlignage pour les textes en noir.
	 *
	 * @param interBlack la police d'interlignage pour les textes en noir
	 */
	public static void setInterBlack(Font interBlack) {
		RoundedJPanel.interBlack = interBlack;
	}
}
