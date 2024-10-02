package ApiManager;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class KwhAverage {
    public static void main(String[] args) throws Exception {
        System.out.println(KwhAverage.getPerDay("SE"));
    }
    public static double getPerDay(String countryCode) {
        return KwhAverage.getPerCapita(countryCode) / 365.0;
    }
    public static double getPerCapita(String countryCode) {
        try {
            HttpClient client = HttpClient.newBuilder().build();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.worldbank.org/v2/country/" + countryCode + "/indicator/EG.USE.ELEC.KH.PC?format=json"))
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JSONArray jsonArray = new JSONArray(response.body());
            JSONArray dataArray = jsonArray.getJSONArray(1);
            for (int i = 0; i < dataArray.length(); i++) {
                JSONObject yearData = dataArray.getJSONObject(i);
            /*
            Some years dont have data for it.
            So the first one that does will suffice.
            */
                if (!yearData.isNull("value")) {
                    //System.out.println(yearData.getJSONObject("country").getString("value"));
                    return yearData.getDouble("value");
                }
            }
        } catch (Exception e ) {
            e.printStackTrace();
        }
        return -1;
    }
}
