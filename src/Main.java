import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

	public static void main(String[] args) {
		
	
	aggiungiGatto(101, "Micio", 3, "Nero");
	aggiungiGatto(102, "Pallino", 5, "Bianco");
	aggiungiGatto(103, "Zampa", 2, "Tigrato");
	aggiungiGatto(104, "Fuffi", 4, "Grigio");
	aggiungiGatto(105, "Luna", 1, "Marrone");

	stampaGatti();
	
	//aggiornaByName(102, "Pippo");
	//cancellaGatto(101);
	//cancellaAll();
	
	}
	
	
public static void aggiungiGatto(int microchip, String nome, int eta, String colore_pelo) {
		Connection conn = null;
		PreparedStatement stmt = null;

		String url = "jdbc:mysql://localhost:3306/gatti"; // nome del database
		String username = "root";
		String password = "root";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection(url, username, password);

		 
			stmt = conn.prepareStatement("INSERT INTO gatto (microchip, nome, eta, colore_pelo) VALUES (?, ?, ?, ?)");
			// impostazione parametri
			stmt.setInt(1, microchip); // 1 è la posizione, id è il valore
			stmt.setString(2, nome);
			stmt.setInt(3, eta);
			stmt.setString(4, colore_pelo);
			stmt.execute();
			System.out.println("Inserimento avvenuto");

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("Classe non trovata");
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di sql");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		} finally {
			if (stmt != null) {
				try {
					stmt.close();
					stmt = null;
				} catch (SQLException e) {
					e.printStackTrace();
					System.out.println("Eccezione durante la chiusura dello statement");
				}
			}if (conn != null) {
				try {
					conn.close();
					conn = null;
				} catch (SQLException e) {
					e.printStackTrace();
					System.out.println("Eccezione durante la chiusura della connessione");
				}
			}
		}
	}



public static void stampaGatti() {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		String url = "jdbc:mysql://localhost:3306/gatti"; 
		String username = "root"; 
		String password = "root"; 

	
	try {
		// caricamento del driver relativo a mysql
		Class.forName("com.mysql.cj.jdbc.Driver");

		// creare la connessione con il metodo getConnection()
		conn = DriverManager.getConnection(url, username, password);

		// creare lo statement, prepara l'invio delle query SQL
		stmt = conn.createStatement();

		String query = "SELECT * FROM gatto";
		rs = stmt.executeQuery(query);
	
		
		while(rs.next()) {
			System.out.println("Gatto: " + rs.getInt(1) + ", nome: "+ rs.getString(2)
			+ ", eta: " + rs.getInt(3)+ ", colore_pelo: " + rs.getString(4));
		}

	} catch (ClassNotFoundException e) {
		e.printStackTrace();
		System.out.println("Classe non trovata");
	} catch (SQLException e) {
		e.printStackTrace();
		System.out.println("Eccezione specifica di sql");
	} catch (Exception e) {
		e.printStackTrace();
		System.out.println("Eccezione generica");
	} finally {
		if (rs != null) {
			try {
				rs.close();
				rs = null;
			} catch (SQLException e) {
				e.printStackTrace();
				System.out.println("Eccezione durante la chiusura di ResultSet");
			}
		}if (stmt != null) {
			try {
				stmt.close();
				stmt = null;
			} catch (SQLException e) {
				e.printStackTrace();
				System.out.println("Eccezione durante la chiusura dello statement");
			}
		}if (conn != null) {
			try {
				conn.close();
				conn = null;
			} catch (SQLException e) {
				e.printStackTrace();
				System.out.println("Eccezione durante la chiusura della connessione");
				}
			}
		}
	}

