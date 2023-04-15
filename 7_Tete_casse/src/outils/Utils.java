package outils;

import java.awt.Point;

/**
 * Classe contenant des méthodes utiles pour l'implémentation de certains algorithmes
 * @author Ismaïl Boukari
 */
public abstract class Utils {

    /**
     * Méthode permettant de savoir si deux nombres réels sont approximativement égaux
     * @param a le premier nombre réel
     * @param b le deuxième nombre réel
     * @param eps la précision
     * @return true si les deux nombres sont égaux, false sinon
     */
	public static boolean almostEqual(double a, double b, double eps){
	    return Math.abs(a-b)<eps;
	}
    
   /**
    * Méthode permettant d'effectuer une rotation d'un point autour d'un autre point
    * @param point le point à faire tourner
    * @param pointDeRotation le point autour duquel on effectue la rotation
    * @param angle l'angle de rotation
    */
    // ON ADORE LES MATHS! :)
    public static void rotatePoint(Point point, Point pointDeRotation, double angle)
    {
        if (angle == 0) return;
        double sinus = Math.sin(angle);
        double cosinus = Math.cos(angle);
        double x = point.getX();
        double y = point.getY();
        
        double nouveauX = (int) (cosinus*(x-pointDeRotation.getX()) - sinus*(y-pointDeRotation.getY()) + pointDeRotation.getX());
        double nouveauY = (int) (sinus*(x-pointDeRotation.getX()) + cosinus*(y-pointDeRotation.getY()) + pointDeRotation.getY());

        if ((nouveauX - (int)nouveauX)>=0.5) {
            nouveauX = (int)nouveauX + 1;
        }
        else {
            nouveauX = (int)nouveauX;
        }
        if ((nouveauY - (int)nouveauY)>=0.5) {
            nouveauY = (int)nouveauY + 1;
        }
        else {
            nouveauY = (int)nouveauY;
        }

        point.setLocation(nouveauX, nouveauY);
    }
}
