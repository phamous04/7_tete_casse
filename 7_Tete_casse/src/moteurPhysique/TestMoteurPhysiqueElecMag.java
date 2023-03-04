package moteurPhysique;

public class TestMoteurPhysiqueElecMag {

	public static void main(String[] args) {
	 
		float masse = (float) 1.67262192e-27;
		float charge = (float) 1.60217663e-19; 
		double deltaT = 1e-9;
		double tempsTotal = 0;
		int nbIteration = 5 ;
		
		SVector3d champMag = new SVector3d(0,0,0.3);
		SVector3d champElec = new SVector3d(0,1e7,0);
		
		SVector3d pos = new SVector3d(1,2,0);
		SVector3d vit = MoteurPhysiqueElecMag.calculSelecteurDeVitesse(champMag, champElec, charge);
		SVector3d acc = new SVector3d(0,0,0);
		
		ParticuleTest part= new ParticuleTest(pos,vit,acc,new SVector3d(0,0,0),masse,deltaT,charge);
		
part.f(deltaT,pos, vit, acc);
		
		System.out.println("\nSituation initiale");
		System.out.println("   somme des forces= \t" + 0);
		System.out.println("   acceleration= \t" + part.getAcceleration());
		System.out.println("   vitesse= " + "\t\t" + part.getVitesse());
		System.out.println("   position= " + "\t\t" + part.getPosition());

		for (int j=1; j<=nbIteration; j++) {
			tempsTotal += deltaT;
			
			System.out.println("\nTour= " + j + " au temps " + tempsTotal + " ms");
			
			part.step();
			
			System.out.println("   somme des forces= \t" + 0);
			System.out.println("   acceleration= \t" + part.getAcceleration());
			System.out.println("   vitesse= " + "\t\t" + part.getVitesse());
			System.out.println("   position= " + "\t\t" + part.getPosition());

		}//fin boucle de test
	}

}
