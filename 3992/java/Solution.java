class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String in1, char in2, char in3, String expected) {}

        TestCase[] tests = {
                new TestCase("aabc", 'a', 'c', "cbaa"),
                new TestCase("dcab", 'd', 'b', "cabd"),
                new TestCase("axe", 'o', 'x', "axe")
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            String actual = s.rearrangeString(test.in1, test.in2, test.in3);
            assert isCorrectResult(test.in1, test.in2, test.in3,
                    actual) : "findKthPositive('%s', '%s', '%s') = '%s', want i.e. '%s'".formatted(test.in1, test.in2,
                            test.in3, actual, test.expected);
        }
    }

    private static boolean isCorrectResult(String original, char ch1, char ch2, String result) {
        if (original.length() != result.length()) {
            return false;
        }
        int[] freq = new int[26];
        int lastCh2Index = -1;
        int firstCh1Index = -1;
        for (int i = 0; i < result.length(); i++) {
            freq[original.charAt(i) - 'a']++;
            char r = result.charAt(i);
            freq[r - 'a']--;
            if (r == ch1 && firstCh1Index == -1) {
                firstCh1Index = i;
            }
            if (r == ch2) {
                lastCh2Index = i;
            }
        }
        if (lastCh2Index > -1 && firstCh1Index > -1 && lastCh2Index >= firstCh1Index) {
            return false;
        }
        for (int f : freq) {
            if (f != 0) {
                return false;
            }
        }
        return true;
    }

    public String rearrangeString(String s, char x, char y) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == y) {
                sb.insert(0, ch);
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

}