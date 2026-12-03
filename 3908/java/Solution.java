class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int in1, int in2, boolean expected) {}

        TestCase[] tests = {
                new TestCase(101, 0, true),
                new TestCase(232, 2, false),
                new TestCase(5, 1, false)
                };
        // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            boolean actual = s.validDigit(test.in1, test.in2);
            assert test.expected == actual : "validDigit(%s, %s) == %s, want %s".formatted(test.in1, test.in2, actual,
                    test.expected);
        }
    }

    public boolean validDigit(int n, int x) {
        boolean hasX = false;
        while (n > 9) {
            if (n % 10 == x) {
                hasX = true;
            }
            n /= 10;
        }
        return hasX && n != x;
    }

}