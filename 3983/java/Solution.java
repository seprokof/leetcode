class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String in1, String in2, boolean expected) {}

        TestCase[] tests = {
                new TestCase("cat", "chat", true),
                new TestCase("plane", "apple", false)
                };
        // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            boolean actual = s.canMakeSubsequence(test.in1, test.in2);
            assert test.expected == actual : "canMakeSubsequence('%s', '%s') == %s, want %s".formatted(test.in1,
                    test.in2, actual, test.expected);
        }
    }

    public boolean canMakeSubsequence(String s, String t) {
        int sLen = s.length();
        if (sLen > t.length()) {
            return false;
        }
        int first = 0; // first pointer without replacement
        int second = 0; // second pointer with replacement
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            if (s.charAt(first) == ch) {
                first++;
            }
            first = Math.max(first, second + 1);
            if (first == sLen) {
                return true;
            }
            if (s.charAt(second) == ch) {
                second++;
            }
        }
        return false;
    }

}