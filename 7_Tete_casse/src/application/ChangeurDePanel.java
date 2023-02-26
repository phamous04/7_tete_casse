package application;

import java.awt.EventQueue;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.JFrame;
import javax.swing.JPanel;

import char_assault.Char_assault_test;

/**
 * Classe qui gère le changement de panel.
 * 
 * @author Caroline Houle
 * @author Liangchen Liu
 * 
 */
public class ChangeurDePanel extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ChangeurDePanel frame = new ChangeurDePanel();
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
	public ChangeurDePanel() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);
		setTitle("Tête-Cassée");

		AppPrincipale7 menuAccueuil = new AppPrincipale7();
		Char_assault_test test = new Char_assault_test();

		setContentPane(menuAccueuil);

		menuAccueuil.addPropertyChangeListener(new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent evt) {
				switch (evt.getPropertyName()) {
					case "nouvellePartie":
						menuAccueuil.setVisible(false);
						test.setVisible(true);
						setContentPane(test);

						break;

					default:
						break;
				}
			}
		});
	}

}
