import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONObject; // Uses the library you have
import org.json.JSONArray;

public class SmartBot extends JFrame implements ActionListener {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    
    // OOP: Composition
    private DBConnection db = new DBConnection();
    private ArrayList<String> localHistory = new ArrayList<>();

    public SmartBot() {
        setTitle("Java SmartBot - AI & Database Integration");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        chatArea.setBackground(new Color(30, 30, 30));
        chatArea.setForeground(Color.GREEN);
        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        inputField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        
        sendButton = new JButton("Send");
        sendButton.addActionListener(this);

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String userText = inputField.getText().trim();
        if (userText.isEmpty()) return;

        chatArea.append("You: " + userText + "\n");
        localHistory.add("User: " + userText);
        inputField.setText("");

        // MULTITHREADING: Prevents GUI freezing
        new Thread(() -> {
            chatArea.append("Bot is typing...\n");
            String botResponse = fetchAIResponse(userText);

            SwingUtilities.invokeLater(() -> {
                chatArea.append("Bot: " + botResponse + "\n\n");
                localHistory.add("Bot: " + botResponse);
            });

            db.saveConversation(userText, botResponse);
        }).start(); 
    }

    // ROBUST API METHOD (Uses JSON Library + Error Handling)
    private String fetchAIResponse(String prompt) {
        String apiKey = "AIzaSyD98DWDinuJk_fSaOTpYAoT0G1O-C7IsQo"; // Your Key
        String apiUrl = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + apiKey;
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            // Use JSONObject to create safe JSON
            JSONObject textPart = new JSONObject();
            textPart.put("text", prompt);

            JSONObject parts = new JSONObject();
            parts.put("parts", new JSONArray().put(textPart));

            JSONObject payload = new JSONObject();
            payload.put("contents", new JSONArray().put(parts));

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = payload.toString().getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int responseCode = conn.getResponseCode();

            if (responseCode == HttpURLConnection.HTTP_OK) {
                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line.trim());
                }
                
                JSONObject jsonResponse = new JSONObject(response.toString());
                return jsonResponse.getJSONArray("candidates")
                        .getJSONObject(0)
                        .getJSONObject("content")
                        .getJSONArray("parts")
                        .getJSONObject(0)
                        .getString("text");
            } else {
                // READ THE REAL ERROR
                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getErrorStream(), "utf-8"));
                StringBuilder errorMsg = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    errorMsg.append(line);
                }
                System.err.println("GOOGLE API ERROR: " + errorMsg.toString());
                return "Error: Code " + responseCode + ". See CMD window for details.";
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "Connection Error: " + e.getMessage();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SmartBot());
    }
}