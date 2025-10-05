package logement;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Logement l1 =new Logement("Babar", 42,"rue Capdeville", "Bordeaux", 35);
		
		//System.out.println(l1.Afficher());
		//System.out.println(l1.Impot());
		
		Logement_indivuel li2 = new Logement_indivuel("Babar", 15,"rue Pierre Curie", "Bordeaux", 15, 1,true);
		//System.out.println(li2.AfficheIndividu());
		//System.out.println(li2.ImpotIndividu());
		
		Logement_pro lp2=new Logement_pro("Babar",34, "rue Général Niox", "Saint-Médard en Jalles", 50, 11);
		System.out.println(lp2.AffichePro());
		System.out.println(lp2.ImpotPro());
		
		Association Association = new Association();
		Association.AjouteArrayList(lp2);
		//System.out.println(Association.AfficheArrayList());
		
		Association AssociationLinked = new Association();
		AssociationLinked.AjouteLinkedList(li2);
		//System.out.println(AssociationLinked.AfficheLinkedList());
		
		//Pour cet exercice nous voulons plus souvent accéder aux données que en ajouter donc il faudra privilégier
		//ArrayList pour une lecture plus rapide

	}

}
