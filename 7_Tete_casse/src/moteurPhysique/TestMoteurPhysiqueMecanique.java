package moteurPhysique;

/**
 * Classe qui test la position d'un projectile en fonction du temps  avec l'algorithme rk4
 * @author Jason
 *
 */

public class TestMoteurPhysiqueMecanique{

	public static void main(String[] args) {

		float masse = 10;
		double deltaT = 0.015;
		double tempsTotal = 0;
		int nbIteration = 5 ;
		
		SVector3d fInit = new SVector3d(0,0,0);
		SVector3d fTotal;
		
		SVector3d pos = new SVector3d(1,2,0);
		SVector3d vit = new SVector3d(7,6,0);
		SVector3d acc = new SVector3d(0,0,0);
		
		;System.out.println("\nDonnees fixes:");
		System.out.println("  pas de simulation= \t" + deltaT + " secondes");
		System.out.println("  masse balle= \t\t " + masse + "kg");
		
		SVector3d fGrav = new SVector3d (0,-9.80665 * masse,0);	
		fTotal= fGrav.add(fInit);
		
		ProjectileATester projectile= new ProjectileATester(pos,vit,acc,fGrav,masse);
		
		SVector3d etape1 = projectile.f(deltaT,pos, vit, acc);
				
		projectile.step();
		//System.out.println("pos: "+pos + "\nvit: " + vit + "\nacc: " + acc );
	
		System.out.println("Etape 1: " + projectile.getPosition());
		projectile.step();
		
		System.out.println("Etape 2: " +projectile.getPosition());
		projectile.step();
		
		System.out.println("Etape 3: " + projectile.getPosition());

	}

}
