package conversion.length;

public class Millimeter {
    public double millimeterToCentimeter(double millimeter) {
        return millimeter / 10;
    }

    public double millimeterToMeter(double millimeter) {
        return millimeter / 1000;
    }

    public double millimeterToKilometer(double millimeter) {
        return millimeter / 1000000;
    }
}
