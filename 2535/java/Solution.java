import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int[] in, int expected) {}

        TestCase[] tests = {
                new TestCase(new int[] { 1, 15, 6, 3 }, 9),
                new TestCase(new int[] { 1, 2, 3, 4 }, 0)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int actual = s.differenceOfSum(test.in);
            assert test.expected == actual : "differenceOfSum(%s) = %s, want %s".formatted(Arrays.toString(test.in),
                    actual, test.expected);
        }
    }

    public int differenceOfSum(int[] nums) {
        int elementSum = 0;
        int digitSum = 0;
        for (int num : nums) {
            elementSum += num;
            while (num > 0) {
                int digit = num % 10;
                digitSum += digit;
                num /= 10;
            }
        }
        return Math.abs(elementSum - digitSum);
    }

}