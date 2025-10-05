package logement;

public class Logement {
	protected String nomProprietaire;
	protected int numeroLogment;
	protected String rueLogement;
	protected String ville;
	protected int surfaceLogement;
	
	
	
	public Logement(String nomProprietaire,int numeroLogement, String rueLogement, String ville, int surfaceLogement) {
		super();
		this.nomProprietaire = nomProprietaire;
		this.numeroLogment=numeroLogement;
		this.rueLogement = rueLogement;
		this.ville= ville;
		this.surfaceLogement = surfaceLogement;
	}



	/**
	 * @return the nomProprietaire
	 */
	public String getNomProprietaire() {
		return nomProprietaire;
	}



	/**
	 * @return the adresseLogement
	 */
	public String getAdresseLogement() {
		return rueLogement;
	}



	/**
	 * @return the surfaceLogement
	 */
	public int getSurfaceLogement() {
		return surfaceLogement;
	}
	




	public String Afficher() {
		return "Nom du proprio : " + nomProprietaire +" " + " Adresse : "+ numeroLogment + " " + rueLogement +" " + ville+ ", " + "Surface du logement : " + surfaceLogement+ "m²";
	}
	
	/**
	 * @return the numeroLogment
	 */
	public int getNumeroLogment() {
		return numeroLogment;
	}



	/**
	 * @param numeroLogment the numeroLogment to set
	 */
	public void setNumeroLogment(int numeroLogment) {
		this.numeroLogment = numeroLogment;
	}



	/**
	 * @return the rueLogement
	 */
	public String getRueLogement() {
		return rueLogement;
	}



	/**
	 * @param rueLogement the rueLogement to set
	 */
	public void setRueLogement(String rueLogement) {
		this.rueLogement = rueLogement;
	}



	/**
	 * @return the ville
	 */
	public String getVille() {
		return ville;
	}



	/**
	 * @param ville the ville to set
	 */
	public void setVille(String ville) {
		this.ville = ville;
	}



	public double Impot() {
		if(this.surfaceLogement>0)
			return this.surfaceLogement*100;
		
		System.out.println("le loyer est de : " + surfaceLogement);
		return numeroLogment;
		
	}

}
