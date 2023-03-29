package menus;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import outils.OutilsImage;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

public class Badges extends JPanel {

	private JButton btnReturn;
	private ImageIcon iconeReturn;
	private JLabel lblTitreBadges;
	private JLabel lblBadge1;
	private JLabel lblInfo1;

	/**
	 * Create the panel.
	 */
	public Badges() {

		btnReturn = new JButton("");
		btnReturn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				firePropertyChange("menuAccueil", 1, -1);
			}// fin methode
		});// fin actionListener
		btnReturn.setBounds(63, 40, 47, 47);
		iconeReturn = new ImageIcon(OutilsImage.lireImageEtRedimensionner("returndark.png", 46, 46));
		setLayout(null);
		btnReturn.setIcon(iconeReturn);
		btnReturn.setBackground(new Color(0, 0, 0, 0));
		btnReturn.setOpaque(false);
		btnReturn.setBorder(null);
		add(btnReturn);

		lblTitreBadges = new JLabel("Badges");
		lblTitreBadges.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblTitreBadges.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitreBadges.setBounds(496, 61, 193, 56);
		add(lblTitreBadges);

		lblBadge1 = new JLabel("Survolez moi!");
		lblBadge1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				lblInfo1.setVisible(true);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblInfo1.setVisible(false);
			}
		});

		lblBadge1.setBackground(Color.GRAY);
		lblBadge1.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblBadge1.setHorizontalAlignment(SwingConstants.CENTER);
		lblBadge1.setBounds(103, 159, 220, 47);
		add(lblBadge1);

		lblInfo1 = new JLabel("Avoir survolé l'étiquette \"Survolez moi!\"");
		lblInfo1.setVisible(false);
		lblInfo1.setBounds(100, 217, 223, 31);
		add(lblInfo1);

	}

}
