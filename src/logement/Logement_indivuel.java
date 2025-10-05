package logement;

public class Logement_indivuel extends Logement {
	private int NbPiece;
	private boolean Piscine;
	
	


	public Logement_indivuel(String nomProprietaire, int numeroLogement, String rueLogement, String ville,
			int surfaceLogement, int nbPiece, boolean piscine) {
		super(nomProprietaire, numeroLogement, rueLogement, ville, surfaceLogement);
		NbPiece = nbPiece;
		Piscine = piscine;
	}

	/**
	 * @return the nbPiece
	 */
	public int getNbPiece() {
		return NbPiece;
	}

	/**
	 * @return the piscine
	 */
	public boolean isPiscine() {
		return Piscine;
	}
	
	public String AfficheIndividu() {
		return super.Afficher() + "le nombre de piece est de : "+ " "+NbPiece +" "+ "Piscine ? " + Piscine;
	}
	
	public double ImpotIndividu() {
		double impotLogement = super.Impot();
		if(NbPiece>-1) {
			impotLogement+=NbPiece*100;
		}
		else 
			return 0;
			if(Piscine==true) {
				impotLogement+=50;
			}
			else
				return impotLogement;
			System.out.println("le loyer est de : ");
		return impotLogement;
		
	}
	
	

	
}
