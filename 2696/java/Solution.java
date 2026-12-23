class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String in, int expected) {}

        TestCase[] tests = {
                new TestCase("ABFCACDB", 2),
                new TestCase("ACBBD", 5)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int actual = s.minLength(test.in);
            assert test.expected == actual : "minLength('%s') = %s, want %s".formatted(test.in, actual, test.expected);
        }
    }

    public int minLength(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (sb.length() > 0 && ((ch == 'B' && sb.charAt(sb.length() - 1) == 'A')
                    || (ch == 'D' && sb.charAt(sb.length() - 1) == 'C'))) {
                sb.setLength(sb.length() - 1);
            } else {
                sb.append(ch);
            }
        }
        return sb.length();
    }

}