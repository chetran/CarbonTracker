package Models;

import ApiManager.CarbonFileManager;
import ApiManager.CarbonWrapper;
import ApiManager.DBWrapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.HashMap;
import java.util.Set;


public class FEModel {
    private CarbonWrapper carbonWrapper;
    private DBWrapper db;
    private DatabaseModel dm;
    private String depString;
    private String desString;  

    private final String type = "flight";

    public FEModel(CarbonWrapper cw, DBWrapper db, DatabaseModel dm)
    {
        this.dm = dm;
        this.db = db;
        carbonWrapper = cw;
    }

    public void setDepString(String depString)
    {
        this.depString = depString;
    }

    public void setDesString(String desString)
    {
        this.desString = desString;
    }

    public double getFlightEmissions(String username)
    {
        double emi = carbonWrapper.estimateFlightEmission(depString, desString); 
        Connection conn = db.connection();
        String query = "INSERT INTO EstimationHistory (username, type, estimation) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, "flight");
            preparedStatement.setDouble(3, emi);
            preparedStatement.executeUpdate();
            return emi;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return emi;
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
