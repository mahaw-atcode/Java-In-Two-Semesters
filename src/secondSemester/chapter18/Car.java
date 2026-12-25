package secondSemester.chapter18;

import java.io.Serializable;

public class Car implements Serializable
{
    private String registration;
    private String make;
    private double price;

    public Car(String registrationIN, String makeIn, double priceIn)
    {
        registration = registrationIN;
        make = makeIn;
        price = priceIn;
    }

    public String getRegistration()
    {
        return registration;
    }

    public String getMake()
    {
        return make;
    }

    public double getPrice()
    {
        return price;
    }
}