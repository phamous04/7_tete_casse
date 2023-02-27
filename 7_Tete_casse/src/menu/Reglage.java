package menu;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JSplitPane;
import javax.swing.JSlider;
import javax.swing.JCheckBox;
import javax.swing.JFrame;

import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.File;
import java.awt.event.ActionEvent;
import javax.swing.JToggleButton;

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
	private Clip leClipMusique=null;
	private Clip leClipAmbient=null;
	private Clip leClipProjectile=null;
	
	private final String NOM_FICHIER_MUSIQUE = "musique.wav"; 
	private final String NOM_FICHIER_AMBIENT = "ambient.wav";
	private final String NOM_FICHIER_PROJECTILE = "projectile.wav";
	private AudioInputStream audioStr;
	private	String pathDeFichierMusique=null;
	private	String pathDeFichierAmbient=null;
	private	String pathDeFichierProjectile=null;
	private File objetFichier=null;
	private double volumeEntre0Et1= 1.0;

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
				//if(sldMusique.getValue()==0) modifierVolume(0);
				//modifierVolume((sldMusique.getValue()/100)+0.15);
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
				pcs.firePropertyChange("retourMenuPrin",null,null);
			}
		});
		btnRetour.setBounds(35, 37, 85, 21);
		add(btnRetour);
		
		JButton btnMusiqueTest = new JButton("MusiqueTest");
		btnMusiqueTest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (leClipMusique!=null) leClipMusique.close();
				chargerMusique();
				leClipMusique.start();
			}
		});
		btnMusiqueTest.setBounds(836, 561, 135, 54);
		add(btnMusiqueTest);
		
		JToggleButton tglbtnAmbientTest = new JToggleButton("Ambient Test");
		tglbtnAmbientTest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (leClipAmbient!=null) leClipAmbient.close();
				chargerAmbient();
				leClipAmbient.start();
				if (leClipAmbient!=null && !tglbtnAmbientTest.isSelected()) leClipAmbient.stop();
			}
		});
		tglbtnAmbientTest.setBounds(981, 564, 115, 21);
		add(tglbtnAmbientTest);
		
		JToggleButton tglbtnProjectileTest = new JToggleButton("Projectile Test");
		tglbtnProjectileTest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (leClipProjectile!=null) leClipProjectile.close();
				chargerProjectile();
				leClipProjectile.start();
				if (leClipProjectile!=null && !tglbtnProjectileTest.isSelected()) leClipProjectile.stop();
			}
		});
		tglbtnProjectileTest.setBounds(981, 595, 115, 21);
		add(tglbtnProjectileTest);
		
		JToggleButton tglbtnMusiqueTest = new JToggleButton("Musique Test");
		tglbtnMusiqueTest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (leClipMusique!=null) leClipMusique.close();
				chargerMusique();
				leClipMusique.start();
				if (leClipMusique!=null && !tglbtnMusiqueTest.isSelected()) leClipMusique.stop();

			}
		});
		tglbtnMusiqueTest.setBounds(981, 533, 115, 21);
		add(tglbtnMusiqueTest);
		this.setVisible(false);
		
	}
	
	private void chargerMusique() {

		try {
			//si ce n'est pas la premiere fois, on evite de reacceder au fichier sur disque (consomme du temps)
			if (audioStr==null) {
				pathDeFichierMusique = getClass().getClassLoader().getResource(NOM_FICHIER_MUSIQUE).getFile();
				objetFichier = new File(pathDeFichierMusique);
				System.out.println("allo");
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Incapable d'ouvrir le fichier de son ");
			e.printStackTrace();
			return;
		}
		try {
			audioStr = AudioSystem.getAudioInputStream(objetFichier);
			leClipMusique = AudioSystem.getClip();
			leClipMusique.open(audioStr);
			
			//ces 2 lignes sont necessaires seulement si on souhaite gerer le volume
			FloatControl volume = (FloatControl) leClipMusique.getControl(FloatControl.Type.MASTER_GAIN);
			volume.setValue(20f* (float) Math.log10((float) volumeEntre0Et1));
			
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Probl�me � la cr�ation du clip (son)! " + NOM_FICHIER_MUSIQUE);
			e.printStackTrace();
			return;
		}

	}// fin methode
	
	private void chargerAmbient() {

		try {
			//si ce n'est pas la premiere fois, on evite de reacceder au fichier sur disque (consomme du temps)
			if (audioStr==null) {
				pathDeFichierAmbient = getClass().getClassLoader().getResource(NOM_FICHIER_AMBIENT).getFile();
				objetFichier = new File(pathDeFichierAmbient);
				System.out.println("allo");
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Incapable d'ouvrir le fichier de son ");
			e.printStackTrace();
			return;
		}
		try {
			audioStr = AudioSystem.getAudioInputStream(objetFichier);
			leClipAmbient = AudioSystem.getClip();
			leClipAmbient.open(audioStr);
			
			//ces 2 lignes sont necessaires seulement si on souhaite gerer le volume
			FloatControl volume = (FloatControl) leClipAmbient.getControl(FloatControl.Type.MASTER_GAIN);
			volume.setValue(20f* (float) Math.log10((float) volumeEntre0Et1));
			
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Probl�me � la cr�ation du clip (son)! " + NOM_FICHIER_MUSIQUE);
			e.printStackTrace();
			return;
		}

	}
	private void chargerProjectile() {

		try {
			//si ce n'est pas la premiere fois, on evite de reacceder au fichier sur disque (consomme du temps)
			if (audioStr==null) {
				pathDeFichierProjectile = getClass().getClassLoader().getResource(NOM_FICHIER_PROJECTILE).getFile();
				objetFichier = new File(pathDeFichierProjectile);
				System.out.println("allo");
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Incapable d'ouvrir le fichier de son ");
			e.printStackTrace();
			return;
		}
		try {
			audioStr = AudioSystem.getAudioInputStream(objetFichier);
			leClipProjectile = AudioSystem.getClip();
			leClipProjectile.open(audioStr);
			
			//ces 2 lignes sont necessaires seulement si on souhaite gerer le volume
			FloatControl volume = (FloatControl) leClipProjectile.getControl(FloatControl.Type.MASTER_GAIN);
			volume.setValue(20f* (float) Math.log10((float) volumeEntre0Et1));
			
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Probl�me � la cr�ation du clip (son)! " + NOM_FICHIER_MUSIQUE);
			e.printStackTrace();
			return;
		}

	}
}
