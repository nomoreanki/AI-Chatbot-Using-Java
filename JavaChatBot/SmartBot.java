import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONObject;

public class SmartBot extends JFrame implements ActionListener {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private ArrayList<String> localHistory = new ArrayList<>();

    public SmartBot() {
        setTitle("SmartBot Client - Review 2 (Servlet Implementation)");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        chatArea.setBackground(new Color(30, 30, 30));
        chatArea.setForeground(Color.CYAN); // Changed color to differentiate Review 2
        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        inputField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        
        sendButton = new JButton("Send to Server");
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
        inputField.setText("");

        // MULTITHREADING: Communication with Servlet happens in background
        new Thread(() -> {
            SwingUtilities.invokeLater(() -> chatArea.append("Bot is thinking...\n"));
            
            String botResponse = callServlet(userText);

            SwingUtilities.invokeLater(() -> {
                chatArea.append("Bot: " + botResponse + "\n\n");
            });
        }).start(); 
    }

    // NEW METHOD: Calls your local Java Servlet
    private String callServlet(String prompt) {
        try {
            // Address of your Tomcat Servlet
            URL url = new URL("http://localhost:8080/ChatBotWeb/chat");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            // Create JSON to send to Servlet
            JSONObject jsonInput = new JSONObject();
            jsonInput.put("message", prompt);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(jsonInput.toString().getBytes("utf-8"));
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
                return jsonResponse.getString("response");
            } else {
                return "Servlet Error: Code " + responseCode;
            }

        } catch (Exception e) {
            return "Connection Error: Ensure Tomcat is running. " + e.getMessage();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SmartBot());
    }
}