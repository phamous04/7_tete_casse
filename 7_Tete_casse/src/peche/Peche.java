package peche;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import menus.InterfaceGenerale;


/**
 * Classe qui représente le panneau de jeu pour le jeu de pêche.
 * 
 * @author Michel Vuu
 *
 */
public class Peche extends InterfaceGenerale {

	private Graphics2D g2d;

	/**
	 * Création du panneau.
	 */
	public Peche() {
		setBackground(Color.white);
		setPreferredSize(new Dimension(1300, 700));
	}

	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g2d = (Graphics2D) g;
	}
}
