package logement;

public class Logement_pro extends Logement{
	private int NbEmployes;
	

	public Logement_pro(String nomProprietaire, int numeroLogement, String rueLogement, String ville,
			int surfaceLogement, int nbEmployes) {
		super(nomProprietaire, numeroLogement, rueLogement, ville, surfaceLogement);
		NbEmployes = nbEmployes;
	}

	/**
	 * @return the nbEmployes
	 */
	public int getNbEmployes() {
		return NbEmployes;
	}
	
	public String AffichePro() {
		return super.Afficher() + "Nombre d'employes : " + NbEmployes;
	}
	
	public double ImpotPro() {
		double impotBase=super.Impot();
		if(NbEmployes>10) {
			impotBase+=(NbEmployes/10)*1000;
		}else
			return impotBase;
		System.out.println("le loyer est de : ");
		
		return impotBase;
		
	}

}
