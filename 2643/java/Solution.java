import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int[][] in, int[] expected) {}

        TestCase[] tests = {
                new TestCase(new int[][] { { 0, 1 }, { 1, 0 } }, new int[] { 0, 1 }),
                new TestCase(new int[][] { { 0, 0, 0 }, { 0, 1, 1 } }, new int[] { 1, 2 }),
                new TestCase(new int[][] { { 0, 0 }, { 1, 1 }, { 0, 0 } }, new int[] { 1, 2 })
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int[] actual = s.rowAndMaximumOnes(test.in);
            assert Arrays.equals(test.expected, actual) : "rowAndMaximumOnes(%s, %s) = %s, want %s"
                    .formatted(Arrays.deepToString(test.in), Arrays.toString(actual), Arrays.toString(test.expected));
        }
    }

    public int[] rowAndMaximumOnes(int[][] mat) {
        int[] result = new int[2];
        for (int row = 0; row < mat.length; row++) {
            int sum = 0;
            for (int val : mat[row]) {
                sum += val;
            }
            if (result[1] < sum) {
                result[0] = row;
                result[1] = sum;
            }
        }
        return result;
    }

}