package testsPourMenu;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JFileChooser;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.*;
import javax.swing.JSpinner;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JSlider;

public class MenuTest extends JFrame {

	private JPanel contentPane;
	private AnimationTest animationTest;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JSpinner spinner;

	private String sousDossierSurBureau = "TestApp";
	private String nomFichBinEtud = "Sauv.dat";

	double testNombre = 0;

	private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

	public void addPropertyChangeListener(PropertyChangeListener listener) {
		this.pcs.addPropertyChangeListener(listener);
	}

	private AnimationTest animT;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MenuTest frame = new MenuTest();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MenuTest() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JButton btnOuvrirJFile = new JButton("Ouvrir JFileChooser");
		btnOuvrirJFile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				chargerLesFichiers();
			}
		});
		btnOuvrirJFile.setBounds(29, 127, 299, 44);
		contentPane.add(btnOuvrirJFile);

		JButton btnSauvegarderLtat = new JButton("Sauvegarder l'état");
		btnSauvegarderLtat.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				sauvegarder();
			}
		});
		btnSauvegarderLtat.setBounds(29, 61, 299, 44);
		contentPane.add(btnSauvegarderLtat);

		animationTest = new AnimationTest();
		animationTest.setBounds(372, 35, 383, 383);
		contentPane.add(animationTest);

		spinner = new JSpinner();
		spinner.setBounds(29, 182, 184, 44);
		contentPane.add(spinner);

		JRadioButton rdbtnNewRadioButton = new JRadioButton("New radio button");
		rdbtnNewRadioButton.setSelected(true);
		buttonGroup.add(rdbtnNewRadioButton);
		rdbtnNewRadioButton.setBounds(29, 245, 109, 23);
		contentPane.add(rdbtnNewRadioButton);

		JRadioButton rdbtnNewRadioButton_1 = new JRadioButton("New radio button");
		buttonGroup.add(rdbtnNewRadioButton_1);
		rdbtnNewRadioButton_1.setBounds(29, 271, 109, 23);
		contentPane.add(rdbtnNewRadioButton_1);

		JSlider slider = new JSlider();
		slider.setBounds(29, 334, 200, 26);
		contentPane.add(slider);

	}

	public void sauvegarder() {

		// AnimationTest animT = new AnimationTest();

		File dossier = new File(System.getProperty("user.home"), "Desktop" + "\\" + sousDossierSurBureau);

		if (dossier.mkdir()) {
			System.out.println("\nLe dossier " + dossier.toString() + " a ete cree car il n'existait pas...");
		}

		File fichierDeTravail = new File(dossier + "\\" + nomFichBinEtud);

		ObjectOutputStream oos = null;

		try {
			oos = new ObjectOutputStream(new FileOutputStream(fichierDeTravail));

			SauvegardeTest sauvegarde = new SauvegardeTest();

			sauvegarde.valeurSpin = (int) spinner.getValue();

			// on �crit chacun des objets
			oos.writeObject(sauvegarde);

			System.out.println("\nLes informations sur deux etudiants ont ete ecrites avec succes. \nLe fichier "
					+ fichierDeTravail.toString() + " est pret pour la lecture!" + sauvegarde.valeurSpin);

		} catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Erreur � l'ecriture:");
			e.printStackTrace();
		}

		finally {
			// on ex�cutera toujours ceci, erreur ou pas
			try {
				oos.close();
			} catch (IOException e) {
				JOptionPane.showMessageDialog(null, "Erreur rencontree lors de la fermeture!");
				e.printStackTrace();
			}
		} // fin finally

	}

	public void chargerLesFichiers() {
		JFileChooser fileChooser = new JFileChooser();
		fileChooser.showOpenDialog(null);

		int reponse = fileChooser.showOpenDialog(null);

		if (reponse == JFileChooser.APPROVE_OPTION) {
			// fichier = new File(fileChooser.getSelectedFile().getAbsolutePath());

			ObjectInputStream ois = null;

			// chemin d'acces au fichier de travail, qui sera sur le Bureau
			// File fichierDeTravail = new File(System.getProperty("user.home"),
			// "Desktop" + "\\" + sousDossierSurBureau + "\\" + nomFichBinEtud);

			File fichierDeTravail = new File(fileChooser.getSelectedFile().getAbsolutePath());

			try {
				ois = new ObjectInputStream(new FileInputStream(fichierDeTravail));
				SauvegardeTest sauvegarde = new SauvegardeTest();

				sauvegarde = (SauvegardeTest) ois.readObject();

				System.out.println(sauvegarde.valeurSpin);


				// this.pcs.firePropertyChange("position", null, sauvegarde.valeurSpin);
				
				spinner.setValue(sauvegarde.valeurSpin);



			}

			catch (ClassNotFoundException e) {
				JOptionPane.showMessageDialog(null, "L'objet lu est d'une classe inconnue");
				e.printStackTrace();
			}

			catch (InvalidClassException e) {
				JOptionPane.showMessageDialog(null, "Les classes utilis�es pour l'ecriture et la lecture different!");
				e.printStackTrace();
			}

			catch (FileNotFoundException e) {
				JOptionPane.showMessageDialog(null, "Fichier  " + fichierDeTravail.toString() + "  introuvable!");
				e.printStackTrace();
			}

			catch (IOException e) {
				JOptionPane.showMessageDialog(null, "Erreur rencontree lors de la lecture");
				e.printStackTrace();
			}

			finally {
				// on ex�cutera toujours ceci, erreur ou pas
				try {
					ois.close();
				} catch (IOException e) {
					JOptionPane.showMessageDialog(null, "Erreur rencontr�e lors de la fermeture!");
					e.printStackTrace();
				}
			} // fin finally

		}

	}
}
