package menu;

import javax.swing.JPanel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class AnimationTest extends JPanel implements Runnable {

	private boolean enCoursDAnimation = false;
	private Ellipse2D.Double cercle;
	/** diametre du cercle qui sera aussi utilise pour la dimension de la pizza **/
	private final int TAILLE_OBJETS = 50;

	/** position en hauteur des elements affiches **/
	private final int POS_Y = 30;

	/** deplacement en pixels **/
	private final double DEPLACEMENT = 2.3;

	/** position du coin du cercle en z **/
	private double xCercle = -TAILLE_OBJETS;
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

		
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;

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

	private void gestionClicSourisDemarrerArreter() {
		if (enCoursDAnimation) {
			arreter();
		}else{
			demarrer();
		}

	}

}
