package menus;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import outils.OutilsImage;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;

/**
 * Classe représentant les classements
 * 
 * @author Liangchen Liu
 *
 */
public class Classements extends JPanel {

	private JButton btnReturn;
	private ImageIcon iconeReturn;

	private JLabel lblTitreClassements;
	private JScrollPane scrollPane;
	private JTable tableTableCurling;
	private JTable tableTempsCircuit;
	private JTable tablePeche;
	private JTable tableTank;
	private JTable tableMeilleursTemps;
	private JLabel lblPeche;
	private JLabel lblTank;
	private JLabel lblMeilleursTemps;

	/** Les instructions lié à la touche "p" du clavier */

	//private final String INSTRUCTIONS = "Instructions: \n Voici les classements pour chaque jeu. Le nombre d'essaies ainsi que le temps complêté sont mis dans un tableau. Les meilleurs temps de chaque jeu sont mis dans le dernier tableau.";

	private final String INSTRUCTIONS = "Les éléments ne fonctionnent pas, cela est juste pour montrer ce qui aura l'air dans le futur \n";

	/**
	 * Constructeur de la scène
	 */
	public Classements() {
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_P) {
					JOptionPane.showMessageDialog(null, INSTRUCTIONS, "Fonctionnalités présentes",
							JOptionPane.INFORMATION_MESSAGE);
					requestFocusInWindow();
				} // fin if

			}// fin méthode

		});// fin listener
		btnReturn = new JButton("");
		btnReturn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				firePropertyChange("menuAccueil", 1, -1);
			}// fin methode
		});// fin actionListener
		btnReturn.setBounds(63, 40, 47, 47);
		iconeReturn = new ImageIcon(OutilsImage.lireImageEtRedimensionner("returndark.png", 46, 46));
		setLayout(null);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(175, 465, 257, -237);
		add(scrollPane);
		btnReturn.setIcon(iconeReturn);
		btnReturn.setBackground(new Color(0, 0, 0, 0));
		btnReturn.setOpaque(false);
		btnReturn.setBorder(null);
		add(btnReturn);

		lblTitreClassements = new JLabel("Classements");
		lblTitreClassements.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitreClassements.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblTitreClassements.setBounds(427, 47, 363, 56);
		add(lblTitreClassements);

		tableTempsCircuit = new JTable();
		tableTempsCircuit.setFillsViewportHeight(true);
		tableTempsCircuit.setModel(new DefaultTableModel(
				new Object[][] {
						{ "Essai(s)", "Temps" },
						{ "5", "1:00" },
						{ "4", "2:00" },
						{ "3", "3:00" },
						{ "2", "4:00" },
						{ "1", "5:00" },
				},
				new String[] {
						"Essai(s)", "Temps"
				}) {
			Class[] columnTypes = new Class[] {
					String.class, String.class
			};

			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		tableTempsCircuit.getColumnModel().getColumn(0).setPreferredWidth(74);
		tableTempsCircuit.setBackground(Color.LIGHT_GRAY);
		tableTempsCircuit.setBounds(175, 148, 238, 96);
		add(tableTempsCircuit);

		tableTableCurling = new JTable();
		tableTableCurling.setBounds(825, 148, 238, 96);
		add(tableTableCurling);
		tableTableCurling.setModel(new DefaultTableModel(
				new Object[][] {
						{ "Essai(s)", "Temps" },
						{ "5", "1:00" },
						{ "4", "2:00" },
						{ "3", "3:00" },
						{ "2", "4:00" },
						{ "1", "5:00" },
				},
				new String[] {
						"Essai(s)", "Temps"
				}));
		tableTableCurling.setForeground(Color.BLACK);
		tableTableCurling.setFillsViewportHeight(true);
		tableTableCurling.setColumnSelectionAllowed(true);
		tableTableCurling.setCellSelectionEnabled(true);
		tableTableCurling.setBackground(Color.LIGHT_GRAY);

		tablePeche = new JTable();
		tablePeche.setModel(new DefaultTableModel(
				new Object[][] {
						{ "Essai(s)", "Temps" },
						{ "3", "4:23" },
						{ "1", "4:40" },
						{ "2", "5:00" },
						{ null, null },
						{ null, null },
				},
				new String[] {
						"Essai(s)", "Temps"
				}) {
			Class[] columnTypes = new Class[] {
					String.class, String.class
			};

			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		tablePeche.setFillsViewportHeight(true);
		tablePeche.setColumnSelectionAllowed(true);
		tablePeche.setCellSelectionEnabled(true);
		tablePeche.setBackground(Color.LIGHT_GRAY);
		tablePeche.setBounds(175, 305, 238, 96);
		add(tablePeche);

		tableTank = new JTable();
		tableTank.setModel(new DefaultTableModel(
				new Object[][] {
						{ "Essai(s)", "Temps" },
						{ "1", "1:00" },
						{ "2", "2:20" },
						{ null, null },
						{ null, null },
						{ null, null },
				},
				new String[] {
						"Essai(s)", "Temps"
				}) {
			Class[] columnTypes = new Class[] {
					String.class, String.class
			};

			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		tableTank.setFillsViewportHeight(true);
		tableTank.setColumnSelectionAllowed(true);
		tableTank.setCellSelectionEnabled(true);
		tableTank.setBackground(Color.LIGHT_GRAY);
		tableTank.setBounds(825, 305, 238, 96);
		add(tableTank);

		tableMeilleursTemps = new JTable();
		tableMeilleursTemps.setModel(new DefaultTableModel(
				new Object[][] {
						{ "Jeux", "Essai(s)", "Temps" },
						{ "Tank", "1", "1:00" },
						{ "Curling", "5", "1:00" },
						{ "P\u00EAche", "5", "1:00" },
						{ "Circuit", "4", "2:00" },
						{ "Curling", "4", "2:00" },
				},
				new String[] {
						"Jeux", "Essai(s)", "Temps"
				}) {
			Class[] columnTypes = new Class[] {
					String.class, String.class, String.class
			};

			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		tableMeilleursTemps.setFillsViewportHeight(true);
		tableMeilleursTemps.setColumnSelectionAllowed(true);
		tableMeilleursTemps.setCellSelectionEnabled(true);
		tableMeilleursTemps.setBackground(Color.LIGHT_GRAY);
		tableMeilleursTemps.setBounds(485, 519, 238, 96);
		add(tableMeilleursTemps);

		JLabel lblCircuit = new JLabel("Circuit");
		lblCircuit.setHorizontalAlignment(SwingConstants.CENTER);
		lblCircuit.setBounds(268, 125, 45, 13);
		add(lblCircuit);

		JLabel lblCurling = new JLabel("Curling");
		lblCurling.setHorizontalAlignment(SwingConstants.CENTER);
		lblCurling.setBounds(926, 125, 45, 13);
		add(lblCurling);

		lblPeche = new JLabel("Peche");
		lblPeche.setHorizontalAlignment(SwingConstants.CENTER);
		lblPeche.setBounds(268, 282, 45, 13);
		add(lblPeche);

		lblTank = new JLabel("Tank");
		lblTank.setHorizontalAlignment(SwingConstants.CENTER);
		lblTank.setBounds(926, 282, 45, 13);
		add(lblTank);

		lblMeilleursTemps = new JLabel("Meilleurs temps");
		lblMeilleursTemps.setHorizontalAlignment(SwingConstants.CENTER);
		lblMeilleursTemps.setBounds(557, 496, 90, 13);
		add(lblMeilleursTemps);

		
	}// Fin constructeur
}// Fin classe
