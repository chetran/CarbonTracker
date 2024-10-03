package ApiManager;

import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class DistanceWrapper {

    public static void main(String[] args) throws Exception{
        System.out.println(DistanceWrapper.getDistance("stockholm", "göteborg"));
    }

    public static int getDistance(String dep, String dest) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://distanceto.p.rapidapi.com/distance/route"))
                    .header("x-rapidapi-key", "9f98914ef0mshfb00783512e44adp1d9439jsncd1b134507c7")
                    .header("x-rapidapi-host", "distanceto.p.rapidapi.com")
                    .header("Content-Type", "application/json")
                    .method("POST", HttpRequest.BodyPublishers.ofString(String.format("""
                    {
                      "route": [{
                        "name": "%s"
    
                      }, {
                        "name": "%s"
                      }]
                    }
                    """, dep, dest)))
                    .build();
            HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                return -1;
            }
            JSONObject json = new JSONObject(response.body());
            return json.getJSONObject("route").getJSONObject("car").getInt("distance");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}
