package ajout_table_DAO;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ajout_table.Cours;
import BaseDedonnee.DatabaseConnection;

public class CoursDao {
	private Connection connection = DatabaseConnection.getConnection();
	public void ajouter(String matiere,String groupe,int idEnseignant) {
		String query = "insert into cours (matiere,groupe_classe,id_enseignant) values (?,?,?)";
		try(PreparedStatement ps = connection.prepareStatement(query)){
			ps.setString(1, matiere);
			ps.setString(2, groupe);
			ps.setInt(3, idEnseignant);
			ps.executeUpdate();
		}catch(SQLException e ) {
			e.printStackTrace();
		}
		
	}

}
