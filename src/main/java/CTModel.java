import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class CTModel {
    private HashMap<String, HashMap<String, String>> carData;
    private String make;
    public CTModel()
    {
        loadCarDataFromFile();
    }
    private void loadCarDataFromFile() {
        //this one won't work!!!!
        try (FileInputStream fileIn = new FileInputStream("");
             ObjectInputStream in = new ObjectInputStream(fileIn)) {
            this.carData = (HashMap<String, HashMap<String, String>>) in.readObject();
            System.out.println("Car data loaded from file.");
        } catch (Exception e) {
            System.err.println("Error loading car data: " + e.getMessage());
        }
    }
    // get and set temp added suspect future use when communicating with api.
    public void setMake(String make)
    {
        this.make = make;
    }
    public String getMake()
    {
        return make;
    }

    public HashMap<String, HashMap<String, String>> getCarData() {
        return carData;
    }
    public List<String> getCarModel(String make)
    {
        if (make != null) {
            HashMap<String, String> modelsMap = carData.get(make.toLowerCase());
            // Sort the models alphabetically
            List<String> sortedModels = new ArrayList<>(modelsMap.keySet());
            Collections.sort(sortedModels);  // Sort models alphabetically
            return sortedModels;
        }
        return null; //should be a correct throw and stuff later on
    }
    //calc it when button is pressed
    public void calcCarCarbonEmission()
    {


    }
    //give it to the view
    public int getCarCarbonEmission() throws Exception
    {
        return 0;
    }
}
