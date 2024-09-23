import java.util.*;

public class CTModel {
    private CarbonWrapper carbonWrapper;
    private DatabaseWrapper databaseWrapper;
    private String carMake, carModel, carYear;
    private int distance;

    public CTModel(String apiKey) {
        carbonWrapper = new CarbonWrapper(apiKey);
        /*
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || user == null || password == null) {
            throw new IllegalStateException("Database environment variables are not set.");
        }

        databaseWrapper = new DatabaseWrapper(url, user, password);
        databaseWrapper.connect();
         */
    }

    public Set<String> getAllMakes() {
        return carbonWrapper.getAllMakes();
    }

    public Set<String> getModelsFromMake() {
        return carbonWrapper.getModels(carMake);
    }

    public Set<String> getYearsFromModel() {
        return carbonWrapper.getModelYears(this.carMake, this.carModel);
    }

    public void setMake(String carMake) {
        this.carMake = carMake;
    }

    public void setModel(String carModel) {
        this.carModel = carModel;
    }

    public void setCarYear(String carYear) {
        this.carYear = carYear;
    }

    public void setDistance(Integer distance) {
        this.distance = distance;
    }

    public int getCarCarbonEmission() {
        return carbonWrapper.estimateCarEmission(this.carMake, this.carModel, this.carYear, this.distance);
    }
}
