package assisgnment.problems;

import java.sql.*;

public class ProductTransaction {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shopdb";
        String user = "root";
        String pass = "password";

        try (Connection con = DriverManager.getConnection(url, user, pass)) {
            con.setAutoCommit(false); // start transaction

            try (PreparedStatement pst1 = con.prepareStatement("UPDATE product SET price=? WHERE prod_id=?");
                 PreparedStatement pst2 = con.prepareStatement("UPDATE product SET price=? WHERE prod_id=?")) {

                // Update first product
                pst1.setDouble(1, 500.0);
                pst1.setInt(2, 101);
                pst1.executeUpdate();

                // Update second product
                pst2.setDouble(1, 750.0);
                pst2.setInt(2, 102);
                pst2.executeUpdate();

                con.commit();
                System.out.println("Transaction committed successfully!");

            } catch (SQLException e) {
                con.rollback();
                System.out.println("Transaction failed! Rolled back.");
                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
