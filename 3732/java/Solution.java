import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int[] in, long expected) {}

        TestCase[] tests = {
                new TestCase(new int[] { -5, 7, 0 }, 3500000L),
                new TestCase(new int[] { -4, -2, -1, -3 }, 1200000L),
                new TestCase(new int[] { 0, 10, 0 }, 0L)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            long actual = s.maxProduct(test.in);
            assert test.expected == actual : "maxProduct(%s) = %s, want %s".formatted(Arrays.toString(test.in), actual,
                    test.expected);
        }
    }

    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for (int num : nums) {
            int numAbs = Math.abs(num);
            if (numAbs >= max1) {
                max2 = max1;
                max1 = numAbs;
            } else if (numAbs > max2) {
                max2 = numAbs;
            }
        }
        return 100000L * max1 * max2;
    }

}