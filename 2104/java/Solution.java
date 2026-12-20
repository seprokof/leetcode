import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int[] in, long expected) {}

        TestCase[] tests = {
                new TestCase(new int[] { 1, 2, 3 }, 4L),
                new TestCase(new int[] { 1, 3, 3 }, 4L),
                new TestCase(new int[] { 4, -2, -3, 4, 1 }, 59L)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            long actual = s.subArrayRanges(test.in);
            assert test.expected == actual : "subArrayRanges(%s) = %s, want %s".formatted(Arrays.toString(test.in),
                    actual, test.expected);
        }
    }

    public long subArrayRanges(int[] nums) {
        long result = 0L;
        for (int i = 0; i < nums.length - 1; i++) {
            int min = nums[i];
            int max = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                result += (max - min);
            }
        }
        return result;
    }

}