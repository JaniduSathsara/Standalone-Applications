package model;
import lombok.*;

@Data
@AllArgsConstructor
@ToString

public class CustomerModel {
    private String id;
    private String name;
    private String city;
    private double salary;

    public CustomerModel(String string, String string1, String string2, double Double) {


    }
}
