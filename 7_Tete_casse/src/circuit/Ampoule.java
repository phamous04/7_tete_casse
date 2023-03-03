package circuit;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;

import javax.swing.ImageIcon;

import interfaces.Dessinable;
import javafx.scene.ImageCursor;
import outils.OutilsImage;

/**
 * @author phtin
 *
 */
public class Ampoule extends Fil implements Dessinable,Serializable{


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/** */
	private double x;
	/** */
	private double y;
	/** */
	private int largeur;
	/** */
	private int hauteur;
	
	
	/**
	 * @param x
	 * @param y
	 * @param largeur
	 * @param hauteur
	 * @param courant
	 * @param potentiel
	 */
	public Ampoule(double x, double y, int largeur, int hauteur, double courant, double potentiel) {
		super(courant, potentiel);
		this.x = x;
		this.y = y;
		this.largeur = largeur;
		this.hauteur = hauteur;
		
		creerLaGeometrie();
	}
	
	
	/**
	 * 
	 */
	private void creerLaGeometrie() {
		

	}
	
	@Override
	public void dessiner(Graphics2D g2d) {
		

	}

}
