package circuit;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import GestionDesFichiers.GestionnaireDesDonnes;

public class Jeu_Circuit extends JFrame {

	DonnesCircuit donnesCircuit;

	private JPanel contentPane;

	/**
	 * Lancement de l'application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Jeu_Circuit frame = new Jeu_Circuit();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Création du cadre.
	 */
	public Jeu_Circuit() {

		donnesCircuit = GestionnaireDesDonnes.getInstance().getDonnesCircuit();
        GestionnaireDesDonnes.getInstance().setDonnesCircuit(donnesCircuit);


		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		Circuit circuit = new Circuit();
		circuit.setBounds(0, 0, 1300, 700);
		contentPane.add(circuit);
	}
}
