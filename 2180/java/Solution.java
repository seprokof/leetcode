class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(int in, int expected) {}

        TestCase[] tests = {
                new TestCase(4, 2),
                new TestCase(30, 14)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int actual = s.countEven(test.in);
            assert test.expected == actual : "countEven(%s) = %s, want %s".formatted(test.in, actual, test.expected);
        }
    }

    public int countEven(int num) {
        int digitSum = 0;
        int n = num;
        while (n > 0) {
            digitSum += n % 10;
            n /= 10;
        }
        return digitSum % 2 == 0 ? num / 2 : (num - 1) / 2;
    }

}