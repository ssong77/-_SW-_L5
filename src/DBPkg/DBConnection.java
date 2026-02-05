package DBPkg;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	public static Connection getConnection() throws Exception {
		Class.forName("oracle.jdbc.OracleDriver");
		
		// 1. DB 접속 주소 (localhost:1521:xe)
		// 2. 계정 아이디 (system)
		// 3. 비밀번호 (1234)
		Connection con = DriverManager.getConnection(
			"jdbc:oracle:thin:@localhost:1521:xe", 
			"system", 
			"1234"
		);
		
		return con;
	}
}