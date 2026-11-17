import java.text.SimpleDateFormat;
import java.util.Date;

class Main {
    public static void main(String args[]) {
        Date d = new Date();

        SimpleDateFormat f1 = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat f2 = new SimpleDateFormat("dd-MM-yyyy");
        SimpleDateFormat f3 = new SimpleDateFormat("EEEE, MMMM dd, yyyy");
        SimpleDateFormat f4 = new SimpleDateFormat("hh:mm:ss a");

        System.out.println("Date: " + f1.format(d));
        System.out.println("Date: " + f2.format(d));
        System.out.println("Date: " + f3.format(d));
        System.out.println("Time: " + f4.format(d));
    }
}