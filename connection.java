package Banking;

import java.sql.Connection;
import java.sql.DriverManager;

public class connection {
        static Connection con;
        public static Connection getConnection() {
        	try {
        		String mysqlJDBCDriver = "com.mysql.cj.jdbc.Driver";
        		String url = "jdbc:mysql://localhost:3306/bank";
        		String user = "root";
        		String pass= "Nilesh@98";
        		Class.forName(mysqlJDBCDriver);
        		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank","root","Nilesh@98");
        	} catch (Exception e) {
        		System.out.println("connection failed!"+e.getMessage());
        	}
        	return con;
	}

}
