
import java.sql.*;
import java.util.*;

class JDBCPreparedUpdateDelete {
    public static void main(String args[]) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");

        Connection con = DriverManager.getConnection(
            "jdbc:oracle:thin:@localhost:1521:xe", "system", "password");

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Update");
        System.out.println("2. Delete");
        System.out.print("Enter Choice: ");
        int ch = sc.nextInt();

        if (ch == 1) {
            System.out.print("Enter Roll No: ");
            int r = sc.nextInt();

            System.out.print("Enter New Marks: ");
            int m = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                "update student set marks=? where rollno=?");

            ps.setInt(1, m);
            ps.setInt(2, r);

            System.out.println(ps.executeUpdate() + " Record Updated");
        }
        else if (ch == 2) {
            System.out.print("Enter Roll No: ");
            int r = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                "delete from student where rollno=?");

            ps.setInt(1, r);

            System.out.println(ps.executeUpdate() + " Record Deleted");
        }

        con.close();
    }
}
