package ajout_table_DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ajout_table.Cours;
import BaseDedonnee.DatabaseConnection;

public class UtilisateurDao{
	private Connection connection = DatabaseConnection.getConnection();
	public boolean login(String email , String mdp) {
		String query = "select * from utilisateur where e_mail = ? and mot_de_pass = ?";
		try(PreparedStatement ps = connection.prepareStatement(query)){
			ps.setString(1, email);
			ps.setString(2, mdp);
			ResultSet rs = ps.executeQuery();
			return rs.next();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}