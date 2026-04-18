package ajout_table;

public class Equipement {
       private int id_equipement;
       private String nom_equipement;
       public Equipement(int id_equipement, String nom_equipement) {
    	   this.id_equipement= id_equipement;
           this.nom_equipement= nom_equipement;
       }
    // --- GETTERS ---

       public int getId_equipement() {
           return id_equipement;
       }

       public String getNom_equipement() {
           return nom_equipement;
       }

       // --- SETTERS ---

       public void setId_equipement(int id_equipement) {
           this.id_equipement = id_equipement;
       }

       public void setNom_equipement(String nom_equipement) {
           this.nom_equipement = nom_equipement;
       }
}
