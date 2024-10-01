package Models;

import ApiManager.CarbonFileManager;
import ApiManager.CarbonWrapper;
import ApiManager.DBWrapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Set;

/*
  *** (Most methods in the Models or Controller are just place holders/(for test purposes) and will be handled in detail by the logic group)
 */
public class EEModel {
    private CarbonWrapper carbonWrapper;
    private String country;
    private String electricalUsage;
    private DBWrapper db;
    private DatabaseModel dm;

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

    public void setElectricalUsage(String kwh)
    {
        this.electricalUsage = kwh;
    }

    public int getElectricalEmission(String username)
    {
        int emi = carbonWrapper.estimateEleEmission(this.electricalUsage, getCountryCode(this.country)); // Add a method in the carbonWrapper that handles the electrical emission data retrieval
        Connection conn = db.connection();
        String query = "INSERT INTO EstimationHistory (username, type, estimation) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, "electricity");
            preparedStatement.setString(3, String.valueOf(emi));
            preparedStatement.executeUpdate();
            return emi;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return emi;
    }
    private String getCountryCode(String c) {
        String[] text = c.split(" ");
        return text[1];
    }
    public int getTotalEmissionElectrical(String username)
    {
        return dm.getTotalEmissionPerType(username, "electricity");
    }
    /*
    public HashMap<Integer,Integer> getMonthlyEmissions(String username, int year)
    {
        return dm.getMonthlyEmissionPerType(username,"electricity", year);
    }

     */
}
