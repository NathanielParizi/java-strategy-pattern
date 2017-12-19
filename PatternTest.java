public class PatternTest extends StrategyExample {
    public static void main(String[] args) throws Exception {
        assert total(2000, 2, FLAT) == 2500;
        assert total(2000, 2, BY_WEIGHT) == 2300;
        System.out.println("Tests passed");
    }
}
