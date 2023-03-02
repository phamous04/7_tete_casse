package menus;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import outils.OutilsImage;

import javax.swing.JSeparator;
import java.awt.Color;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Classe représentant l'interface principale des jeux.
 * 
 * @author Liangchen Liu
 */
public class InterfaceTank extends JPanel {

	private static final long serialVersionUID = 1L;
	private ImageIcon iconeReturn;
	private ImageIcon iconeSauvegarder;
	private ImageIcon iconeInformations;
	private ImageIcon iconeAide;
	private ImageIcon iconeReinitialiser;
	private ImageIcon iconeExProf;
	private ImageIcon iconeProchImg;
	private JSeparator separatorVerticale;
	private JSeparator separatorHoriontale;
	private JButton btnReturn;
	private JButton btnProchImg;
	private JButton btnExProf;
	private JButton btnReinitialiser;
	private JButton btnAide;
	private JButton btnInformations;
	private JButton btnSauvegarder;


	/** Le support pour lancer des evenements de type PropertyChange */
	private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

	/**
	 * La methode qui permettra de s'ajouter en tant qu'ecouteur
	 */
	public void addPropertyChangeListener(PropertyChangeListener listener) {
		pcs.addPropertyChangeListener(listener);
	}

	/**
	 * Constructeur de la scène
	 */
	public InterfaceTank() {
		setLayout(null);

		separatorVerticale = new JSeparator();
		separatorVerticale.setForeground(Color.BLACK);
		separatorVerticale.setOrientation(SwingConstants.VERTICAL);
		separatorVerticale.setBackground(Color.BLACK);
		separatorVerticale.setBounds(1125, 0, 2, 711);
		add(separatorVerticale);

		separatorHoriontale = new JSeparator();
		separatorHoriontale.setBackground(Color.BLACK);
		separatorHoriontale.setForeground(Color.BLACK);
		separatorHoriontale.setBounds(0, 559, 1127, 2);
		add(separatorHoriontale);

		btnReturn = new JButton("");
		btnReturn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pcs.firePropertyChange("selecNiveau", -1, 1);
			}//fin méthode
		});//fin listener

		btnReturn.setBounds(40, 25, 45, 45);
		iconeReturn = new ImageIcon(OutilsImage.lireImageEtRedimensionner("return.png", 46, 46));
		btnReturn.setIcon(iconeReturn);
		btnReturn.setBackground(new Color(0, 0, 0, 0));
		btnReturn.setOpaque(false);
		btnReturn.setBorder(null);
		add(btnReturn);

		btnSauvegarder = new JButton("");
		btnSauvegarder.setBounds(40, 81, 45, 45);
		iconeSauvegarder = new ImageIcon(OutilsImage.lireImageEtRedimensionner("sauvegarde_icone.png", 46, 46));
		btnSauvegarder.setIcon(iconeSauvegarder);
		btnSauvegarder.setBackground(new Color(0, 0, 0, 0));
		btnSauvegarder.setOpaque(false);
		btnSauvegarder.setBorder(null);
		add(btnSauvegarder);

		btnInformations = new JButton("");
		btnInformations.setBorder(null);
		iconeInformations = new ImageIcon(OutilsImage.lireImageEtRedimensionner("information.png", 46, 46));
		btnInformations.setIcon(iconeInformations);
		btnInformations.setBounds(40, 137, 45, 45);
		btnInformations.setOpaque(false);
		btnInformations.setBackground(new Color(0, 0, 0, 0));
		add(btnInformations);

		btnAide = new JButton("");
		btnAide.setBorder(null);
		iconeAide = new ImageIcon(OutilsImage.lireImageEtRedimensionner("aide.png", 46, 46));
		btnAide.setIcon(iconeAide);
		btnAide.setBackground(new Color(0, 0, 0, 0));
		btnAide.setOpaque(false);
		btnAide.setBounds(40, 503, 45, 45);
		add(btnAide);

		btnReinitialiser = new JButton("");
		btnReinitialiser.setBorder(null);
		iconeReinitialiser = new ImageIcon(OutilsImage.lireImageEtRedimensionner("reinitialiser.png", 46, 46));
		btnReinitialiser.setIcon(iconeReinitialiser);
		btnReinitialiser.setBackground(new Color(0, 0, 0, 0));
		btnReinitialiser.setOpaque(false);
		btnReinitialiser.setBounds(95, 503, 45, 45);
		add(btnReinitialiser);

		btnExProf = new JButton("");
		btnExProf.setBounds(150, 503, 45, 45);
		iconeExProf = new ImageIcon(OutilsImage.lireImageEtRedimensionner("professeur.png", 60, 60));
		btnExProf.setIcon(iconeExProf);
		btnExProf.setBackground(new Color(0, 0, 0, 0));
		btnExProf.setOpaque(false);
		btnExProf.setBorder(null);
		add(btnExProf);

		btnProchImg = new JButton("");
		btnProchImg.setBorder(null);
		iconeProchImg = new ImageIcon(OutilsImage.lireImageEtRedimensionner("proch_img.png", 46, 46));
		btnProchImg.setIcon(iconeProchImg);
		btnProchImg.setBackground(new Color(0, 0, 0, 0));
		btnProchImg.setOpaque(false);
		btnProchImg.setBounds(205, 503, 45, 45);
		add(btnProchImg);
		
	}// fin constructeur
	
}// fin classe
