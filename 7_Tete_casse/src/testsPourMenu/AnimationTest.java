package testsPourMenu;

import javax.swing.JPanel;

import GestionDesFichiers.ChargerLesFichiers;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class AnimationTest extends JPanel implements Runnable, Serializable {
	private static final long serialVersionUID = 8513558406291040631L;

	private boolean enCoursDAnimation = false;
	private Ellipse2D.Double cercle;
	private final int TAILLE_OBJETS = 50;
	private final int POS_Y = 30;
	private final double DEPLACEMENT = 2.3;

	private double xCercle = 0;

	public double getxCercle() {
		return xCercle;
	}

	public void setxCercle(double xCercle) {
		this.xCercle = xCercle;
	}

	/**
	 * Create the panel.
	 */
	public AnimationTest() {
		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				gestionClicSourisDemarrerArreter();
			}
		});

		ChargerLesFichiers animationDuCercle = new ChargerLesFichiers();
		animationDuCercle.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "position":
						double valeurPosX = (double) evt.getNewValue();
						SauvegardeTest a = new SauvegardeTest();
						setxCercle(a.valeurSpin);
						break;

				}
			}
		});

	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;

		repaint();
		g2d.setColor(Color.yellow);
		g2d.fill(new Ellipse2D.Double(xCercle, POS_Y, TAILLE_OBJETS, TAILLE_OBJETS));

	}

	@Override
	public void run() {
		while (enCoursDAnimation) {

			// ajustement des variables qui reglent l'animation
			xCercle += DEPLACEMENT;

			if (xCercle > getWidth()) {
				xCercle = -TAILLE_OBJETS;
			}

			// demande de mise a jour
			repaint();

			// pause
			try {
				Thread.sleep(50);
			} catch (InterruptedException e) {
				System.out.println("Processus interrompu!");
			}

		}
	}

	public void demarrer() {
		if (!enCoursDAnimation) {
			enCoursDAnimation = true;
			Thread processusAnim = new Thread(this);
			processusAnim.start();

		}
	}

	public void arreter() {
		enCoursDAnimation = false;

	}

	public void reload() {
		xCercle = -TAILLE_OBJETS;
		repaint();
	}

	private void gestionClicSourisDemarrerArreter() {
		if (enCoursDAnimation) {
			arreter();
		} else {
			demarrer();
		}

	}

}
