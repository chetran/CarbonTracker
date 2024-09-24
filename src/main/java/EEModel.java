import java.util.*;

/*
  *** (Most methods in the Models or Controller are just place holders/(for test purposes) and will be handled in detail by the logic group)
 */
public class EEModel {
    private CarbonWrapper carbonWrapper;
    private String country;
    private int electricalUsage;

    public EEModel(String apiKey)
    {
        carbonWrapper = new CarbonWrapper(apiKey);
    }

    public Set<String> getAllCountries()
    {
        return carbonWrapper.getAllCountries(); // // Add a method in the carbonWrapper that handles the retrieval of countries data
    }
    
    public void setCountry(String country)
    {
        this.country = country;
    }

    public void setElectricalUsage(Integer kwh)
    {
        this.electricalUsage = kwh;
    }

    public int getElectricalEmission()
    {
        return carbonWrapper.estimateElectricalEmission(this.country, this.electricalUsage); // Add a method in the carbonWrapper that handles the electrical emission data retrieval
    }
}
