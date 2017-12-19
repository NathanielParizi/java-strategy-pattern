public class StrategyExample {
    interface Shipping { int cents(int kilograms); }

    static int total(int subtotal, int kilograms, Shipping shipping) {
        return subtotal + shipping.cents(kilograms);
    }

    static final Shipping FLAT = kg -> 500;
    static final Shipping BY_WEIGHT = kg -> kg * 150;

    public static void main(String[] args) throws Exception {
        System.out.println(total(2000, 2, BY_WEIGHT));
    }
}
