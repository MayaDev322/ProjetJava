package ajout_table;

public class Salle {
	private int id_salle;
	private String numero;
	private int capacite;
	private TypeSalle type_salle;
	private int id_batiment;
	public enum TypeSalle{
		Amphi,TD,TP
	}
	public Salle( int id_salle,String numero,int capacite,TypeSalle type_salle,int id_batiment) {
		this.id_salle=id_salle;
		this.numero=numero;
		this.capacite=capacite;
		this.type_salle=type_salle;
		this.id_batiment=id_batiment;
	}

    
    public int getId_salle() {
        return id_salle;
    }

    public String getNumero() {
        return numero;
    }

    public int getCapacite() {
        return capacite;
    }

    public TypeSalle getType_salle() {
        return type_salle;
    }

    public int getId_batiment() {
        return id_batiment;
    }



    public void setId_salle(int id_salle) {
        this.id_salle = id_salle;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public void setType_salle(TypeSalle type_salle) {
        this.type_salle = type_salle;
    }

    public void setId_batiment(int id_batiment) {
        this.id_batiment = id_batiment;
    }
}
