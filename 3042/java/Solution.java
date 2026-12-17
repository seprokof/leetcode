import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String[] in, int expected) {}

        TestCase[] tests = {
                new TestCase(new String[] { "a", "aba", "ababa", "aa" }, 4),
                new TestCase(new String[] { "pa", "papa", "ma", "mama" }, 2),
                new TestCase(new String[] { "abab", "ab" }, 0)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int actual = s.countPrefixSuffixPairs(test.in);
            assert test.expected == actual : "countPrefixSuffixPairs(%s) = %s, want %s"
                    .formatted(Arrays.toString(test.in), actual, test.expected);
        }
    }

    public int countPrefixSuffixPairs(String[] words) {
        int result = 0;
        for (int i = 0; i < words.length - 1; i++) {
            for (int j = i + 1; j < words.length; j++) {
                if (words[j].startsWith(words[i]) && words[j].endsWith(words[i])) {
                    result++;
                }
            }
        }
        return result;
    }

}