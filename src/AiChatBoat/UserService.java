package AiChatBoat;

import java.sql.*;
import java.util.Scanner;

public class UserService {

    public static User login(Scanner sc) throws SQLException {

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        Connection con = DBConnection.getConnection();

        String query = "SELECT role FROM users WHERE username=? AND password=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Login Successful!");
            return new User(username, rs.getString("role"));
        }

        System.out.println("Invalid Credentials!");
        return null;
    }

    public static void register(Scanner sc) throws SQLException {

        System.out.print("Choose Username: ");
        String username = sc.nextLine();

        System.out.print("Choose Password: ");
        String password = sc.nextLine();

        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO users(username,password) VALUES (?,?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, username);
        ps.setString(2, password);
        ps.executeUpdate();

        System.out.println("Registration Successful!");
    }
}