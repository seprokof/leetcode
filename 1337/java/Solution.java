import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int[][] in1, int in2, int[] expected) {}

        TestCase[] tests = {
                new TestCase(new int[][] { { 1, 1, 0, 0, 0 }, { 1, 1, 1, 1, 0 }, { 1, 0, 0, 0, 0 }, { 1, 1, 0, 0, 0 }, { 1, 1, 1, 1, 1 } }, 3, new int[] { 2, 0, 3 }),
                new TestCase(new int[][] { { 1, 0, 0, 0 }, { 1, 1, 1, 1 }, { 1, 0, 0, 0 }, { 1, 0, 0, 0 } }, 2, new int[] { 0, 2 })
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int[] actual = s.kWeakestRows(test.in1, test.in2);
            assert Arrays.equals(test.expected, actual) : "kWeakestRows(%s, %s) = %s, want %s".formatted(
                    Arrays.deepToString(test.in1), test.in2, Arrays.toString(actual), Arrays.toString(test.expected));
        }
    }

    public int[] kWeakestRows(int[][] mat, int k) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] nums = new int[m][];
        for (int row = 0; row < m; row++) {
            int num = 0;
            for (int col = 0; col < n && mat[row][col] == 1; col++, num++) {
            }
            nums[row] = new int[] { row, num };
        }
        Arrays.sort(nums, (l, r) -> l[1] == r[1] ? l[0] - r[0] : l[1] - r[1]);
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = nums[i][0];
        }
        return result;
    }

}