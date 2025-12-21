import java.sql.*;

public class DBConnection {
    // Encapsulation: Keeping DB credentials private
    private static final String URL = "jdbc:mysql://localhost:3306/chatbot_db";
    private static final String USER = "root";
    private static final String PASSWORD = "tiger"; // <--- PUT YOUR SQL PASSWORD HERE

    // JDBC: Establishing the connection
    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Method to save chat history
    public void saveConversation(String userMsg, String botMsg) {
        String query = "INSERT INTO chat_logs (user_message, ai_response) VALUES (?, ?)";

        // Exception Handling (Try-with-resources)
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, userMsg);
            pstmt.setString(2, botMsg);
            pstmt.executeUpdate();
            System.out.println("[Database] Conversation saved successfully.");
            
        } catch (SQLException e) {
            System.err.println("[Database Error] Could not save chat: " + e.getMessage());
        }
    }
}