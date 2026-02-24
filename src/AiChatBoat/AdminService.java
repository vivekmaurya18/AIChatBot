package AiChatBoat;

import java.sql.*;
import java.util.Scanner;

public class AdminService {

    public static void addResponse(Scanner sc) throws SQLException {

        System.out.print("Enter keyword: ");
        String keyword = sc.nextLine();

        System.out.print("Enter response: ");
        String response = sc.nextLine();

        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO responses(keyword,response) VALUES (?,?)";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, keyword);
        ps.setString(2, response);
        ps.executeUpdate();

        System.out.println("Response Added Successfully!");
    }
}