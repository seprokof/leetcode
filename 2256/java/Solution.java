import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int[] in, int expected) {}

        TestCase[] tests = {
                new TestCase(new int[] { 2, 5, 3, 9, 5, 3 }, 3),
                new TestCase(new int[] { 0 }, 0)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int actual = s.minimumAverageDifference(test.in);
            assert test.expected == actual : "minimumAverageDifference(%s) = %s, want %s"
                    .formatted(Arrays.toString(test.in), actual, test.expected);
        }
    }

    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0L;
        for (int i = 0; i < nums.length; i++) {
            totalSum += nums[i];
        }
        long sum = 0L;
        long min = Long.MAX_VALUE;
        int result = -1;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            long value = Math.abs(sum / (i + 1) - (totalSum - sum) / Math.max(nums.length - i - 1, 1));
            if (value < min) {
                min = value;
                result = i;
            }
        }
        return result;
    }

}