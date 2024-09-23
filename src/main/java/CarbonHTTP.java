import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class CarbonHTTP {
    private final String apiKey;
    private final HttpClient client;

    public CarbonHTTP(String apiKey) {
        this.apiKey = apiKey;
        this.client = HttpClient.newHttpClient();
        apiChecker();

    }

    public JSONObject POSTRequest(String type, String jsonString) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://www.carboninterface.com/api/v1/" + type))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type",     "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonString, StandardCharsets.UTF_8)) // Set the request body
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return new JSONObject(response.body());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new JSONObject("{false}");
    }

    private void apiChecker() {
        if (this.apiKey == null || this.apiKey.isEmpty()) {
            throw new IllegalArgumentException("API key missing.");
        }
        if (GETRequest("auth").strip().equals("HTTP Token: Access denied.")) {
            throw new IllegalArgumentException("Not a valid API key.");
        }
        System.out.println("Valid API Key");
    }

    public String GETRequest(String type) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://www.carboninterface.com/api/v1/" + type))
                .header("Authorization", "Bearer " + this.apiKey)
                .header("Content-Type", "application/json")
                .build();

        // Send the request and receive the response
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "{\"message\":\"failed to send GET request\"}";
    }





}