public static void cancellaGatto(int microchip) {
	
	Connection conn = null;
	PreparedStatement stmt = null;
	
	String url = "jdbc:mysql://localhost:3306/gatti"; 
	String username = "root"; 
	String password = "root"; 

	try {
		// caricamento del driver relativo a mysql
		Class.forName("com.mysql.cj.jdbc.Driver");

		// creare la connessione con il metodo getConnection()
		conn = DriverManager.getConnection(url, username, password);

		String query = "DELETE FROM gatto WHERE microchip = ?";
		stmt = conn.prepareStatement(query);
		stmt.setInt(1, microchip);
		stmt.executeUpdate();
		System.out.print("Gatto avente microchip :" + microchip + " è stato eliminato");
		
	} catch (ClassNotFoundException e) {
		e.printStackTrace();
		System.out.println("Classe non trovata");
	} catch (SQLException e) {
		e.printStackTrace();
		System.out.println("Eccezione specifica di sql");
	} catch (Exception e) {
		e.printStackTrace();
		System.out.println("Eccezione generica");
	} finally {
		if (stmt != null) {
			try {
				stmt.close();
				stmt = null;
			} catch (SQLException e) {
				e.printStackTrace();
				System.out.println("Eccezione durante la chiusura dello statement");
			}
		}

		if (conn != null) {
			try {
				conn.close();
				conn = null;
			} catch (SQLException e) {
				e.printStackTrace();
				System.out.println("Eccezione durante la chiusura della connessione");
				}
			}

		}
	}



public static void cancellaAll() {
	Connection conn = null;
	PreparedStatement stmt = null;
	
	String url = "jdbc:mysql://localhost:3306/gatti"; 
	String username = "root"; 
	String password = "root"; 

	try {
		// caricamento del driver relativo a mysql
		Class.forName("com.mysql.cj.jdbc.Driver");

		// creare la connessione con il metodo getConnection()
		conn = DriverManager.getConnection(url, username, password);

		String query = "DELETE FROM gatto";
		stmt = conn.prepareStatement(query);
		stmt.executeUpdate();
		System.out.println("tutte le righe sono state eliminate");
		
	} catch (ClassNotFoundException e) {
		e.printStackTrace();
		System.out.println("Classe non trovata");
	} catch (SQLException e) {
		e.printStackTrace();
		System.out.println("Eccezione specifica di sql");
	} catch (Exception e) {
		e.printStackTrace();
		System.out.println("Eccezione generica");
	} finally {
		if (stmt != null) {
			try {
				stmt.close();
				stmt = null;
			} catch (SQLException e) {
				e.printStackTrace();
				System.out.println("Eccezione durante la chiusura dello statement");
			}
		}if (conn != null) {
			try {
				conn.close();
				conn = null;
			} catch (SQLException e) {
				e.printStackTrace();
				System.out.println("Eccezione durante la chiusura della connessione");
				}
			}

		}
	}



public static void aggiornaByName(int microchip, String nuovoNome) {
	Connection conn = null;
	PreparedStatement stmt = null;

	String url = "jdbc:mysql://localhost:3306/gatti"; // nome del database
	String username = "root";
	String password = "root";

	try {
		Class.forName("com.mysql.cj.jdbc.Driver");

		conn = DriverManager.getConnection(url, username, password);

        String query = "UPDATE gatto SET nome = ? WHERE microchip = ? ";
		stmt = conn.prepareStatement(query);
		
		// impostazione parametri
		stmt.setString(1, nuovoNome); // nuovo nome
		stmt.setInt(2, microchip);
		stmt.executeUpdate();
		System.out.println("Aggiornamento avvenuto con successo");

	} catch (ClassNotFoundException e) {
		e.printStackTrace();
		System.out.println("Classe non trovata");
	} catch (SQLException e) {
		e.printStackTrace();
		System.out.println("Eccezione specifica di sql");
	} catch (Exception e) {
		e.printStackTrace();
		System.out.println("Eccezione generica");
	} finally {
		try {
			if (stmt != null) {
				stmt.close();
				stmt = null;
			} else {
				System.out.println("Problemi durante la chiusura della connessione");
			}

			if (conn != null) {
				conn.close();
				conn = null;
			} else {
				System.out.println("Problemi durante la chiusura della connessione");
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di sql");
			}
		}
	}
}