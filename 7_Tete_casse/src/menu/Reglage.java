package menu;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JSplitPane;
import javax.swing.JSlider;
import javax.swing.JCheckBox;
import javax.swing.JFrame;

import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.awt.event.ActionEvent;

public class Reglage extends JPanel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JSlider sldMaitre;
	private JSlider sldAmbient;
	private JSlider sldProjectile;
	private JSlider sldMusique;
	private JCheckBox chckbxModeTriche;
	private JLabel lblNiveauMaitre;
	private JLabel lblNiveauProjectile;
	private JLabel lblNiveauAmbient;
	private JLabel lblNiveauMusique;
	private JLabel lblTitreMaitre;
	private JLabel lblTitreProjectile;
	private JLabel lblTitreAmbients;
	private JLabel lblTitreMusique;
	private JButton btnRetour;
	private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

	/**
	 * Classe qui créer un menu des réglages
	 * @author Jason Yin
	 */
	
	public void addPropertyChangeListener(PropertyChangeListener listener) {
		pcs.addPropertyChangeListener(listener);
	}
	
	public Reglage() {
		
		setBounds(0, 0, 1300, 700);
		setLayout(null);
		
		
		sldMaitre = new JSlider();
		sldMaitre.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblNiveauMaitre.setText(sldMaitre.getValue()+"");
			}
		});
		sldMaitre.setBounds(130, 100, 900, 60);
		add(sldMaitre);
		
		sldAmbient = new JSlider();
		sldAmbient.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblNiveauAmbient.setText(sldAmbient.getValue()+"");
			}
		});
		sldAmbient.setBounds(130, 300, 900, 60);
		add(sldAmbient);
		
		sldProjectile = new JSlider();
		sldProjectile.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblNiveauProjectile.setText(sldProjectile.getValue()+"");
			}
		});
		sldProjectile.setBounds(130, 200, 900, 60);
		add(sldProjectile);
		
		sldMusique = new JSlider();
		sldMusique.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblNiveauMusique.setText(sldMusique.getValue()+"");
			}
		});
		sldMusique.setBounds(130, 400, 900, 60);
		add(sldMusique);
		
		chckbxModeTriche = new JCheckBox("Activer le mode triche (professeur)");
		chckbxModeTriche.setFont(new Font("Tahoma", Font.PLAIN, 20));
		chckbxModeTriche.setBounds(450, 550, 340, 40);
		add(chckbxModeTriche);
		
		lblNiveauMaitre = new JLabel(sldMaitre.getValue()+"");
		lblNiveauMaitre.setBounds(1042, 124, 56, 16);
		add(lblNiveauMaitre);
		
		lblNiveauProjectile = new JLabel(sldProjectile.getValue()+"");
		lblNiveauProjectile.setBounds(1042, 218, 56, 16);
		add(lblNiveauProjectile);
		
		lblNiveauAmbient = new JLabel(sldAmbient.getValue()+"");
		lblNiveauAmbient.setBounds(1042, 318, 56, 16);
		add(lblNiveauAmbient);
		
		lblNiveauMusique = new JLabel(sldMusique.getValue()+"");
		lblNiveauMusique.setBounds(1042, 421, 56, 16);
		add(lblNiveauMusique);
		
		lblTitreMaitre = new JLabel("Volume maître");
		lblTitreMaitre.setBounds(536, 71, 96, 16);
		add(lblTitreMaitre);
		
		lblTitreProjectile = new JLabel("Volume des projectiles");
		lblTitreProjectile.setBounds(512, 171, 135, 16);
		add(lblTitreProjectile);
		
		lblTitreAmbients = new JLabel("Volume des sons ambients");
		lblTitreAmbients.setBounds(487, 271, 160, 16);
		add(lblTitreAmbients);
		
		lblTitreMusique = new JLabel("Volume de la musique");
		lblTitreMusique.setBounds(512, 373, 135, 16);
		add(lblTitreMusique);
		
		
		
		btnRetour = new JButton("Retour");
		btnRetour.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("AlloRegle");
				pcs.firePropertyChange("retourMenuPrin",null,null);
			}
		});
		btnRetour.setBounds(35, 37, 85, 21);
		add(btnRetour);
		this.setVisible(false);
		
	}
}
