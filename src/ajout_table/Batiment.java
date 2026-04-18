package ajout_table;

public class Batiment {
     private int id_batiment;
     private String nom;
     private String localisation;
     private int nbre_etages;
     public Batiment(int id_batiment,String nom,String localisation,int nbre_etages) {
    	 this.id_batiment=id_batiment;
    	 this.nom=nom;
    	 this.localisation=localisation;
    	 this.nbre_etages=nbre_etages;
     }
  // --- GETTERS ---

     public int getId_batiment() {
         return id_batiment;
     }

     public String getNom() {
         return nom;
     }

     public String getLocalisation() {
         return localisation;
     }

     public int getNbre_etages() {
         return nbre_etages;
     }

     // --- SETTERS ---

     public void setId_batiment(int id_batiment) {
         this.id_batiment = id_batiment;
     }

     public void setNom(String nom) {
         this.nom = nom;
     }

     public void setLocalisation(String localisation) {
         this.localisation = localisation;
     }

     public void setNbre_etages(int nbre_etages) {
         this.nbre_etages = nbre_etages;
     }
     
}
