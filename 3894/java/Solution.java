import java.util.Objects;

class Solution {

    private static final String INVALID = "Invalid";
    private static final String GREEN = "Green";
    private static final String ORANGE = "Orange";
    private static final String RED = "Red";

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int in, String expected) {}

        TestCase[] tests = {
                new TestCase(60, RED),
                new TestCase(5, INVALID)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            String actual = s.trafficSignal(test.in);
            assert Objects.equals(test.expected, actual) : "trafficSignal(%s) = '%s', want '%s'".formatted(test.in,
                    actual, test.expected);
        }
    }

    public String trafficSignal(int timer) {
        if (timer == 0) {
            return GREEN;
        } else if (timer == 30) {
            return ORANGE;
        } else if (timer > 30 && timer <= 90) {
            return RED;
        } else {
            return INVALID;
        }
    }

}