
import java.sql.*;
import java.util.*;

class JDBCDelete {
    public static void main(String args[]) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");

        Connection con = DriverManager.getConnection(
            "jdbc:oracle:thin:@localhost:1521:xe", "system", "password");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        int r = sc.nextInt();

        Statement st = con.createStatement();

        int i = st.executeUpdate(
            "delete from student where rollno=" + r);

        System.out.println(i + " Record Deleted");

        con.close();
    }
}
