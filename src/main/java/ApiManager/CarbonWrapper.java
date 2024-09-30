package ApiManager;

import org.json.JSONObject;

public class CarbonWrapper {
    private final CarbonHTTP cHTTPs;
    private final DBWrapper db;

    public CarbonWrapper(String apiKey, DBWrapper db) {
        this.cHTTPs = new CarbonHTTP(apiKey);
        this.db = db;
    }
    public int estimateCarEmission(String make, String model, String year,  int km) {
        String jsonData = String.format("""
                {
                  "type": "vehicle",
                  "distance_unit": "km",
                  "distance_value": %d,
                  "vehicle_model_id": "%s"
                }
                """, km, db.getID(make, model, year));
        JSONObject json = CTJsonConverter.getJson(cHTTPs.POSTRequest("estimates", jsonData));
        return json.getJSONObject("data").getJSONObject("attributes").getInt("carbon_g");
    }
    public int estimateEleEmission(String kwh, String country) {
        String stringJson = String.format("""
                {
                    "type": "electricity",
                    "electricity_unit": "kwh",
                    "electricity_value": %s,
                    "country": "%s"
                }
                """, Integer.valueOf(kwh), country);
        JSONObject json = CTJsonConverter.getJson(cHTTPs.POSTRequest("estimates", stringJson));
        return json.getJSONObject("data").getJSONObject("attributes").getInt("carbon_g");
    }
}
