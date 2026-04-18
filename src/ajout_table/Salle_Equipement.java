package ajout_table;

public class Salle_Equipement {
    private	int  id_salle;
    private int id_equipement;
    private int quantite;
    public Salle_Equipement(int id_salle,int id_equipement,int quantite) {
    	this.id_salle=id_salle;
    	this.id_equipement=id_equipement;
    	this.quantite=quantite;
    }
 

    public int getId_salle() {
        return id_salle;
    }

    public int getId_equipement() {
        return id_equipement;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setId_salle(int id_salle) {
        this.id_salle = id_salle;
    }

    public void setId_equipement(int id_equipement) {
        this.id_equipement = id_equipement;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}
