package ajout_table_DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ajout_table.Cours;
import BaseDedonnee.DatabaseConnection;

public class EquipementDao {
	private Connection connection = DatabaseConnection.getConnection();
	public void ajouter(int idequipement , String nom) {
		String query = "insert into equipement(id_equipement,nom_equipement) values(?,?)";
		try(PreparedStatement ps = connection.prepareStatement(query)){
			ps.setInt(1, idequipement);
			ps.setString(2, nom);
			ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
