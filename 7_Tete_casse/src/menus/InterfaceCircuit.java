package menus;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import outils.OutilsImage;

import javax.swing.JSeparator;
import java.awt.Color;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JOptionPane;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import java.awt.event.KeyEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

/**
 * Classe représentant l'interface du jeux des circuits.
 * 
 * @author Liangchen Liu
 */
public class InterfaceCircuit extends JPanel implements Runnable{

	private ImageIcon iconeReturn;
	private ImageIcon iconeSauvegarder;
	private ImageIcon iconeInformations;
	private ImageIcon iconeAide;
	private ImageIcon iconeReinitialiser;
	private ImageIcon iconeExProf;
	private ImageIcon iconeSupprimer;
	private JSeparator separatorVerticale;
	private JSeparator separatorHoriontale;
	private JButton btnSuppComp;
	private JButton btnExProf;
	private JButton btnReinitialiser;
	private JButton btnAide;
	private JButton btnInformations;
	private JButton btnSauvegarder;
	private JButton btnReturn;

	/** Le support pour lancer des evenements de type PropertyChange */
	private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

	/**
	 * La méthode qui permettra de s'ajouter en tant qu'ecouteur
	 */
	public void addPropertyChangeListener(PropertyChangeListener listener) {
		pcs.addPropertyChangeListener(listener);
	}

	/**
	 * Constructeur de la scène
	 */
	public InterfaceCircuit() {
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_P) {
					JOptionPane.showMessageDialog(null, "Vous avez appuyé sur P");

				}
			}
		});
		setLayout(null);

		separatorVerticale = new JSeparator();
		separatorVerticale.setForeground(Color.BLACK);
		separatorVerticale.setOrientation(SwingConstants.VERTICAL);
		separatorVerticale.setBackground(Color.BLACK);
		separatorVerticale.setBounds(1050, 0, 2, 700);
		add(separatorVerticale);

		separatorHoriontale = new JSeparator();
		separatorHoriontale.setBackground(Color.BLACK);
		separatorHoriontale.setForeground(Color.BLACK);
		separatorHoriontale.setBounds(0, 500, 1050, 2);
		add(separatorHoriontale);

		btnReturn = new JButton("");
		btnReturn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pcs.firePropertyChange("selecNiveau", -1, 1);
			}// fin méthode
		});// fin listener

		btnReturn.setBounds(40, 25, 45, 45);
		iconeReturn = new ImageIcon(OutilsImage.lireImageEtRedimensionner("return.png", 46, 46));
		btnReturn.setIcon(iconeReturn);
		btnReturn.setBackground(new Color(0, 0, 0, 0));
		btnReturn.setOpaque(false);
		btnReturn.setBorder(null);
		add(btnReturn);

		btnSauvegarder = new JButton("");
		btnSauvegarder.setBorder(null);
		btnSauvegarder.setBounds(40, 81, 45, 45);
		iconeSauvegarder = new ImageIcon(OutilsImage.lireImageEtRedimensionner("sauvegarde_icone.png", 46, 46));
		btnSauvegarder.setIcon(iconeSauvegarder);
		btnSauvegarder.setBackground(new Color(0, 0, 0, 0));
		btnSauvegarder.setOpaque(false);
		add(btnSauvegarder);

		btnInformations = new JButton("");
		btnInformations.setBorder(null);
		iconeInformations = new ImageIcon(OutilsImage.lireImageEtRedimensionner("information.png", 46, 46));
		btnInformations.setIcon(iconeInformations);
		btnInformations.setBounds(40, 137, 45, 45);
		btnInformations.setBackground(new Color(0, 0, 0, 0));
		btnInformations.setOpaque(false);
		add(btnInformations);

		btnAide = new JButton("");
		btnAide.setBorder(null);
		iconeAide = new ImageIcon(OutilsImage.lireImageEtRedimensionner("aide.png", 46, 46));
		btnAide.setIcon(iconeAide);
		btnAide.setBackground(new Color(0, 0, 0, 0));
		btnAide.setOpaque(false);
		btnAide.setBounds(40, 444, 45, 45);
		add(btnAide);

		btnReinitialiser = new JButton("");
		btnReinitialiser.setBorder(null);
		iconeReinitialiser = new ImageIcon(OutilsImage.lireImageEtRedimensionner("reinitialiser.png", 46, 46));
		btnReinitialiser.setIcon(iconeReinitialiser);
		btnReinitialiser.setBackground(new Color(0, 0, 0, 0));
		btnReinitialiser.setOpaque(false);
		btnReinitialiser.setBounds(95, 444, 45, 45);
		add(btnReinitialiser);

		btnExProf = new JButton("");
		btnExProf.setBounds(150, 444, 45, 45);
		iconeExProf = new ImageIcon(OutilsImage.lireImageEtRedimensionner("professeur.png", 60, 60));
		btnExProf.setIcon(iconeExProf);
		btnExProf.setBackground(new Color(0, 0, 0, 0));
		btnExProf.setOpaque(false);
		btnExProf.setBorder(null);
		add(btnExProf);

		btnSuppComp = new JButton("");
		btnSuppComp.setBorder(null);
		iconeSupprimer = new ImageIcon(OutilsImage.lireImageEtRedimensionner("poubelle.png", 46, 46));
		btnSuppComp.setIcon(iconeSupprimer);
		btnSuppComp.setBackground(new Color(0, 0, 0, 0));
		btnSuppComp.setOpaque(false);
		btnSuppComp.setBounds(205, 444, 45, 45);
		add(btnSuppComp);

	}// fin constructeur


	@Override
	public void run() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'run'");
	}

}// fin classe
