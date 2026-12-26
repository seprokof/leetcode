class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String in, int expected) {}

        TestCase[] tests = {
                new TestCase("aaabc", 3),
                new TestCase("cbbd", 3),
                new TestCase("baadccab", 4)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int actual = s.minimizedStringLength(test.in);
            assert test.expected == actual : "minimizedStringLength('%s') = %s, want %s".formatted(test.in, actual,
                    test.expected);
        }
    }

    public int minimizedStringLength(String s) {
        boolean[] usedLetters = new boolean[26];
        for (int i = 0; i < s.length(); i++) {
            usedLetters[s.charAt(i) - 'a'] = true;
        }
        int result = 0;
        for (boolean ul : usedLetters) {
            if (ul) {
                result++;
            }
        }
        return result;
    }

}