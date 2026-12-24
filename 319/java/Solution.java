class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int in, int expected) {}

        TestCase[] tests = {
                new TestCase(3, 1),
                new TestCase(0, 0),
                new TestCase(1, 1)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int actual = s.bulbSwitch(test.in);
            assert test.expected == actual : "bulbSwitch(%s) = %s, want %s".formatted(test.in, actual, test.expected);
        }
    }

    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }

}