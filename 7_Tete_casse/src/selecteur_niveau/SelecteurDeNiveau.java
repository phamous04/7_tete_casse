package selecteur_niveau;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants;

// import javafx.scene.input.KeyEvent;
import outils.OutilsImage;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class SelecteurDeNiveau extends JPanel {

	private Graphics2D g2d;
	private int nbEtoiles;

	private boolean premiereFois = true;
	private int largeur;
	private int hauteur;
	private int largeurDuTexte = 390;
	private int hauteurDuTexte = 100;
	private int largeurDuRectangle = 425;
	private int hauteurDuRectangle = 275;
	private int espacementHorizontalRectangle = (1300 - 2 * largeurDuRectangle) / 3;
	private int espacementVerticalRectangle = (700 - 2 * hauteurDuRectangle) / 4;
	private RectangleNiveau rectangleCircuit;
	private RectangleNiveau rectangleCurling;
	private RectangleNiveau rectanglePeche;
	private RectangleNiveau rectangleTank;
	private JLabel lblImageEtoiles;
	private JLabel lblNbEtoiles;
	private ImageIcon iconeEtoile;
	private JLabel lblReturn;
	private ImageIcon iconeReturn;
	private JButton btnReturn;

	private Image imageTank;
	private Image imageCircuit;
	private Image imageCurling;
	private Image imagePeche;

	private Image imageTankNonSelectionne;
	private Image imageTankSelectionne;
	private Image imageLevelLocked;
	private Image imageLevelLockedSelected;

	private String instructions = "- Cliquer sur le bouton retour (en haut à gauche) pour retourner au menu principale \n"
			+ "- Cliquer sur le jeux de char d'assault (l'icone de char d'assault) pour aller au jeux de char d'assault \n"
			+ "- Cliquer sur n'importe quel autre icone de niveau pour voir qu'ils ne sont pas accessibles";

	/**
	 * Create the panel.
	 */
	public SelecteurDeNiveau() {
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_P) {
					JOptionPane.showMessageDialog(null, instructions, "Fonctionnalités présentes",
							JOptionPane.INFORMATION_MESSAGE);
					requestFocusInWindow();
				}
			}
		});

		setLayout(null);

		lblNbEtoiles = new JLabel("0/12");
		lblNbEtoiles.setForeground(new Color(255, 255, 255));
		lblNbEtoiles.setFont(new Font("Arial Black", Font.PLAIN, 25));
		lblNbEtoiles.setBounds(1150, 25, 65, 46);
		add(lblNbEtoiles);

		lblImageEtoiles = new JLabel("New label");
		lblImageEtoiles.setBounds(1219, 25, 46, 46);
		iconeEtoile = new ImageIcon(OutilsImage.lireImageEtRedimensionner("star.png", 46, 46));
		lblImageEtoiles.setIcon(iconeEtoile);
		add(lblImageEtoiles);

		btnReturn = new JButton("");
		btnReturn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				firePropertyChange("menuAccueil", 1, -1);
			}
		});
		btnReturn.setBounds(40, 25, 45, 45);
		iconeReturn = new ImageIcon(OutilsImage.lireImageEtRedimensionner("return.png", 46, 46));
		btnReturn.setIcon(iconeReturn);
		btnReturn.setBackground(new Color(0, 0, 0, 0));
		btnReturn.setOpaque(false);
		btnReturn.setBorder(null);
		add(btnReturn);

		// JButton btnCircuit = new JButton("Circuit");
		// btnCircuit.addMouseListener(new MouseAdapter() {
		// @Override
		// public void mousePressed(MouseEvent e) {
		// pcs.firePropertyChange("circuit",1,-1);
		// }
		// });
		// btnCircuit.setBounds(espacementHorizontalRectangle+50,
		// espacementVerticalRectangle, 89, 23);
		// add(btnCircuit);
		//
		// JButton btnCurling = new JButton("Curling");
		// btnCurling.addMouseListener(new MouseAdapter() {
		// @Override
		// public void mousePressed(MouseEvent e) {
		// pcs.firePropertyChange("curling",1,-1);
		// }
		// });
		// btnCurling.setBounds(2*espacementHorizontalRectangle+largeurDuRectangle-50,
		// espacementVerticalRectangle, 89, 23);
		// add(btnCurling);
		//
		// JButton btnPeche = new JButton("Pêche");
		// btnPeche.addMouseListener(new MouseAdapter() {
		// @Override
		// public void mousePressed(MouseEvent e) {
		// pcs.firePropertyChange("peche",1,-1);
		// }
		// });
		// btnPeche.setBounds(espacementHorizontalRectangle+50,
		// 2*espacementVerticalRectangle+hauteurDuRectangle, 89, 23);
		// add(btnPeche);
		//
		// JButton btnTank = new JButton("Char d'assault");
		// btnTank.addMouseListener(new MouseAdapter() {
		// @Override
		// public void mousePressed(MouseEvent e) {
		// pcs.firePropertyChange("tank",1,-1);
		// }
		// });
		// btnTank.setBounds(2*espacementHorizontalRectangle+largeurDuRectangle-50,
		// 2*espacementVerticalRectangle+hauteurDuRectangle, 89, 23);
		// add(btnTank);

		rectangleCircuit = new RectangleNiveau(largeurDuRectangle, hauteurDuRectangle);
		rectangleCurling = new RectangleNiveau(largeurDuRectangle, hauteurDuRectangle);
		rectanglePeche = new RectangleNiveau(largeurDuRectangle, hauteurDuRectangle);
		rectangleTank = new RectangleNiveau(largeurDuRectangle, hauteurDuRectangle);
		initialiserLesImages();
		addMouseListeners();

	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
				RenderingHints.VALUE_INTERPOLATION_BILINEAR);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING,
				RenderingHints.VALUE_RENDER_QUALITY);
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
				RenderingHints.VALUE_ANTIALIAS_ON);

		if (premiereFois) {

			largeur = getWidth();
			hauteur = getHeight();

			rectangleCircuit.setPosition(espacementHorizontalRectangle + 50, espacementVerticalRectangle);
			rectangleCurling.setPosition(2 * espacementHorizontalRectangle + largeurDuRectangle - 50,
					espacementVerticalRectangle);
			rectanglePeche.setPosition(espacementHorizontalRectangle + 50,
					2 * espacementVerticalRectangle + hauteurDuRectangle);
			rectangleTank.setPosition(2 * espacementHorizontalRectangle + largeurDuRectangle - 50,
					2 * espacementVerticalRectangle + hauteurDuRectangle);

			rectangleCircuit.creationDeLaGeometrie();
			rectangleCurling.creationDeLaGeometrie();
			rectanglePeche.creationDeLaGeometrie();
			rectangleTank.creationDeLaGeometrie();
			premiereFois = false;
		}
		g2d.drawImage(imageCircuit, espacementHorizontalRectangle + 50, espacementVerticalRectangle, null);
		g2d.drawImage(imageCurling, 2 * espacementHorizontalRectangle + largeurDuRectangle - 50,
				espacementVerticalRectangle, null);
		g2d.drawImage(imagePeche, espacementHorizontalRectangle + 50,
				2 * espacementVerticalRectangle + hauteurDuRectangle, null);
		g2d.drawImage(imageTank, 2 * espacementHorizontalRectangle + largeurDuRectangle - 50,
				2 * espacementVerticalRectangle + hauteurDuRectangle, null);

	}

	public int getNbEtoiles() {
		return nbEtoiles;
	}

	public void setNbEtoiles(int nbEtoiles) {
		this.nbEtoiles = nbEtoiles;
		this.lblNbEtoiles.setText(this.nbEtoiles + "/12");
	}

	public void initialiserLesImages() {
		imageTankNonSelectionne = OutilsImage.lireImage("selecteur_de_niveau/tank.png");
		imageTankSelectionne = OutilsImage.lireImage("selecteur_de_niveau/tankselected.png");
		imageLevelLocked = OutilsImage.lireImage("selecteur_de_niveau/lockedlevel.png");
		imageLevelLockedSelected = OutilsImage.lireImage("selecteur_de_niveau/lockedlevelselected.png");

		imageTank = imageTankNonSelectionne;
		imageCircuit = imageLevelLocked;
		imageCurling = imageLevelLocked;
		imagePeche = imageLevelLocked;

	}

	public void addMouseListeners() {
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (rectangleCircuit.contient(e.getX(), e.getY())) {
					JOptionPane.showMessageDialog(null, "Oops.. On dirait que vous n'avez pas assez d'étoiles ou" + "\n"
							+ "ce niveau n'as pas  implémenté!", "Erreur", JOptionPane.ERROR_MESSAGE);
				}
				if (rectangleCurling.contient(e.getX(), e.getY())) {
					JOptionPane.showMessageDialog(null, "Oops.. On dirait que vous n'avez pas assez d'étoiles ou" + "\n"
							+ "ce niveau n'as pas été implémenté!", "Erreur", JOptionPane.ERROR_MESSAGE);
				}
				if (rectanglePeche.contient(e.getX(), e.getY())) {
					JOptionPane.showMessageDialog(null, "Oops.. On dirait que vous n'avez pas assez d'étoiles ou" + "\n"
							+ "ce niveau n'as pas été implémenté!", "Erreur", JOptionPane.ERROR_MESSAGE);
				}
				if (rectangleTank.contient(e.getX(), e.getY())) {
					firePropertyChange("tank", 1, -1);
				}
			}
		});
		addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseMoved(MouseEvent e) {
				if (rectangleCircuit.contient(e.getX(), e.getY())) {
					if (imageCircuit.equals(imageLevelLocked)) {
						imageCircuit = imageLevelLockedSelected;
						repaint();
					} else {
						// a faire
					}
				} else {
					if (imageCircuit.equals(imageLevelLockedSelected)) {
						imageCircuit = imageLevelLocked;
						repaint();
					}
				}
				if (rectangleCurling.contient(e.getX(), e.getY())) {
					if (imageCurling.equals(imageLevelLocked)) {
						imageCurling = imageLevelLockedSelected;
						repaint();
					} else {
						// a faire
					}
				} else {
					if (imageCurling.equals(imageLevelLockedSelected)) {
						imageCurling = imageLevelLocked;
						repaint();
					}
				}

				if (rectanglePeche.contient(e.getX(), e.getY())) {
					if (imagePeche.equals(imageLevelLocked)) {
						imagePeche = imageLevelLockedSelected;
						repaint();
					} else {
						// a faire
					}
				} else {
					if (imagePeche.equals(imageLevelLockedSelected)) {
						imagePeche = imageLevelLocked;
						repaint();
					}
				}

				if (rectangleTank.contient(e.getX(), e.getY())) {
					if (imageTank.equals(imageLevelLocked)) {
						imageTank = imageLevelLockedSelected;
						repaint();
					} else {
						imageTank = imageTankSelectionne;
						repaint();
					}
				} else {
					imageTank = imageTankNonSelectionne;
					repaint();
				}
			}
		});
	}
}
