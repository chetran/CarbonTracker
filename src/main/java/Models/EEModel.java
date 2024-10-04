package Models;

import ApiManager.CarbonFileManager;
import ApiManager.CarbonWrapper;
import ApiManager.DBWrapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.HashMap;
import java.util.Set;

/*
  *** (Most methods in the Models or Controller are just placeholders/(for test purposes) and will be handled in detail by the logic group)
 */
public class EEModel {
    private CarbonWrapper carbonWrapper;
    private String country;
    private double electricalUsage;
    private DBWrapper db;
    private DatabaseModel dm;
    private final String type = "electricity";

    public EEModel(CarbonWrapper cw, DBWrapper db, DatabaseModel dm)
    {
        this.dm = dm;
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

    public void setElectricalUsage(double kwh)
    {
        this.electricalUsage = kwh;
    }

    public double getElectricalEmission(String username)
    {
        double emi = carbonWrapper.estimateEleEmission(this.electricalUsage, getCountryCode(this.country)); // Add a method in the carbonWrapper that handles the electrical emission data retrieval
        Connection conn = db.connection();
        String query = "INSERT INTO EstimationHistory (username, type, estimation) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, "electricity");
            preparedStatement.setDouble(3, emi);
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
    public double getTotalEmission(String username)
    {
        return dm.getTotalEmissionPerType(username, type);
    }

    public HashMap<Integer,Double> getMonthlyEmissions(String username,int year)
    {
        return dm.getMonthlyEmissionByType(username,type,year);
    }

    public HashMap<Integer,Double> getYearlyEmissions(String username)
    {
        return dm.getYearlyEmissions(username,type);
    }
    public HashMap<Integer,Double> getDailyEmissions(String username, int year, int month)
    {
        return dm.getDailyEmissionByType(username,type,year,month);
    }
}
