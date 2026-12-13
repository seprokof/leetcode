import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int[] in, int[] expected) {}

        TestCase[] tests = {
                new TestCase(new int[] { 1, 1, 2, 2, 3, 4 }, new int[] { 1, 3 }),
                new TestCase(new int[] { 1, 5 }, new int[] { -1, -1 }),
                new TestCase(new int[] { 7 }, new int[] { -1, -1 })
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int[] actual = s.minDistinctFreqPair(test.in);
            assert Arrays.equals(test.expected, actual) : "minDistinctFreqPair(%s) = %s, want %s"
                    .formatted(Arrays.toString(test.in), Arrays.toString(actual), Arrays.toString(test.expected));
        }
    }

    public int[] minDistinctFreqPair(int[] nums) {
        int[] frequency = new int[101];
        for (int num : nums) {
            frequency[num]++;
        }
        int a = -1;
        for (int i = 1; i < 101; i++) {
            if (frequency[i] == 0) {
                continue;
            }
            if (a == -1) {
                a = i;
            } else if (frequency[i] != frequency[a]) {
                return new int[] { a, i };
            }
        }
        return new int[] { -1, -1 };
    }

}