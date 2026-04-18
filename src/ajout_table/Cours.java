package ajout_table;

public class Cours {
       private int id_cours;
       private String matiere;
       private String groupe_classe;
       private int id_enseignant;
       public Cours( int id_cours,String matiere,String groupe_classe,int id_enseignant) {
    	  this.id_cours=id_cours;
          this.matiere=matiere;
          this.groupe_classe=groupe_classe;
         this.id_enseignant= id_enseignant;
       }
    // --- GETTERS ---

       public int getId_cours() {
           return id_cours;
       }

       public String getMatiere() {
           return matiere;
       }

       public String getGroupe_classe() {
           return groupe_classe;
       }

       public int getId_enseignant() {
           return id_enseignant;
       }

       // --- SETTERS ---

       public void setId_cours(int id_cours) {
           this.id_cours = id_cours;
       }

       public void setMatiere(String matiere) {
           this.matiere = matiere;
       }

       public void setGroupe_classe(String groupe_classe) {
           this.groupe_classe = groupe_classe;
       }

       public void setId_enseignant(int id_enseignant) {
           this.id_enseignant = id_enseignant;
       }
}
