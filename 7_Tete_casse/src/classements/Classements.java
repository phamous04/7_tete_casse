package classements;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import GestionDesFichiers.GestionnaireDesDonnes;
import outils.OutilsImage;

/**
 * Classe représentant les classements
 * 
 * @author Liangchen Liu
 *
 * Le code permettant d'organiser les données dans les tableaux est inspiré de https://www.scaler.com/topics/selection-sort-java/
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

	private DonnesClassements donnesClassements;
	private ArrayList<InformationEssais> circuitArrayList;
	private ArrayList<InformationEssais> curlingArrayList;
	private ArrayList<InformationEssais> pecheArrayList;
	private ArrayList<InformationEssais> tankArrayList;

	/** Les instructions lié à la touche "p" du clavier */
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
				{"Essai(s)", "Temps"},
				{"", ""},
				{"", ""},
				{"", ""},
				{"", ""},
				{"", ""},
			},
			new String[] {
				"Essai(s)", "Temps"
			}
		) {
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
				{"Essai(s)", "Temps"},
				{"", ""},
				{"", ""},
				{"", ""},
				{"", ""},
				{"", ""},
			},
			new String[] {
				"Essai(s)", "Temps"
			}
		));
		tableTableCurling.setForeground(Color.BLACK);
		tableTableCurling.setFillsViewportHeight(true);
		tableTableCurling.setColumnSelectionAllowed(true);
		tableTableCurling.setCellSelectionEnabled(true);
		tableTableCurling.setBackground(Color.LIGHT_GRAY);

		tablePeche = new JTable();
		tablePeche.setModel(new DefaultTableModel(
			new Object[][] {
				{"Essai(s)", "Temps"},
				{"", ""},
				{"", ""},
				{"", ""},
				{null, null},
				{null, null},
			},
			new String[] {
				"Essai(s)", "Temps"
			}
		) {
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
				{"Essai(s)", "Temps"},
				{"", ""},
				{"", ""},
				{null, null},
				{null, null},
				{null, null},
			},
			new String[] {
				"Essai(s)", "Temps"
			}
		) {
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
				{"Jeux", "Essai(s)", "Temps"},
				{"", "", ""},
				{"", "", ""},
				{"", "", ""},
				{"", "", ""},
				{"", "", ""},
			},
			new String[] {
				"Jeux", "Essai(s)", "Temps"
			}
		) {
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

	/**
	 * Méthode qui permet d'organiser en ordre crossant les valeurs dans les tableaux et de les placer dans les trableaux
	 */
	public void organiserLesValeurs() {
		donnesClassements = GestionnaireDesDonnes.getInstance().getDonnesClassements();
		circuitArrayList = donnesClassements.getCircuitArrayList();
		curlingArrayList = donnesClassements.getTankArrayList();
		pecheArrayList = donnesClassements.getPecheArrayList();
		tankArrayList = donnesClassements.getTankArrayList();

		if (curlingArrayList != null) {
			for (int i = 0; i < curlingArrayList.size() - 1; i++) {

				int indexMin = i;

				for (int j = i + 1; j < curlingArrayList.size(); j++) {
					
					if (Double.parseDouble(curlingArrayList.get(j).getTemps()) < Double.parseDouble((curlingArrayList.get(indexMin).getTemps()))) {
						indexMin = j;

					}

				}

				InformationEssais temp = curlingArrayList.get(i);
				curlingArrayList.set(i, curlingArrayList.get(indexMin));
				curlingArrayList.set(indexMin, temp);

				System.out.println(curlingArrayList.get(indexMin).getTemps());
			}

			for (int i = 0; i < curlingArrayList.size(); i++) {
				tableTableCurling.setValueAt(curlingArrayList.get(i).getEssais(), i + 1, 0);
				tableTableCurling.setValueAt(curlingArrayList.get(i).getTemps(), i + 1, 1);
			}

		}

	}

	public JTable getTableTableCurling() {
		return tableTableCurling;
	}

	public void setTableTableCurling(JTable tableTableCurling) {
		this.tableTableCurling = tableTableCurling;
	}

	public JTable getTableTempsCircuit() {
		return tableTempsCircuit;
	}

	public void setTableTempsCircuit(JTable tableTempsCircuit) {
		this.tableTempsCircuit = tableTempsCircuit;
	}

	public JTable getTablePeche() {
		return tablePeche;
	}

	public void setTablePeche(JTable tablePeche) {
		this.tablePeche = tablePeche;
	}

	public JTable getTableTank() {
		return tableTank;
	}

	public void setTableTank(JTable tableTank) {
		this.tableTank = tableTank;
	}

	public JTable getTableMeilleursTemps() {
		return tableMeilleursTemps;
	}

	public void setTableMeilleursTemps(JTable tableMeilleursTemps) {
		this.tableMeilleursTemps = tableMeilleursTemps;
	}

}// Fin classe
