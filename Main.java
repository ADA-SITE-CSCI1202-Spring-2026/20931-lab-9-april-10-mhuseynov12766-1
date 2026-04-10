public class Main {
    public static void main(String[] args) {
        GenericNumeric<Double> num = new GenericNumeric<>(9.76);

        System.out.println("Reciprocal number is " + num.reciprocal());
        System.out.println("Fractional number is " + num.fractional());
        System.out.println("Absolute equal is " +
                GenericNumeric.absoluteEqual(-5.0, 5.0f));
    }
}