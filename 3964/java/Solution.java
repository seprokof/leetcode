import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int[] in, int expected) {}

        TestCase[] tests = {
                new TestCase(new int[] { 0, 0, 0, 0 }, 2),
                new TestCase(new int[] { 0, 0, 0, 2, 0 }, 1)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int actual = s.minLights(test.in);
            assert test.expected == actual : "minLights(%s) = %s, want %s".formatted(Arrays.toString(test.in), actual,
                    test.expected);
        }
    }

    public int minLights(int[] lights) {
        int len = lights.length;
        int[] bright = new int[len + 1];
        for (int i = 0; i < len; i++) {
            int l = lights[i];
            if (l > 0) {
                bright[Math.max(0, i - l)] += 1;
                bright[Math.min(l + i + 1, len)] -= 1;
            }
        }
        int current = 0;
        int result = 0;
        for (int i = 0; i < len; i++) {
            current += bright[i];
            if (current <= 0) {
                result++;
                current++;
                bright[Math.min(i + 3, len)] -= 1;
            }
        }
        return result;
    }

}