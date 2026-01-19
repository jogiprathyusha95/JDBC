package assisgnment.problems;

import java.sql.*;

public class CategoryAveragePrice {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shopdb";
        String user = "root";
        String pass = "password";

        String sql = "SELECT c.description, AVG(p.price) AS avg_price " +
                     "FROM product p JOIN category c ON p.category_id = c.category_id " +
                     "GROUP BY c.description";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("Category\tAverage Price");
            while (rs.next()) {
                System.out.println(rs.getString("description") + "\t" + rs.getDouble("avg_price"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
