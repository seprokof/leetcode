import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int[] in, int expected) {}

        TestCase[] tests = {
                new TestCase(new int[] { 1, 8, 1, 5, 1, 5, 8, 5 }, 2),
                new TestCase(new int[] { 8, 8, 8, 8 }, 0),
                new TestCase(new int[] { 8, 6, 6, 8, 8 }, 0)
                };
        // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int actual = s.countSpecialIntegers(test.in);
            assert test.expected == actual : "countSpecialIntegers(%s) == %s, want %s"
                    .formatted(Arrays.toString(test.in), actual, test.expected);
        }
    }

    public int countSpecialIntegers(int[] nums) {
        int[] frequency = new int[101];
        for (int num : nums) {
            frequency[num]++;
        }
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            int v = nums[i];
            if (frequency[v] != 3) {
                continue;
            }
            frequency[v] = 0;
            for (int j = 1; i + (j * 2) < nums.length; j++) {
                if (v == nums[i + j] && v == nums[i + j * 2]) {
                    result++;
                    break;
                }
            }
        }
        return result;
    }

}