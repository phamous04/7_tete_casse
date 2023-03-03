package moteurPhysique;

/**
 * 
 * Classe représentant l'implémentation de l'algorithme Runge-Kutta d’ordre 4 (RK4).
 * @author Ismaïl Boukari
 *
 */
public class RK4 extends ObjectProperties{
	
		SVector3d k1;
		SVector3d k2;
		SVector3d k3;
		SVector3d k4;
		double dt;
		double t;
		SVector3d posInitiale;
		
		public RK4(SVector3d position, SVector3d vitesse, SVector3d acceleration, SVector3d sommeDesForce, float masse, double dt){
			
			this.position = position;
			this.vitesse = vitesse;
			this.acceleration = acceleration;
			this.sommeDesForces = sommeDesForce;
			this.masse=masse;
			this.dt = dt;
		}
		
		public SVector3d calculAccel(SVector3d sommeDesForces, float masse) {
			SVector3d nouvelleAccel = null;
			try {

				nouvelleAccel=MoteurPhysiqueMecanique.calculAcceleration(sommeDesForces, masse);

			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("Erreur dans le calcul de l'acceleration");
			}
			return nouvelleAccel;
		}
		
		public SVector3d calculVitesse(double dt, SVector3d vitesse, SVector3d acceleration) {
			SVector3d nouvelleVitesse = null;
			try {

				nouvelleVitesse=MoteurPhysiqueMecanique.calculVitesse(dt,vitesse,acceleration);

			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("Erreur dans le calcul de l'acceleration");
			}
			return nouvelleVitesse;
		}
		
		public SVector3d calculPos(double dt, SVector3d position, SVector3d vitesse) {
			SVector3d nouvellePos = null;
			try {

				nouvellePos=MoteurPhysiqueMecanique.calculPosition(dt,position,vitesse);

			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("Erreur dans le calcul de l'acceleration");
			}
			return nouvellePos;
		}
		
		public SVector3d f(double dt, SVector3d position, SVector3d vitesse, SVector3d acceleration) {
			System.out.println("calcul Accel:  "+calculAccel(this.sommeDesForces, this.masse) );
			return calculAccel(this.sommeDesForces, this.masse);
		}
		
		public void step() {
			
			SVector3d vitesse_temp, pos_temp;
			this.k1 = f(0, this.position, this.vitesse, this.acceleration);
			vitesse_temp = this.vitesse.add(k1.multiply(dt/2));
			pos_temp = this.position.add(vitesse_temp.multiply(dt/2));
			this.k2 = f(dt/2, pos_temp, vitesse_temp, this.acceleration);
			vitesse_temp = this.vitesse.add(k2.multiply(dt/2));
			pos_temp = this.position.add(vitesse_temp.multiply(dt/2));
			this.k3 = f(dt/2, pos_temp, vitesse_temp, this.acceleration);
			vitesse_temp = this.vitesse.add(k3.multiply(dt));
			pos_temp = this.position.add(vitesse_temp.multiply(dt));
			this.k4 = f(dt, pos_temp, vitesse_temp, this.acceleration);
			
			this.vitesse = this.vitesse.add(k1.add(k2.multiply(2)).add(k3.multiply(2)).add(k4.multiply(4)).multiply(1.0/6).multiply(dt));
			System.out.println("vitesse: " + this.vitesse);
			this.position = this.position.add(vitesse.multiply(dt));
			System.out.println("position: " + this.position);
		}
		
		
		
}
