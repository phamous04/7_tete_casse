package menu;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JFileChooser;

public class MenuTest extends JFrame {

	private JPanel contentPane;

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
				MenuJFileChooser menuJFileChooser = new MenuJFileChooser();
				menuJFileChooser.setVisible(true);
			}
		});
		btnOuvrirJFile.setBounds(29, 127, 299, 44);
		contentPane.add(btnOuvrirJFile);
		
		JButton btnSauvegarderLtat = new JButton("Sauvegarder l'état");
		btnSauvegarderLtat.setBounds(29, 61, 299, 44);
		contentPane.add(btnSauvegarderLtat);
		
		AnimationTest animationTest = new AnimationTest();
		animationTest.setBounds(372, 35, 383, 383);
		contentPane.add(animationTest);
	}
}
