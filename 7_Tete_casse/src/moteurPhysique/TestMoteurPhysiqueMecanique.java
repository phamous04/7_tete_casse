package moteurPhysique;

/**
 * Classe qui test la position d'un projectile en fonction du temps  avec l'algorithme rk4
 * @author Jason
 *
 */

public class TestMoteurPhysiqueMecanique{

	public static void main(String[] args) {
		
		/** Masse du projectile */
		float masse = 100;
		/** Différence de temps entre les incrémentations */
		double deltaT = 0.015;
		double tempsTotal = 0;
		int nbIteration = 5 ;
		double angleDeTir = 10;
		double vitesseInit = 20;
		
		SVector3d fInit = new SVector3d(0,0,0);
		SVector3d fTotale;
		
		SVector3d pos = new SVector3d(-0.6299971590503765, 390.1392143591261, 0.0);
		double vitX= (Math.cos(angleDeTir*Math.PI/180))*vitesseInit;
		double vitY= (Math.sin(angleDeTir*Math.PI/180))*vitesseInit;
		SVector3d vit = new SVector3d(vitX,vitY,0);
		SVector3d acc = new SVector3d(0,0,0);
		
		;System.out.println("\nDonnees fixes:");
		System.out.println("  pas de simulation= \t" + deltaT + " secondes");
		System.out.println("  masse balle= \t\t " + masse + "kg");
		
		SVector3d fGrav = new SVector3d (0,-9.80665 * masse,0);	
		fTotale= fGrav.add(fInit);
		
		ProjectileATester projectile= new ProjectileATester(pos,vit,acc,fGrav,masse,deltaT);
		
		projectile.f(deltaT,pos, vit, acc);
		
		System.out.println("\nSituation initiale");
		System.out.println("   somme des forces= \t" + fTotale);
		System.out.println("   acceleration= \t" + projectile.getAcceleration());
		System.out.println("   vitesse= " + "\t\t" + projectile.getVitesse());
		System.out.println("   position= " + "\t\t" + projectile.getPosition());

		for (int j=1; j<=nbIteration; j++) {
			tempsTotal += deltaT;
			
			System.out.println("\nTour= " + j + " au temps " + tempsTotal + " ms");
			projectile.step();
			
			System.out.println("   somme des forces= \t\t" + fTotale);
			System.out.println("   acceleration= \t\t" + projectile.getAcceleration());
			System.out.println("   vitesse= " + "\t\t\t" + projectile.getVitesse());
			System.out.println("   position= " + "" + projectile.getPosition());

		}//fin boucle de test
	}

}//fin classe
