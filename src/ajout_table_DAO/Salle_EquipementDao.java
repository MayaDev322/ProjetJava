package ajout_table_DAO;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ajout_table.Cours;
import BaseDedonnee.DatabaseConnection;
public class Salle_EquipementDao{
	private Connection connection = DatabaseConnection.getConnection();
	public void assigner(int idSalle ,int idEquip,int qte) {
		String query = "insert into salle_equipement (id_salle,id_equipement,quantite) values (?,?,?)";
		try(PreparedStatement ps = connection.prepareStatement(query)){
			ps.setInt(1,idSalle);
			ps.setInt(2,idEquip);
			ps.setInt(3,qte);
			ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
