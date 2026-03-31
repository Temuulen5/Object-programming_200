package org.example.homework;

public class Temperature {

    private double temp;
    private String status = "F";

    public Temperature() {
        this.temp = 0.0;
    }

    public Temperature(double temp) {
        this.temp = temp;
    }

    private double toFahrenheit() {
        status = "F";
        double newTemp = (temp * 9.0 / 5.0) + 32;
        return newTemp;
    }

    private double toCelsius() {
        status = "C";
        double newTemp = (temp - 32) * 5.0 / 9.0;
        return newTemp;
    }

    public void setFahrenheit() {
        if (status.equals("C")) {
            status = "F";
            this.temp = toFahrenheit();
        }
    }

    public void setCelsius() {
        if (status.equals("F")) {
            this.temp = toCelsius();
        }
    }

    @Override
    public String toString() {
        return "Temperature = " + temp + status;
    }
}
