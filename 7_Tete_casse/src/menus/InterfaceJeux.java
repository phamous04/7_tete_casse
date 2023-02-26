package menus;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JSeparator;
import java.awt.Color;
import javax.swing.SwingConstants;

public class InterfaceJeux extends JPanel {

	private JPanel contentPane;
	private final JSeparator separatorHoriontale = new JSeparator();


	/**
	 * Créer le frame.
	 */
	public InterfaceJeux() {
		setBounds(100, 100, 1300, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		
		JSeparator separatorVerticale = new JSeparator();
		separatorVerticale.setForeground(Color.BLACK);
		separatorVerticale.setOrientation(SwingConstants.VERTICAL);
		separatorVerticale.setBackground(Color.BLACK);
		separatorVerticale.setBounds(1000, 0, 2, 670);
		contentPane.add(separatorVerticale);
		separatorHoriontale.setBackground(Color.BLACK);
		separatorHoriontale.setForeground(Color.BLACK);
		separatorHoriontale.setBounds(0, 500, 1000, 2);
		contentPane.add(separatorHoriontale);
		
		JPanel panelTemp = new JPanel();
		panelTemp.setBounds(0, 0, 1000, 502);
		contentPane.add(panelTemp);
	}
}
