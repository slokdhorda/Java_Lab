
import java.sql.*;
import java.util.*;

class JDBCUpdate {
    public static void main(String args[]) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");

        Connection con = DriverManager.getConnection(
            "jdbc:oracle:thin:@localhost:1521:xe", "system", "password");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        int r = sc.nextInt();

        System.out.print("Enter New Marks: ");
        int m = sc.nextInt();

        Statement st = con.createStatement();

        int i = st.executeUpdate(
            "update student set marks=" + m + " where rollno=" + r);

        System.out.println(i + " Record Updated");

        con.close();
    }
}
