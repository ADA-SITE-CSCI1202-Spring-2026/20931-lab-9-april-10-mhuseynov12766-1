public class PairMain {
    public static void main(String[] args) {

        Pair<String, Integer> p1 = new Pair<>("Age", 22);
        Pair<String, Integer> p2 = new Pair<>("Age", 22);

        System.out.println(p1); // (Age, 22)

        System.out.println("Key: " + p1.getKey());
        System.out.println("Value: " + p1.getValue());

        System.out.println("Are equal? " + p1.equals(p2));

        // Different types
        Pair<Integer, String> p3 = new Pair<>(1, "One");
        System.out.println(p3);
    }
}
