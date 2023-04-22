package badges;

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
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import javax.swing.border.TitledBorder;

import GestionDesFichiers.GestionnaireDesDonnes;

import javax.swing.border.EtchedBorder;

/**
 * Classe représentant les badges.
 * 
 * @author Liangchen Liu
 * 
 */
public class Badges extends JPanel {

	private JButton btnReturn;
	private ImageIcon iconeReturn;
	private JLabel lblTitreBadges;
	private JLabel lblBadge1;
	private JLabel lblInfo1;
	private JPanel panelBordure1;
	private JLabel lblInfo2;

	private boolean infoStatus2 = false;
	private JPanel panelBordure2;
	private JLabel lblBadge2;

	private DonnesBadges donnesBadges;

	/** Les instructions lié à la touche "p" du clavier */
	private final String INSTRUCTIONS = "Survolez le badge \"Premiers pas\" pour voir l'effet et le message quand un badge est déja débloqué \n"
			+ "Survolez le badge \"Expert du survol \" pour voir l'effet quand un badge n'est pas débloqué \n"
			+ "Survolez le titre et ensuite resulvoler le badge \"Expert du survol \" pour voir l'effet\n";

	/**
	 * Create the panel.
	 */
	public Badges() {
		// donnesBadges = GestionnaireDesDonnes.getInstance().getDonnesBadges();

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
		btnReturn.setIcon(iconeReturn);
		btnReturn.setBackground(new Color(0, 0, 0, 0));
		btnReturn.setOpaque(false);
		btnReturn.setBorder(null);
		add(btnReturn);

		lblTitreBadges = new JLabel("Badges");
		lblTitreBadges.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				infoStatus2 = true;
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblInfo1.setVisible(false);
				panelBordure2.setBackground(Color.white);
			}
		});
		lblTitreBadges.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblTitreBadges.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitreBadges.setBounds(496, 61, 193, 56);
		add(lblTitreBadges);

		panelBordure1 = new JPanel();
		panelBordure1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				lblInfo1.setVisible(true);
				panelBordure1.setBackground(Color.CYAN);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblInfo1.setVisible(false);
				panelBordure1.setBackground(Color.white);
			}
		});
		panelBordure1.setBorder(new TitledBorder(
				new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panelBordure1.setBounds(97, 144, 232, 68);
		add(panelBordure1);
		panelBordure1.setLayout(null);

		lblBadge1 = new JLabel("Premiers pas");
		lblBadge1.setBounds(6, 15, 220, 47);
		panelBordure1.add(lblBadge1);

		lblBadge1.setBackground(Color.WHITE);
		lblBadge1.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblBadge1.setHorizontalAlignment(SwingConstants.CENTER);

		lblInfo1 = new JLabel("Avoir ouvert l'application pour la première fois");
		lblInfo1.setHorizontalAlignment(SwingConstants.CENTER);
		lblInfo1.setVisible(false);
		lblInfo1.setBounds(83, 222, 267, 31);
		add(lblInfo1);

		panelBordure2 = new JPanel();
		panelBordure2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if (infoStatus2) {
					panelBordure2.setBackground(Color.CYAN);
					lblInfo2.setVisible(true);
				} else {
					panelBordure2.setBackground(Color.BLACK);

				}

			}

			@Override
			public void mouseExited(MouseEvent e) {
				if (infoStatus2) {
					lblInfo2.setVisible(false);
					panelBordure2.setBackground(Color.white);

				} else {
					panelBordure2.setBackground(Color.GRAY);

				}
			}
		});
		panelBordure2.setBackground(Color.GRAY);
		panelBordure2.setLayout(null);
		panelBordure2.setBorder(new TitledBorder(
				new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panelBordure2.setBounds(476, 144, 232, 68);
		add(panelBordure2);

		lblBadge2 = new JLabel("Expert du survol");
		lblBadge2.setHorizontalAlignment(SwingConstants.CENTER);
		lblBadge2.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblBadge2.setBackground(Color.WHITE);
		lblBadge2.setBounds(6, 15, 220, 47);
		panelBordure2.add(lblBadge2);

		lblInfo2 = new JLabel("Avoir survolé le titre");
		lblInfo2.setHorizontalAlignment(SwingConstants.CENTER);
		lblInfo2.setVisible(false);
		lblInfo2.setBounds(453, 226, 286, 22);
		add(lblInfo2);
	}
}
