class Solution {

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String in, int expected) {}

        TestCase[] tests = {
                new TestCase("H..H", 2),
                new TestCase(".HHH.", -1)
                };
         // @formatter:on
        Solution s = new Solution();

        for (TestCase test : tests) {
            int actual = s.minimumBuckets(test.in);
            assert test.expected == actual : "minimumBuckets('%s') = %s, want %s".formatted(test.in, actual,
                    test.expected);
        }
    }

    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int result = 0;
        for (int i = 0; i < hamsters.length(); i++) {
            if (arr[i] == 'H') {
                if (i < hamsters.length() - 1 && arr[i + 1] == '.') {
                    result++;
                    i += 2;
                } else if (i > 0 && arr[i - 1] == '.') {
                    result++;
                } else {
                    return -1;
                }
            }
        }
        return result;
    }

}