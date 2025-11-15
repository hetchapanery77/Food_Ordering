import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class test {
    public static void main(String[] args) throws SQLException {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/food_ordering_system", "root", "");
        String q = "{call checkPresence(?,?)}";
        CallableStatement cst = con.prepareCall(q);
        cst.setString(1, "raju12@gmail.com");
        cst.executeQuery();
        int r = cst.getInt(2);
        System.out.println(r);

    }
}
