import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;
import org.json.JSONArray;

@WebServlet("/chat")
public class ChatServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Receive message from the GUI (Client)
        StringBuilder sb = new StringBuilder();
        String line;
        try (BufferedReader reader = request.getReader()) {
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }

        JSONObject inputJson = new JSONObject(sb.toString());
        String userMessage = inputJson.getString("message");

        // 2. Call the AI API (Server-side logic)
        String aiResponse = fetchAIResponse(userMessage);

        // 3. Save to Database (Review 2 requirement: Servlet handles DB)
        DBConnection db = new DBConnection();
        db.saveConversation(userMessage, aiResponse);

        // 4. Send the response back to the GUI
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        JSONObject outputJson = new JSONObject();
        outputJson.put("response", aiResponse);
        
        PrintWriter out = response.getWriter();
        out.print(outputJson.toString());
        out.flush();
    }

    private String fetchAIResponse(String prompt) {
        // Using your working API Key
        String apiKey = "AIzaSyD98DWDinuJk_fSaOTpYAoT0G1O-C7IsQo"; 
        String apiUrl = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + apiKey;

        try {
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            JSONObject textPart = new JSONObject().put("text", prompt);
            JSONObject parts = new JSONObject().put("parts", new JSONArray().put(textPart));
            JSONObject payload = new JSONObject().put("contents", new JSONArray().put(parts));

            try (OutputStream os = conn.getOutputStream()) {
                os.write(payload.toString().getBytes("utf-8"));
            }

            if (conn.getResponseCode() == 200) {
                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder res = new StringBuilder();
                String l;
                while ((l = br.readLine()) != null) res.append(l);
                
                JSONObject jsonRes = new JSONObject(res.toString());
                return jsonRes.getJSONArray("candidates").getJSONObject(0)
                        .getJSONObject("content").getJSONArray("parts")
                        .getJSONObject(0).getString("text");
            }
        } catch (Exception e) {
            return "Server Error: " + e.getMessage();
        }
        return "AI Error";
    }
}