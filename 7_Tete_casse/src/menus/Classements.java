package menus;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import outils.OutilsImage;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;

public class Classements extends JPanel {

	private JButton btnReturn;
	private ImageIcon iconeReturn;

	private JLabel lblTitreClassements;
	private JScrollPane scrollPane;
	private JTable table_2;
	private JTable table_4;
	

	/**
	 * Create the panel.
	 */
	public Classements() {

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
		
		table_4 = new JTable();
		table_4.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null},
				{null, null},
				{null, null},
			},
			new String[] {
				"New column", "New column"
			}
		));
		table_4.setFillsViewportHeight(true);
		table_4.setColumnSelectionAllowed(true);
		table_4.setCellSelectionEnabled(true);
		table_4.setBackground(Color.LIGHT_GRAY);
		table_4.setBounds(175, 148, 238, 80);
		add(table_4);
		
		table_2 = new JTable();
		table_2.setBounds(825, 148, 238, 80);
		add(table_2);
		table_2.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null},
				{null, null, null},
				{null, null, null},
				{null, null, null},
			},
			new String[] {
				"New column", "New column", "New column"
			}
		));
		table_2.setForeground(Color.WHITE);
		table_2.setFillsViewportHeight(true);
		table_2.setColumnSelectionAllowed(true);
		table_2.setCellSelectionEnabled(true);
		table_2.setBackground(Color.LIGHT_GRAY);

		
	}
}
