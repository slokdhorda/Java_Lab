
import java.sql.*;
import java.util.*;

class JDBCInsert {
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

        Statement st = con.createStatement();

        int i = st.executeUpdate(
            "insert into student values(" + r + ",'" + n + "'," + m + ")");

        System.out.println(i + " Record Inserted");

        con.close();
    }
}
    