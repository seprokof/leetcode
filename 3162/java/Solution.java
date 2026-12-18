import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int[] in1, int[] in2, int in3, int expected) {}

        TestCase[] tests = {
                new TestCase(new int[] { 1, 3, 4 }, new int[] { 1, 3, 4 }, 1, 5),
                new TestCase(new int[] { 1, 2, 4, 12 }, new int[] { 2, 4 }, 3, 2)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int actual = s.numberOfPairs(test.in1, test.in2, test.in3);
            assert test.expected == actual : "numberOfPairs(%s, %s, %s) = %s, want %s"
                    .formatted(Arrays.toString(test.in1), Arrays.toString(test.in2), test.in3, actual, test.expected);
        }
    }

    public int numberOfPairs(int[] nums1, int[] nums2, int k) {
        int result = 0;
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] % (nums2[j] * k) == 0) {
                    result++;
                }
            }
        }
        return result;
    }

}