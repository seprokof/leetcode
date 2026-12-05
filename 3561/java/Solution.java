import java.util.Objects;

class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String in, String expected) {}

        TestCase[] tests = {
                new TestCase("abc", "c"),
                new TestCase("adcb", ""),
                new TestCase("zadb", "db")
                };
        // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            String actual = s.resultingString(test.in);
            assert Objects.equals(test.expected, actual) : "resultingString('%s') == '%s', want '%s'".formatted(test.in,
                    actual, test.expected);
        }
    }

    public String resultingString(String s) {
        char[] stack = new char[s.length()];
        int top = -1;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (top > -1) {
                int distance = Math.abs(stack[top] - ch);
                if (distance == 1 || distance == 25) {
                    top--;
                    continue;
                }
            }
            stack[++top] = ch;
        }
        return new String(stack, 0, top + 1);
    }

}