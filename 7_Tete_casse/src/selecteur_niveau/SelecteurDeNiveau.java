package selecteur_niveau;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants;

import outils.OutilsImage;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SelecteurDeNiveau extends JPanel {

	private Graphics2D g2d;
	private int nbEtoiles;


	private int largeur;
	private int hauteur;
	private int largeurDuTexte = 390;
	private int hauteurDuTexte = 100;
	private int largeurDuRectangle = 425;
	private int hauteurDuRectangle = 275;
	private int espacementHorizontalRectangle = (1300-2*largeurDuRectangle)/3;
	private int espacementVerticalRectangle = (700-2*hauteurDuRectangle)/4;
	private RectangleNiveau rectangleCircuit;
	private RectangleNiveau rectangleCurling;
	private RectangleNiveau rectanglePeche;
	private RectangleNiveau rectangleTank;
	private JLabel lblImageEtoiles;
	private JLabel lblNbEtoiles;
	private ImageIcon iconeEtoile;
	private JLabel lblReturn;
	private ImageIcon iconeReturn;
	private JButton btnReturn;

	/** Le support pour lancer des evenements de type PropertyChange*/
	private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

	/**
	 * La methode qui permettra de s'ajouter en tant qu'ecouteur
	 */
	public void addPropertyChangeListener(PropertyChangeListener listener) {
		pcs.addPropertyChangeListener(listener);
	}

	/**
	 * Create the panel.
	 */
	public SelecteurDeNiveau() {
		setLayout(null);
		
		lblNbEtoiles = new JLabel("0/12");
		lblNbEtoiles.setFont(new Font("Arial Black", Font.PLAIN, 25));
		lblNbEtoiles.setBounds(1150, 25, 65, 46);
		add(lblNbEtoiles);
		
		lblImageEtoiles = new JLabel("New label");
		lblImageEtoiles.setBounds(1219, 25, 46, 46);
		iconeEtoile = new ImageIcon(OutilsImage.lireImageEtRedimensionner("star.png", 46,46));
		lblImageEtoiles.setIcon(iconeEtoile);
		add(lblImageEtoiles);
		
		
		btnReturn = new JButton("");
		btnReturn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pcs.firePropertyChange("menuAccueil",1,-1);
			}
		});
		btnReturn.setBounds(40, 25, 45, 45);
		iconeReturn = new ImageIcon(OutilsImage.lireImageEtRedimensionner("return.png", 46,46));
		btnReturn.setIcon(iconeReturn);
		btnReturn.setBackground(new Color(0,0,0,0));
		btnReturn.setOpaque(false);
		btnReturn.setBorder(null);
		add(btnReturn);
		
		JButton btnCircuit = new JButton("Circuit");
		btnCircuit.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				pcs.firePropertyChange("circuit",1,-1);
			}
		});
		btnCircuit.setBounds(espacementHorizontalRectangle+50, espacementVerticalRectangle, 89, 23);
		add(btnCircuit);
		
		JButton btnCurling = new JButton("Curling");
		btnCurling.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				pcs.firePropertyChange("curling",1,-1);
			}
		});
		btnCurling.setBounds(2*espacementHorizontalRectangle+largeurDuRectangle-50, espacementVerticalRectangle, 89, 23);
		add(btnCurling);
		
		JButton btnPeche = new JButton("Pêche");
		btnPeche.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				pcs.firePropertyChange("peche",1,-1);
			}
		});
		btnPeche.setBounds(espacementHorizontalRectangle+50, 2*espacementVerticalRectangle+hauteurDuRectangle, 89, 23);
		add(btnPeche);
		
		JButton btnTank = new JButton("Char d'assault");
		btnTank.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				pcs.firePropertyChange("tank",1,-1);
			}
		});
		btnTank.setBounds(2*espacementHorizontalRectangle+largeurDuRectangle-50, 2*espacementVerticalRectangle+hauteurDuRectangle, 89, 23);
		add(btnTank);
		
		
		rectangleCircuit = new RectangleNiveau(largeurDuRectangle, hauteurDuRectangle);
		rectangleCurling = new RectangleNiveau(largeurDuRectangle, hauteurDuRectangle);
		rectanglePeche = new RectangleNiveau(largeurDuRectangle, hauteurDuRectangle);
		rectangleTank = new RectangleNiveau(largeurDuRectangle, hauteurDuRectangle);

	}
	

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g2d = (Graphics2D) g;
		g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
	    g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
	        RenderingHints.VALUE_INTERPOLATION_BILINEAR);
	    g2d.setRenderingHint(RenderingHints.KEY_RENDERING,
	        RenderingHints.VALUE_RENDER_QUALITY);
	    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
	        RenderingHints.VALUE_ANTIALIAS_ON);
	    
	    largeur = getWidth();
		hauteur = getHeight();
		
		rectangleCircuit.setPosition(espacementHorizontalRectangle+50, espacementVerticalRectangle);
		rectangleCurling.setPosition(2*espacementHorizontalRectangle+largeurDuRectangle-50, espacementVerticalRectangle);
		rectanglePeche.setPosition(espacementHorizontalRectangle+50, 2*espacementVerticalRectangle+hauteurDuRectangle);
		rectangleTank.setPosition(2*espacementHorizontalRectangle+largeurDuRectangle-50, 2*espacementVerticalRectangle+hauteurDuRectangle);		
		
		rectangleCircuit.creationDeLaGeometrie();
		rectangleCurling.creationDeLaGeometrie();
		rectanglePeche.creationDeLaGeometrie();
		rectangleTank.creationDeLaGeometrie();
		
		g2d.setColor(Color.WHITE);
		
		rectangleCircuit.dessiner(g2d);
		rectangleCurling.dessiner(g2d);
		rectanglePeche.dessiner(g2d);
		rectangleTank.dessiner(g2d);
	    
	}
	
	public int getNbEtoiles() {
		return nbEtoiles;
	}


	public void setNbEtoiles(int nbEtoiles) {
		this.nbEtoiles = nbEtoiles;
		this.lblNbEtoiles.setText(this.nbEtoiles + "/12");
	}
}
