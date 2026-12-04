class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String in, int expected) {}

        TestCase[] tests = {
                new TestCase("abcacbd", 1),
                new TestCase("abc", 1),
                new TestCase("abcdab", -1)
                };
        // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int actual = s.firstMatchingIndex(test.in);
            assert test.expected == actual : "firstMatchingIndex('%s') == %s, want %s".formatted(test.in, actual,
                    test.expected);
        }
    }

    public int firstMatchingIndex(String s) {
        for (int i = 0; i <= s.length() / 2; i++) {
            if (s.charAt(i) == s.charAt(s.length() - 1 - i)) {
                return i;
            }
        }
        return -1;
    }

}