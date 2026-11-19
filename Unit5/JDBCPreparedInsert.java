
import java.sql.*;
import java.util.*;

class JDBCPreparedInsert {
    public static void main(String args[]) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");

        Connection con = DriverManager.getConnection(
            "jdbc:oracle:thin:@localhost:1521:xe", "system", "password");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        int r = sc.nextInt();

        System.out.print("Enter Name: ");
        String n = sc.next();

        System.out.print("Enter Marks: ");
        int m = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
            "insert into student values(?,?,?)");

        ps.setInt(1, r);
        ps.setString(2, n);
        ps.setInt(3, m);

        int i = ps.executeUpdate();

        System.out.println(i + " Record Inserted");

        con.close();
    }
}
