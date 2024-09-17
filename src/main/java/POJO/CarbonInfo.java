package POJO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CarbonInfo {
    public Data data;  // Nested "data" object

    public String toString() {
        return String.format("""
                {
                    "data" : {
                        "id" : %s,
                        "type" : %s,
                        "attributes" : {
                            "name" : %s,
                            "number_of_models" : %d,
                            "year" : %d,
                            "vehicle_make" : %s
                        }
                    }
                }
                """, data.id, data.type, data.attributes.name, data.attributes.number_of_models, data.attributes.year, data.attributes.vehicle_make);
    }
}