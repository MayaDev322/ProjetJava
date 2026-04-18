package ajout_table_DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ajout_table.Cours;
import BaseDedonnee.DatabaseConnection;
import java.sql.Time;

public class OccupationDao{
	private Connection connection = DatabaseConnection.getConnection();
	//verifier si la salle est libre pour eviter les conflits
	/*public boolean estLibre(int idsalle,String jour,Time debut,int dureeMinutes) {
		String dureeString = String.format("%02d:%02d:00",dureeMinutes/60,dureeMinutes % 60);
		String query = SELECT *
				FROM occupation
				WHERE id_salle = ?
				AND jour_semaine = ?
				AND NOT (
				    ADDTIME(heure_debut, SEC_TO_TIME(duree_minutes * 60)) <= ?
				    OR
				    heure_debut >= ADDTIME(?, SEC_TO_TIME(? * 60))
				);
		try (PreparedStatement ps = connection.prepareStatement(query)){
			ps.setInt(1, idsalle);
			ps.setString(2, jour);
			ps.setTime(3, debut);
			ps.setTime(4, debut);
			ps.setInt(1, dureeMinutes);
			
			ResultSet rs = ps.executeQuery();
			return !rs.next();//retourne vrai si aucune occupation trouve
		}catch(SQLException e ) {
			e.printStackTrace();
		}
		return false;
	} */
	public boolean estLibre(int idsalle, String jour, Time debut, int dureeMinutes) {

	    String query = "SELECT * FROM occupation " +
	                   "WHERE id_salle = ? " +
	                   "AND jour_semaine = ? " +
	                   "AND NOT ( " +
	                   "ADDTIME(heure_debut, SEC_TO_TIME(duree_minutes * 60)) <= ? " +
	                   "OR heure_debut >= ADDTIME(?, SEC_TO_TIME(? * 60))" +
	                   ")";

	    try (PreparedStatement ps = connection.prepareStatement(query)) {

	        ps.setInt(1, idsalle);
	        ps.setString(2, jour.toUpperCase().trim());
	        ps.setTime(3, debut);
	        ps.setTime(4, debut);
	        ps.setInt(5, dureeMinutes);

	        ResultSet rs = ps.executeQuery();

	        return !rs.next(); // true = libre

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	
	public void ajouter(int idCours, int idSalle, String jour, Time debut, int duree, String type) {
	    String query = "INSERT INTO occupation (id_cours, id_salle, jour_semaine, heure_debut, duree_minutes, type_occupation) VALUES (?, ?, ?, ?, ?, ?)";
	    try (PreparedStatement ps = connection.prepareStatement(query)) {
	        ps.setInt(1, idCours);
	        ps.setInt(2, idSalle);
	        ps.setString(3, jour);
	        ps.setTime(4, debut);
	        ps.setInt(5, duree);
	        ps.setString(6, type);
	        ps.executeUpdate();
	        System.out.println("Occupation ajoutée en base de données !");
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	public List<Object[]> recupererTout() {
	    List<Object[]> liste = new ArrayList<>();

	    String query = "SELECT c.matiere, s.numero, o.jour_semaine, o.heure_debut, o.duree_minutes " +
	                   "FROM occupation o " +
	                   "JOIN cours c ON o.id_cours = c.id_cours " +
	                   "JOIN salle s ON o.id_salle = s.id_salle";

	    try (PreparedStatement ps = connection.prepareStatement(query)) {
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            liste.add(new Object[]{
	                rs.getString("matiere"),      // ⚠️ ATTENTION ICI (pas nom_cours)
	                rs.getString("numero"),
	                rs.getString("jour_semaine"),
	                rs.getTime("heure_debut"),
	                rs.getInt("duree_minutes") + " min"
	            });
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return liste;
	}

}