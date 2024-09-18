package POJO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Data {
    public String id;
    public String type;
    public Attributes attributes;  // Nested "attributes" object
}