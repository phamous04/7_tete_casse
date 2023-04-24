package menus;

import java.awt.Color;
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

/**
 * Classe représentant l'interface de fin des jeux.
 * 
 * @author Tin Pham
 * @author Liangchen Liu
 */
public class MenuFinJeu extends JFrame {
	private JPanel contentPane;

	private ImageIcon iconeReturn;
	private ImageIcon iconeReinitialiser;
	private ImageIcon iconeFleche;
	private ImageIcon iconeEtoile;
	private JButton btnReturn;
	private JButton btnRecommencer;
	private JButton btnSuivant;
	private JLabel lblEtoile1;
	private JLabel lblEtoile2;
	private JLabel lblEtoile3;
	private JLabel lblTemps1;
	private JLabel lblTemps2;
	private JLabel lblTemps3;

	private DonnesEtoiles donnesEtoiles;

	private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
	private JLabel lblVictoireOuDefaite;
	private JLabel lblLent;

	/**
	 * Constructeur de la scène.
	 */
	// Tin Pham
	public MenuFinJeu() {
		setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		setBounds(100, 100, 875, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		btnReturn = new JButton("");
		btnReturn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				retour();

			}
		});
		btnReturn.setBounds(165, 322, 45, 45);
		iconeReturn = new ImageIcon(OutilsImage.lireImageEtRedimensionner("returndark.png", 46, 46));
		btnReturn.setIcon(iconeReturn);
		btnReturn.setBackground(new Color(0, 0, 0, 0));
		btnReturn.setOpaque(false);
		btnReturn.setBorder(null);
		getContentPane().add(btnReturn);

		btnRecommencer = new JButton("");
		btnRecommencer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				recommencer();
			}
		});
		btnRecommencer.setBounds(405, 322, 45, 45);
		iconeReinitialiser = new ImageIcon(OutilsImage.lireImageEtRedimensionner("reinitialiser.png", 45, 45));
		btnRecommencer.setIcon(iconeReinitialiser);
		btnRecommencer.setBackground(new Color(0, 0, 0, 0));
		btnRecommencer.setOpaque(false);
		btnRecommencer.setBorder(null);
		getContentPane().add(btnRecommencer);

		btnSuivant = new JButton("");
		btnSuivant.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				suivant();
			}
		});
		btnSuivant.setBounds(645, 322, 45, 45);
		iconeFleche = new ImageIcon(OutilsImage.lireImageEtRedimensionner("Flèche.png", 45, 45));
		btnSuivant.setIcon(iconeFleche);
		btnSuivant.setBackground(new Color(0, 0, 0, 0));
		btnSuivant.setOpaque(false);
		btnSuivant.setBorder(null);
		getContentPane().add(btnSuivant);

		lblEtoile1 = new JLabel("");
		lblEtoile1.setBounds(280, 113, 45, 45);
		iconeEtoile = new ImageIcon(OutilsImage.lireImageEtRedimensionner("star.png", 45, 45));
		lblEtoile1.setIcon(iconeEtoile);
		getContentPane().add(lblEtoile1);

		lblEtoile2 = new JLabel("");
		lblEtoile2.setBounds(405, 113, 45, 45);
		lblEtoile2.setIcon(iconeEtoile);
		getContentPane().add(lblEtoile2);

		lblEtoile3 = new JLabel("");
		lblEtoile3.setBounds(530, 113, 45, 45);
		lblEtoile3.setIcon(iconeEtoile);
		getContentPane().add(lblEtoile3);

		lblTemps1 = new JLabel();
		lblTemps1.setBounds(280, 184, 46, 14);
		lblTemps1.setText("< 3:00");
		getContentPane().add(lblTemps1);

		lblTemps2 = new JLabel();
		lblTemps2.setBounds(404, 184, 46, 14);
		lblTemps2.setText("< 2:00");
		getContentPane().add(lblTemps2);

		lblTemps3 = new JLabel("< 1:00");
		lblTemps3.setBounds(529, 184, 46, 14);
		lblTemps3.setText("< 1:00");
		getContentPane().add(lblTemps3);

		lblVictoireOuDefaite = new JLabel("");
		lblVictoireOuDefaite.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblVictoireOuDefaite.setHorizontalAlignment(SwingConstants.CENTER);
		lblVictoireOuDefaite.setBounds(280, 11, 295, 91);
		contentPane.add(lblVictoireOuDefaite);

		lblLent = new JLabel("juste un peu lent...");
		lblLent.setHorizontalAlignment(SwingConstants.CENTER);
		lblLent.setBounds(280, 104, 295, 22);
		lblLent.setVisible(false);
		contentPane.add(lblLent);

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
						lblEtoile1.setVisible(false);
						lblEtoile2.setVisible(false);
						lblEtoile3.setVisible(false);

						break;

					case 1:
						lblEtoile2.setVisible(false);
						lblEtoile3.setVisible(false);

						break;

					case 2:
						lblEtoile3.setVisible(false);
						break;

				}

				break;

			case 2:
				int nbEtoilesCurling = donnesEtoiles.getNbEtoilesCurling();

				switch (nbEtoilesCurling) {
					case 0:
						lblEtoile1.setVisible(false);
						lblEtoile2.setVisible(false);
						lblEtoile3.setVisible(false);

						break;
					case 1:
						lblEtoile2.setVisible(false);
						lblEtoile3.setVisible(false);

						break;

					case 2:
						lblEtoile3.setVisible(false);
						break;

				}

				break;

			case 3:
				int nbEtoilesPeche = donnesEtoiles.getNbEtoilesPeche();

				switch (nbEtoilesPeche) {
					case 0:
						lblEtoile1.setVisible(false);
						lblEtoile2.setVisible(false);
						lblEtoile3.setVisible(false);

						break;
					case 1:
						lblEtoile2.setVisible(false);
						lblEtoile3.setVisible(false);

						break;

					case 2:
						lblEtoile3.setVisible(false);
						break;

				}

				break;

			case 4:
				int nbEtoilesTank = donnesEtoiles.getNbEtoilesTank();

				switch (nbEtoilesTank) {
					case 0:
						lblEtoile1.setVisible(false);
						lblEtoile2.setVisible(false);
						lblEtoile3.setVisible(false);

						break;
					case 1:
						lblEtoile2.setVisible(false);
						lblEtoile3.setVisible(false);

						break;

					case 2:
						lblEtoile3.setVisible(false);
						break;

				}

				break;

		}

	}

	public JLabel getLblVictoireOuDefaite() {
		return lblVictoireOuDefaite;
	}

	public void setLblVictoireOuDefaite(JLabel lblVictoireOuDefaite) {
		this.lblVictoireOuDefaite = lblVictoireOuDefaite;
	}

	public JLabel getLblLent() {
		return lblLent;
	}

	public void setLblLent(JLabel lblLent) {
		this.lblLent = lblLent;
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
}// Fin classe
