package Models;

import ApiManager.CarbonFileManager;
import ApiManager.CarbonWrapper;
import ApiManager.DBWrapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Set;

/*
  *** (Most methods in the Models or Controller are just placeholders/(for test purposes) and will be handled in detail by the logic group)
 */
public class EEModel {
    private CarbonWrapper carbonWrapper;
    private String country;
    private float electricalUsage;
    private DBWrapper db;
    public EEModel(CarbonWrapper cw, DBWrapper db)
    {
        this.db = db;
        carbonWrapper = cw;
    }

    public Set<String> getAllCountries()
    {
        return CarbonFileManager.loadCountries("assets/supportedCountries.txt"); // // Add a method in the carbonWrapper that handles the retrieval of countries data
    }
    public void setCountry(String country)
    {
        this.country = country;
    }

    public void setElectricalUsage(float kwh)
    {
        this.electricalUsage = kwh;
    }

    public float getElectricalEmission(String username)
    {
        float emi = carbonWrapper.estimateEleEmission(this.electricalUsage, EEModel.getCountryCode(this.country)); // Add a method in the carbonWrapper that handles the electrical emission data retrieval
        Connection conn = db.connection();
        String query = "INSERT INTO EstimationHistory (username, type, estimation) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, "electricity");
            preparedStatement.setFloat(3, emi);
            preparedStatement.executeUpdate();
            return emi;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return emi;
    }
    public static String getCountryCode(String c) {
        String[] text = c.split(" ");
        return text[1];
    }
}
