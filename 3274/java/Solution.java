class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String in1, String in2, boolean expected) {}

        TestCase[] tests = {
                new TestCase("a1", "c3", true),
                new TestCase("a1", "h3", false)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            boolean actual = s.checkTwoChessboards(test.in1, test.in2);
            assert test.expected == actual : "checkTwoChessboards('%s', '%s') = %s, want %s".formatted(test.in1,
                    test.in2, actual, test.expected);
        }
    }

    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        return isBlack(coordinate1) == isBlack(coordinate2);
    }

    private static boolean isBlack(String coordinate) {
        return (coordinate.charAt(0) - 'a') % 2 == (coordinate.charAt(1) - '0') % 2;
    }

}