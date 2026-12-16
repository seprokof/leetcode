import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String[] in1, String[] in2, boolean expected) {}

        TestCase[] tests = {
                new TestCase(new String[] { "ab", "c" }, new String[] { "a", "bc" }, true),
                new TestCase(new String[] { "a", "cb" }, new String[] { "ab", "c" }, false),
                new TestCase(new String[] { "abc", "d", "defg" }, new String[] { "abcddefg" }, true)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            boolean actual = s.arrayStringsAreEqual(test.in1, test.in2);
            assert test.expected == actual : "arrayStringsAreEqual(%s, %s) = %s, want %s"
                    .formatted(Arrays.toString(test.in1), Arrays.toString(test.in2), actual, test.expected);
        }
    }

    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder sb1 = new StringBuilder();
        for (String w : word1) {
            sb1.append(w);
        }
        StringBuilder sb2 = new StringBuilder();
        for (String w : word2) {
            sb2.append(w);
        }
        return sb1.toString().equals(sb2.toString());
    }

}