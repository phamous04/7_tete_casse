package curling;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

import interfaces.Dessinable;
import interfaces.Selectionnable;
import moteurPhysique.MoteurPhysiqueMecanique;
import moteurPhysique.RK4;
import moteurPhysique.SVector3d;

public class Particule extends RK4 implements Dessinable, Selectionnable {

    private Ellipse2D.Double particule;

    private double x;
    private double y;
    private double diametre;
    private double vitesseInit;

    private SVector3d champE;
    private SVector3d champM;
    private double chargeQ;

    private boolean particuleSelectionne;

    private Color couleur;

    /**
     * Crée une particule avec les paramètres donnés.
     * 
     * @param position      Position du boulet de canon
     * @param vitesse       Vitesse du boulet de canon
     * @param acceleration  Accélération du boulet de canon
     * @param sommeDesForce Somme des forces appliquées du boulet de canon
     * @param masse         Masse du boulet de canon
     * @param dt            Différence de temps entre les incrémentations de la
     *                      simulation
     */
    public Particule(SVector3d position, SVector3d vitesse, SVector3d acceleration, SVector3d sommeDesForce,
            double diametre, double vitesseInit, float masse, double dt) {

        super(position, vitesse, acceleration, sommeDesForce, masse, dt);
        this.x = position.getX();
        this.diametre = diametre;
        this.vitesseInit = vitesseInit;

        creerLaGeometrie();
    }// fin constructeur

    private void creerLaGeometrie() {
        particule = new Ellipse2D.Double(position.getX(), position.getY(), diametre, diametre);

    }

    public void dessiner(Graphics2D g2d) {
        Graphics2D g2dCopie = (Graphics2D) g2d.create();

        if (particuleSelectionne) {
            g2dCopie.setStroke(new BasicStroke(4));
            g2dCopie.setColor(Color.black);
            g2dCopie.draw(particule);
        }

        g2dCopie.setColor(Color.BLUE);
        g2dCopie.fill(particule);
    }

    /**
     * Calcule la nouvelle vitesse et la nouvelle position de la balle apres
     * cet nouvel intervalle de temps.
     * 
     * @param deltaT intervalle de temps (pas)
     */
    public void avancerUnPas(double deltaT) {
        this.step();
        creerLaGeometrie();

    }// fin méthode

    /**
     * 
     * Calcule l'accélération de l'objet en fonction de la somme des forces
     * appliquées et de sa masse.
     * 
     * @param sommeDesForces La somme des forces appliquées à l'objet.
     * @param masse          La masse de l'objet.
     * @param vitesse        La vitesse de l'objet.
     * @return La nouvelle accélération de l'objet.
     */
    public SVector3d calculAccel(SVector3d sommeDesForces, float masse, SVector3d vitesse, SVector3d champE,
            SVector3d champM, double chargeQ) {
        SVector3d nouvelleAccel = null;
        SVector3d forceElectrique = champE.multiply(chargeQ);
        SVector3d forceMagnetique = vitesse.cross(champM).multiply(chargeQ);

        try {
            nouvelleAccel = MoteurPhysiqueMecanique.calculAcceleration(forceElectrique.add(forceMagnetique), masse);


        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Erreur dans le calcul de l'acceleration");
        } // fin try catch
        return nouvelleAccel;
    }// fin methode

    /**
     * Fonction représentant la dérivée de la vitesse (accélération). Cette dernière
     * calcul l'accélération de l'objet avec la somme des forces appliquée sur
     * celui-ci.
     * Cependant, cette méthode pourrait être redéfinie dans les sous-classes si la
     * force dépend de la position, de la vitesse, de l'accélération ou d'autres
     * facteurs.
     * 
     * @param dt           Le pas de temps pour le calcul.
     * @param position     La position actuelle de l'objet.
     * @param vitesse      La vitesse actuelle de l'objet.
     * @param acceleration L'accélération actuelle de l'objet.
     * @return La nouvelle accélération calculée a partir de la somme des forces.
     */
    public SVector3d f(double dt, SVector3d position, SVector3d vitesse, SVector3d acceleration) {
        SVector3d nouvelAccel = calculAccel(this.sommeDesForces, this.masse, this.vitesse, this.champE, this.champM,
                this.chargeQ);
        this.acceleration = nouvelAccel;
        return nouvelAccel;
    }// fin methode

    /**
     * Méthode faisant une itération de l'algorithme RK4. Elle évalue les pentes
     * k1,k2,k3,k4 et calcule la vitesse et la position à partir de ces dernières.
     */
    public void step() {

        SVector3d vitesse_temp, pos_temp;
        this.k1 = f(0, this.position, this.vitesse, this.acceleration);
        vitesse_temp = this.vitesse.add(k1.multiply(dt / 2));
        pos_temp = this.position.add(vitesse_temp.multiply(dt / 2));
        this.k2 = f(dt / 2, pos_temp, vitesse_temp, this.acceleration);
        vitesse_temp = this.vitesse.add(k2.multiply(dt / 2));
        pos_temp = this.position.add(vitesse_temp.multiply(dt / 2));
        this.k3 = f(dt / 2, pos_temp, vitesse_temp, this.acceleration);
        vitesse_temp = this.vitesse.add(k3.multiply(dt));
        pos_temp = this.position.add(vitesse_temp.multiply(dt));
        this.k4 = f(dt, pos_temp, vitesse_temp, this.acceleration);

        this.vitesse = this.vitesse
                .add(k1.add(k2.multiply(2)).add(k3.multiply(2)).add(k4.multiply(4)).multiply(1.0 / 6).multiply(dt));
        this.position = this.position.add(vitesse.multiply(dt));
    }// fin methode

    @Override
    public boolean contient(double xPix, double yPix) {
        if (particule.contains(xPix, yPix)) {
            return true;

        } else {
            return false;

        }
    }

    public Color getCouleur() {
        return couleur;
    }

    public void setCouleur(Color couleur) {
        this.couleur = couleur;
    }

    public Ellipse2D.Double getParticule() {
        return particule;
    }

    public void setParticule(Ellipse2D.Double particule) {
        this.particule = particule;
    }

    public boolean getParticuleSelectionne() {
        return particuleSelectionne;
    }

    public void setParticuleSelectionne(boolean selection) {
        this.particuleSelectionne = selection;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

}
