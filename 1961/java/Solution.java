import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String in1, String[] in2, boolean expected) {}

        TestCase[] tests = {
                new TestCase("iloveleetcode", new String[] { "i", "love", "leetcode", "apples" }, true),
                new TestCase("iloveleetcode", new String[] { "apples", "i", "love", "leetcode" }, false)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            boolean actual = s.isPrefixString(test.in1, test.in2);
            assert test.expected == actual : "isPrefixString(%s, %s) = %s, want %s".formatted(test.in1,
                    Arrays.toString(test.in2), actual, test.expected);
        }
    }

    public boolean isPrefixString(String s, String[] words) {
        int sLen = s.length();
        int i = 0;
        for (String word : words) {
            if (i == sLen) {
                return true;
            } else if (sLen - i < word.length()) {
                return false;
            }
            for (int j = 0; j < word.length(); j++, i++) {
                if (s.charAt(i) != word.charAt(j)) {
                    return false;
                }
            }
        }
        return i == sLen;
    }

}