package Models;

import ApiManager.AirportIATASearch;
import ApiManager.CTJsonConverter;
import ApiManager.CarbonWrapper;
import ApiManager.DBWrapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.HashMap;
import java.util.Set;

import org.json.JSONObject;

/*
  *** (Most methods in the Models or Controller are just placeholders/(for test purposes) and will be handled in detail by the logic group)
 */
public class CTModel {
    private CarbonWrapper carbonWrapper;
    private String carMake, carModel, carYear;
    private DBWrapper db;
    private DatabaseModel dm;
    private int distance;
    private final String type = "vehicle";
    public CTModel(CarbonWrapper cw, DBWrapper db, DatabaseModel dm)
    {
        this.db = db;
        this.dm = dm;
        carbonWrapper = cw;
    }
    public Set<String> getAllMakes()
    {
        return carbonWrapper.getAllMakes();
    }
    public Set<String> getModelsFromMake()
    {
        return carbonWrapper.getModels(carMake);
    }
    public Set<String> getYearsFromModel()
    {
        return carbonWrapper.getYears(this.carMake, this.carModel);
    }
    public void setMake(String carMake)
    {
        this.carMake = carMake;
    }
    public void setModel(String carModel)
    {
        this.carModel = carModel;
    }
    public void setCarYear(String carYear)
    {
        this.carYear = carYear;
    }
    public void setDistance(int distance)
    {
        this.distance = distance;
    }

    

    public double getCarCarbonEmission(String username)
    {
        if (this.carMake != null && this.carModel != null && this.carYear != null) {
            double emi = carbonWrapper.estimateCarEmission(this.carMake, this.carModel, this.carYear, this.distance);
            if (emi < 0) {
                throw new IllegalArgumentException("Something went wrong during the estimation, make sure you've inputted everything correctly!");
            }
            Connection conn = db.connection();
            String query = "INSERT INTO EstimationHistory (username, type, estimation) VALUES (?, ?, ?)";
            try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
                preparedStatement.setString(1, username);
                preparedStatement.setString(2, "vehicle");
                preparedStatement.setDouble(3, emi);
                preparedStatement.executeUpdate();
                return emi;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        throw new IllegalArgumentException("Please select a car make/model/year");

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
