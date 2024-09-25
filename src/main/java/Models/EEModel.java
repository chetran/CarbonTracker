package Models;

import ApiManager.CarbonFileManager;
import ApiManager.CarbonWrapper;

import java.util.Set;

/*
  *** (Most methods in the Models or Controller are just place holders/(for test purposes) and will be handled in detail by the logic group)
 */
public class EEModel {
    private CarbonWrapper carbonWrapper;
    private String country;
    private String electricalUsage;

    public EEModel(CarbonWrapper cw)
    {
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

    public int getElectricalEmission()
    {
        return carbonWrapper.estimateEleEmission(this.electricalUsage, getCountryCode(this.country)); // Add a method in the carbonWrapper that handles the electrical emission data retrieval
    }

    private String getCountryCode(String c) {
        String[] text = c.split(" ");
        return text[1];
    }
}
