package BaseDedonnee;
	import java.sql.DriverManager;
	import java.sql.SQLException;
	import java.sql.Connection;

	public class DatabaseConnection {
		public static String url = "jdbc:mysql://localhost:3306/univ_scheduler";
		private static String user = "root" ;
		private static String password = "" ;
		private static Connection connection = null;
		public static Connection getConnection() {
			if(connection == null) {
				try {
					//Class.forName("com.mysql.cj.jdbc.Driver");
					connection = DriverManager.getConnection(url,user,password);
					System.out.println("Connexion a univ_scheduler reussie!");
				}catch (SQLException e) {
					System.err.println("Erreur de connexion a la base de donnee");
					e.printStackTrace();
				}
			}
			return connection;
		}   
	} 

