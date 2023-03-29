package circuit;

import java.awt.Graphics2D;
import java.awt.Image;

import interfaces.Selectionnable;
import outils.OutilsImage;

public class Amperemetre extends Fil implements Selectionnable {

    private int x;
    private int y;
    private int largeur;
    private int hauteur;
    private double courant;
    private Image amperemetre = null;
    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    public Amperemetre(int x, int y, int width, int height, double courant, double potentiel, String image) {
        super(courant, potentiel);
        this.x = x;
        this.y = y;
        this.largeur = width;
        this.hauteur = height;
        this.amperemetre = OutilsImage.lireImageEtRedimensionner(image, largeur, hauteur);
    }

    @Override
    public void dessiner(Graphics2D g2d) {
        Graphics2D g2dPrive = (Graphics2D) g2d.create();
        g2dPrive.drawImage(amperemetre, x, y, null);
    }

    public double getCourant() {
        return courant;
    }
}