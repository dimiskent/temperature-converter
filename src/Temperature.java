public class Temperature {
    public double celToFahr(double celsius) {
        return (celsius * 1.8) + 32;
    }
    public double fahrToCel(double fahrenheit) {
        return (fahrenheit - 32) / 1.8;
    }
}
