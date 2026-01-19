package assisgnment.problems;

import java.sql.*;
import java.util.Scanner;

public class InsertSale {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shopdb";
        String user = "root";
        String pass = "password";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Product ID for Sale: ");
            int prodId = sc.nextInt();
            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();
            java.sql.Date saleDate = new java.sql.Date(System.currentTimeMillis());

            String sql = "INSERT INTO sales(prod_id, quantity, sale_date) VALUES(?,?,?)";
            try (PreparedStatement pst = con.prepareStatement(sql)) {
                pst.setInt(1, prodId);
                pst.setInt(2, qty);
                pst.setDate(3, saleDate);

                pst.executeUpdate();
                System.out.println("Sale transaction inserted!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
