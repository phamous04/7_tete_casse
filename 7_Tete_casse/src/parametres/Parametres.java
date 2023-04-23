package parametres;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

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
	private Clip leClipHogRider = null;

	private final String NOM_FICHIER_MUSIQUE = "musique.wav";
	private final String NOM_FICHIER_AMBIENT = "ambient.wav";
	private final String NOM_FICHIER_PROJECTILE = "projectile.wav";
	private AudioInputStream audioStrMus;
	private AudioInputStream audioStrAmb;
	private AudioInputStream audioStrPro;
	private AudioInputStream audioStrHogRider;
	private String pathDeFichierMusique = null;
	private String pathDeFichierAmbient = null;
	private String pathDeFichierProjectile = null;
	private File objetFichier = null;
	private double volumeEntre0Et1 = 1.0;

	private File fichierSon;
	private JButton btnMusiqueTest;
	private JToggleButton tglbtnMusiqueTest;
	private JToggleButton tglbtnAmbientTest;
	private JToggleButton tglbtnProjectileTest;

	/**
	 * Crée le panneau des paramètres
	 */
	// Jason Yin
	public Parametres() {
		instProf();

		setBounds(0, 0, 1300, 700);
		setLayout(null);

		sldMaitre = new JSlider();
		sldMaitre.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblNiveauMaitre.setText(sldMaitre.getValue() + "");
				volumeSldMaitre();
			}
		});
		sldMaitre.setBounds(130, 100, 900, 60);
		add(sldMaitre);

		sldAmbient = new JSlider();
		sldAmbient.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblNiveauAmbient.setText(sldAmbient.getValue() + "");
				volumeSldAmbient();
			}
		});
		sldAmbient.setBounds(130, 300, 900, 60);
		add(sldAmbient);

		sldProjectile = new JSlider();
		sldProjectile.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblNiveauProjectile.setText(sldProjectile.getValue() + "");
				volumeSldProjectile();

			}
		});
		sldProjectile.setBounds(130, 200, 900, 60);
		add(sldProjectile);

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

		lblNiveauMaitre = new JLabel(sldMaitre.getValue() + "");
		lblNiveauMaitre.setBounds(1042, 124, 56, 16);
		add(lblNiveauMaitre);

		lblNiveauProjectile = new JLabel(sldProjectile.getValue() + "");
		lblNiveauProjectile.setBounds(1042, 218, 56, 16);
		add(lblNiveauProjectile);

		lblNiveauAmbient = new JLabel(sldAmbient.getValue() + "");
		lblNiveauAmbient.setBounds(1042, 318, 56, 16);
		add(lblNiveauAmbient);

		lblNiveauMusique = new JLabel(sldMusique.getValue() + "");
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

		tglbtnAmbientTest = new JToggleButton("Ambient Test");
		tglbtnAmbientTest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (leClipAmbient != null)
					leClipAmbient.close();
				chargerAmbient();
				leClipAmbient.start();
				if (leClipAmbient != null && !tglbtnAmbientTest.isSelected())
					leClipAmbient.stop();
			} // fin if
		});
		tglbtnAmbientTest.setBounds(981, 564, 115, 21);
		add(tglbtnAmbientTest);

		tglbtnProjectileTest = new JToggleButton("Projectile Test");
		tglbtnProjectileTest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (leClipProjectile != null)
					leClipProjectile.close();
				chargerProjectile();
				leClipProjectile.start();
				if (leClipProjectile != null && !tglbtnProjectileTest.isSelected())
					leClipProjectile.stop();
			}// fin if
		});
		tglbtnProjectileTest.setBounds(981, 595, 115, 21);
		add(tglbtnProjectileTest);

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

	/**
	 * Méthode qui charge les sons ambients (à complété)
	 */
	// Jason Yin
	private void chargerAmbient() {

		try {
			// si ce n'est pas la premiere fois, on evite de reacceder au fichier sur disque
			// (consomme du temps)
			if (audioStrAmb == null) {
				pathDeFichierAmbient = getClass().getClassLoader().getResource(NOM_FICHIER_AMBIENT).getFile();
				objetFichier = new File(pathDeFichierAmbient);
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Incapable d'ouvrir le fichier de son ");
			e.printStackTrace();
			return;
		} // fin try/catch
		try {
			audioStrAmb = AudioSystem.getAudioInputStream(objetFichier);
			leClipAmbient = AudioSystem.getClip();
			leClipAmbient.open(audioStrAmb);

			// ces 2 lignes sont necessaires seulement si on souhaite gerer le volume
			FloatControl volume = (FloatControl) leClipAmbient.getControl(FloatControl.Type.MASTER_GAIN);
			volume.setValue(20f * (float) Math.log10((float) volumeEntre0Et1));

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Probl�me � la cr�ation du clip (son)! " + NOM_FICHIER_AMBIENT);
			e.printStackTrace();
			return;
		} // fin try/catch

	}// fin méthode

	/**
	 * Méthode qui charge le son des projectiles(à complété)
	 */
	// Jason Yin
	private void chargerProjectile() {

		try {
			// si ce n'est pas la premiere fois, on evite de reacceder au fichier sur disque
			// (consomme du temps)
			if (audioStrPro == null) {
				pathDeFichierProjectile = getClass().getClassLoader().getResource(NOM_FICHIER_PROJECTILE).getFile();
				objetFichier = new File(pathDeFichierProjectile);

			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Incapable d'ouvrir le fichier de son ");
			e.printStackTrace();
			return;
		} // fin try/catch
		try {
			audioStrPro = AudioSystem.getAudioInputStream(objetFichier);
			leClipProjectile = AudioSystem.getClip();
			leClipProjectile.open(audioStrPro);

			// ces 2 lignes sont necessaires seulement si on souhaite gerer le volume
			FloatControl volume = (FloatControl) leClipProjectile.getControl(FloatControl.Type.MASTER_GAIN);
			volume.setValue(20f * (float) Math.log10((float) volumeEntre0Et1));

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Probl�me � la cr�ation du clip (son)! " + NOM_FICHIER_PROJECTILE);
			e.printStackTrace();
			return;
		} // fin try/catch

	}// fin méthode

	// public void chargerSon(String nomFichierSon) {

	// 	try {
	// 		// si ce n'est pas la premiere fois, on evite de reacceder au fichier sur disque
	// 		// (consomme du temps)
	// 		if (audioStrHogRider == null) {
	// 			pathDeFichierProjectile = getClass().getClassLoader().getResource(nomFichierSon).getFile();
	// 			objetFichier = new File(pathDeFichierProjectile);

	// 		}
	// 	} catch (Exception e) {
	// 		JOptionPane.showMessageDialog(null, "Incapable d'ouvrir le fichier de son ");
	// 		e.printStackTrace();
	// 		return;
	// 	} // fin try/catch
	// 	try {
	// 		audioStrHogRider = AudioSystem.getAudioInputStream(objetFichier);
	// 		leClipProjectile = AudioSystem.getClip();
	// 		leClipProjectile.open(audioStrHogRider);

	// 		// ces 2 lignes sont necessaires seulement si on souhaite gerer le volume
	// 		FloatControl volume = (FloatControl) leClipProjectile.getControl(FloatControl.Type.MASTER_GAIN);
	// 		volume.setValue(20f * (float) Math.log10((float) volumeEntre0Et1));

	// 	} catch (Exception e) {
	// 		JOptionPane.showMessageDialog(null, "Probl�me � la cr�ation du clip (son)! " + nomFichierSon);
	// 		e.printStackTrace();
	// 		return;
	// 	} // fin try/catch

	// }

	// public void jouerSon() {
	// 	if (leClipProjectile != null)
	// 		leClipProjectile.close();
	// 	chargerProjectile();
	// 	leClipProjectile.start();
	// 	if (leClipProjectile != null && !tglbtnProjectileTest.isSelected())
	// 		leClipProjectile.stop();

	// }

}// fin classe
