package conversion.length;

public class Centimeter {
    public double centimeterToMeter(double centimeter) {
        return centimeter / 100;
    }

    public double centimeterToKilometer(double centimeter) {
        return centimeter / 100000;
    }

    public double centimeterToMillimeter(double centimeter) {
        return centimeter * 10;
    }
}
