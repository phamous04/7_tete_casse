package parametres;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JToggleButton;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import GestionDesFichiers.GestionnaireDesDonnes;

/**
 * Classe qui affiche et effectue les méthodes liées au volume des différents
 * sons et le mode triche
 * 
 * @author Jason Yin
 * @author Liangchen Liu
 *
 */

public class Parametres extends JPanel {

	/** Les instructions lié à la touche "p" du clavier */
	private String instructions = "- Cliquer sur les 3 boutons de musique pour jouer 3 clip audio différent en simultanée (possède des bugs) \n"
			+ "- Les trois sons fonctionnent lorsque l'utilisateur n'est pas dans le menu paramètres";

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
	private Clip leClipMusique = null;
	private Clip leClipAmbient = null;
	private Clip leClipProjectile = null;

	private final String NOM_FICHIER_MUSIQUE = "musique.wav";
	private AudioInputStream audioStrMus;
	private String pathDeFichierMusique = null;
	private File objetFichier = null;
	private double volumeEntre0Et1 = 1.0;

	
	private JButton btnMusiqueTest;
	private JToggleButton tglbtnMusiqueTest;

	/**
	 * Crée le panneau des paramètres
	 */
	// Jason Yin
	public Parametres() {
		instProf();

		setBounds(0, 0, 1300, 700);
		setLayout(null);

		sldMusique = new JSlider();
		sldMusique.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblNiveauMusique.setText(sldMusique.getValue() + "");
				volumeSldMusique();

			}
		});
		sldMusique.setBounds(130, 400, 900, 60);
		add(sldMusique);

		chckbxModeTriche = new JCheckBox("Activer le mode triche (professeur)");
		chckbxModeTriche.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (chckbxModeTriche.isSelected()) {
					GestionnaireDesDonnes.getInstance().getDonnesEtoiles().setNbEtoilesCircuit(3);
					GestionnaireDesDonnes.getInstance().getDonnesEtoiles().setNbEtoilesCurling(3);
					GestionnaireDesDonnes.getInstance().getDonnesEtoiles().setNbEtoilesPeche(3);
					GestionnaireDesDonnes.getInstance().getDonnesEtoiles().setNbEtoilesTank(3);
					GestionnaireDesDonnes.getInstance().getDonnesCurling().setModeTriche(true);

				} else {
					GestionnaireDesDonnes.getInstance().getDonnesEtoiles().setNbEtoilesCircuit(0);
					GestionnaireDesDonnes.getInstance().getDonnesEtoiles().setNbEtoilesCurling(0);
					GestionnaireDesDonnes.getInstance().getDonnesEtoiles().setNbEtoilesPeche(0);
					GestionnaireDesDonnes.getInstance().getDonnesEtoiles().setNbEtoilesTank(0);
					GestionnaireDesDonnes.getInstance().getDonnesCurling().setModeTriche(false);
					
				}
			}
		});
		chckbxModeTriche.setFont(new Font("Tahoma", Font.PLAIN, 20));
		chckbxModeTriche.setBounds(450, 550, 340, 40);
		add(chckbxModeTriche);

		lblNiveauMusique = new JLabel(sldMusique.getValue() + "");
		lblNiveauMusique.setBounds(1042, 421, 56, 16);
		add(lblNiveauMusique);


		lblTitreMusique = new JLabel("Volume de la musique");
		lblTitreMusique.setBounds(512, 373, 135, 16);
		add(lblTitreMusique);

		btnRetour = new JButton("Retour");
		btnRetour.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				firePropertyChange("menuAccueil", 1, -1);
			}
		});
		btnRetour.setBounds(35, 37, 85, 21);
		add(btnRetour);

		btnMusiqueTest = new JButton("MusiqueTest");
		btnMusiqueTest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (leClipMusique != null)
					leClipMusique.close();
				chargerMusique();
				leClipMusique.start();
			}
		});
		btnMusiqueTest.setBounds(836, 561, 135, 54);
		add(btnMusiqueTest);

		tglbtnMusiqueTest = new JToggleButton("Musique Test");
		tglbtnMusiqueTest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (leClipMusique != null)
					leClipMusique.close();
				chargerMusique();
				leClipMusique.start();
				if (leClipMusique != null && !tglbtnMusiqueTest.isSelected())
					leClipMusique.stop();

			}// fin if
		});
		tglbtnMusiqueTest.setBounds(981, 533, 115, 21);
		add(tglbtnMusiqueTest);
		this.setVisible(false);

	}// fin constructeur

	/**
	 * Modifie le volume de la musique
	 */
	// Liangchen Liu
	private void volumeSldMusique() {
		float valeurEntre0Et1 = (float) sldMusique.getValue() / 100;
		modifierVolume(valeurEntre0Et1, leClipMusique);

	}

	/**
	 * Modifie le volume des sons ambients
	 */
	// Liangchen Liu
	private void volumeSldAmbient() {
		float valeurEntre0Et1 = (float) sldAmbient.getValue() / 100;
		modifierVolume(valeurEntre0Et1, leClipAmbient);

	}

	/**
	 * Modifie le volume des projectiles
	 */
	// Liangchen Liu
	private void volumeSldProjectile() {
		float valeurEntre0Et1 = (float) sldProjectile.getValue() / 100;
		modifierVolume(valeurEntre0Et1, leClipProjectile);

	}

	/**
	 * Modifie le volume de tous les sons
	 */
	// Liangchen Liu
	private void volumeSldMaitre() {
		float valeurEntre0Et1P = (float) sldProjectile.getValue() / 100;
		float valeurEntre0Et1A = (float) sldAmbient.getValue() / 100;
		float valeurEntre0Et1M = (float) sldMusique.getValue() / 100;

		modifierVolume(valeurEntre0Et1P, leClipProjectile);
		modifierVolume(valeurEntre0Et1M, leClipMusique);
		modifierVolume(valeurEntre0Et1A, leClipAmbient);

	}

	/**
	 * Pour la gestion du volume si d�sire
	 * 
	 * @param valeurEntre0Et1 valeur du volume, 1=volume original du son 0=aucun
	 *                        volume
	 */
	// Caroline Houle
	private void modifierVolume(double valeurEntre0Et1, Clip leClip) {
		this.volumeEntre0Et1 = valeurEntre0Et1;
		if (leClip != null && leClip.isRunning()) {
			FloatControl volume = (FloatControl) leClip.getControl(FloatControl.Type.MASTER_GAIN);
			volume.setValue(20f * (float) Math.log10((float) valeurEntre0Et1));

		}
	}

	/**
	 * Méthode pour faire apparaitre les instructions pour le professeur
	 */
	// Liangchen Liu
	private void instProf() {
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_P) {
					JOptionPane.showMessageDialog(null, instructions, "Fonctionnalités présentes",
							JOptionPane.INFORMATION_MESSAGE);
					requestFocusInWindow();
				} // fin if
			}// fin méthode

		});// fin listener
	}// fin méthode

	/**
	 * Méthode qui charge la musique(à complété)
	 */
	// Jason Yin
	private void chargerMusique() {

		try {
			// si ce n'est pas la premiere fois, on evite de reacceder au fichier sur disque
			// (consomme du temps)
			if (audioStrMus == null) {
				pathDeFichierMusique = getClass().getClassLoader().getResource(NOM_FICHIER_MUSIQUE).getFile();
				objetFichier = new File(pathDeFichierMusique);
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Incapable d'ouvrir le fichier de son ");
			e.printStackTrace();
			return;
		} // fin try/catch
		try {
			audioStrMus = AudioSystem.getAudioInputStream(objetFichier);
			leClipMusique = AudioSystem.getClip();
			leClipMusique.open(audioStrMus);

			// ces 2 lignes sont necessaires seulement si on souhaite gerer le volume
			FloatControl volume = (FloatControl) leClipMusique.getControl(FloatControl.Type.MASTER_GAIN);
			volume.setValue(20f * (float) Math.log10((float) volumeEntre0Et1));

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Probl�me � la cr�ation du clip (son)! " + NOM_FICHIER_MUSIQUE);
			e.printStackTrace();
			return;
		} // fin try/catch

	}// fin methode

}// fin classe
