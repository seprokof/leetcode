import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int[] in1, int[][] in2, int[] expected) {}

        TestCase[] tests = {
                new TestCase(new int[] { 1, 2, 4, 6 }, new int[][] { { 1, 3 }, { 4, 7 }, { 6, 1 } }, new int[] { 3, 2, 7, 1 }),
                new TestCase(new int[] { 1, 2 }, new int[][] { { 1, 3 }, { 2, 1 }, { 3, 2 } }, new int[] { 2, 1 })
                };
        // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int[] actual = s.arrayChange(test.in1, test.in2);
            assert Arrays.equals(test.expected, actual) : "arrayChange(%s, %s) == %s, want %s".formatted(
                    Arrays.toString(test.in1), Arrays.deepToString(test.in2), Arrays.toString(actual),
                    Arrays.toString(test.expected));
        }
    }

    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valueToIndex = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            valueToIndex.put(nums[i], i);
        }
        for (int[] operation : operations) {
            Integer index = valueToIndex.remove(operation[0]);
            valueToIndex.put(operation[1], index);
        }
        int[] result = new int[nums.length];
        for (Entry<Integer, Integer> entry : valueToIndex.entrySet()) {
            result[entry.getValue()] = entry.getKey();
        }
        return result;
    }

}