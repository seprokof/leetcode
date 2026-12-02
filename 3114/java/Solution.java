import java.util.Objects;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String in, String expected) {}

        TestCase[] tests = {
                new TestCase("1?:?4", "11:54"),
                new TestCase("0?:5?", "09:59")
                };
        // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            String actual = s.findLatestTime(test.in);
            assert Objects.equals(test.expected, actual) : "findLatestTime('%s') == '%s', want '%s'".formatted(test.in,
                    actual, test.expected);
        }
    }

    public String findLatestTime(String s) {
        char[] time = s.toCharArray();
        if (time[0] == '?') {
            if (time[1] == '?') {
                time[0] = '1';
                time[1] = '1';
            } else if (time[1] <= '1') {
                time[0] = '1';
            } else {
                time[0] = '0';
            }
        } else {
            if (time[1] == '?') {
                if (time[0] == '0') {
                    time[1] = '9';
                } else {
                    time[1] = '1';
                }
            }
        }
        if (time[3] == '?') {
            time[3] = '5';
        }
        if (time[4] == '?') {
            time[4] = '9';
        }
        return new String(time);
    }

}