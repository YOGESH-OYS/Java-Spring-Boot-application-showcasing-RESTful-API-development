package JDBC;

import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException {

        String sql = "select * from users";
        Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres","postgres","2580");

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

// Print column names (optional)
        ResultSetMetaData meta = rs.getMetaData();
        int columnCount = meta.getColumnCount();

        for (int i = 1; i <= columnCount; i++) {
            System.out.print(meta.getColumnName(i) + "\t");
        }
        System.out.println("\n-------------------------------------");

// Print rows
        while (rs.next()) {
            for (int i = 1; i <= columnCount; i++) {
                System.out.print(rs.getString(i) + "\t");
            }
            System.out.println();
        }
        con.close();
    }
}
