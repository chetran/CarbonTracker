package Models;

import java.util.*;

/*
  *** (Most methods in the Models or Controller are just place holders/(for test purposes) and will be handled in detail by the logic group)
 */
public class CTModel {
    private CarbonWrapper carbonWrapper;
    private String carMake, carModel, carYear;
    private int distance;

    public CTModel(String apiKey)
    {
        carbonWrapper = new CarbonWrapper(apiKey);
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
        return carbonWrapper.getModelYears(this.carMake, this.carModel);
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

    public void setDistance(Integer distance)
    {
        this.distance = distance;
    }

    public int getCarCarbonEmission()
    {
        return carbonWrapper.estimateCarEmission(this.carMake, this.carModel, this.carYear, this.distance);
    }
}
