package arpittest;

import java.sql.*;

public class UserRepository {

    private Connection connect() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/lost_and_found",
                "root",
                "12345"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void save(User user) {
        try {
            Connection conn = connect();

            String sql = "INSERT INTO users(username,email,password,role) VALUES(?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, user.username);
            ps.setString(2, user.email);
            ps.setString(3, user.password);
            ps.setString(4, "user");

            ps.executeUpdate();

            conn.close();

            System.out.println("User Registered!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public User getUserByUsername(String username) {
        try {
            Connection conn = connect();

            String sql = "SELECT * FROM users WHERE TRIM(username)=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User u = new User();
                u.username = rs.getString("username");
                u.password = rs.getString("password");
                u.role=rs.getString("role");
                return u;
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    public void saveLostItem(String name, String loc, String date, String time, String desc, String user) {
        String sql = "INSERT INTO lost_items (item_name, location, lost_date, lost_time, description, reported_by) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = connect(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, name);
            ps.setString(2, loc);
            ps.setString(3, date);   // The DatePicker value
            ps.setString(4, time);   // The time string
            ps.setString(5, desc);   // The description text
            ps.setString(6, user);   // The logged-in username

            ps.executeUpdate();
            System.out.println("✅ Data saved to lost_items table for: " + name);
            
        } catch (Exception e) {
            System.out.println("❌ Database Error in saveLostItem: " + e.getMessage());
            e.printStackTrace();
        }
    }
}