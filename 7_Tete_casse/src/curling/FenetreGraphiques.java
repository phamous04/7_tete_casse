package curling;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import GestionDesFichiers.GestionnaireDesDonnes;

import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class FenetreGraphiques extends JFrame {

	private JPanel contentPane;

	private Graphiques graphiqueVitX;
	private Graphiques graphiquesAccX;
	private Graphiques graphiqueVitY;
	private Graphiques graphiquesAccY;

	/**
	 * Create the frame.
	 */
	public FenetreGraphiques() {

		setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		setBounds(100, 100, 1000, 750);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		graphiqueVitX = new Graphiques();
		graphiqueVitX.setBounds(10, 50, 464, 300);
		graphiqueVitX.setGraphiqueNum(1);
		contentPane.add(graphiqueVitX);

		graphiquesAccX = new Graphiques();
		graphiquesAccX.setBounds(10, 400, 464, 300);
		graphiquesAccX.setGraphiqueNum(2);
		contentPane.add(graphiquesAccX);

		graphiqueVitY = new Graphiques();
		graphiqueVitY.setBounds(510, 50, 464, 300);
		graphiqueVitY.setGraphiqueNum(3);
		contentPane.add(graphiqueVitY);

		graphiquesAccY = new Graphiques();
		graphiquesAccY.setBounds(510, 400, 464, 300);
		graphiquesAccY.setGraphiqueNum(4);
		contentPane.add(graphiquesAccY);

		JLabel lblVitX = new JLabel("Vitesse (x)");
		lblVitX.setHorizontalAlignment(SwingConstants.CENTER);
		lblVitX.setBounds(10, 11, 464, 28);
		contentPane.add(lblVitX);

		JLabel lblVitY = new JLabel("Vitesse (y)");
		lblVitY.setHorizontalAlignment(SwingConstants.CENTER);
		lblVitY.setBounds(510, 11, 464, 28);
		contentPane.add(lblVitY);

		JLabel lblAccX = new JLabel("Accélération (x)");
		lblAccX.setHorizontalAlignment(SwingConstants.CENTER);
		lblAccX.setBounds(10, 361, 464, 28);
		contentPane.add(lblAccX);

		JLabel lblAccY = new JLabel("Accélération (y)");
		lblAccY.setHorizontalAlignment(SwingConstants.CENTER);
		lblAccY.setBounds(510, 361, 464, 28);
		contentPane.add(lblAccY);
	}

	public void calculerGraphique(boolean enCoursDAnimation) {
		if (enCoursDAnimation) {
			graphiqueVitX.demarrer();
			graphiquesAccX.demarrer();
			graphiqueVitY.demarrer();
			graphiquesAccY.demarrer();

		} else {
			graphiqueVitX.arreter();
			graphiquesAccX.arreter();
			graphiqueVitY.arreter();
			graphiquesAccY.arreter();

		}
	}

}
