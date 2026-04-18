package ajout_table_DAO;


import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ajout_table.Cours;
import BaseDedonnee.DatabaseConnection;

public class BatimentDao {
            private Connection connection = DatabaseConnection.getConnection();
            public void ajouter(String nom,String localisation , int etages) {
            	String query = "insert into batiment (nom , localisation , nbre_etages) values (?,?,?)";
            	try(PreparedStatement ps = connection.prepareStatement(query)){
            		ps.setString(1, nom);
            		ps.setString(2, localisation);
            		ps.setInt(3, etages);
            		ps.executeUpdate();
            		System.out.println("Batiment ajoute avec succes!");
            	}catch(SQLException e) {
            		e.printStackTrace();
            	}
            }       
}
