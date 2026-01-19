package assisgnment.problems;


import java.sql.*;
import java.util.*;

public class UpdateProduct {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shopdb";
        String user = "root";
        String pass = "password";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Product ID to update: ");
            int prodId = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter new Product Name: ");
            String newName = sc.nextLine();

            String sql = "UPDATE product SET name=? WHERE prod_id=?";
            try (PreparedStatement pst = con.prepareStatement(sql)) {
                pst.setString(1, newName);
                pst.setInt(2, prodId);

                int rows = pst.executeUpdate();
                if (rows > 0) {
                    System.out.println("Product updated successfully!");
                } else {
                    System.out.println("Product ID not found.");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
