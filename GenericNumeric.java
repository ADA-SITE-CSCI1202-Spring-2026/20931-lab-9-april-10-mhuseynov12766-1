public class GenericNumeric<T extends Number> {
    private T number;

    public GenericNumeric(T number) {
        this.number = number;
    }

    // reciprocal
    public double reciprocal() {
        return 1.0 / number.doubleValue();
    }

    // fractional
    public double fractional() {
        double value = number.doubleValue();
        return value - Math.floor(value);
    }

    // absolute
    public static boolean absoluteEqual(Number a, Number b) {
        return Math.abs(a.doubleValue()) == Math.abs(b.doubleValue());
    }
}