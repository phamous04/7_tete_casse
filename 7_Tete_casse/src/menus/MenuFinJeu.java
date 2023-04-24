package menus;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import GestionDesFichiers.GestionnaireDesDonnes;
import outils.OutilsImage;
import selecteur_niveau.DonnesEtoiles;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import javax.swing.JList;

/**
 * Classe représentant l'interface de fin des jeux.
 * 
 * @author Tin Pham
 * @author Liangchen Liu
 */
public class MenuFinJeu extends JFrame {
	private VictoireJPanel contentPane;
	private final Color TRANSPARENT_COLOR = new Color(0,0,0,0);

	private ImageIcon iconeReturn;
	private ImageIcon iconeReinitialiser;
	private ImageIcon iconeFleche;
	private ImageIcon iconeEtoile;
	private JButton btnReturn;
	private JButton btnRecommencer;
	private JButton btnSuivant;
	private int largeurBouton =45;
	private DonnesEtoiles donnesEtoiles;

	private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
	private Rectangle dimensions;
	private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
	private JLabel lblMessage;

	/**
	 * Constructeur de la scène.
	 */
	// Tin Pham
	public MenuFinJeu() {
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setUndecorated(true);
		setForeground(new Color(0,0,0,0));
		setBackground(new Color(0,0,0,0));
		dimensions = new Rectangle((int) screenSize.getWidth() / 2 - 875 / 2,
				(int) screenSize.getHeight() / 2 - 700 / 2, 875, 500);
		setBounds(dimensions);
		contentPane = new VictoireJPanel(1);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		

		btnRecommencer = new JButton("");
		btnRecommencer.setToolTipText("Recommencez le jeu");
		btnRecommencer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				recommencer();
			}
		});
		btnRecommencer.setBounds(415, 386, largeurBouton, largeurBouton);
		iconeReinitialiser = new ImageIcon(OutilsImage.lireImageEtRedimensionner("reinitialiser.png", 45, 45));
		btnRecommencer.setIcon(iconeReinitialiser);
		btnRecommencer.setBackground(new Color(0, 0, 0, 0));
		btnRecommencer.setOpaque(false);
		btnRecommencer.setBorder(null);
		getContentPane().add(btnRecommencer);
		
		btnReturn = new JButton("");
		btnReturn.setToolTipText("Retourner au selecteur de niveau");
		btnReturn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				retour();
			}
		});
		btnReturn.setBounds(350, 386, largeurBouton, largeurBouton);
		iconeReturn = new ImageIcon(OutilsImage.lireImageEtRedimensionner("returndark.png", 46, 46));
		btnReturn.setIcon(iconeReturn);
		btnReturn.setBackground(new Color(0, 0, 0, 0));
		btnReturn.setOpaque(false);
		btnReturn.setBorder(null);
		getContentPane().add(btnReturn);
		
		btnSuivant = new JButton("");
		btnSuivant.setToolTipText("Niveau suivant");
		btnSuivant.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				suivant();
			}
		});
		btnSuivant.setBounds(480, 386, largeurBouton, largeurBouton);
		iconeFleche = new ImageIcon(OutilsImage.lireImageEtRedimensionner("Flèche.png", 45, 45));
		btnSuivant.setIcon(iconeFleche);
		btnSuivant.setBackground(new Color(0, 0, 0, 0));
		btnSuivant.setOpaque(false);
		btnSuivant.setBorder(null);
		getContentPane().add(btnSuivant);
		iconeEtoile = new ImageIcon(OutilsImage.lireImageEtRedimensionner("star.png", 45, 45));
		
		lblMessage = new JLabel("");
		lblMessage.setHorizontalAlignment(SwingConstants.CENTER);
		lblMessage.setBounds(243, 350, 397, 14);
		contentPane.add(lblMessage);

	}// Fin constructeur

	/**
	 * Méthode qui permet de retourner au sélecteur de niveaux.
	 */
	// Liangchen Liu
	private void retour() {
		pcs.firePropertyChange("return", -1, 1);

	}

	/**
	 * Méthode qui permet de recommencer le jeu.
	 */
	// Liangchen Liu
	private void recommencer() {
		pcs.firePropertyChange("recommencer", -1, 1);

	}

	/**
	 * Méthode qui permet de passer au niveau suivant.
	 */
	// Liangchen Liu
	private void suivant() {
		pcs.firePropertyChange("suivant", -1, 1);

	}

	/**
	 * Méthode qui permet de mettre à jour les étoiles affichées.
	 * 
	 * @param niveau  Le niveau du jeu.
	 */
	// Liangchen Liu
	public void majEtoilesAffiches(int niveau) {
		donnesEtoiles = GestionnaireDesDonnes.getInstance().getDonnesEtoiles();
		switch (niveau) {
			case 1:
				int nbEtoilesCircuit = donnesEtoiles.getNbEtoilesCircuit();

				switch (nbEtoilesCircuit) {
					case 0:
						contentPane.setNbEtoiles(0);
						break;

					case 1:
						contentPane.setNbEtoiles(1);

						break;

					case 2:
						contentPane.setNbEtoiles(2);
						break;
					
					case 3:
						contentPane.setNbEtoiles(3);
						break;
				}

				break;

			case 2:
				int nbEtoilesCurling = donnesEtoiles.getNbEtoilesCurling();

				switch (nbEtoilesCurling) {
					case 0:
						contentPane.setNbEtoiles(1);

						break;
					case 1:
						contentPane.setNbEtoiles(1);

						break;

					case 2:
						contentPane.setNbEtoiles(2);
						break;
					
					case 3:
						contentPane.setNbEtoiles(3);
						break;
				}

				break;

			case 3:
				int nbEtoilesPeche = donnesEtoiles.getNbEtoilesPeche();

				switch (nbEtoilesPeche) {
					case 0:
						contentPane.setNbEtoiles(1);

						break;
					case 1:
						contentPane.setNbEtoiles(1);

						break;

					case 2:
						contentPane.setNbEtoiles(2);
						break;
					
					case 3:
						contentPane.setNbEtoiles(3);
						break;
				}

				break;

			case 4:
				int nbEtoilesTank = donnesEtoiles.getNbEtoilesTank();

				switch (nbEtoilesTank) {
					case 0:
						contentPane.setNbEtoiles(1);

						break;
					case 1:
						contentPane.setNbEtoiles(1);

						break;

					case 2:
						contentPane.setNbEtoiles(2);
						break;
					
					case 3:
						contentPane.setNbEtoiles(3);
						break;
				}
				break;
		}
		contentPane.repaint();
	}

	public JButton getBtnSuivant() {
		return btnSuivant;
	}

	public void setBtnSuivant(JButton btnSuivant) {
		this.btnSuivant = btnSuivant;
	}

	/**
	 * Support du PropertyChangeListener
	 * 
	 * @param listener Écouteur
	 */
	// Liangchen Liu
	public void addPropertyChangeListener(PropertyChangeListener listener) {
		this.pcs.addPropertyChangeListener(listener);

	}

	public JLabel getMessageLabel() {
		return lblMessage;
	}
	
}// Fin classe
