import java.util.*;

public class CTModel {
    private CarbonWrapper carbonWrapper;
    private String carMake;
    private String carModel;
    private int carYear;
    private int distance;


    public CTModel() {
        this(System.getenv("CarbonAPI"));
    }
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
    public Set<Integer> getYearsFromModel()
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
    public void setCarYear(Integer carYear)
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
