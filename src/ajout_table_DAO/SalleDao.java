package ajout_table_DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ajout_table.Cours;
import BaseDedonnee.DatabaseConnection;
public class SalleDao{
	private Connection connection = DatabaseConnection.getConnection();
	public void rechercherSalles(int capaciteMin,String type) {
		String query = "select * from salle where capacite >= ? and type_salle = ?";
		try(PreparedStatement ps = connection.prepareStatement(query)){
			ps.setInt(1,capaciteMin);
			ps.setString(2,type);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				System.out.println("salle trouve:"+rs.getString("numero"));
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
		public void ajouter(String numero, int capacite, String type, int idBat) {
		    String query = "INSERT INTO salle (numero, capacite, type_salle, id_batiment) VALUES (?, ?, ?, ?)";
		    try (PreparedStatement ps = connection.prepareStatement(query)) {
		        ps.setString(1, numero);
		        ps.setInt(2, capacite);
		        ps.setString(3, type);
		        ps.setInt(4, idBat);
		        ps.executeUpdate();
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		

	}
}

