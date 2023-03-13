package char_assaut;

import java.io.Serializable;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextArea;

import GestionDesFichiers.GestionnaireDesFichiers;
import menus.InterfaceGenerale;
import moteurPhysique.SVector3d;

/**
 * Classe enregistrant les données du jeu de char d'assaut.
 * 
 * @author Liangchen Liu
 */
public class DonnesTank extends InterfaceGenerale implements Serializable{
	private double hauteurDuComposantEnMetres;
	/** Position du char d'assaut en x */
	protected double xTank = 1;
	/** Position du char d'assaut en y */
	private double yTank = (hauteurDuComposantEnMetres * 6) - 10;
	/** La position en x du premier coin du char d'assaut. */
	private double x1 = 1;
	/** La position en x du deuxième coin du char d'assaut. */
	private double x2 = 1 + 40;
	/** La position en y du premier coin du char d'assaut. */
	private double y1 = 1;
	/** La position en y du deuxième coin du char d'assaut. */
	private double y2 = 1 + 40;
	/** Angle de rotation lié au déplacement du char d'assaut. */
	private double theta = 0;

	

}
