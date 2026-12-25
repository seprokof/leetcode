import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int[] in1, int in2, int in3, int[][] expected) {}

        TestCase[] tests = {
                new TestCase(new int[] { 1, 2, 3, 4 }, 2, 2, new int[][] { { 1, 2 }, { 3, 4 } }),
                new TestCase(new int[] { 1, 2, 3 }, 1, 3, new int[][] { { 1, 2, 3 } }),
                new TestCase(new int[] { 1, 2 }, 1, 1, new int[][] {})
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int[][] actual = s.construct2DArray(test.in1, test.in2, test.in3);
            assert Arrays.deepEquals(test.expected, actual) : "construct2DArray(%s, %s, %s) = %s, want %s".formatted(
                    Arrays.toString(test.in1), test.in2, test.in3, Arrays.deepToString(actual),
                    Arrays.deepToString(test.expected));
        }
    }

    public int[][] construct2DArray(int[] original, int m, int n) {
        if (m * n != original.length) {
            return new int[][] {};
        }
        int[][] result = new int[m][n];
        for (int i = 0, row = 0; row < m; row++) {
            for (int col = 0; col < n; col++, i++) {
                result[row][col] = original[i];
            }
        }
        return result;
    }

}