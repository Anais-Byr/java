package logement;

import java.util.ArrayList;
import java.util.LinkedList;




public class Association {
	private ArrayList<Logement> Association =new ArrayList<>();
	private LinkedList<Logement> Association2= new LinkedList<>();
	
	public void AjouteArrayList(Logement logement) {
		Association.add(logement);
	}
	
	public String AfficheArrayList() {
		String s="";
		for(Logement info:Association) 
			s+=info.nomProprietaire+" "+info.numeroLogment+" "+info.rueLogement+" "+info.ville;
		return s;
	}
	
	public void AjouteLinkedList(Logement logement) {
		Association2.add(logement);
	}
	
	public String AfficheLinkedList() {
		String s="";
		for(Logement info:Association2) 
			s+=info.nomProprietaire+" "+info.numeroLogment+" "+info.rueLogement+" "+info.ville;
		return s;
	}

}
