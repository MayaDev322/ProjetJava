package ajout_table;
import java.time.LocalDate;
import java.time.LocalTime;
public class Occupation {
            private int id_occupation;
            private int id_cours;
            private int id_salle;
            private JourSemaine  jour_semaine;
            private LocalTime heure_debut;
            private int duree_minutes;
            private TypeOccupation type_occupation;
            public Occupation(int id_occupation,int id_cours,int id_salle,JourSemaine jour_semaine,LocalTime heure_debut ,int duree_minutes,TypeOccupation type_occupation) {
            	this.id_occupation = id_occupation;
            	this.id_cours=id_cours;
            	this.id_salle=id_salle;
            	this.jour_semaine=jour_semaine;
            	this.heure_debut=heure_debut;
            	this.duree_minutes=duree_minutes;
            	this.type_occupation=type_occupation; 
            }
            public enum JourSemaine{
            	LUNDI,MARDI,MERCREDI,JEUDI,VENDREDI,SAMEDI
            }
            public enum TypeOccupation{
            	cours,Reservationponctuelle 
            }
        

            public int getId_occupation() {
                return id_occupation;
            }

            public int getId_cours() {
                return id_cours;
            }

            public int getId_salle() {
                return id_salle;
            }

            public JourSemaine getJour_semaine() {
                return jour_semaine;
            }

            public LocalTime getHeure_debut() {
                return heure_debut;
            }

            public int getDuree_minutes() {
                return duree_minutes;
            }

            public TypeOccupation getType_occupation() {
                return type_occupation;
            }

            

            public void setId_occupation(int id_occupation) {
                this.id_occupation = id_occupation;
            }

            public void setId_cours(int id_cours) {
                this.id_cours = id_cours;
            }

            public void setId_salle(int id_salle) {
                this.id_salle = id_salle;
            }

            public void setJour_semaine(JourSemaine jour_semaine) {
                this.jour_semaine = jour_semaine;
            }

            public void setHeure_debut(LocalTime heure_debut) {
                this.heure_debut = heure_debut;
            }

            public void setDuree_minutes(int duree_minutes) {
                this.duree_minutes = duree_minutes;
            }

            public void setType_occupation(TypeOccupation type_occupation) {
                this.type_occupation = type_occupation;
            }
            
            
}
