package POJO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@JsonIgnoreProperties(ignoreUnknown = true)
public class Attributes {
    public String name;
    public int number_of_models;
    public int year;
    public String vehicle_make;
}