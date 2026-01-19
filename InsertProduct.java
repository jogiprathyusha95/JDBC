package assisgnment.problems;

import java.sql.*;
import java.util.Scanner;

public class InsertProduct {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shopdb";
        String user = "root";
        String pass = "password";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Product ID: ");
            int prodId = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Category ID: ");
            int catId = sc.nextInt();
            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            String sql = "INSERT INTO product(prod_id, name, category_id, price) VALUES(?,?,?,?)";
            try (PreparedStatement pst = con.prepareStatement(sql)) {
                pst.setInt(1, prodId);
                pst.setString(2, name);
                pst.setInt(3, catId);
                pst.setDouble(4, price);

                pst.executeUpdate();
                System.out.println("Product inserted successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
