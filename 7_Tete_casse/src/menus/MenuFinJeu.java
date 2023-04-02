package menus;

import javax.swing.JPanel;

import outils.OutilsImage;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;

/**
 * Classe représentant l'interface de fin des jeux.
 * 
 * @author Tin Pham
 * 
 *
 */
public class MenuFinJeu extends JPanel {
	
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
	private JLabel lblTemps1_1;
	private JLabel lblTemps1_2;

	/**
	 * Constructeur de la scène.
	 */
	public MenuFinJeu() {
		setLayout(null);
		
		btnReturn = new JButton("");
		btnReturn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnReturn.setBounds(165, 322, 45, 45);
		iconeReturn = new ImageIcon(OutilsImage.lireImageEtRedimensionner("returndark.png", 46, 46));
		btnReturn.setIcon(iconeReturn);
		btnReturn.setBackground(new Color(0, 0, 0, 0));
		btnReturn.setOpaque(false);
		btnReturn.setBorder(null);
		add(btnReturn);
		
		btnRecommencer = new JButton("");
		btnRecommencer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnRecommencer.setBounds(405, 322, 45, 45);
		iconeReinitialiser = new ImageIcon(OutilsImage.lireImageEtRedimensionner("reinitialiser.png", 45, 45));
		btnRecommencer.setIcon(iconeReinitialiser);
		btnRecommencer.setBackground(new Color(0, 0, 0, 0));
		btnRecommencer.setOpaque(false);
		btnRecommencer.setBorder(null);
		add(btnRecommencer);
		
		btnSuivant = new JButton("");
		btnSuivant.setBounds(645, 322, 45, 45);
		iconeFleche = new ImageIcon(OutilsImage.lireImageEtRedimensionner("Flèche.png", 45, 45));
		btnSuivant.setIcon(iconeFleche);
		btnSuivant.setBackground(new Color(0, 0, 0, 0));
		btnSuivant.setOpaque(false);
		btnSuivant.setBorder(null);
		add(btnSuivant);
		
		lblEtoile1 = new JLabel("");
		lblEtoile1.setBounds(280, 113, 45, 45);
		iconeEtoile = new ImageIcon(OutilsImage.lireImageEtRedimensionner("star.png", 45, 45));
		lblEtoile1.setIcon(iconeEtoile);
		add(lblEtoile1);
		
		lblEtoile2 = new JLabel("");
		lblEtoile2.setBounds(405, 113, 45, 45);
		lblEtoile2.setIcon(iconeEtoile);
		add(lblEtoile2);
		
		lblEtoile3 = new JLabel("");
		lblEtoile3.setBounds(530, 113, 45, 45);
		lblEtoile3.setIcon(iconeEtoile);
		add(lblEtoile3);
		
		lblTemps1 = new JLabel("< 3:00");
		lblTemps1.setBounds(280, 184, 46, 14);
		add(lblTemps1);
		
		lblTemps1_1 = new JLabel("< 2:00");
		lblTemps1_1.setBounds(404, 184, 46, 14);
		add(lblTemps1_1);
		
		lblTemps1_2 = new JLabel("< 1:00");
		lblTemps1_2.setBounds(529, 184, 46, 14);
		add(lblTemps1_2);
		
		
		

	}//Fin constructeur
}//Fin classe
