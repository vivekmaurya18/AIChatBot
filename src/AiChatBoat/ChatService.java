package AiChatBoat;

import java.sql.*;
import java.util.Scanner;

public class ChatService {

    public static void startChat(User user, Scanner sc) throws SQLException {

        Connection con = DBConnection.getConnection();

        System.out.println("Type 'exit' to stop chatting.");

        while (true) {

            System.out.print("You: ");
            String message = sc.nextLine().toLowerCase();

            if (message.equals("exit")) break;

            String reply = getReply(con, message);

            System.out.println("Bot: " + reply);

            saveChat(con, user.getUsername(), message, reply);
        }
    }

    private static String getReply(Connection con, String message) throws SQLException {

        String query = "SELECT response FROM responses WHERE ? LIKE CONCAT('%', keyword, '%')";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, message);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getString("response");
        }

        return "Sorry, I don't understand.";
    }

    private static void saveChat(Connection con, String username, String userMsg, String botReply)
            throws SQLException {

        String query = "INSERT INTO chat_history(username,user_message,bot_reply) VALUES (?,?,?)";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, username);
        ps.setString(2, userMsg);
        ps.setString(3, botReply);
        ps.executeUpdate();
    }
}
